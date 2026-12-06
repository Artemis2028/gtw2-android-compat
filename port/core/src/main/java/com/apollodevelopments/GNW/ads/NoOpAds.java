package com.apollodevelopments.GNW.ads;

/**
 * Desktop and test implementation: shows nothing. The constructor arguments
 * only exist so a desktop run can preview the layout with a reserved banner
 * strip and the Settings "Privacy options" button.
 */
public final class NoOpAds implements Ads {

    private final float previewBannerDp;
    private final boolean previewPrivacyRequired;

    public NoOpAds() {
        this(0f, false);
    }

    public NoOpAds(float previewBannerDp, boolean previewPrivacyRequired) {
        this.previewBannerDp = Math.max(0f, previewBannerDp);
        this.previewPrivacyRequired = previewPrivacyRequired;
    }

    @Override public void setEnabled(boolean enabled) { }

    @Override public void setBannerVisible(boolean visible) { }

    @Override public float bannerHeightDp() { return previewBannerDp; }

    @Override public boolean showInterstitial() { return false; }

    @Override public boolean isPrivacyOptionsRequired() { return previewPrivacyRequired; }

    @Override public void showPrivacyOptions() { }
}
