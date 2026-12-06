package com.apollodevelopments.GNW.screens;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.apollodevelopments.GNW.GtwGame;

/**
 * Keeps a banner screen's root table clear of the ad strip. The strip follows
 * {@link GtwGame#bannerReserve()} every frame, so it opens when a banner loads
 * and collapses to nothing when no ad is loaded or ads are off.
 */
public final class BannerSpace {

    private BannerSpace() {}

    public static void track(final Table root, final GtwGame game) {
        apply(root, game.bannerReserve());
        root.addAction(new Action() {
            @Override public boolean act(float delta) {
                apply(root, game.bannerReserve());
                return false;
            }
        });
    }

    /** Re-layout only on a real change (banner loaded, failed, or ads turned off). */
    public static boolean needsUpdate(float currentPad, float reserve) {
        return Math.abs(currentPad - reserve) >= 0.5f;
    }

    /** @return true when the padding changed. */
    public static boolean apply(Table root, float reserve) {
        if (!needsUpdate(root.getPadBottom(), reserve)) {
            return false;
        }
        root.padBottom(reserve);
        root.invalidateHierarchy();
        return true;
    }
}
