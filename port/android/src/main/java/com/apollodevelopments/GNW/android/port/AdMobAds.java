package com.apollodevelopments.GNW.android.port;

import android.app.Activity;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import com.apollodevelopments.GNW.ads.Ads;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Google Mobile Ads + UMP consent. Nothing is requested until the consent flow
 * says ads may be requested. Every public method swallows failures: ads must
 * never take the game down.
 */
final class AdMobAds implements Ads {

    private static final String TAG = "GNW-Ads";
    /** AdSize.BANNER is 320x50 dp. */
    private static final float BANNER_HEIGHT_DP = 50f;

    private final Activity activity;
    private final FrameLayout container;
    private final String bannerUnitId;
    private final String interstitialUnitId;
    private final String umpTestDeviceId;

    private final AtomicBoolean sdkStarted = new AtomicBoolean(false);
    private final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
    private static final long BANNER_RETRY_MS = 60000L;
    private volatile boolean enabled;
    private volatile boolean bannerLoaded;
    private boolean consentStarted;
    private volatile boolean wantBanner;
    private volatile boolean privacyOptionsRequired;
    private volatile InterstitialAd interstitial;
    private volatile boolean interstitialLoading;
    private ConsentInformation consent;
    private AdView banner;

    AdMobAds(Activity activity, FrameLayout container, String bannerUnitId,
             String interstitialUnitId, String umpTestDeviceId) {
        this.activity = activity;
        this.container = container;
        this.bannerUnitId = bannerUnitId;
        this.interstitialUnitId = interstitialUnitId;
        this.umpTestDeviceId = umpTestDeviceId;
    }

