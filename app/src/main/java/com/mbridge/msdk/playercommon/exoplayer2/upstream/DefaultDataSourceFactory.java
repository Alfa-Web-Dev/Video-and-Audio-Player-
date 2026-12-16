package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultDataSourceFactory implements DataSource.Factory {
    private final DataSource.Factory baseDataSourceFactory;
    private final Context context;
    private final TransferListener<? super DataSource> listener;

    public DefaultDataSourceFactory(Context r3, String r4) {
        this(r3, r4, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
    public /* bridge */ /* synthetic */ DataSource createDataSource() {
        return createDataSource();
    }

    public DefaultDataSourceFactory(Context r3, String r4, TransferListener<? super DataSource> r5) {
        this(r3, r5, new DefaultHttpDataSourceFactory(r4, r5));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
    public DefaultDataSource createDataSource() {
        return new DefaultDataSource(this.context, this.listener, this.baseDataSourceFactory.createDataSource());
    }

    public DefaultDataSourceFactory(Context r3, TransferListener<? super DataSource> r4, DataSource.Factory r5) {
        this.context = r3.getApplicationContext();
        this.listener = r4;
        this.baseDataSourceFactory = r5;
    }
}
