package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class AssetDataSource implements DataSource {
    private final AssetManager assetManager;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener<? super AssetDataSource> listener;
    private boolean opened;
    private Uri uri;

    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException r3) {
            super(r3);
        }
    }

    public AssetDataSource(Context r3) {
        this(r3, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws AssetDataSourceException {
        this.uri = null;
        InputStream r3 = this.inputStream;     // Catch: Throwable -> L7 IOException -> L9
        if (r3 == null) goto L11;
        r3.close();     // Catch: Throwable -> L7 IOException -> L9
    L11:
        this.inputStream = null;
        if (this.opened == false) goto L27;
        this.opened = false;
        TransferListener<? super AssetDataSource> r4 = this.listener;
        if (r4 == null) goto L28;
        r4.onTransferEnd(this);
        return;
    L28:
        return;
    L27:
        return;
    L7:
        th = move-exception;
        this.inputStream = null;
        if (this.opened == false) goto L24;
        this.opened = false;
        TransferListener<? super AssetDataSource> r5 = this.listener;
        if (r5 == null) goto L24;
        r5.onTransferEnd(this);
    L24:
        throw th;
    L9:
        e = move-exception;
        throw new AssetDataSourceException(e);     // Catch: Throwable -> L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r8) throws AssetDataSourceException {
        Uri r3 = r8.uri;     // Catch: IOException -> L5
        this.uri = r3;     // Catch: IOException -> L5
        String r4 = r3.getPath();     // Catch: IOException -> L5
        if (r4.startsWith("/android_asset/") == false) goto L8;
        r4 = r4.substring(15);     // Catch: IOException -> L5
    L10:
        InputStream r5 = this.assetManager.open(r4, 1);     // Catch: IOException -> L5
        this.inputStream = r5;     // Catch: IOException -> L5
        if (r5.skip(r8.position) < r8.position) goto L24;
        long r6 = r8.length;     // Catch: IOException -> L5
        if (r6 == (-1)) goto L15;
        this.bytesRemaining = r6;     // Catch: IOException -> L5
    L18:
        this.opened = true;
        TransferListener<? super AssetDataSource> r7 = this.listener;
        if (r7 == null) goto L22;
        r7.onTransferStart(this, r8);
    L22:
        return this.bytesRemaining;
    L15:
        long r9 = this.inputStream.available();     // Catch: IOException -> L5
        this.bytesRemaining = r9;     // Catch: IOException -> L5
        if (r9 != 2147483647L) goto L18;
        this.bytesRemaining = -1;     // Catch: IOException -> L5
        goto L18
    L24:
        throw new EOFException();     // Catch: IOException -> L5
    L8:
        if (r4.startsWith("/") == false) goto L10;
        r4 = r4.substring(1);     // Catch: IOException -> L5
    L5:
        e = move-exception;
        throw new AssetDataSourceException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws AssetDataSourceException {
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
        TransferListener<? super AssetDataSource> r14 = this.listener;
        if (r14 == null) goto L26;
        r14.onBytesTransferred(this, r12);
    L26:
        return r12;
    L16:
        if (this.bytesRemaining != (-1)) goto L19;
        return -1;
    L19:
        throw new AssetDataSourceException(new EOFException());
    L27:
        e = move-exception;
        throw new AssetDataSourceException(e);
    L30:
        r11 = (int) Math.min(r3, r11);     // Catch: IOException -> L27
        goto L13
    }

    public AssetDataSource(Context r3, TransferListener<? super AssetDataSource> r4) {
        this.assetManager = r3.getAssets();
        this.listener = r4;
    }
}
