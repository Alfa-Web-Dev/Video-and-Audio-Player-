package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseHistoryRecordBridge;
import com.unity3d.services.store.gpbl.listeners.PurchaseHistoryResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PurchaseHistoryResponseListenerProxy extends GenericListenerProxy {
    private static final String onPurchaseHistoryResponseMethodName = "onPurchaseHistoryResponse";
    private int _maxPurchases;
    private PurchaseHistoryResponseListener purchaseHistoryResponseListener;

    public PurchaseHistoryResponseListenerProxy(PurchaseHistoryResponseListener r3, int r4) {
        this.purchaseHistoryResponseListener = r3;
        this._maxPurchases = r4;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return com.android.billingclient.api.PurchaseHistoryResponseListener.class;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() throws ClassNotFoundException {
        return getProxyListenerClass();
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.getName().equals("onPurchaseHistoryResponse") == false) goto L7;
        onPurchaseHistoryResponse(r5[0], (List) r5[1]);
        return null;
    L7:
        return super.invoke(r3, r4, r5);
    }

    public void onPurchaseHistoryResponse(Object r5, List<Object> r6) {
        if (r6 == null) goto L9;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L5:
        if (r4 >= this._maxPurchases) goto L10;
        if (r4 >= r6.size()) goto L10;
        r3.add(new PurchaseHistoryRecordBridge(r6.get(r4)));
        r4 = r4 + 1;
    L10:
        PurchaseHistoryResponseListener r7 = this.purchaseHistoryResponseListener;
        if (r7 == null) goto L16;
        r7.onPurchaseHistoryUpdated(new BillingResultBridge(r5), r3);
        return;
    L16:
        return;
    L9:
        r3 = null;
        goto L10
    }
}
