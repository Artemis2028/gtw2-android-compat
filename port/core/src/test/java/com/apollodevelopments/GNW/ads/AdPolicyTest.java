package com.apollodevelopments.GNW.ads;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.ScreenAdapter;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.screens.AllianceScreen;
import com.apollodevelopments.GNW.screens.ArsenalEditScreen;
import com.apollodevelopments.GNW.screens.ArsenalScreen;
import com.apollodevelopments.GNW.screens.BattleScreen;
import com.apollodevelopments.GNW.screens.GameOverScreen;
import com.apollodevelopments.GNW.screens.MapScreen;
import com.apollodevelopments.GNW.screens.MenuScreen;
import com.apollodevelopments.GNW.screens.NationPickScreen;
import com.apollodevelopments.GNW.screens.PrepScreen;
import com.apollodevelopments.GNW.screens.SettingsScreen;
import com.apollodevelopments.GNW.screens.SlotScreen;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

public class AdPolicyTest {

    @Test
    public void bannerOnMenuAndSetupScreens() {
        assertTrue(AdPolicy.bannerAllowed(MenuScreen.class));
        assertTrue(AdPolicy.bannerAllowed(SettingsScreen.class));
        assertTrue(AdPolicy.bannerAllowed(SlotScreen.class));
        assertTrue(AdPolicy.bannerAllowed(PrepScreen.class));
    }

    @Test
    public void neverInBattleOrOtherInMatchScreens() {
        assertFalse(AdPolicy.bannerAllowed(BattleScreen.class));
        assertFalse(AdPolicy.bannerAllowed(MapScreen.class));
        assertFalse(AdPolicy.bannerAllowed(GameOverScreen.class));
        assertFalse(AdPolicy.bannerAllowed(com.apollodevelopments.GNW.screens.UnlockScreen.class));
        assertFalse(AdPolicy.bannerAllowed(NationPickScreen.class));
        assertFalse(AdPolicy.bannerAllowed(ArsenalScreen.class));
        assertFalse(AdPolicy.bannerAllowed(ArsenalEditScreen.class));
        assertFalse(AdPolicy.bannerAllowed(AllianceScreen.class));
        assertFalse(AdPolicy.bannerAllowed((Class<?>) null));
    }

    private static final class RecordingAds implements Ads {
        final List<Boolean> banner = new ArrayList<Boolean>();
        @Override public void setEnabled(boolean enabled) { }
        @Override public void setBannerVisible(boolean visible) { banner.add(visible); }
        @Override public float bannerHeightDp() { return 50f; }
        @Override public boolean showInterstitial() { return true; }
        @Override public boolean isPrivacyOptionsRequired() { return false; }
        @Override public void showPrivacyOptions() { }
    }

    /** Game.setScreen asks Gdx.graphics for the size; a zero-filled stand-in is enough. */
    private static void installFakeGraphics() {
        Gdx.graphics = (Graphics) Proxy.newProxyInstance(
                AdPolicyTest.class.getClassLoader(), new Class<?>[] {Graphics.class},
                new InvocationHandler() {
                    @Override public Object invoke(Object proxy, Method m, Object[] args) {
                        Class<?> type = m.getReturnType();
                        if (type == int.class) return 0;
                        if (type == float.class) return 0f;
                        if (type == boolean.class) return false;
                        return null;
                    }
                });
    }

    @Test
    public void unknownScreenHidesTheBanner() {
        installFakeGraphics();
        try {
            RecordingAds ads = new RecordingAds();
            GtwGame game = new GtwGame(ads);
            game.setScreen(new ScreenAdapter() { });
            assertEquals(1, ads.banner.size());
            assertFalse(ads.banner.get(0));
        } finally {
            Gdx.graphics = null;
        }
    }

    @Test
    public void reserveIsZeroWithoutABanner() {
        assertEquals(0f, AdPolicy.reserveUi(0f, 2.75f, 1080f), 0f);
        assertEquals(0f, new NoOpAds().bannerHeightDp(), 0f);
    }

    @Test
    public void reserveScalesBannerToUiUnits() {
        // 50dp at density 2.75 on a 1080px-high surface = 137.5px = 137.5 UI units.
        assertEquals(137.5f, AdPolicy.reserveUi(50f, 2.75f, 1080f), 0.01f);
        // Same banner on a 720px surface covers a larger share of the screen.
        assertEquals(206.25f, AdPolicy.reserveUi(50f, 2.75f, 720f), 0.01f);
    }

    @Test
    public void reserveIsCapped() {
        assertEquals(AdPolicy.MAX_RESERVE_UI, AdPolicy.reserveUi(50f, 3f, 300f), 0f);
    }

    /** Interstitials are for the break after a match: only GameOverScreen may ask for one. */
    @Test
    public void onlyGameOverScreenRequestsInterstitials() throws IOException {
        File root = new File("src/main/java/com/apollodevelopments/GNW");
        assertTrue("run from the core module", root.isDirectory());
        List<String> callers = new ArrayList<String>();
        scan(root, callers);
        assertEquals("GameOverScreen.java", String.join(",", callers));
    }

    private static void scan(File dir, List<String> callers) throws IOException {
        File[] files = dir.listFiles();
        for (File f : files) {
            if (f.isDirectory()) {
                scan(f, callers);
            } else if (f.getName().endsWith(".java")) {
                String text = new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
                boolean asks = text.contains("showInterstitialAtBreak(") || text.contains(".showInterstitial(");
                boolean definer = f.getName().equals("GtwGame.java") || f.getName().equals("Ads.java")
                        || f.getName().equals("NoOpAds.java");
                if (asks && !definer) {
                    callers.add(f.getName());
                }
            }
        }
    }
}
