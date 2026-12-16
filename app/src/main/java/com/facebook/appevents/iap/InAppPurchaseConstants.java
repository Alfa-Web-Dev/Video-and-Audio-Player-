package com.facebook.appevents.iap;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b9\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseConstants;", "", "()V", "CLASSNAME_BILLING_CLIENT", "", "CLASSNAME_BILLING_CLIENT_BUILDER", "CLASSNAME_BILLING_CLIENT_STATE_LISTENER", "CLASSNAME_BILLING_RESULT", "CLASSNAME_PENDING_PURCHASES_PARAMS", "CLASSNAME_PENDING_PURCHASES_PARAMS_BUILDER", "CLASSNAME_PRODUCT_DETAILS", "CLASSNAME_PRODUCT_DETAILS_RESPONSE_LISTENER", "CLASSNAME_PURCHASE", "CLASSNAME_PURCHASES_RESPONSE_LISTENER", "CLASSNAME_PURCHASES_RESULT", "CLASSNAME_PURCHASES_UPDATED_LISTENER", "CLASSNAME_PURCHASE_HISTORY_RECORD", "CLASSNAME_PURCHASE_HISTORY_RESPONSE_LISTENER", "CLASSNAME_PURCHASE_UPDATED_LISTENER", "CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS", "CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_BUILDER", "CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT", "CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT_BUILDER", "CLASSNAME_QUERY_PURCHASES_PARAMS", "CLASSNAME_QUERY_PURCHASES_PARAMS_BUILDER", "CLASSNAME_QUERY_PURCHASE_HISTORY_PARAMS", "CLASSNAME_QUERY_PURCHASE_HISTORY_PARAMS_BUILDER", "CLASSNAME_SKU_DETAILS", "CLASSNAME_SKU_DETAILS_RESPONSE_LISTENER", "METHOD_BUILD", "METHOD_ENABLE_ONE_TIME_PRODUCTS", "METHOD_ENABLE_PENDING_PURCHASES", "METHOD_GET_DEBUG_MESSAGE", "METHOD_GET_ORIGINAL_JSON", "METHOD_GET_PURCHASE_LIST", "METHOD_GET_RESPONSE_CODE", "METHOD_NEW_BUILDER", "METHOD_ON_BILLING_SERVICE_DISCONNECTED", "METHOD_ON_BILLING_SETUP_FINISHED", "METHOD_ON_PRODUCT_DETAILS_RESPONSE", "METHOD_ON_PURCHASES_UPDATED", "METHOD_ON_PURCHASE_HISTORY_RESPONSE", "METHOD_ON_QUERY_PURCHASES_RESPONSE", "METHOD_ON_SKU_DETAILS_RESPONSE", "METHOD_QUERY_PRODUCT_DETAILS_ASYNC", "METHOD_QUERY_PURCHASES", "METHOD_QUERY_PURCHASES_ASYNC", "METHOD_QUERY_PURCHASE_HISTORY_ASYNC", "METHOD_QUERY_SKU_DETAILS_ASYNC", "METHOD_SET_LISTENER", "METHOD_SET_PRODUCT_ID", "METHOD_SET_PRODUCT_LIST", "METHOD_SET_PRODUCT_TYPE", "METHOD_START_CONNECTION", "METHOD_TO_STRING", "ORDER_ID", "PACKAGE_NAME", "PRODUCT_ID", "PRODUCT_IDS", "PURCHASE_STATE", "PURCHASE_TOKEN", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppPurchaseConstants {

    @NotNull
    public static final String CLASSNAME_BILLING_CLIENT = "com.android.billingclient.api.BillingClient";

    @NotNull
    public static final String CLASSNAME_BILLING_CLIENT_BUILDER = "com.android.billingclient.api.BillingClient$Builder";

    @NotNull
    public static final String CLASSNAME_BILLING_CLIENT_STATE_LISTENER = "com.android.billingclient.api.BillingClientStateListener";

    @NotNull
    public static final String CLASSNAME_BILLING_RESULT = "com.android.billingclient.api.BillingResult";

    @NotNull
    public static final String CLASSNAME_PENDING_PURCHASES_PARAMS = "com.android.billingclient.api.PendingPurchasesParams";

    @NotNull
    public static final String CLASSNAME_PENDING_PURCHASES_PARAMS_BUILDER = "com.android.billingclient.api.PendingPurchasesParams$Builder";

    @NotNull
    public static final String CLASSNAME_PRODUCT_DETAILS = "com.android.billingclient.api.ProductDetails";

    @NotNull
    public static final String CLASSNAME_PRODUCT_DETAILS_RESPONSE_LISTENER = "com.android.billingclient.api.ProductDetailsResponseListener";

    @NotNull
    public static final String CLASSNAME_PURCHASE = "com.android.billingclient.api.Purchase";

    @NotNull
    public static final String CLASSNAME_PURCHASES_RESPONSE_LISTENER = "com.android.billingclient.api.PurchasesResponseListener";

    @NotNull
    public static final String CLASSNAME_PURCHASES_RESULT = "com.android.billingclient.api.Purchase$PurchasesResult";

    @NotNull
    public static final String CLASSNAME_PURCHASES_UPDATED_LISTENER = "com.android.billingclient.api.PurchasesUpdatedListener";

    @NotNull
    public static final String CLASSNAME_PURCHASE_HISTORY_RECORD = "com.android.billingclient.api.PurchaseHistoryRecord";

    @NotNull
    public static final String CLASSNAME_PURCHASE_HISTORY_RESPONSE_LISTENER = "com.android.billingclient.api.PurchaseHistoryResponseListener";

    @NotNull
    public static final String CLASSNAME_PURCHASE_UPDATED_LISTENER = "com.android.billingclient.api.PurchasesUpdatedListener";

    @NotNull
    public static final String CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS = "com.android.billingclient.api.QueryProductDetailsParams";

    @NotNull
    public static final String CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_BUILDER = "com.android.billingclient.api.QueryProductDetailsParams$Builder";

    @NotNull
    public static final String CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT = "com.android.billingclient.api.QueryProductDetailsParams$Product";

    @NotNull
    public static final String CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT_BUILDER = "com.android.billingclient.api.QueryProductDetailsParams$Product$Builder";

    @NotNull
    public static final String CLASSNAME_QUERY_PURCHASES_PARAMS = "com.android.billingclient.api.QueryPurchasesParams";

    @NotNull
    public static final String CLASSNAME_QUERY_PURCHASES_PARAMS_BUILDER = "com.android.billingclient.api.QueryPurchasesParams$Builder";

    @NotNull
    public static final String CLASSNAME_QUERY_PURCHASE_HISTORY_PARAMS = "com.android.billingclient.api.QueryPurchaseHistoryParams";

    @NotNull
    public static final String CLASSNAME_QUERY_PURCHASE_HISTORY_PARAMS_BUILDER = "com.android.billingclient.api.QueryPurchaseHistoryParams$Builder";

    @NotNull
    public static final String CLASSNAME_SKU_DETAILS = "com.android.billingclient.api.SkuDetails";

    @NotNull
    public static final String CLASSNAME_SKU_DETAILS_RESPONSE_LISTENER = "com.android.billingclient.api.SkuDetailsResponseListener";

    @NotNull
    public static final InAppPurchaseConstants INSTANCE = null;

    @NotNull
    public static final String METHOD_BUILD = "build";

    @NotNull
    public static final String METHOD_ENABLE_ONE_TIME_PRODUCTS = "enableOneTimeProducts";

    @NotNull
    public static final String METHOD_ENABLE_PENDING_PURCHASES = "enablePendingPurchases";

    @NotNull
    public static final String METHOD_GET_DEBUG_MESSAGE = "getDebugMessage";

    @NotNull
    public static final String METHOD_GET_ORIGINAL_JSON = "getOriginalJson";

    @NotNull
    public static final String METHOD_GET_PURCHASE_LIST = "getPurchasesList";

    @NotNull
    public static final String METHOD_GET_RESPONSE_CODE = "getResponseCode";

    @NotNull
    public static final String METHOD_NEW_BUILDER = "newBuilder";

    @NotNull
    public static final String METHOD_ON_BILLING_SERVICE_DISCONNECTED = "onBillingServiceDisconnected";

    @NotNull
    public static final String METHOD_ON_BILLING_SETUP_FINISHED = "onBillingSetupFinished";

    @NotNull
    public static final String METHOD_ON_PRODUCT_DETAILS_RESPONSE = "onProductDetailsResponse";

    @NotNull
    public static final String METHOD_ON_PURCHASES_UPDATED = "onPurchasesUpdated";

    @NotNull
    public static final String METHOD_ON_PURCHASE_HISTORY_RESPONSE = "onPurchaseHistoryResponse";

    @NotNull
    public static final String METHOD_ON_QUERY_PURCHASES_RESPONSE = "onQueryPurchasesResponse";

    @NotNull
    public static final String METHOD_ON_SKU_DETAILS_RESPONSE = "onSkuDetailsResponse";

    @NotNull
    public static final String METHOD_QUERY_PRODUCT_DETAILS_ASYNC = "queryProductDetailsAsync";

    @NotNull
    public static final String METHOD_QUERY_PURCHASES = "queryPurchases";

    @NotNull
    public static final String METHOD_QUERY_PURCHASES_ASYNC = "queryPurchasesAsync";

    @NotNull
    public static final String METHOD_QUERY_PURCHASE_HISTORY_ASYNC = "queryPurchaseHistoryAsync";

    @NotNull
    public static final String METHOD_QUERY_SKU_DETAILS_ASYNC = "querySkuDetailsAsync";

    @NotNull
    public static final String METHOD_SET_LISTENER = "setListener";

    @NotNull
    public static final String METHOD_SET_PRODUCT_ID = "setProductId";

    @NotNull
    public static final String METHOD_SET_PRODUCT_LIST = "setProductList";

    @NotNull
    public static final String METHOD_SET_PRODUCT_TYPE = "setProductType";

    @NotNull
    public static final String METHOD_START_CONNECTION = "startConnection";

    @NotNull
    public static final String METHOD_TO_STRING = "toString";

    @NotNull
    public static final String ORDER_ID = "orderId";

    @NotNull
    public static final String PACKAGE_NAME = "packageName";

    @NotNull
    public static final String PRODUCT_ID = "productId";

    @NotNull
    public static final String PRODUCT_IDS = "productIds";

    @NotNull
    public static final String PURCHASE_STATE = "purchaseState";

    @NotNull
    public static final String PURCHASE_TOKEN = "purchaseToken";

    static {
        INSTANCE = new InAppPurchaseConstants();
    }

    private InAppPurchaseConstants() {
    }
}
