package com.apollodevelopments.GNW.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.apollodevelopments.GNW.nations.Nations;
import com.apollodevelopments.GNW.nations.Side;
import org.junit.Test;

public class FreeTierTest {

    @Test
    public void freeGameIsOnlyUsaAndUssr() {
        for (Side side : Side.values()) {
            boolean free = side == Side.USA || side == Side.RUSSIA;
            assertEquals(side.name(), free, FreeTier.sideAllowed(side, false));
            assertTrue(side.name(), FreeTier.sideAllowed(side, true));
        }
    }

    @Test
    public void everyPickSlotExceptUsaAndUssrIsLockedForFreePlayers() {
        int open = 0;
        for (Side side : Nations.PICK_ORDER) {
            if (FreeTier.sideAllowed(side, false)) {
                open++;
            }
        }
        assertEquals(2, open);
    }

    @Test
    public void noAlliancesInTheFreeGame() {
        assertFalse(FreeTier.alliancesAllowed(false));
        assertTrue(FreeTier.alliancesAllowed(true));
    }

    @Test
    public void homesAndExtraHomesAreNotAllies() {
        assertEquals(0, FreeTier.allies(Side.USA, "usa,alaska,"));
        assertEquals(0, FreeTier.allies(Side.RUSSIA, "russia,"));
        assertEquals(0, FreeTier.allies(Side.SOUTH_AMERICA, "brazil,chile,"));
        assertEquals(2, FreeTier.allies(Side.USA, "usa,alaska,europe,pacific,"));
        assertEquals(0, FreeTier.allies(Side.USA, null));
    }

    @Test
    public void plainUsaVsUssrSaveLoadsInTheFreeGame() {
        assertTrue(FreeTier.saveAllowed(Side.USA, Side.RUSSIA, "usa,alaska,", "russia,", false));
        assertTrue(FreeTier.saveAllowed(Side.RUSSIA, Side.USA, "russia,", "usa,alaska,", false));
    }

    @Test
    public void lockedNationOrAlliesNeedTheFullGame() {
        assertFalse(FreeTier.saveAllowed(Side.CHINA, Side.USA, "china,", "usa,alaska,", false));
        assertFalse(FreeTier.saveAllowed(Side.USA, Side.EUROPE, "usa,alaska,", "europe,", false));
        assertFalse(FreeTier.saveAllowed(Side.USA, Side.RUSSIA, "usa,alaska,pacific,", "russia,", false));
        assertFalse(FreeTier.saveAllowed(Side.USA, Side.RUSSIA, "usa,alaska,", "russia,africa,", false));
        assertTrue(FreeTier.saveAllowed(Side.CHINA, Side.EUROPE, "china,pacific,", "europe,", true));
    }

    @Test
    public void desktopStoreIsLockedUnlessDebugFlagged() {
        DesktopStore store = new DesktopStore(false, false);
        final StoreEvent[] last = new StoreEvent[1];
        store.setListener(new Store.Listener() {
            @Override public void onFullGameChanged(boolean owned) { }
            @Override public void onStoreEvent(StoreEvent event) { last[0] = event; }
        });
        store.buyFullGame();
        assertFalse(store.isFullGame());
        assertEquals(StoreEvent.UNAVAILABLE, last[0]);

        DesktopStore debug = new DesktopStore(false, true);
        debug.buyFullGame();
        assertTrue(debug.isFullGame());
    }
}
