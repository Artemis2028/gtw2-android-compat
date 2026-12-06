package com.apollodevelopments.GNW.android.port;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClient.BillingResponseCode;
import com.android.billingclient.api.BillingClient.ProductType;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.apollodevelopments.GNW.store.Store;
import com.apollodevelopments.GNW.store.StoreEvent;

import java.util.Collections;
import java.util.List;

/**
 * Google Play Billing for the one non-consumable {@code full_game} product.
 *
 * <p>Entitlement is cached in SharedPreferences so an owner starts ad-free and
 * unlocked even offline; every launch (and resume) re-asks Play and the
 * answer wins, so refunds and revoked purchases lock the game again. An
 * offline or failed query never clears the cache.
 */
final class PlayStore implements Store, PurchasesUpdatedListener {

    private static final String TAG = "GNW-Store";
    private static final String PREFS = "gnw_store";
    private static final String KEY_OWNED = "full_game_owned";

    private final Activity activity;
    private final SharedPreferences prefs;
    private final BillingClient client;
    private volatile boolean owned;
    private volatile ProductDetails details;
    private volatile String price;
    private volatile Listener listener;

    PlayStore(Activity activity) {
        this.activity = activity;
        this.prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        this.owned = prefs.getBoolean(KEY_OWNED, false);
        this.client = BillingClient.newBuilder(activity)
                .setListener(this)
                .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
                .enableAutoServiceReconnection()
                .build();
    }

    /** Connect, re-verify ownership with Play and fetch the price. Call from onCreate. */
    void start() {
        connect(new Runnable() {
            @Override public void run() {
                queryOwned(false);
                queryDetails(null);
            }
        }, null);
    }

    /** Pending purchases can complete while the app is in the background. */
    void onResume() {
        if (client.isReady()) {
            queryOwned(false);
        }
    }

    void onDestroy() {
        try {
            client.endConnection();
        } catch (Throwable t) {
            Log.w(TAG, "endConnection", t);
        }
    }

    // ---- Store ----

    @Override public void setListener(Listener l) { this.listener = l; }

    @Override public boolean isFullGame() { return owned; }

    @Override public String fullGamePrice() { return price; }

    @Override
    public void buyFullGame() {
        activity.runOnUiThread(new Runnable() {
            @Override public void run() {
                if (owned) {
                    emit(StoreEvent.ALREADY_OWNED);
                    return;
                }
                connect(new Runnable() {
                    @Override public void run() {
                        if (details != null) {
                            launch(details);
                        } else {
                            queryDetails(new Runnable() {
                                @Override public void run() {
                                    if (details != null) {
                                        launch(details);
                                    } else {
                                        emit(StoreEvent.UNAVAILABLE);
                                    }
                                }
                            });
                        }
                    }
                }, StoreEvent.OFFLINE);
            }
        });
    }

    @Override
    public void restorePurchases() {
        connect(new Runnable() {
            @Override public void run() {
                queryOwned(true);
            }
        }, StoreEvent.OFFLINE);
    }

    // ---- billing ----

