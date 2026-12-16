package com.unity3d.services.store.gpbl.proxies;

import com.android.billingclient.api.PurchasesUpdatedListener;
import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PurchaseUpdatedListenerProxy extends GenericListenerProxy {
    private static final String onPurchasesUpdatedMethodName = "onPurchasesUpdated";
    private PurchaseUpdatedResponseListener purchaseUpdatedResponseListener;

    public PurchaseUpdatedListenerProxy(PurchaseUpdatedResponseListener r3) {
        this.purchaseUpdatedResponseListener = r3;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return PurchasesUpdatedListener.class;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() throws ClassNotFoundException {
        return getProxyListenerClass();
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.getName().equals("onPurchasesUpdated") == false) goto L7;
        onPurchasesUpdated(r5[0], (List) r5[1]);
        return null;
    L7:
        return super.invoke(r3, r4, r5);
    }

    public void onPurchasesUpdated(Object r4, List<Object> r5) {
        if (r5 == null) goto L7;
        ArrayList r3 = new ArrayList();
        Iterator<Object> r6 = r5.iterator();
    L5:
        if (r6.hasNext() == false) goto L8;
        r3.add(new PurchaseBridge(r6.next()));
    L8:
        PurchaseUpdatedResponseListener r7 = this.purchaseUpdatedResponseListener;
        if (r7 == null) goto L13;
        r7.onPurchaseUpdated(new BillingResultBridge(r4), r3);
        return;
    L13:
        return;
    L7:
        r3 = null;
        goto L8
    }
}
