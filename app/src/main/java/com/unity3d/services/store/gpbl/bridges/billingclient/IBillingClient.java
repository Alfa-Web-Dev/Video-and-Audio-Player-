package com.unity3d.services.store.gpbl.bridges.billingclient;

import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge;
import com.unity3d.services.store.gpbl.proxies.BillingClientStateListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchaseHistoryResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy;

/* JADX INFO: loaded from: classes6.dex */
public interface IBillingClient {
    BillingResultResponseCode isFeatureSupported(String r3);

    boolean isReady();

    void queryPurchaseHistoryAsync(String r3, PurchaseHistoryResponseListenerProxy r4) throws ClassNotFoundException;

    void queryPurchasesAsync(String r3, PurchasesResponseListenerProxy r4) throws ClassNotFoundException;

    void querySkuDetailsAsync(SkuDetailsParamsBridge r3, SkuDetailsResponseListenerProxy r4) throws ClassNotFoundException;

    void startConnection(BillingClientStateListenerProxy r3) throws ClassNotFoundException;
}
