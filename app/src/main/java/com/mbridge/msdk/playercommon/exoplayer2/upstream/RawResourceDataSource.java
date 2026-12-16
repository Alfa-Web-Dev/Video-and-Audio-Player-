package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class RawResourceDataSource implements DataSource {
    public static final String RAW_RESOURCE_SCHEME = "rawresource";
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener<? super RawResourceDataSource> listener;
    private boolean opened;
    private final Resources resources;
    private Uri uri;

    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String r3) {
            super(r3);
        }

        public RawResourceDataSourceException(IOException r3) {
            super(r3);
        }
    }

    public RawResourceDataSource(Context r3) {
        this(r3, null);
    }

    public static Uri buildRawResourceUri(int r3) {
        return Uri.parse("rawresource:///" + r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws RawResourceDataSourceException {
        this.uri = null;
        InputStream r3 = this.inputStream;     // Catch: Throwable -> L7 IOException -> L9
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
        TransferListener<? super RawResourceDataSource> r5 = this.listener;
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
        TransferListener<? super RawResourceDataSource> r6 = this.listener;
        if (r6 == null) goto L33;
        r6.onTransferEnd(this);
    L33:
        throw th;
    L18:
        e = move-exception;
        throw new RawResourceDataSourceException(e);     // Catch: Throwable -> L16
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
        TransferListener<? super RawResourceDataSource> r8 = this.listener;
        if (r8 == null) goto L50;
        r8.onTransferEnd(this);
    L50:
        throw th;
    L41:
        th = move-exception;
        this.assetFileDescriptor = null;
        if (this.opened == false) goto L58;
        this.opened = false;
        TransferListener<? super RawResourceDataSource> r9 = this.listener;
        if (r9 == null) goto L58;
        r9.onTransferEnd(this);
    L58:
        throw th;
    L43:
        e = move-exception;
        throw new RawResourceDataSourceException(e);     // Catch: Throwable -> L41
    L9:
        e = move-exception;
        throw new RawResourceDataSourceException(e);     // Catch: Throwable -> L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r6) throws RawResourceDataSourceException {
        Uri r3 = r6.uri;     // Catch: IOException -> L10
        this.uri = r3;     // Catch: IOException -> L10
        if (TextUtils.equals("rawresource", r3.getScheme()) == false) goto L27;
        int r4 = Integer.parseInt(this.uri.getLastPathSegment());     // Catch: IOException -> L10 NumberFormatException -> L24
        this.assetFileDescriptor = this.resources.openRawResourceFd(r4);     // Catch: IOException -> L10
        FileInputStream r5 = new FileInputStream(this.assetFileDescriptor.getFileDescriptor());     // Catch: IOException -> L10
        this.inputStream = r5;     // Catch: IOException -> L10
        r5.skip(this.assetFileDescriptor.getStartOffset());     // Catch: IOException -> L10
        if (this.inputStream.skip(r6.position) < r6.position) goto L23;
        long r7 = r6.length;     // Catch: IOException -> L10
        long r8 = -1;
        if (r7 == (-1)) goto L12;
        this.bytesRemaining = r7;     // Catch: IOException -> L10
    L17:
        this.opened = true;
        TransferListener<? super RawResourceDataSource> r9 = this.listener;
        if (r9 == null) goto L21;
        r9.onTransferStart(this, r6);
    L21:
        return this.bytesRemaining;
    L12:
        long r10 = this.assetFileDescriptor.getLength();     // Catch: IOException -> L10
        if (r10 == (-1)) goto L16;
        r8 = r10 - r6.position;     // Catch: IOException -> L10
    L16:
        this.bytesRemaining = r8;     // Catch: IOException -> L10
        goto L17
    L23:
        throw new EOFException();     // Catch: IOException -> L10
    L25:
        throw new RawResourceDataSourceException("Resource identifier must be an integer.");     // Catch: IOException -> L10
    L27:
        throw new RawResourceDataSourceException("URI must use scheme rawresource");     // Catch: IOException -> L10
    L10:
        e = move-exception;
        throw new RawResourceDataSourceException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws RawResourceDataSourceException {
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
        TransferListener<? super RawResourceDataSource> r14 = this.listener;
        if (r14 == null) goto L26;
        r14.onBytesTransferred(this, r12);
    L26:
        return r12;
    L16:
        if (this.bytesRemaining != (-1)) goto L19;
        return -1;
    L19:
        throw new RawResourceDataSourceException(new EOFException());
    L27:
        e = move-exception;
        throw new RawResourceDataSourceException(e);
    L30:
        r11 = (int) Math.min(r3, r11);     // Catch: IOException -> L27
        goto L13
    }

    public RawResourceDataSource(Context r3, TransferListener<? super RawResourceDataSource> r4) {
        this.resources = r3.getResources();
        this.listener = r4;
    }
}
