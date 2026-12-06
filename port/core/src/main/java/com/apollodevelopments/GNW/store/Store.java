package com.apollodevelopments.GNW.store;

/**
 * Platform-neutral in-app purchase hooks for the single non-consumable
 * {@link #FULL_GAME} product. Android talks to Google Play Billing; desktop
 * uses {@link DesktopStore}.
 *
 * <p>Callbacks may arrive on any thread; {@code GtwGame} moves them onto the
 * render thread. Implementations must never throw.
 */
public interface Store {

    /** Play Console product ID (one-time, non-consumable). */
    String FULL_GAME = "full_game";

    interface Listener {
        /** Entitlement changed (purchase, restore, or launch re-verification). */
        void onFullGameChanged(boolean owned);

        /** Something the player should be told about. */
        void onStoreEvent(StoreEvent event);
    }

    void setListener(Listener listener);

    /** Last known entitlement: the local cache until Play has answered this session. */
    boolean isFullGame();

    /** Localised price such as "$3.99", or null when not known yet / offline. */
    String fullGamePrice();

    /** Start the purchase flow. */
    void buyFullGame();

    /** Ask the store again for existing purchases ("Restore purchase"). */
    void restorePurchases();
}
