package com.apollodevelopments.GNW.store;

/** Purchase outcomes shown to the player. */
public enum StoreEvent {
    UNLOCKED("Full game unlocked. Thank you!"),
    RESTORED("Full game restored."),
    ALREADY_OWNED("You already own the full game. It has been restored."),
    NOTHING_TO_RESTORE("No full game purchase found on this Google account."),
    PENDING("Purchase pending. The full game unlocks once the payment completes."),
    CANCELLED("Purchase cancelled."),
    OFFLINE("Can't reach Google Play. Check your connection and try again."),
    UNAVAILABLE("Purchases are not available on this device."),
    ERROR("Something went wrong with the purchase. Please try again.");

    public final String text;

    StoreEvent(String text) {
        this.text = text;
    }
}
