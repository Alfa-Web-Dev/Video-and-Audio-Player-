package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class p extends g {
    public p() {
    }

    public void a(JSONObject r3) {
        r3.put("device", new t(com.mbridge.msdk.foundation.controller.c.n().d()).a());     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
