package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public final class FileDataSource implements DataSource {
    private long bytesRemaining;
    private RandomAccessFile file;
    private final TransferListener<? super FileDataSource> listener;
    private boolean opened;
    private Uri uri;

    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException r3) {
            super(r3);
        }
    }

    public FileDataSource() {
        this(null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws FileDataSourceException {
        this.uri = null;
        RandomAccessFile r3 = this.file;     // Catch: Throwable -> L7 IOException -> L9
        if (r3 == null) goto L11;
        r3.close();     // Catch: Throwable -> L7 IOException -> L9
    L11:
        this.file = null;
        if (this.opened == false) goto L27;
        this.opened = false;
        TransferListener<? super FileDataSource> r4 = this.listener;
        if (r4 == null) goto L28;
        r4.onTransferEnd(this);
        return;
    L28:
        return;
    L27:
        return;
    L7:
        th = move-exception;
        this.file = null;
        if (this.opened == false) goto L24;
        this.opened = false;
        TransferListener<? super FileDataSource> r5 = this.listener;
        if (r5 == null) goto L24;
        r5.onTransferEnd(this);
    L24:
        throw th;
    L9:
        e = move-exception;
        throw new FileDataSourceException(e);     // Catch: Throwable -> L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r5) throws FileDataSourceException {
        this.uri = r5.uri;     // Catch: IOException -> L5
        RandomAccessFile r3 = new RandomAccessFile(r5.uri.getPath(), "r");     // Catch: IOException -> L5
        this.file = r3;     // Catch: IOException -> L5
        r3.seek(r5.position);     // Catch: IOException -> L5
        long r4 = r5.length;     // Catch: IOException -> L5
        if (r4 != (-1)) goto L7;
        r4 = this.file.length() - r5.position;     // Catch: IOException -> L5
    L7:
        this.bytesRemaining = r4;     // Catch: IOException -> L5
        if (r4 < 0) goto L16;
        this.opened = true;
        TransferListener<? super FileDataSource> r6 = this.listener;
        if (r6 == null) goto L14;
        r6.onTransferStart(this, r5);
    L14:
        return this.bytesRemaining;
    L16:
        throw new EOFException();     // Catch: IOException -> L5
    L5:
        e = move-exception;
        throw new FileDataSourceException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r6, int r7, int r8) throws FileDataSourceException {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        long r3 = this.bytesRemaining;
        if (r3 != 0) goto L18;
        return -1;
    L18:
        int r9 = this.file.read(r6, r7, (int) Math.min(r3, r8));     // Catch: IOException -> L15
        if (r9 <= 0) goto L14;
        this.bytesRemaining -= (long) r9;
        TransferListener<? super FileDataSource> r10 = this.listener;
        if (r10 == null) goto L14;
        r10.onBytesTransferred(this, r9);
    L14:
        return r9;
    L15:
        e = move-exception;
        throw new FileDataSourceException(e);
    }

    public FileDataSource(TransferListener<? super FileDataSource> r3) {
        this.listener = r3;
    }
}
