package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultHttpDataSourceFactory extends HttpDataSource.BaseFactory {
    private final boolean allowCrossProtocolRedirects;
    private final int connectTimeoutMillis;
    private final TransferListener<? super DataSource> listener;
    private final int readTimeoutMillis;
    private final String userAgent;

    public DefaultHttpDataSourceFactory(String r3) {
        this(r3, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.BaseFactory
    protected /* bridge */ /* synthetic */ HttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties r3) {
        return createDataSourceInternal(r3);
    }

    public DefaultHttpDataSourceFactory(String r7, TransferListener<? super DataSource> r8) {
        this(r7, r8, 8000, 8000, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.BaseFactory
    protected DefaultHttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties r9) {
        return new DefaultHttpDataSource(this.userAgent, null, this.listener, this.connectTimeoutMillis, this.readTimeoutMillis, this.allowCrossProtocolRedirects, r9);
    }

    public DefaultHttpDataSourceFactory(String r3, TransferListener<? super DataSource> r4, int r5, int r6, boolean r7) {
        this.userAgent = r3;
        this.listener = r4;
        this.connectTimeoutMillis = r5;
        this.readTimeoutMillis = r6;
        this.allowCrossProtocolRedirects = r7;
    }
}
