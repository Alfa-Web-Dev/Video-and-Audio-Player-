package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class u extends e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f54246w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f54247x;

    public u(Context r3) {
        super(r3);
        this.f54247x = m0.x();
        this.f54246w = m0.h();
    }

    @Override // com.mbridge.msdk.foundation.tools.e
    public JSONObject a() {
        JSONObject r3 = super.a();
    L7:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("DomainDeviceInfo", e.getMessage());
    L11:
        return r3;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L11;
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L7
        r4.put("dmt", this.f54247x + "");     // Catch: JSONException -> L7
        r4.put("dmf", this.f54246w);     // Catch: JSONException -> L7
        return r3;
    }
}
