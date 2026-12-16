package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class CacheDataSink implements DataSink {
    public static final int DEFAULT_BUFFER_SIZE = 20480;
    private final int bufferSize;
    private ReusableBufferedOutputStream bufferedOutputStream;
    private final Cache cache;
    private DataSpec dataSpec;
    private long dataSpecBytesWritten;
    private File file;
    private final long maxCacheFileSize;
    private OutputStream outputStream;
    private long outputStreamBytesWritten;
    private final boolean syncFileDescriptor;
    private FileOutputStream underlyingFileOutputStream;

    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException r3) {
            super(r3);
        }
    }

    public CacheDataSink(Cache r7, long r8) {
        this(r7, r8, 20480, true);
    }

    private void closeCurrentOutputStream() throws IOException {
        OutputStream r3 = this.outputStream;
        if (r3 != null) goto L16;
        return;
    L16:
        r3.flush();     // Catch: Throwable -> L10
        if (this.syncFileDescriptor == false) goto L12;
        this.underlyingFileOutputStream.getFD().sync();     // Catch: Throwable -> L10
    L12:
        Util.closeQuietly(this.outputStream);
        this.outputStream = null;
        File r4 = this.file;
        this.file = null;
        this.cache.commitFile(r4);
        return;
    L10:
        th = move-exception;
        Util.closeQuietly(this.outputStream);
        this.outputStream = null;
        File r5 = this.file;
        this.file = null;
        r5.delete();
        throw th;
    }

    private void openNextOutputStream() throws IOException {
        long r3 = this.dataSpec.length;
        if (r3 != (-1)) goto L6;
        long r4 = this.maxCacheFileSize;
    L5:
        long r6 = r4;
        Cache r5 = this.cache;
        DataSpec r7 = this.dataSpec;
        String r8 = r7.key;
        long r9 = r7.absoluteStreamPosition;
        this.file = r5.startFile(r8, this.dataSpecBytesWritten + r9, r6);
        FileOutputStream r10 = new FileOutputStream(this.file);
        this.underlyingFileOutputStream = r10;
        if (this.bufferSize <= 0) goto L14;
        ReusableBufferedOutputStream r11 = this.bufferedOutputStream;
        if (r11 != null) goto L12;
        this.bufferedOutputStream = new ReusableBufferedOutputStream(this.underlyingFileOutputStream, this.bufferSize);
    L13:
        this.outputStream = this.bufferedOutputStream;
    L15:
        this.outputStreamBytesWritten = 0;
        return;
    L12:
        r11.reset(r10);
        goto L13
    L14:
        this.outputStream = r10;
        goto L15
    L6:
        r4 = Math.min(r3 - this.dataSpecBytesWritten, this.maxCacheFileSize);
        goto L5
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void close() throws CacheDataSinkException {
        if (this.dataSpec != null) goto L10;
        return;
    L10:
        closeCurrentOutputStream();     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        throw new CacheDataSinkException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void open(DataSpec r5) throws CacheDataSinkException {
        if (r5.length == (-1)) goto L5;
    L8:
        this.dataSpec = r5;
        this.dataSpecBytesWritten = 0;
        openNextOutputStream();     // Catch: IOException -> L11
        return;
    L11:
        e = move-exception;
        throw new CacheDataSinkException(e);
    L5:
        if (r5.isFlagSet(2) == true) goto L8;
        this.dataSpec = null;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void write(byte[] r8, int r9, int r10) throws CacheDataSinkException {
        if (this.dataSpec == null) goto L16;
        int r3 = 0;
    L6:
        if (r3 >= r10) goto L22;
        if (this.outputStreamBytesWritten != this.maxCacheFileSize) goto L12;
        closeCurrentOutputStream();     // Catch: IOException -> L10
        openNextOutputStream();     // Catch: IOException -> L10
    L12:
        int r4 = (int) Math.min(r10 - r3, this.maxCacheFileSize - this.outputStreamBytesWritten);     // Catch: IOException -> L10
        this.outputStream.write(r8, r9 + r3, r4);     // Catch: IOException -> L10
        r3 = r3 + r4;     // Catch: IOException -> L10
        long r5 = r4;
        this.outputStreamBytesWritten += r5;     // Catch: IOException -> L10
        this.dataSpecBytesWritten += r5;     // Catch: IOException -> L10
    L10:
        e = move-exception;
        throw new CacheDataSinkException(e);
    L22:
        return;
    }

    public CacheDataSink(Cache r7, long r8, boolean r10) {
        this(r7, r8, 20480, r10);
    }

    public CacheDataSink(Cache r7, long r8, int r10) {
        this(r7, r8, r10, true);
    }

    public CacheDataSink(Cache r3, long r4, int r5, boolean r6) {
        this.cache = (Cache) Assertions.checkNotNull(r3);
        this.maxCacheFileSize = r4;
        this.bufferSize = r5;
        this.syncFileDescriptor = r6;
    }
}
