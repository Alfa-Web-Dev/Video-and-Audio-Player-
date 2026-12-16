package org.apache.http.client;

import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScheme;

/* JADX INFO: loaded from: classes7.dex */
public interface AuthCache {
    void clear();

    AuthScheme get(HttpHost r3);

    void put(HttpHost r3, AuthScheme r4);

    void remove(HttpHost r3);
}
