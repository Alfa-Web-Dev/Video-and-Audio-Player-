package com.bykv.vk.openvk.preload.geckox.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Response {
    public ComponentModel data;
    public int status;

    public Response() {
    }

    public Response fromJson(String r4) {
        JSONObject r3 = new JSONObject(r4);     // Catch: Throwable -> L12
        if (r3.has("status") == false) goto L7;
        this.status = r3.optInt("status");     // Catch: Throwable -> L12
    L7:
        if (r3.has("data") == false) goto L11;
        JSONObject r5 = r3.optJSONObject("data");     // Catch: Throwable -> L12
        if (r5 == null) goto L11;
        ComponentModel r6 = new ComponentModel();     // Catch: Throwable -> L12
        this.data = r6;     // Catch: Throwable -> L12
        r6.fromJson(r5);     // Catch: Throwable -> L12
    L11:
        return this;
    }
}
