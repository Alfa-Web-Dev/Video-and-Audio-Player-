package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes7.dex */
public final class RandomAccessFileOutputStream extends OutputStream {
    private final RandomAccessFile targetFile;

    public RandomAccessFileOutputStream(RandomAccessFile r3) {
        this.targetFile = r3;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.targetFile.write(r3, r4, r5);
    }

    @Override // java.io.OutputStream
    public void write(int r3) throws IOException {
        this.targetFile.write(r3);
    }
}
