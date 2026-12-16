package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1063Lo extends OutputStream {
    public static byte[] A02;
    public static String[] A03;
    public boolean A00;
    public final FileOutputStream A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 10);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{76, 121, 98, 96, 100, 110, 75, 100, 97, 104, 102, 65, 73, 76, 69, 68, 0, 84, 79, 0, 83, 89, 78, 67, 0, 70, 73, 76, 69, 0, 68, 69, 83, 67, 82, 73, 80, 84, 79, 82, 26};
    }

    static {
        A03 = new String[]{"N4LOohCr7uAcXM5M1YHx3RtuyT7xq1Wv", "h9ySK30ONKxEx0a41I355Lc4G3ja1fW6", "66hjKg", "nD62wBBG4QNJfRqYXFgrI7wCUY0Atlyz", "gr8VL0beA86YZXgyNLqcOe6ee0pl7lhg", "WfkbJfZv2jx1jTU7C5", "DEWe3qmuHSzSbodSOnqlm3mY9JsOJdVX", "9rGAEY6uN2AFdldvYqzxYh2QcrwmjBeM"};
        A01();
    }

    public C1063Lo(File r3) throws FileNotFoundException {
        this.A00 = false;
        this.A01 = new FileOutputStream(r3);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A00 == false) goto L6;
        return;
    L6:
        if (A03[3].charAt(1) != 'D') goto L8;
        A03[2] = "W6kF8z";
        this.A00 = true;
        flush();
        this.A01.getFD().sync();     // Catch: IOException -> L11
    L13:
        this.A01.close();
        return;
    L11:
        e = move-exception;
        MV.A0A(A00(0, 10, 7), A00(10, 31, 42), e);
        goto L13
    L8:
        throw new RuntimeException();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int r3) throws IOException {
        this.A01.write(r3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3) throws IOException {
        this.A01.write(r3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3, int r4, int r5) throws IOException {
        this.A01.write(r3, r4, r5);
    }
}
