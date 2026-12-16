package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PurchasesResponseListenerProxy extends GenericListenerProxy {
    private static final String onQueryPurchasesResponseMethodName = "onQueryPurchasesResponse";
    private PurchasesResponseListener purchasesResponseListener;

    public PurchasesResponseListenerProxy(PurchasesResponseListener r3) {
        this.purchasesResponseListener = r3;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return com.android.billingclient.api.PurchasesResponseListener.class;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() throws ClassNotFoundException {
        return getProxyListenerClass();
    }

    public PurchasesResponseListener getPurchasesResponseListener() {
        return this.purchasesResponseListener;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.getName().equals("onQueryPurchasesResponse") == false) goto L7;
        onQueryPurchasesResponse(r5[0], (List) r5[1]);
        return null;
    L7:
        return super.invoke(r3, r4, r5);
    }

    public void onQueryPurchasesResponse(Object r4, List<Object> r5) {
        BillingResultBridge r3 = new BillingResultBridge(r4);
        if (r5 == null) goto L8;
        ArrayList r6 = new ArrayList();
        Iterator<Object> r7 = r5.iterator();
    L6:
        if (r7.hasNext() == false) goto L9;
        r6.add(new PurchaseBridge(r7.next()));
    L9:
        PurchasesResponseListener r8 = this.purchasesResponseListener;
        if (r8 == null) goto L14;
        r8.onPurchaseResponse(r3, r6);
        return;
    L14:
        return;
    L8:
        r6 = null;
        goto L9
    }
}
