package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes7.dex */
public final class RandomAccessFileInputstream extends InputStream {
    private final RandomAccessFile source;

    public RandomAccessFileInputstream(RandomAccessFile r3) {
        if (r3 == null) goto L7;
        this.source = r3;
        return;
    L7:
        throw new IllegalArgumentException("null");
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.source.read();
    }

    @Override // java.io.InputStream
    public long skip(long r5) throws IOException {
        if (r5 < 0) goto L10;
    L5:
        if (r5 <= 2147483647L) goto L8;
        this.source.skipBytes(Integer.MAX_VALUE);
        r5 = r5 - 2147483647L;
        goto L5
    L8:
        return this.source.skipBytes((int) r5);
    L10:
        throw new IllegalArgumentException("invalid negative value");
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        return this.source.read(r3, r4, r5);
    }
}
