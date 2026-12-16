package org.jaudiotagger.audio.asf.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class FullRequestInputStream extends FilterInputStream {
    public FullRequestInputStream(InputStream r3) {
        super(r3);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r9) throws IOException {
        int r3 = 0;
        long r4 = 0;
    L4:
        if (r4 >= r9) goto L11;
        long r5 = super.skip(r9 - r4);
        if (r5 != 0) goto L10;
        r3 = r3 + 1;
        if (r3 == 2) goto L11;
    L10:
        r4 = r4 + r5;
    L11:
        return r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        int r3 = 0;
    L3:
        if (r3 >= r6) goto L12;
        int r7 = super.read(r4, r5 + r3, r6 - r3);
        if (r7 < 0) goto L8;
        r3 = r3 + r7;
    L8:
        if (r7 != (-1)) goto L3;
        throw new IOException((r6 - r3) + " more bytes expected.");
    L12:
        return r3;
    }
}
