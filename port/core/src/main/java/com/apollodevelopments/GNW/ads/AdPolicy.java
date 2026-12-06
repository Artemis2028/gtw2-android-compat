package com.apollodevelopments.GNW.ads;

import com.badlogic.gdx.Screen;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.screens.MenuScreen;
import com.apollodevelopments.GNW.screens.PrepScreen;
import com.apollodevelopments.GNW.screens.SettingsScreen;
import com.apollodevelopments.GNW.screens.SlotScreen;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Where ads may appear. Default-deny: a screen shows the banner only when it is
 * listed here, so battle, the map and every future in-match screen are ad-free
 * without anyone having to remember to hide anything. GameOverScreen is also
 * left out: its two-sided stats table already fills the screen height and its
 * continue button must never sit under a banner.
 */
public final class AdPolicy {

    private static final Set<Class<?>> BANNER_SCREENS = Collections.unmodifiableSet(
            new HashSet<Class<?>>(Arrays.<Class<?>>asList(
                    MenuScreen.class,
                    SettingsScreen.class,
                    SlotScreen.class,
                    PrepScreen.class)));

    /** Upper bound for the reserved strip, so a very short screen cannot push the layout off. */
    public static final float MAX_RESERVE_UI = 220f;

    private AdPolicy() {}

    public static boolean bannerAllowed(Screen screen) {
        return screen != null && BANNER_SCREENS.contains(screen.getClass());
    }

    public static boolean bannerAllowed(Class<?> screenClass) {
        return screenClass != null && BANNER_SCREENS.contains(screenClass);
    }

    /**
     * Height, in 1920x1080 UI units, of the strip screens must leave empty at the
     * bottom so the banner never covers a button.
     *
     * @param bannerDp     banner height in dp (0 = no banner, no strip)
     * @param density      pixels per dp
     * @param screenHeight surface height in pixels
     */
    public static float reserveUi(float bannerDp, float density, float screenHeight) {
        if (bannerDp <= 0f || density <= 0f || screenHeight <= 0f) {
            return 0f;
        }
        float reserve = GtwGame.UI_HEIGHT * (bannerDp * density) / screenHeight;
        return Math.min(reserve, MAX_RESERVE_UI);
    }
}
