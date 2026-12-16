package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;

/* JADX INFO: loaded from: classes6.dex */
class Variant {
    private final String cacheKey;
    private final HttpCacheEntry entry;
    private final String variantKey;

    public Variant(String r3, String r4, HttpCacheEntry r5) {
        this.variantKey = r3;
        this.cacheKey = r4;
        this.entry = r5;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public HttpCacheEntry getEntry() {
        return this.entry;
    }

    public String getVariantKey() {
        return this.variantKey;
    }
}
