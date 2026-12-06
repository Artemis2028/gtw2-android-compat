package com.apollodevelopments.GNW.ads;

/**
 * Platform-neutral ads hooks. Core never touches an ad SDK: Android supplies a
 * Google Mobile Ads implementation, desktop and tests use {@link NoOpAds}.
 *
 * <p>All methods may be called from the GL thread and must return quickly.
 * Implementations must never throw: a broken ad stack must not break the game.
 */
public interface Ads {

    /**
     * Turn ads on or off as a whole. Off (the full game was bought) hides and
     * releases the banner, drops any loaded interstitial and, if the ad stack
     * has not started yet, never starts the consent flow or the SDK.
     */
    void setEnabled(boolean enabled);

    /** Show or hide the banner strip along the bottom edge. */
    void setBannerVisible(boolean visible);

    /**
     * Height in dp of the banner currently on screen space, or 0 when no banner
     * is loaded or ads are disabled, so screens collapse the strip.
     */
    float bannerHeightDp();

    /**
     * Show an interstitial if one is loaded and ads are allowed.
     *
     * @return true when an ad is being shown, false when nothing was available
     */
    boolean showInterstitial();

    /** True when the consent platform says the user must be able to reopen the privacy form. */
    boolean isPrivacyOptionsRequired();

    /** Reopen the consent (GDPR / privacy options) form. */
    void showPrivacyOptions();
}
