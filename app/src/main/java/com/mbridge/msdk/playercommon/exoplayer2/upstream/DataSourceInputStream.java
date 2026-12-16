package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import androidx.annotation.NonNull;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class DataSourceInputStream extends InputStream {
    private boolean closed;
    private final DataSource dataSource;
    private final DataSpec dataSpec;
    private boolean opened;
    private final byte[] singleByteArray;
    private long totalBytesRead;

    public DataSourceInputStream(DataSource r3, DataSpec r4) {
        this.opened = false;
        this.closed = false;
        this.dataSource = r3;
        this.dataSpec = r4;
        this.singleByteArray = new byte[1];
    }

    private void checkOpened() throws IOException {
        if (this.opened == true) goto L6;
        this.dataSource.open(this.dataSpec);
        this.opened = true;
        return;
    }

    public long bytesRead() {
        return this.totalBytesRead;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == true) goto L6;
        this.dataSource.close();
        this.closed = true;
        return;
    }

    public void open() throws IOException {
        checkOpened();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.singleByteArray) != (-1)) goto L6;
        return -1;
    L6:
        return this.singleByteArray[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] r3, int r4, int r5) throws IOException {
        Assertions.checkState(!this.closed);
        checkOpened();
        int r6 = this.dataSource.read(r3, r4, r5);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        this.totalBytesRead += (long) r6;
        return r6;
    }
}