    @Override
    public void setEnabled(final boolean on) {
        enabled = on;
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    if (on) {
                        if (!consentStarted) {
                            startConsent();
                        } else {
                            afterConsent();
                            if (sdkStarted.get()) {
                                createBanner();
                                loadInterstitial();
                            }
                        }
                    } else {
                        interstitial = null;
                        destroyBanner();
                    }
                } catch (Throwable t) {
                    Log.w(TAG, "setEnabled failed", t);
                }
            }
        });
    }

    /** UMP consent flow first; the SDK starts only once ads may be requested. UI thread. */
    private void startConsent() {
        consentStarted = true;
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    consent = UserMessagingPlatform.getConsentInformation(activity);
                    ConsentRequestParameters.Builder params = new ConsentRequestParameters.Builder();
                    if (umpTestDeviceId != null && umpTestDeviceId.length() > 0) {
                        params.setConsentDebugSettings(new ConsentDebugSettings.Builder(activity)
                                .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
                                .addTestDeviceHashedId(umpTestDeviceId)
                                .build());
                    }
                    consent.requestConsentInfoUpdate(activity, params.build(),
                            new ConsentInformation.OnConsentInfoUpdateSuccessListener() {
                                @Override public void onConsentInfoUpdateSuccess() {
                                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity,
                                            new com.google.android.ump.ConsentForm.OnConsentFormDismissedListener() {
                                                @Override public void onConsentFormDismissed(
                                                        com.google.android.ump.FormError error) {
                                                    if (error != null) {
                                                        Log.w(TAG, "consent form: " + error.getMessage());
                                                    }
                                                    afterConsent();
                                                }
                                            });
                                }
                            },
                            new ConsentInformation.OnConsentInfoUpdateFailureListener() {
                                @Override public void onConsentInfoUpdateFailure(com.google.android.ump.FormError error) {
                                    Log.w(TAG, "consent info: " + error.getMessage());
                                    afterConsent();
                                }
                            });
                    // Consent gathered in a previous session already allows ads.
                    afterConsent();
                } catch (Throwable t) {
                    Log.w(TAG, "consent start failed", t);
                }
            }
        });
    }

    private void afterConsent() {
        try {
            privacyOptionsRequired = consent != null && consent.getPrivacyOptionsRequirementStatus()
                    == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
            if (enabled && consent != null && consent.canRequestAds()) {
                startSdk();
            }
        } catch (Throwable t) {
            Log.w(TAG, "afterConsent failed", t);
        }
    }

    private void startSdk() {
        if (!sdkStarted.compareAndSet(false, true)) {
            return;
        }
        // Google recommends initialising off the main thread.
        new Thread(new Runnable() {
            @Override public void run() {
                try {
                    MobileAds.initialize(activity, new com.google.android.gms.ads.initialization.OnInitializationCompleteListener() {
                        @Override public void onInitializationComplete(
                                com.google.android.gms.ads.initialization.InitializationStatus status) {
                            activity.runOnUiThread(new Runnable() {
                                @Override public void run() {
                                    if (enabled) {
                                        createBanner();
                                        loadInterstitial();
                                    }
                                }
                            });
                        }
                    });
                } catch (Throwable t) {
                    Log.w(TAG, "MobileAds.initialize failed", t);
                }
            }
        }, "gnw-ads-init").start();
    }

    // ---- banner (UI thread) ----

    private void createBanner() {
        try {
            if (banner != null || !enabled) {
                return;
            }
            final AdView view = new AdView(activity);
            view.setAdSize(AdSize.BANNER);
            view.setAdUnitId(bannerUnitId);
            view.setAdListener(new com.google.android.gms.ads.AdListener() {
                @Override public void onAdLoaded() {
                    bannerLoaded = true;
                    applyBannerVisibility();
                }

                @Override public void onAdFailedToLoad(LoadAdError error) {
                    // Collapse: the game reads bannerHeightDp() == 0 and closes the strip.
                    bannerLoaded = false;
                    applyBannerVisibility();
                    Log.w(TAG, "banner load failed: " + error.getMessage());
                    handler.postDelayed(new Runnable() {
                        @Override public void run() {
                            if (enabled && banner == view) {
                                try {
                                    view.loadAd(new AdRequest.Builder().build());
                                } catch (Throwable t) {
                                    Log.w(TAG, "banner retry failed", t);
                                }
                            }
                        }
                    }, BANNER_RETRY_MS);
                }
            });
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT,
                    Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
            container.addView(view, lp);
            banner = view;
            bannerLoaded = false;
            applyBannerVisibility();
            view.loadAd(new AdRequest.Builder().build());
        } catch (Throwable t) {
            Log.w(TAG, "createBanner failed", t);
        }
    }

    private void destroyBanner() {
        bannerLoaded = false;
        if (banner != null) {
            AdView view = banner;
            banner = null;
            container.removeView(view);
            view.destroy();
        }
    }

    private void applyBannerVisibility() {
        if (banner == null) {
            return;
        }
        if (wantBanner && enabled) {
            banner.setVisibility(bannerLoaded ? View.VISIBLE : View.INVISIBLE);
            banner.resume();
        } else {
            banner.setVisibility(View.GONE);
            banner.pause();
        }
    }

    @Override
    public void setBannerVisible(boolean visible) {
        wantBanner = visible;
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    applyBannerVisibility();
                } catch (Throwable t) {
                    Log.w(TAG, "banner visibility failed", t);
                }
            }
        });
    }

    @Override
    public float bannerHeightDp() {
        return enabled && bannerLoaded ? BANNER_HEIGHT_DP : 0f;
    }

    // ---- interstitial ----

    private void loadInterstitial() {
        if (!enabled || interstitialLoading || interstitial != null || !sdkStarted.get()) {
            return;
        }
        interstitialLoading = true;
        try {
            InterstitialAd.load(activity, interstitialUnitId, new AdRequest.Builder().build(),
                    new InterstitialAdLoadCallback() {
                        @Override public void onAdLoaded(InterstitialAd ad) {
                            interstitialLoading = false;
                            ad.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override public void onAdDismissedFullScreenContent() {
                                    interstitial = null;
                                    loadInterstitial();
                                }
                                @Override public void onAdFailedToShowFullScreenContent(AdError error) {
                                    interstitial = null;
                                    loadInterstitial();
                                }
                            });
                            interstitial = enabled ? ad : null;
                        }
                        @Override public void onAdFailedToLoad(LoadAdError error) {
                            interstitialLoading = false;
                            interstitial = null;
                            Log.w(TAG, "interstitial load failed: " + error.getMessage());
                        }
                    });
        } catch (Throwable t) {
            interstitialLoading = false;
            Log.w(TAG, "loadInterstitial failed", t);
        }
    }

    @Override
    public boolean showInterstitial() {
        if (!enabled) {
            return false;
        }
        final InterstitialAd ad = interstitial;
        if (ad == null) {
            // Nothing ready (still loading, or the last load failed): try again for next time.
            activity.runOnUiThread(new Runnable() {
                @Override public void run() {
                    loadInterstitial();
                }
            });
            return false;
        }
        interstitial = null;
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    ad.show(activity);
                } catch (Throwable t) {
                    Log.w(TAG, "interstitial show failed", t);
                    loadInterstitial();
                }
            }
        });
        return true;
    }

    // ---- privacy options ----

    @Override
    public boolean isPrivacyOptionsRequired() {
        return privacyOptionsRequired;
    }

    @Override
    public void showPrivacyOptions() {
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    UserMessagingPlatform.showPrivacyOptionsForm(activity,
                            new com.google.android.ump.ConsentForm.OnConsentFormDismissedListener() {
                                @Override public void onConsentFormDismissed(com.google.android.ump.FormError error) {
                                    if (error != null) {
                                        Log.w(TAG, "privacy options: " + error.getMessage());
                                    }
                                    afterConsent();
                                }
                            });
                } catch (Throwable t) {
                    Log.w(TAG, "showPrivacyOptions failed", t);
                }
            }
        });
    }

    // ---- activity lifecycle (UI thread) ----

    void onPause() {
        try {
            if (banner != null) {
                banner.pause();
            }
        } catch (Throwable t) {
            Log.w(TAG, "pause failed", t);
        }
    }

    void onResume() {
        try {
            if (banner != null && wantBanner && enabled) {
                banner.resume();
            }
        } catch (Throwable t) {
            Log.w(TAG, "resume failed", t);
        }
    }

    void onDestroy() {
        try {
            handler.removeCallbacksAndMessages(null);
            destroyBanner();
        } catch (Throwable t) {
            Log.w(TAG, "destroy failed", t);
        }
    }
}
