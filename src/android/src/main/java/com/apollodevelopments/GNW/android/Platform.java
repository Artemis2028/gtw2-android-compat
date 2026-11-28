package com.apollodevelopments.GNW.android;

/** Platform callbacks (originally com.apollodevelopments.GNW.android.a). The old external
 *  blog / rate / more-games links and the ad callback are all no-ops. */
final class Platform extends com.apollodevelopments.GNW.common.a.Ca {
    Platform(android.app.Activity activity) {
    }

    @Override public final void a() { /* blog link removed */ }
    @Override public final void b() { /* more-games link removed */ }
    @Override public final void c() { /* rate link removed */ }
    @Override public final void a(int adId) { /* ads removed */ }
}
