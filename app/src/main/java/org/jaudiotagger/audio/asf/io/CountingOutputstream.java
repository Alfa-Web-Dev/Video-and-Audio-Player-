package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CountingOutputstream extends OutputStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long count;
    private final OutputStream wrapped;

    static {
    }

    public CountingOutputstream(OutputStream r3) {
        this.count = 0;
        this.wrapped = r3;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.wrapped.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.wrapped.flush();
    }

    public long getCount() {
        return this.count;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5) throws IOException {
        this.wrapped.write(r5);
        this.count += (long) r5.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.wrapped.write(r3, r4, r5);
        this.count += (long) r5;
    }

    @Override // java.io.OutputStream
    public void write(int r5) throws IOException {
        this.wrapped.write(r5);
        this.count++;
    }
}
