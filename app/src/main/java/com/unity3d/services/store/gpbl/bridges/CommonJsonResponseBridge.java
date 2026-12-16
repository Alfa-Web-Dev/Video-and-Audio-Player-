package com.unity3d.services.store.gpbl.bridges;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.JsonSerializable;
import com.unity3d.services.store.gpbl.BillingOriginalJsonResponse;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CommonJsonResponseBridge extends GenericBridge implements BillingOriginalJsonResponse, JsonSerializable {
    private static final String getOriginalJsonMethodName = "getOriginalJson";
    private final Object _internalBridgeRef;

    protected CommonJsonResponseBridge(Object r3) {
        this(r3, new HashMap());
    }

    private static Map<String, Class<?>[]> appendCommonResponseMethods(Map<String, Class<?>[]> r3) {
        r3.putAll(new AnonymousClass1());
        return r3;
    }

    @Override // com.unity3d.services.store.gpbl.BillingOriginalJsonResponse
    public JSONObject getOriginalJson() {
        return new JSONObject((String) callNonVoidMethod("getOriginalJson", this._internalBridgeRef, new Object[0]));
    L5:
        e = move-exception;
        DeviceLog.error("Couldn't parse BillingResponse JSON : %s", new Object[]{e.getMessage()});
        return null;
    }

    @Override // com.unity3d.services.store.JsonSerializable
    public JSONObject toJson() {
        return getOriginalJson();
    }

    protected CommonJsonResponseBridge(Object r3, Map<String, Class<?>[]> r4) {
        super(appendCommonResponseMethods(r4));
        this._internalBridgeRef = r3;
    }
}
