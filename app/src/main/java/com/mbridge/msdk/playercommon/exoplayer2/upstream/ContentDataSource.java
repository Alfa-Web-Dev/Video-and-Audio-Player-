package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class ContentDataSource implements DataSource {
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private FileInputStream inputStream;
    private final TransferListener<? super ContentDataSource> listener;
    private boolean opened;
    private final ContentResolver resolver;
    private Uri uri;

    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException r3) {
            super(r3);
        }
    }

    public ContentDataSource(Context r3) {
        this(r3, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws ContentDataSourceException {
        this.uri = null;
        FileInputStream r3 = this.inputStream;     // Catch: Throwable -> L7 IOException -> L9
        if (r3 == null) goto L11;
        r3.close();     // Catch: Throwable -> L7 IOException -> L9
    L11:
        this.inputStream = null;
        AssetFileDescriptor r4 = this.assetFileDescriptor;     // Catch: Throwable -> L16 IOException -> L18
        if (r4 == null) goto L20;
        r4.close();     // Catch: Throwable -> L16 IOException -> L18
    L20:
        this.assetFileDescriptor = null;
        if (this.opened == false) goto L65;
        this.opened = false;
        TransferListener<? super ContentDataSource> r5 = this.listener;
        if (r5 == null) goto L66;
        r5.onTransferEnd(this);
        return;
    L66:
        return;
    L65:
        return;
    L16:
        th = move-exception;
        this.assetFileDescriptor = null;
        if (this.opened == false) goto L33;
        this.opened = false;
        TransferListener<? super ContentDataSource> r6 = this.listener;
        if (r6 == null) goto L33;
        r6.onTransferEnd(this);
    L33:
        throw th;
    L18:
        e = move-exception;
        throw new ContentDataSourceException(e);     // Catch: Throwable -> L16
    L7:
        th = move-exception;
        this.inputStream = null;
        AssetFileDescriptor r7 = this.assetFileDescriptor;     // Catch: Throwable -> L41 IOException -> L43
        if (r7 == null) goto L45;
        r7.close();     // Catch: Throwable -> L41 IOException -> L43
    L45:
        this.assetFileDescriptor = null;
        if (this.opened == false) goto L50;
        this.opened = false;
        TransferListener<? super ContentDataSource> r8 = this.listener;
        if (r8 == null) goto L50;
        r8.onTransferEnd(this);
    L50:
        throw th;
    L41:
        th = move-exception;
        this.assetFileDescriptor = null;
        if (this.opened == false) goto L58;
        this.opened = false;
        TransferListener<? super ContentDataSource> r9 = this.listener;
        if (r9 == null) goto L58;
        r9.onTransferEnd(this);
    L58:
        throw th;
    L43:
        e = move-exception;
        throw new ContentDataSourceException(e);     // Catch: Throwable -> L41
    L9:
        e = move-exception;
        throw new ContentDataSourceException(e);     // Catch: Throwable -> L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r9) throws ContentDataSourceException {
        Uri r3 = r9.uri;     // Catch: IOException -> L9
        this.uri = r3;     // Catch: IOException -> L9
        AssetFileDescriptor r4 = this.resolver.openAssetFileDescriptor(r3, "r");     // Catch: IOException -> L9
        this.assetFileDescriptor = r4;     // Catch: IOException -> L9
        if (r4 == null) goto L27;
        this.inputStream = new FileInputStream(this.assetFileDescriptor.getFileDescriptor());     // Catch: IOException -> L9
        long r5 = this.assetFileDescriptor.getStartOffset();     // Catch: IOException -> L9
        long r6 = this.inputStream.skip(r9.position + r5) - r5;     // Catch: IOException -> L9
        if (r6 != r9.position) goto L25;
        long r7 = r9.length;     // Catch: IOException -> L9
        long r8 = -1;
        if (r7 == (-1)) goto L11;
        this.bytesRemaining = r7;     // Catch: IOException -> L9
    L19:
        this.opened = true;
        TransferListener<? super ContentDataSource> r10 = this.listener;
        if (r10 == null) goto L23;
        r10.onTransferStart(this, r9);
    L23:
        return this.bytesRemaining;
    L11:
        long r11 = this.assetFileDescriptor.getLength();     // Catch: IOException -> L9
        if (r11 != (-1)) goto L18;
        FileChannel r12 = this.inputStream.getChannel();     // Catch: IOException -> L9
        long r13 = r12.size();     // Catch: IOException -> L9
        if (r13 == 0) goto L17;
        r8 = r13 - r12.position();     // Catch: IOException -> L9
    L17:
        this.bytesRemaining = r8;     // Catch: IOException -> L9
        goto L19
    L18:
        this.bytesRemaining = r11 - r6;     // Catch: IOException -> L9
        goto L19
    L25:
        throw new EOFException();     // Catch: IOException -> L9
    L27:
        throw new FileNotFoundException("Could not open file descriptor for: " + this.uri);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        throw new ContentDataSourceException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws ContentDataSourceException {
        if (r11 != 0) goto L5;
        return 0;
    L5:
        long r3 = this.bytesRemaining;
        if (r3 != 0) goto L9;
        return -1;
    L9:
        if (r3 != (-1)) goto L30;
    L13:
        int r12 = this.inputStream.read(r9, r10, r11);     // Catch: IOException -> L27
        if (r12 == (-1)) goto L16;
        long r13 = this.bytesRemaining;
        if (r13 == (-1)) goto L23;
        this.bytesRemaining = r13 - ((long) r12);
    L23:
        TransferListener<? super ContentDataSource> r14 = this.listener;
        if (r14 == null) goto L26;
        r14.onBytesTransferred(this, r12);
    L26:
        return r12;
    L16:
        if (this.bytesRemaining != (-1)) goto L19;
        return -1;
    L19:
        throw new ContentDataSourceException(new EOFException());
    L27:
        e = move-exception;
        throw new ContentDataSourceException(e);
    L30:
        r11 = (int) Math.min(r3, r11);     // Catch: IOException -> L27
        goto L13
    }

    public ContentDataSource(Context r3, TransferListener<? super ContentDataSource> r4) {
        this.resolver = r3.getContentResolver();
        this.listener = r4;
    }
}
