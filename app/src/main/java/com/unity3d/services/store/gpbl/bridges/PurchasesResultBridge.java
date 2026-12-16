package com.unity3d.services.store.gpbl.bridges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.services.core.reflection.GenericBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PurchasesResultBridge extends GenericBridge {
    private static final String getBillingResultMethodName = "getBillingResult";
    private static final String getPurchasesListMethodName = "getPurchasesList";
    private final Object _purchasesResult;

    public PurchasesResultBridge(Object r3) {
        super(new AnonymousClass1());
        this._purchasesResult = r3;
    }

    public BillingResultBridge getBillingResult() {
        return new BillingResultBridge(callNonVoidMethod(getBillingResultMethodName, this._purchasesResult, new Object[0]));
    }

    @Override // com.unity3d.services.core.reflection.GenericBridge
    protected String getClassName() {
        return InAppPurchaseConstants.CLASSNAME_PURCHASES_RESULT;
    }

    public List<PurchaseBridge> getPurchasesList() {
        List r3 = (List) callNonVoidMethod("getPurchasesList", this._purchasesResult, new Object[0]);
        ArrayList r4 = new ArrayList();
        if (r3 == null) goto L8;
        Iterator r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        r4.add(new PurchaseBridge(r5.next()));
    L8:
        return r4;
    }
}
