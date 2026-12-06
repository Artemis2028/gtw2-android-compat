package com.apollodevelopments.GNW.store;

import com.apollodevelopments.GNW.nations.Nations;
import com.apollodevelopments.GNW.nations.RegionId;
import com.apollodevelopments.GNW.nations.Side;

/**
 * What the free game allows: USA vs USSR (either side), no alliances for
 * anyone. Everything else needs the {@link Store#FULL_GAME} purchase.
 */
public final class FreeTier {

    private FreeTier() {}

    public static boolean isFreeSide(Side side) {
        return side == Side.USA || side == Side.RUSSIA;
    }

    public static boolean sideAllowed(Side side, boolean fullGame) {
        return fullGame || isFreeSide(side);
    }

    /** Covers the player's alliance map and the AI's automatic allies. */
    public static boolean alliancesAllowed(boolean fullGame) {
        return fullGame;
    }

    /**
     * Allied regions in a saved country list: everything except the side's own
     * home and extra homes.
     */
    public static int allies(Side side, String countryCsv) {
        if (countryCsv == null || countryCsv.isEmpty()) {
            return 0;
        }
        int allies = 0;
        for (String raw : countryCsv.split(",")) {
            String name = raw.trim();
            if (name.isEmpty() || isHome(side, name)) {
                continue;
            }
            allies++;
        }
        return allies;
    }

    private static boolean isHome(Side side, String name) {
        if (Nations.home(side).name().equals(name)) {
            return true;
        }
        for (RegionId extra : Nations.extraHomes(side)) {
            if (extra.name().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Whether a save can be continued without the full game: both sides free and
     * nobody has allies. Locked saves are kept untouched and open again after
     * purchase or restore.
     */
    public static boolean saveAllowed(Side human, Side ai, String humanCsv, String aiCsv, boolean fullGame) {
        if (fullGame) {
            return true;
        }
        return isFreeSide(human) && isFreeSide(ai)
                && allies(human, humanCsv) == 0 && allies(ai, aiCsv) == 0;
    }
}
