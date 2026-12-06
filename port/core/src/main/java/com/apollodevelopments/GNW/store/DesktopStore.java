package com.apollodevelopments.GNW.store;

/**
 * Desktop / test store. Locked by default. For testing:
 * {@code -Dgnw.fullGame=true} starts unlocked, and {@code -Dgnw.debugStore=true}
 * makes "Unlock" and "Restore" succeed immediately instead of reporting that
 * purchases are unavailable.
 */
public final class DesktopStore implements Store {

    private final boolean debugPurchases;
    private boolean owned;
    private Listener listener;

    public DesktopStore() {
        this(Boolean.getBoolean("gnw.fullGame"), Boolean.getBoolean("gnw.debugStore"));
    }

    public DesktopStore(boolean owned, boolean debugPurchases) {
        this.owned = owned;
        this.debugPurchases = debugPurchases;
    }

    @Override public void setListener(Listener listener) { this.listener = listener; }

    @Override public boolean isFullGame() { return owned; }

    @Override public String fullGamePrice() { return debugPurchases ? "$0.00 (debug)" : null; }

    @Override
    public void buyFullGame() {
        if (!debugPurchases) {
            emit(StoreEvent.UNAVAILABLE);
            return;
        }
        boolean was = owned;
        setOwned(true);
        emit(was ? StoreEvent.ALREADY_OWNED : StoreEvent.UNLOCKED);
    }

    @Override
    public void restorePurchases() {
        if (!debugPurchases) {
            emit(StoreEvent.UNAVAILABLE);
            return;
        }
        emit(owned ? StoreEvent.RESTORED : StoreEvent.NOTHING_TO_RESTORE);
    }

    /** Debug toggle. */
    public void setOwned(boolean value) {
        if (owned == value) {
            return;
        }
        owned = value;
        if (listener != null) {
            listener.onFullGameChanged(value);
        }
    }

    private void emit(StoreEvent event) {
        if (listener != null) {
            listener.onStoreEvent(event);
        }
    }
}
