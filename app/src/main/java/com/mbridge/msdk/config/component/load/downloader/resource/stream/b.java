package com.mbridge.msdk.config.component.load.downloader.resource.stream;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferedOutputStream f52253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileDescriptor f52254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RandomAccessFile f52255c;

    public b(File r3) throws IOException {
        RandomAccessFile r4 = new RandomAccessFile(r3, "rw");
        this.f52255c = r4;
        this.f52254b = r4.getFD();
        this.f52253a = new BufferedOutputStream(new FileOutputStream(r4.getFD()));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.resource.stream.a
    public void close() throws IOException {
        this.f52253a.close();
        this.f52255c.close();
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.resource.stream.a
    public void flushAndSync() throws IOException {
        this.f52253a.flush();
        this.f52254b.sync();
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.resource.stream.a
    public void seek(long r3) throws IOException {
        this.f52255c.seek(r3);
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.resource.stream.a
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.f52253a.write(r3, r4, r5);
    }
}
