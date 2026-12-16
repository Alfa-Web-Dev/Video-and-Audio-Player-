package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import com.mbridge.msdk.foundation.controller.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class WebGLCheckSignal extends BaseWebGLCheckSignal {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f54949g = 0;

    public WebGLCheckSignal() {
    }

    public void webglState(Object r3, String r4) {
        JSONObject r5 = new JSONObject(r4);     // Catch: JSONException -> L4
        int r6 = r5.optInt("webgl");     // Catch: JSONException -> L4
        c.n().c(r6);     // Catch: JSONException -> L4
        c.n().a(r5);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
