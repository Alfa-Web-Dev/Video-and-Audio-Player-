package com.google.api.client.http;

import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HttpTransport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f35252a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f35253b = null;

    static {
        f35252a = Logger.getLogger(HttpTransport.class.getName());
        String[] r3 = {"DELETE", "GET", "POST", "PUT"};
        f35253b = r3;
        Arrays.sort(r3);
    }

    public HttpTransport() {
    }

    HttpRequest a() {
        return new HttpRequest(this, null);
    }

    protected abstract LowLevelHttpRequest b(String r3, String r4);

    public final HttpRequestFactory c() {
        return d(null);
    }

    public final HttpRequestFactory d(HttpRequestInitializer r3) {
        return new HttpRequestFactory(this, r3);
    }

    public boolean e(String r3) {
        if (Arrays.binarySearch(f35253b, r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }
}
