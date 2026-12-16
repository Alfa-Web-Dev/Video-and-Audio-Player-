package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.util.Log;
import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public final class CachedRegionTracker implements Cache.Listener {
    public static final int CACHED_TO_END = -2;
    public static final int NOT_CACHED = -1;
    private static final String TAG = "CachedRegionTracker";
    private final Cache cache;
    private final String cacheKey;
    private final ChunkIndex chunkIndex;
    private final Region lookupRegion;
    private final TreeSet<Region> regions;

    private static class Region implements Comparable<Region> {
        public long endOffset;
        public int endOffsetIndex;
        public long startOffset;

        public Region(long r3, long r4) {
            this.startOffset = r3;
            this.endOffset = r4;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull Region r3) {
            return compareTo2(r3);
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(@NonNull Region r5) {
            long r3 = this.startOffset;
            long r4 = r5.startOffset;
            if (r3 >= r4) goto L6;
            return -1;
        L6:
            if (r3 != r4) goto L9;
            return 0;
        L9:
            return 1;
        }
    }

    public CachedRegionTracker(Cache r3, String r4, ChunkIndex r5) {
        this.cache = r3;
        this.cacheKey = r4;
        this.chunkIndex = r5;
        this.regions = new TreeSet();
        this.lookupRegion = new Region(0, 0);
        monitor-enter(this);
        Iterator<CacheSpan> r6 = r3.addListener(r4, this).descendingIterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        mergeSpan(r6.next());     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void mergeSpan(CacheSpan r8) {
        long r3 = r8.position;
        Region r4 = new Region(r3, r8.length + r3);
        Region r9 = this.regions.floor(r4);
        Region r5 = this.regions.ceiling(r4);
        boolean r6 = regionsConnect(r9, r4);
        if (regionsConnect(r4, r5) == false) goto L9;
        if (r6 == false) goto L6;
        r9.endOffset = r5.endOffset;
        r9.endOffsetIndex = r5.endOffsetIndex;
    L7:
        this.regions.remove(r5);
        return;
    L6:
        r4.endOffset = r5.endOffset;
        r4.endOffsetIndex = r5.endOffsetIndex;
        this.regions.add(r4);
        goto L7
    L9:
        if (r6 == false) goto L18;
        r9.endOffset = r4.endOffset;
        int r7 = r9.endOffsetIndex;
    L11:
        ChunkIndex r10 = this.chunkIndex;
        if (r7 >= (r10.length - 1)) goto L16;
        int r11 = r7 + 1;
        if (r10.offsets[r11] > r9.endOffset) goto L16;
        r7 = r11;
    L16:
        r9.endOffsetIndex = r7;
        return;
    L18:
        int r12 = Arrays.binarySearch(this.chunkIndex.offsets, r4.endOffset);
        if (r12 >= 0) goto L21;
        r12 = (-r12) - 2;
    L21:
        r4.endOffsetIndex = r12;
        this.regions.add(r4);
    }

    private boolean regionsConnect(Region r3, Region r4) {
        if (r3 == null) goto L8;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r3.endOffset != r4.startOffset) goto L11;
        return true;
    L11:
        return false;
    L8:
        return false;
    }

    public synchronized int getRegionEndTimeMs(long r9) {
        monitor-enter(this);
        Region r3 = this.lookupRegion;     // Catch: Throwable -> L18
        r3.startOffset = r9;     // Catch: Throwable -> L18
        Region r4 = this.regions.floor(r3);     // Catch: Throwable -> L18
        if (r4 == null) goto L24;
        long r5 = r4.endOffset;     // Catch: Throwable -> L18
        if (r9 > r5) goto L24;
        int r10 = r4.endOffsetIndex;     // Catch: Throwable -> L18
        if (r10 == (-1)) goto L24;
        ChunkIndex r11 = this.chunkIndex;     // Catch: Throwable -> L18
        if (r10 == (r11.length - 1)) goto L14;
    L20:
        int r12 = (int) ((r11.timesUs[r10] + ((r11.durationsUs[r10] * (r5 - r11.offsets[r10])) / ((long) r11.sizes[r10]))) / 1000);
        monitor-exit(this);
        return r12;
    L14:
        if (r5 != (r11.offsets[r10] + ((long) r11.sizes[r10]))) goto L20;
        monitor-exit(this);
        return -2;
    L24:
        monitor-exit(this);
        return -1;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public synchronized void onSpanAdded(Cache r3, CacheSpan r4) {
        monitor-enter(this);
        mergeSpan(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public synchronized void onSpanRemoved(Cache r7, CacheSpan r8) {
        monitor-enter(this);
        long r3 = r8.position;     // Catch: Throwable -> L8
        Region r9 = new Region(r3, r8.length + r3);     // Catch: Throwable -> L8
        Region r10 = this.regions.floor(r9);     // Catch: Throwable -> L8
        if (r10 != null) goto L10;
        Log.e(TAG, "Removed a span we were not aware of");     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        this.regions.remove(r10);     // Catch: Throwable -> L8
        long r4 = r10.startOffset;     // Catch: Throwable -> L8
        long r5 = r9.startOffset;     // Catch: Throwable -> L8
        if (r4 >= r5) goto L16;
        Region r6 = new Region(r4, r5);     // Catch: Throwable -> L8
        int r11 = Arrays.binarySearch(this.chunkIndex.offsets, r6.endOffset);     // Catch: Throwable -> L8
        if (r11 >= 0) goto L15;
        r11 = (-r11) - 2;     // Catch: Throwable -> L8
    L15:
        r6.endOffsetIndex = r11;     // Catch: Throwable -> L8
        this.regions.add(r6);     // Catch: Throwable -> L8
    L16:
        long r12 = r10.endOffset;     // Catch: Throwable -> L8
        long r13 = r9.endOffset;     // Catch: Throwable -> L8
        if (r12 <= r13) goto L19;
        Region r14 = new Region(r13 + 1, r12);     // Catch: Throwable -> L8
        r14.endOffsetIndex = r10.endOffsetIndex;     // Catch: Throwable -> L8
        this.regions.add(r14);     // Catch: Throwable -> L8
    L19:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache.Listener
    public void onSpanTouched(Cache r3, CacheSpan r4, CacheSpan r5) {
    }

    public void release() {
        this.cache.removeListener(this.cacheKey, this);
    }
}
