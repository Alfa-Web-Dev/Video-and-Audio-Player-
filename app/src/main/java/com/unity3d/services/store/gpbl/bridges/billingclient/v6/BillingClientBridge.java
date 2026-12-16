package com.unity3d.services.store.gpbl.bridges.billingclient.v6;

import android.content.Context;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.common.BillingClientBridgeCommon;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public class BillingClientBridge extends BillingClientBridgeCommon {
    private static final String queryPurchasesAsyncMethodName = "queryPurchasesAsync";
    private static final String querySkuDetailsAsyncMethodName = "querySkuDetailsAsync";

    public BillingClientBridge(Object r3) throws ClassNotFoundException {
        super(r3, new AnonymousClass1());
    }

    public static BillingClientBuilderBridge newBuilder(Context r3) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, ClassNotFoundException {
        return new BillingClientBuilderBridge(BillingClientBridgeCommon.callNonVoidStaticMethod("newBuilder", new Object[]{r3}));
    }

    @Override // com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient
    public void queryPurchasesAsync(String r3, PurchasesResponseListenerProxy r4) throws ClassNotFoundException {
        callVoidMethod("queryPurchasesAsync", this._billingClientInternalInstance, new Object[]{r3, r4.getProxyInstance()});
    }

    @Override // com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient
    public void querySkuDetailsAsync(SkuDetailsParamsBridge r3, SkuDetailsResponseListenerProxy r4) throws ClassNotFoundException {
        callVoidMethod("querySkuDetailsAsync", this._billingClientInternalInstance, new Object[]{r3.getInternalInstance(), r4.getProxyInstance()});
    }
}
