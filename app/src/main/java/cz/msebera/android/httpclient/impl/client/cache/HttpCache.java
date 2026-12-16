package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import java.io.IOException;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
interface HttpCache {
    HttpResponse cacheAndReturnResponse(HttpHost r3, HttpRequest r4, HttpResponse r5, Date r6, Date r7) throws IOException;

    CloseableHttpResponse cacheAndReturnResponse(HttpHost r3, HttpRequest r4, CloseableHttpResponse r5, Date r6, Date r7) throws IOException;

    void flushCacheEntriesFor(HttpHost r3, HttpRequest r4) throws IOException;

    void flushInvalidatedCacheEntriesFor(HttpHost r3, HttpRequest r4) throws IOException;

    void flushInvalidatedCacheEntriesFor(HttpHost r3, HttpRequest r4, HttpResponse r5);

    HttpCacheEntry getCacheEntry(HttpHost r3, HttpRequest r4) throws IOException;

    Map<String, Variant> getVariantCacheEntriesWithEtags(HttpHost r3, HttpRequest r4) throws IOException;

    void reuseVariantEntryFor(HttpHost r3, HttpRequest r4, Variant r5) throws IOException;

    HttpCacheEntry updateCacheEntry(HttpHost r3, HttpRequest r4, HttpCacheEntry r5, HttpResponse r6, Date r7, Date r8) throws IOException;

    HttpCacheEntry updateVariantCacheEntry(HttpHost r3, HttpRequest r4, HttpCacheEntry r5, HttpResponse r6, Date r7, Date r8, String r9) throws IOException;
}
