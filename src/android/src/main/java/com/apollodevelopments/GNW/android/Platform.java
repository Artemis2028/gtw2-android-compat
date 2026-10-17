package com.apollodevelopments.GNW.android;

/** Platform callbacks (originally com.apollodevelopments.GNW.android.a). The ad callback is a no-op. */
final class Platform extends com.apollodevelopments.GNW.common.a.Ca {
    private final android.app.Activity activity;

    Platform(android.app.Activity activity) {
        this.activity = activity;
    }

    private void open(String url) {
        activity.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(url)));
    }

    @Override public final void a() { open("https://example.invalid/"); }
    @Override public final void b() { open("https://example.invalid/"); }
    @Override public final void c() { open("https://example.invalid/"); }
    @Override public final void a(int adId) { /* ads removed */ }
}
