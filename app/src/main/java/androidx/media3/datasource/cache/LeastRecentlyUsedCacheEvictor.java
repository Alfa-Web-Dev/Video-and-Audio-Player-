package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {
    private long currentSize;
    private final TreeSet<CacheSpan> leastRecentlyUsed;
    private final long maxBytes;

    public LeastRecentlyUsedCacheEvictor(long r3) {
        this.maxBytes = r3;
        this.leastRecentlyUsed = new TreeSet(new b());
    }

    public static /* synthetic */ int a(CacheSpan r3, CacheSpan r4) {
        return compare(r3, r4);
    }

    private static int compare(CacheSpan r8, CacheSpan r9) {
        long r3 = r8.lastTouchTimestamp;
        long r4 = r9.lastTouchTimestamp;
        if ((r3 - r4) != 0) goto L7;
        return r8.compareTo2(r9);
    L7:
        if (r3 >= r4) goto L10;
        return -1;
    L10:
        return 1;
    }

    private void evictCache(Cache r5, long r6) {
    L3:
        if ((this.currentSize + r6) <= this.maxBytes) goto L7;
        if (this.leastRecentlyUsed.isEmpty() == true) goto L10;
        r5.removeSpan(this.leastRecentlyUsed.first());
        goto L3
    L10:
        return;
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public void onCacheInitialized() {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public void onSpanAdded(Cache r5, CacheSpan r6) {
        this.leastRecentlyUsed.add(r6);
        this.currentSize += r6.length;
        evictCache(r5, 0);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public void onSpanRemoved(Cache r3, CacheSpan r4) {
        this.leastRecentlyUsed.remove(r4);
        this.currentSize -= r4.length;
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public void onSpanTouched(Cache r3, CacheSpan r4, CacheSpan r5) {
        onSpanRemoved(r3, r4);
        onSpanAdded(r3, r5);
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public void onStartFile(Cache r3, String r4, long r5, long r6) {
        if (r6 == (-1)) goto L6;
        evictCache(r3, r6);
        return;
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public boolean requiresCacheSpanTouches() {
        return true;
    }
}
