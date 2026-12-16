package com.unity3d.services.store.gpbl.proxies;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge;
import com.unity3d.services.store.gpbl.listeners.SkuDetailsResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SkuDetailsResponseListenerProxy extends GenericListenerProxy {
    private static final String onSkuDetailsResponseMethodName = "onSkuDetailsResponse";
    private SkuDetailsResponseListener skuDetailsResponseListener;

    public SkuDetailsResponseListenerProxy(SkuDetailsResponseListener r3) {
        this.skuDetailsResponseListener = r3;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName(InAppPurchaseConstants.CLASSNAME_SKU_DETAILS_RESPONSE_LISTENER);
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() throws ClassNotFoundException {
        return getProxyListenerClass();
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.getName().equals("onSkuDetailsResponse") == false) goto L7;
        onSkuDetailsResponse(r5[0], (List) r5[1]);
        return null;
    L7:
        return super.invoke(r3, r4, r5);
    }

    public void onSkuDetailsResponse(Object r4, List<Object> r5) {
        if (r5 == null) goto L7;
        ArrayList r3 = new ArrayList();
        Iterator<Object> r6 = r5.iterator();
    L5:
        if (r6.hasNext() == false) goto L8;
        r3.add(new SkuDetailsBridge(r6.next()));
    L8:
        SkuDetailsResponseListener r7 = this.skuDetailsResponseListener;
        if (r7 == null) goto L13;
        r7.onSkuDetailsUpdated(new BillingResultBridge(r4), r3);
        return;
    L13:
        return;
    L7:
        r3 = null;
        goto L8
    }
}
