package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.FileDataSourceFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class CacheDataSourceFactory implements DataSource.Factory {
    private final Cache cache;
    private final DataSource.Factory cacheReadDataSourceFactory;
    private final DataSink.Factory cacheWriteDataSinkFactory;
    private final CacheDataSource.EventListener eventListener;
    private final int flags;
    private final DataSource.Factory upstreamFactory;

    public CacheDataSourceFactory(Cache r3, DataSource.Factory r4) {
        this(r3, r4, 0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
    public /* bridge */ /* synthetic */ DataSource createDataSource() {
        return createDataSource();
    }

    public CacheDataSourceFactory(Cache r7, DataSource.Factory r8, int r9) {
        this(r7, r8, r9, 2097152);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
    public CacheDataSource createDataSource() {
        Cache r3 = this.cache;
        DataSource r4 = this.upstreamFactory.createDataSource();
        DataSource r5 = this.cacheReadDataSourceFactory.createDataSource();
        DataSink.Factory r6 = this.cacheWriteDataSinkFactory;
        if (r6 == null) goto L5;
        DataSink r7 = r6.createDataSink();
    L7:
        return new CacheDataSource(r3, r4, r5, r7, this.flags, this.eventListener);
    L5:
        r7 = null;
        goto L7
    }

    public CacheDataSourceFactory(Cache r8, DataSource.Factory r9, int r10, long r11) {
        this(r8, r9, new FileDataSourceFactory(), new CacheDataSinkFactory(r8, r11), r10, null);
    }

    public CacheDataSourceFactory(Cache r3, DataSource.Factory r4, DataSource.Factory r5, DataSink.Factory r6, int r7, CacheDataSource.EventListener r8) {
        this.cache = r3;
        this.upstreamFactory = r4;
        this.cacheReadDataSourceFactory = r5;
        this.cacheWriteDataSinkFactory = r6;
        this.flags = r7;
        this.eventListener = r8;
    }
}
