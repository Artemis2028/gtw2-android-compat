package com.apollodevelopments.GNW.android.port;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.apollodevelopments.GNW.AiOff;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.QuickDefeat;

public class AndroidLauncher extends AndroidApplication {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AiOff.set(readAiOff(getIntent()));
        QuickDefeat.set(readQuickDefeat(getIntent()));
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().clearFlags(2048);
        AndroidApplicationConfiguration config = new AndroidApplicationConfiguration();
        config.useAccelerometer = false;
        config.useCompass = false;
        // The game view goes in a FrameLayout so the banner can sit over its bottom edge.
        FrameLayout root = new FrameLayout(this);
        ads = new AdMobAds(this, root, getString(R.string.admob_banner_unit_id),
                getString(R.string.admob_interstitial_unit_id), BuildConfig.DEBUG ? BuildConfig.UMP_TEST_DEVICE_ID : "");
        store = new PlayStore(this);
        View gameView = initializeForView(new GtwGame(ads, store), config);
        root.addView(gameView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);
        store.start();
    }

    private AdMobAds ads;
    private PlayStore store;

    @Override
    protected void onPause() {
        super.onPause();
        if (ads != null) {
            ads.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (ads != null) {
            ads.onResume();
        }
        if (store != null) {
            store.onResume();
        }
    }

    @Override
    protected void onDestroy() {
        if (ads != null) {
            ads.onDestroy();
        }
        if (store != null) {
            store.onDestroy();
        }
        super.onDestroy();
    }

    @Override
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        AiOff.set(readAiOff(intent));
        QuickDefeat.set(readQuickDefeat(intent));
    }

    /** Debug builds only: {@code --ez quick_defeat true} ends each round right after the countdown. */
    boolean readQuickDefeat(android.content.Intent intent) {
        boolean debuggable = (getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0;
        return debuggable && intent != null && intent.getBooleanExtra("quick_defeat", false);
    }

    static boolean readAiOff(android.content.Intent intent) {
        if (intent != null && intent.getBooleanExtra("ai_off", false)) {
            return true;
        }
        try {
            Class<?> sp = Class.forName("android.os.SystemProperties");
            String v = (String) sp.getMethod("get", String.class, String.class)
                    .invoke(null, "debug.gtw.ai_off", "");
            if ("1".equals(v) || "true".equalsIgnoreCase(v)) {
                return true;
            }
        } catch (Throwable ignored) {
        }
        String prop = System.getProperty("gtw.ai_off", "");
        return "1".equals(prop) || "true".equalsIgnoreCase(prop);
    }
}
