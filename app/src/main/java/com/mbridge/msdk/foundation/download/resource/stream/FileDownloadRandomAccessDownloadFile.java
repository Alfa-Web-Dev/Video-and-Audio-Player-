package com.mbridge.msdk.foundation.download.resource.stream;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadRandomAccessDownloadFile implements DownloadFileOutputStream {
    private final BufferedOutputStream bufferedOutputStream;
    private final FileDescriptor fileDescriptor;
    private final RandomAccessFile randomAccess;

    public FileDownloadRandomAccessDownloadFile(File r3) throws IOException {
        RandomAccessFile r4 = new RandomAccessFile(r3, "rw");
        this.randomAccess = r4;
        this.fileDescriptor = r4.getFD();
        this.bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(r4.getFD()));
    }

    public static DownloadFileOutputStream create(File r3) throws IOException {
        return new FileDownloadRandomAccessDownloadFile(r3);
    }

    @Override // com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
    public void close() throws IOException {
        this.bufferedOutputStream.close();
        this.randomAccess.close();
    }

    @Override // com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
    public void flushAndSync() throws IOException {
        this.bufferedOutputStream.flush();
        this.fileDescriptor.sync();
    }

    @Override // com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
    public void seek(long r3) throws IOException {
        this.randomAccess.seek(r3);
    }

    @Override // com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
    public void setLength(long r3) throws IOException {
        this.randomAccess.setLength(r3);
    }

    @Override // com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.bufferedOutputStream.write(r3, r4, r5);
    }
}
