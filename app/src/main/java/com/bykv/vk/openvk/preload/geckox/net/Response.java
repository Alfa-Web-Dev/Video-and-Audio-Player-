package com.bykv.vk.openvk.preload.geckox.net;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Response {
    public final String body;
    public final int code;
    public final Map<String, String> headers;
    public final String msg;

    public Response(Map<String, String> r3, String r4, int r5, String r6) {
        this.headers = r3;
        this.body = r4;
        this.code = r5;
        this.msg = r6;
    }
}
