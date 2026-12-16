package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.listeners.BillingClientStateListener;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class BillingClientStateListenerProxy extends GenericListenerProxy {
    private static String onBillingServiceDisconnectedMethodName = "onBillingServiceDisconnected";
    private static String onBillingSetupFinishedMethodName = "onBillingSetupFinished";
    private BillingClientStateListener billingClientStateListener;

    static {
    }

    public BillingClientStateListenerProxy(BillingClientStateListener r3) {
        this.billingClientStateListener = r3;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return com.android.billingclient.api.BillingClientStateListener.class;
    }

    private void onBillingServiceDisconnected() {
        BillingClientStateListener r3 = this.billingClientStateListener;
        if (r3 == null) goto L6;
        r3.onBillingServiceDisconnected();
        return;
    }

    private void onBillingSetupFinished(Object r3) {
        BillingClientStateListener r4 = this.billingClientStateListener;
        if (r4 == null) goto L6;
        r4.onBillingSetupFinished(new BillingResultBridge(r3));
        return;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() throws ClassNotFoundException {
        return getProxyListenerClass();
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object r4, Method r5, Object[] r6) throws Throwable {
        if (r5.getName().equals(onBillingSetupFinishedMethodName) == false) goto L7;
        onBillingSetupFinished(r6[0]);
        return null;
    L7:
        if (r5.getName().equals(onBillingServiceDisconnectedMethodName) == false) goto L11;
        onBillingServiceDisconnected();
        return null;
    L11:
        return super.invoke(r4, r5, r6);
    }
}
