package org.apache.http.impl.client;

import java.util.HashMap;
import org.apache.http.HttpHost;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthScheme;
import org.apache.http.client.AuthCache;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicAuthCache implements AuthCache {
    private final HashMap<HttpHost, AuthScheme> map;

    public BasicAuthCache() {
        this.map = new HashMap();
    }

    @Override // org.apache.http.client.AuthCache
    public void clear() {
        this.map.clear();
    }

    @Override // org.apache.http.client.AuthCache
    public AuthScheme get(HttpHost r3) {
        if (r3 == null) goto L6;
        return this.map.get(r3);
    L6:
        throw new IllegalArgumentException("HTTP host may not be null");
    }

    @Override // org.apache.http.client.AuthCache
    public void put(HttpHost r3, AuthScheme r4) {
        if (r3 == null) goto L6;
        this.map.put(r3, r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP host may not be null");
    }

    @Override // org.apache.http.client.AuthCache
    public void remove(HttpHost r3) {
        if (r3 == null) goto L6;
        this.map.remove(r3);
        return;
    L6:
        throw new IllegalArgumentException("HTTP host may not be null");
    }

    public String toString() {
        return this.map.toString();
    }
}
