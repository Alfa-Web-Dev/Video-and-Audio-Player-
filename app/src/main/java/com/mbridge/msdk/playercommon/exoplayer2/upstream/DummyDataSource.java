package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class DummyDataSource implements DataSource {
    public static final DataSource.Factory FACTORY = null;
    public static final DummyDataSource INSTANCE = null;

    static {
        INSTANCE = new DummyDataSource();
        FACTORY = new AnonymousClass1();
    }

    private DummyDataSource() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return null;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r3) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws IOException {
        throw new UnsupportedOperationException();
    }

    /* synthetic */ DummyDataSource(AnonymousClass1 r3) {
        this();
    }
}
