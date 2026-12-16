package com.unity3d.services.store.gpbl.bridges;

import androidx.annotation.NonNull;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;

/* JADX INFO: loaded from: classes6.dex */
public class BillingResultBridge extends GenericBridge {
    private static final String getResponseCodeMethodName = "getResponseCode";
    private final Object _billingResult;

    public BillingResultBridge(Object r3) {
        super(new AnonymousClass1());
        this._billingResult = r3;
    }

    @Override // com.unity3d.services.core.reflection.GenericBridge
    protected String getClassName() {
        return InAppPurchaseConstants.CLASSNAME_BILLING_RESULT;
    }

    @NonNull
    public BillingResultResponseCode getResponseCode() {
        return BillingResultResponseCode.fromResponseCode(((Integer) callNonVoidMethod("getResponseCode", this._billingResult, new Object[0])).intValue());
    }
}