    private void connect(final Runnable ready, final StoreEvent onFail) {
        try {
            if (client.isReady()) {
                ready.run();
                return;
            }
            client.startConnection(new BillingClientStateListener() {
                @Override public void onBillingSetupFinished(BillingResult result) {
                    if (result.getResponseCode() == BillingResponseCode.OK) {
                        ready.run();
                    } else {
                        Log.w(TAG, "setup: " + result.getDebugMessage());
                        if (onFail != null) {
                            emit(result.getResponseCode() == BillingResponseCode.BILLING_UNAVAILABLE
                                    ? StoreEvent.UNAVAILABLE : onFail);
                        }
                    }
                }

                @Override public void onBillingServiceDisconnected() {
                    // enableAutoServiceReconnection() retries on the next call.
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, "connect", t);
            if (onFail != null) {
                emit(onFail);
            }
        }
    }

    private void queryDetails(final Runnable then) {
        QueryProductDetailsParams params = QueryProductDetailsParams.newBuilder()
                .setProductList(Collections.singletonList(QueryProductDetailsParams.Product.newBuilder()
                        .setProductId(FULL_GAME)
                        .setProductType(ProductType.INAPP)
                        .build()))
                .build();
        client.queryProductDetailsAsync(params, new ProductDetailsResponseListener() {
            @Override public void onProductDetailsResponse(BillingResult result, QueryProductDetailsResult res) {
                if (result.getResponseCode() == BillingResponseCode.OK && res != null) {
                    for (ProductDetails d : res.getProductDetailsList()) {
                        if (FULL_GAME.equals(d.getProductId())) {
                            details = d;
                            ProductDetails.OneTimePurchaseOfferDetails offer = d.getOneTimePurchaseOfferDetails();
                            price = offer != null ? offer.getFormattedPrice() : null;
                        }
                    }
                } else {
                    Log.w(TAG, "details: " + result.getDebugMessage());
                }
                if (then != null) {
                    activity.runOnUiThread(then);
                }
            }
        });
    }

    private void launch(ProductDetails d) {
        BillingFlowParams.ProductDetailsParams.Builder item =
                BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(d);
        ProductDetails.OneTimePurchaseOfferDetails offer = d.getOneTimePurchaseOfferDetails();
        if (offer != null && offer.getOfferToken() != null) {
            item.setOfferToken(offer.getOfferToken());
        }
        BillingFlowParams flow = BillingFlowParams.newBuilder()
                .setProductDetailsParamsList(Collections.singletonList(item.build()))
                .build();
        BillingResult result = client.launchBillingFlow(activity, flow);
        if (result.getResponseCode() != BillingResponseCode.OK) {
            handleFailure(result);
        }
    }

    private void queryOwned(final boolean userRestore) {
        client.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(ProductType.INAPP).build(),
                new PurchasesResponseListener() {
                    @Override public void onQueryPurchasesResponse(BillingResult result, List<Purchase> purchases) {
                        if (result.getResponseCode() != BillingResponseCode.OK) {
                            // Offline or Play trouble: keep the cached entitlement.
                            Log.w(TAG, "query purchases: " + result.getDebugMessage());
                            if (userRestore) {
                                handleFailure(result);
                            }
                            return;
                        }
                        boolean found = false;
                        boolean pending = false;
                        for (Purchase p : purchases) {
                            if (!p.getProducts().contains(FULL_GAME)) {
                                continue;
                            }
                            if (p.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
                                found = true;
                                acknowledge(p);
                            } else if (p.getPurchaseState() == Purchase.PurchaseState.PENDING) {
                                pending = true;
                            }
                        }
                        // Play answered: its answer replaces the cache (refunds lock again).
                        setOwned(found);
                        if (userRestore) {
                            emit(found ? StoreEvent.RESTORED
                                    : pending ? StoreEvent.PENDING : StoreEvent.NOTHING_TO_RESTORE);
                        }
                    }
                });
    }

    @Override
    public void onPurchasesUpdated(BillingResult result, List<Purchase> purchases) {
        int code = result.getResponseCode();
        if (code == BillingResponseCode.OK && purchases != null) {
            for (Purchase p : purchases) {
                if (!p.getProducts().contains(FULL_GAME)) {
                    continue;
                }
                if (p.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
                    acknowledge(p);
                    boolean was = owned;
                    setOwned(true);
                    emit(was ? StoreEvent.ALREADY_OWNED : StoreEvent.UNLOCKED);
                } else if (p.getPurchaseState() == Purchase.PurchaseState.PENDING) {
                    emit(StoreEvent.PENDING);
                }
            }
            return;
        }
        handleFailure(result);
    }

    private void handleFailure(BillingResult result) {
        switch (result.getResponseCode()) {
            case BillingResponseCode.USER_CANCELED:
                emit(StoreEvent.CANCELLED);
                break;
            case BillingResponseCode.ITEM_ALREADY_OWNED:
                emit(StoreEvent.ALREADY_OWNED);
                queryOwned(false);
                break;
            case BillingResponseCode.SERVICE_UNAVAILABLE:
            case BillingResponseCode.SERVICE_DISCONNECTED:
            case BillingResponseCode.NETWORK_ERROR:
                emit(StoreEvent.OFFLINE);
                break;
            case BillingResponseCode.BILLING_UNAVAILABLE:
            case BillingResponseCode.ITEM_UNAVAILABLE:
            case BillingResponseCode.FEATURE_NOT_SUPPORTED:
                emit(StoreEvent.UNAVAILABLE);
                break;
            default:
                Log.w(TAG, "billing: " + result.getResponseCode() + " " + result.getDebugMessage());
                emit(StoreEvent.ERROR);
        }
    }

    /** Unacknowledged purchases are refunded by Play after 3 days; retried on every launch. */
    private void acknowledge(Purchase p) {
        if (p.isAcknowledged()) {
            return;
        }
        client.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder()
                        .setPurchaseToken(p.getPurchaseToken()).build(),
                new AcknowledgePurchaseResponseListener() {
                    @Override public void onAcknowledgePurchaseResponse(BillingResult r) {
                        if (r.getResponseCode() != BillingResponseCode.OK) {
                            Log.w(TAG, "acknowledge: " + r.getDebugMessage());
                        }
                    }
                });
    }

    private void setOwned(boolean value) {
        boolean changed = owned != value;
        owned = value;
        prefs.edit().putBoolean(KEY_OWNED, value).apply();
        Listener l = listener;
        if (changed && l != null) {
            l.onFullGameChanged(value);
        }
    }

    private void emit(StoreEvent event) {
        Listener l = listener;
        if (l != null) {
            l.onStoreEvent(event);
        }
    }
}
