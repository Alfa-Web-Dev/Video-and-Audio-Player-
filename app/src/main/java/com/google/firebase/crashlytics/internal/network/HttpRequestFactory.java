package com.google.firebase.crashlytics.internal.network;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HttpRequestFactory {
    public HttpRequestFactory() {
    }

    public HttpGetRequest a(String r3, Map r4) {
        return new HttpGetRequest(r3, r4);
    }
}
