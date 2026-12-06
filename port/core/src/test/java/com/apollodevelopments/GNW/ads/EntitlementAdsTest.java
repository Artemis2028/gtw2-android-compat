package com.apollodevelopments.GNW.ads;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.ScreenAdapter;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.screens.BannerSpace;
import com.apollodevelopments.GNW.store.DesktopStore;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class EntitlementAdsTest {

    static final class RecordingAds implements Ads {
        final List<Boolean> enabled = new ArrayList<Boolean>();
        final List<Boolean> banner = new ArrayList<Boolean>();
        int interstitialRequests;
        float heightDp = 50f;
        @Override public void setEnabled(boolean on) { enabled.add(on); }
        @Override public void setBannerVisible(boolean visible) { banner.add(visible); }
        @Override public float bannerHeightDp() { return heightDp; }
        @Override public boolean showInterstitial() { interstitialRequests++; return true; }
        @Override public boolean isPrivacyOptionsRequired() { return false; }
        @Override public void showPrivacyOptions() { }
    }

    /** A 1080px-high surface at density 2. */
    @Before
    public void fakeGraphics() {
        Gdx.graphics = (Graphics) Proxy.newProxyInstance(
                getClass().getClassLoader(), new Class<?>[] {Graphics.class},
                new InvocationHandler() {
                    @Override public Object invoke(Object proxy, Method m, Object[] args) {
                        if (m.getName().equals("getHeight")) return 1080;
                        if (m.getName().equals("getDensity")) return 2f;
                        Class<?> type = m.getReturnType();
                        if (type == int.class) return 0;
                        if (type == float.class) return 0f;
                        if (type == boolean.class) return false;
                        if (type == long.class) return 0L;
                        return null;
                    }
                });
    }

    @After
    public void clear() {
        Gdx.graphics = null;
    }

    /** Stand-in for a banner screen: GtwGame only looks at the class through AdPolicy. */
    @Test
    public void freePlayersGetAdsEnabled() {
        RecordingAds ads = new RecordingAds();
        new GtwGame(ads, new DesktopStore(false, false));
        assertEquals(1, ads.enabled.size());
        assertTrue(ads.enabled.get(0));
    }

    @Test
    public void ownersNeverStartTheAdStack() {
        RecordingAds ads = new RecordingAds();
        GtwGame game = new GtwGame(ads, new DesktopStore(true, false));
        assertFalse(ads.enabled.contains(Boolean.TRUE));
        game.setScreen(new ScreenAdapter() { });
        assertFalse(ads.banner.contains(Boolean.TRUE));
        assertEquals(0f, game.bannerReserve(), 0f);
    }

    @Test
    public void buyingTheFullGameRemovesBannerAndInterstitials() {
        RecordingAds ads = new RecordingAds();
        DesktopStore store = new DesktopStore(false, true);
        GtwGame game = new GtwGame(ads, store);
        assertTrue(game.bannerReserve() > 0f);
        store.buyFullGame();
        assertTrue(game.isFullGame());
        assertEquals(Boolean.FALSE, ads.enabled.get(ads.enabled.size() - 1));
        assertEquals(Boolean.FALSE, ads.banner.get(ads.banner.size() - 1));
        assertEquals(0f, game.bannerReserve(), 0f);
        game.showInterstitialAtBreak();
        assertEquals(0, ads.interstitialRequests);
    }

    @Test
    public void refundTurnsAdsBackOn() {
        RecordingAds ads = new RecordingAds();
        DesktopStore store = new DesktopStore(true, true);
        GtwGame game = new GtwGame(ads, store);
        store.setOwned(false);
        assertFalse(game.isFullGame());
        assertEquals(Boolean.TRUE, ads.enabled.get(ads.enabled.size() - 1));
    }

    @Test
    public void stripCollapsesWhenNoBannerIsLoaded() {
        RecordingAds ads = new RecordingAds();
        GtwGame game = new GtwGame(ads, new DesktopStore(false, false));
        assertEquals(100f, game.bannerReserve(), 0.01f); // 50dp * 2 on 1080px
        ads.heightDp = 0f;
        assertEquals(0f, game.bannerReserve(), 0f);
    }

    @Test
    public void bannerSpaceFollowsTheReserve() {
        assertTrue(BannerSpace.needsUpdate(0f, 100f));
        assertFalse(BannerSpace.needsUpdate(100f, 100f));
        assertTrue("collapse when the ad goes away", BannerSpace.needsUpdate(100f, 0f));
    }
}
