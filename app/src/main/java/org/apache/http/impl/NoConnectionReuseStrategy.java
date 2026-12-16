package org.apache.http.impl;

import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public class NoConnectionReuseStrategy implements ConnectionReuseStrategy {
    public NoConnectionReuseStrategy() {
    }

    @Override // org.apache.http.ConnectionReuseStrategy
    public boolean keepAlive(HttpResponse r3, HttpContext r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        return false;
    L7:
        throw new IllegalArgumentException("HTTP context may not be null");
    L9:
        throw new IllegalArgumentException("HTTP response may not be null");
    }
}
