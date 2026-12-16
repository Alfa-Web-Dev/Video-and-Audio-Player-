package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.auth.AuthScheme;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthCache {
    void clear();

    AuthScheme get(HttpHost r3);

    void put(HttpHost r3, AuthScheme r4);

    void remove(HttpHost r3);
}
