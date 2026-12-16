package cz.msebera.android.httpclient.client.cache;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpCacheInvalidator {
    void flushInvalidatedCacheEntries(HttpHost r3, HttpRequest r4);

    void flushInvalidatedCacheEntries(HttpHost r3, HttpRequest r4, HttpResponse r5);
}
