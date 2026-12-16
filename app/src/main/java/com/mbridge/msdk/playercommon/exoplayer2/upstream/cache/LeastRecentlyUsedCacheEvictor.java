package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor, Comparator<CacheSpan> {
    private long currentSize;
    private final TreeSet<CacheSpan> leastRecentlyUsed;
    private final long maxBytes;

    public LeastRecentlyUsedCacheEvictor(long r3) {
        this.maxBytes = r3;
        this.leastRecentlyUsed = new TreeSet(this);
    }

    private void evictCache(Cache r5, long r6) {
    L3:
        if ((this.currentSize + r6) <= this.maxBytes) goto L8;
        if (this.leastRecentlyUsed.isEmpty() == true) goto L16;
        r5.removeSpan(this.leastRecentlyUsed.first());     // Catch: Cache.CacheException -> L9
        goto L3
    L16:
        return;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(CacheSpan r3, CacheSpan r4) {
        return compare2(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor
    public void onCacheInitialized() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public void onSpanAdded(Cache r5, CacheSpan r6) {
        this.leastRecentlyUsed.add(r6);
        this.currentSize += r6.length;
        evictCache(r5, 0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public void onSpanRemoved(Cache r3, CacheSpan r4) {
        this.leastRecentlyUsed.remove(r4);
        this.currentSize -= r4.length;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public void onSpanTouched(Cache r3, CacheSpan r4, CacheSpan r5) {
        onSpanRemoved(r3, r4);
        onSpanAdded(r3, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor
    public void onStartFile(Cache r3, String r4, long r5, long r6) {
        evictCache(r3, r6);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(CacheSpan r9, CacheSpan r10) {
        long r3 = r9.lastAccessTimestamp;
        long r4 = r10.lastAccessTimestamp;
        if ((r3 - r4) != 0) goto L7;
        return r9.compareTo2(r10);
    L7:
        if (r3 >= r4) goto L10;
        return -1;
    L10:
        return 1;
    }
}
