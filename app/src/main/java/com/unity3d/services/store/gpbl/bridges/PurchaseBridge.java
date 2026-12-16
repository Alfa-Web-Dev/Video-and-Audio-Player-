package com.unity3d.services.store.gpbl.bridges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.core.log.DeviceLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class PurchaseBridge extends CommonJsonResponseBridge {
    private static final String getSignatureMethodName = "getSignature";
    private final Object _purchase;

    public PurchaseBridge(Object r3) {
        super(r3, new AnonymousClass1());
        this._purchase = r3;
    }

    @Override // com.unity3d.services.core.reflection.GenericBridge
    protected String getClassName() {
        return InAppPurchaseConstants.CLASSNAME_PURCHASE;
    }

    public String getSignature() {
        return (String) callNonVoidMethod(getSignatureMethodName, this._purchase, new Object[0]);
    }

    @Override // com.unity3d.services.store.gpbl.bridges.CommonJsonResponseBridge, com.unity3d.services.store.JsonSerializable
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        r3.put("purchaseData", getOriginalJson());     // Catch: JSONException -> L5
        r3.put(InAppPurchaseMetaData.KEY_SIGNATURE, getSignature());     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        DeviceLog.warning("Could not build Purchase result Json: ", new Object[]{e.getMessage()});
        return r3;
    }
}
