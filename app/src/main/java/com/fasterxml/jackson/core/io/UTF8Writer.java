package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class UTF8Writer extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final IOContext f31941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    OutputStream f31942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f31943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f31944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f31945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f31946f;

    public UTF8Writer(IOContext r3, OutputStream r4) {
        this.f31946f = 0;
        this.f31941a = r3;
        this.f31942b = r4;
        byte[] r5 = r3.d();
        this.f31943c = r5;
        this.f31944d = r5.length - 4;
        this.f31945e = 0;
    }

    private int a(int r5) {
        int r3 = this.f31946f;
        this.f31946f = 0;
        if (r5 < 56320) goto L9;
        if (r5 > 57343) goto L9;
        return (((r3 - 55296) << 10) + 65536) + (r5 - 56320);
    L9:
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(r3) + ", second 0x" + Integer.toHexString(r5) + "; illegal combination");
    }

    private void b(int r5) {
        if (r5 > 1114111) goto L15;
        if (r5 < 55296) goto L13;
        if (r5 > 56319) goto L11;
        throw new IOException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(r5) + ")");
    L11:
        throw new IOException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(r5) + ")");
    L13:
        throw new IOException("Illegal character point (0x" + Integer.toHexString(r5) + ") to output");
    L15:
        throw new IOException("Illegal character point (0x" + Integer.toHexString(r5) + ") to output; max is 0x10FFFF as per RFC 4627");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r3) {
        return append(r3);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OutputStream r3 = this.f31942b;
        if (r3 == null) goto L14;
        int r4 = this.f31945e;
        if (r4 <= 0) goto L7;
        r3.write(this.f31943c, 0, r4);
        this.f31945e = 0;
    L7:
        OutputStream r5 = this.f31942b;
        this.f31942b = null;
        byte[] r6 = this.f31943c;
        if (r6 == null) goto L10;
        this.f31943c = null;
        this.f31941a.m(r6);
    L10:
        r5.close();
        int r7 = this.f31946f;
        this.f31946f = 0;
        if (r7 <= 0) goto L15;
        b(r7);
        return;
    L15:
        return;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        OutputStream r3 = this.f31942b;
        if (r3 == null) goto L9;
        int r4 = this.f31945e;
        if (r4 <= 0) goto L7;
        r3.write(this.f31943c, 0, r4);
        this.f31945e = 0;
    L7:
        this.f31942b.flush();
        return;
    }

    @Override // java.io.Writer
    public void write(char[] r3) {
        write(r3, 0, r3.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char r3) {
        write(r3);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] r9, int r10, int r11) {
        if (r11 >= 2) goto L9;
        if (r11 != 1) goto L62;
        write(r9[r10]);
        return;
    L62:
        return;
    L9:
        if (this.f31946f <= 0) goto L11;
        r11 = r11 - 1;
        write(a(r9[r10]));
        r10 = r10 + 1;
    L11:
        int r3 = this.f31945e;
        byte[] r4 = this.f31943c;
        int r5 = this.f31944d;
        int r12 = r11 + r10;
    L12:
        if (r10 >= r12) goto L48;
        if (r3 < r5) goto L15;
        this.f31942b.write(r4, 0, r3);
        r3 = 0;
    L15:
        int r6 = r10 + 1;
        char r13 = r9[r10];
        if (r13 >= 128) goto L29;
        int r7 = r3 + 1;
        r4[r3] = (byte) r13;
        int r14 = r12 - r6;
        int r8 = r5 - r7;
        if (r14 <= r8) goto L20;
        r14 = r8;
    L20:
        int r15 = r14 + r6;
    L21:
        r10 = r6;
        r3 = r7;
        if (r10 >= r15) goto L12;
        r6 = r10 + 1;
        r13 = r9[r10];
        if (r13 >= 128) goto L29;
        r7 = r3 + 1;
        r4[r3] = (byte) r13;
    L29:
        if (r13 < 2048) goto L30;
        if (r13 < 55296) goto L46;
        if (r13 > 57343) goto L46;
        if (r13 <= 56319) goto L39;
        this.f31945e = r3;
        b(r13);
    L39:
        this.f31946f = r13;
        if (r6 >= r12) goto L48;
        r10 = r6 + 1;
        int r16 = a(r9[r6]);
        if (r16 <= 1114111) goto L45;
        this.f31945e = r3;
        b(r16);
    L45:
        r4[r3] = (byte) ((r16 >> 18) | 240);
        r4[r3 + 1] = (byte) (((r16 >> 12) & 63) | 128);
        int r17 = r3 + 3;
        r4[r3 + 2] = (byte) (((r16 >> 6) & 63) | 128);
        r3 = r3 + 4;
        r4[r17] = (byte) ((r16 & 63) | 128);
    L46:
        r4[r3] = (byte) ((r13 >> '\f') | 224);
        int r18 = r3 + 2;
        r4[r3 + 1] = (byte) (((r13 >> 6) & 63) | 128);
        r3 = r3 + 3;
        r4[r18] = (byte) ((r13 & '?') | 128);
    L47:
        r10 = r6;
        goto L12
    L30:
        int r19 = r3 + 1;
        r4[r3] = (byte) ((r13 >> 6) | 192);
        r3 = r3 + 2;
        r4[r19] = (byte) ((r13 & '?') | 128);
    L48:
        this.f31945e = r3;
    }

    @Override // java.io.Writer
    public void write(int r7) {
        if (this.f31946f <= 0) goto L6;
        r7 = a(r7);
    L14:
        int r3 = this.f31945e;
        if (r3 < this.f31944d) goto L18;
        this.f31942b.write(this.f31943c, 0, r3);
        this.f31945e = 0;
    L18:
        if (r7 >= 128) goto L21;
        byte[] r4 = this.f31943c;
        int r5 = this.f31945e;
        this.f31945e = r5 + 1;
        r4[r5] = (byte) r7;
        return;
    L21:
        int r6 = this.f31945e;
        if (r7 >= 2048) goto L25;
        byte[] r8 = this.f31943c;
        int r9 = r6 + 1;
        r8[r6] = (byte) ((r7 >> 6) | 192);
        int r10 = r6 + 2;
        r8[r9] = (byte) ((r7 & 63) | 128);
    L31:
        this.f31945e = r10;
        return;
    L25:
        if (r7 > 65535) goto L28;
        byte[] r11 = this.f31943c;
        r11[r6] = (byte) ((r7 >> 12) | 224);
        int r12 = r6 + 2;
        r11[r6 + 1] = (byte) (((r7 >> 6) & 63) | 128);
        r10 = r6 + 3;
        r11[r12] = (byte) ((r7 & 63) | 128);
        goto L31
    L28:
        if (r7 <= 1114111) goto L30;
        b(r7);
    L30:
        byte[] r13 = this.f31943c;
        r13[r6] = (byte) ((r7 >> 18) | 240);
        r13[r6 + 1] = (byte) (((r7 >> 12) & 63) | 128);
        int r14 = r6 + 3;
        r13[r6 + 2] = (byte) (((r7 >> 6) & 63) | 128);
        r10 = r6 + 4;
        r13[r14] = (byte) ((r7 & 63) | 128);
        goto L31
    L6:
        if (r7 < 55296) goto L14;
        if (r7 > 57343) goto L14;
        if (r7 <= 56319) goto L12;
        b(r7);
    L12:
        this.f31946f = r7;
    }

    @Override // java.io.Writer
    public void write(String r3) {
        write(r3, 0, r3.length());
    }

    @Override // java.io.Writer
    public void write(String r9, int r10, int r11) {
        if (r11 >= 2) goto L9;
        if (r11 != 1) goto L62;
        write(r9.charAt(r10));
        return;
    L62:
        return;
    L9:
        if (this.f31946f <= 0) goto L11;
        r11 = r11 - 1;
        write(a(r9.charAt(r10)));
        r10 = r10 + 1;
    L11:
        int r3 = this.f31945e;
        byte[] r4 = this.f31943c;
        int r5 = this.f31944d;
        int r12 = r11 + r10;
    L12:
        if (r10 >= r12) goto L48;
        if (r3 < r5) goto L15;
        this.f31942b.write(r4, 0, r3);
        r3 = 0;
    L15:
        int r6 = r10 + 1;
        char r13 = r9.charAt(r10);
        if (r13 >= 128) goto L29;
        int r7 = r3 + 1;
        r4[r3] = (byte) r13;
        int r14 = r12 - r6;
        int r8 = r5 - r7;
        if (r14 <= r8) goto L20;
        r14 = r8;
    L20:
        int r15 = r14 + r6;
    L21:
        r10 = r6;
        r3 = r7;
        if (r10 >= r15) goto L12;
        r6 = r10 + 1;
        r13 = r9.charAt(r10);
        if (r13 >= 128) goto L29;
        r7 = r3 + 1;
        r4[r3] = (byte) r13;
    L29:
        if (r13 < 2048) goto L30;
        if (r13 < 55296) goto L46;
        if (r13 > 57343) goto L46;
        if (r13 <= 56319) goto L39;
        this.f31945e = r3;
        b(r13);
    L39:
        this.f31946f = r13;
        if (r6 >= r12) goto L48;
        r10 = r6 + 1;
        int r16 = a(r9.charAt(r6));
        if (r16 <= 1114111) goto L45;
        this.f31945e = r3;
        b(r16);
    L45:
        r4[r3] = (byte) ((r16 >> 18) | 240);
        r4[r3 + 1] = (byte) (((r16 >> 12) & 63) | 128);
        int r17 = r3 + 3;
        r4[r3 + 2] = (byte) (((r16 >> 6) & 63) | 128);
        r3 = r3 + 4;
        r4[r17] = (byte) ((r16 & 63) | 128);
    L46:
        r4[r3] = (byte) ((r13 >> '\f') | 224);
        int r18 = r3 + 2;
        r4[r3 + 1] = (byte) (((r13 >> 6) & 63) | 128);
        r3 = r3 + 3;
        r4[r18] = (byte) ((r13 & '?') | 128);
    L47:
        r10 = r6;
        goto L12
    L30:
        int r19 = r3 + 1;
        r4[r3] = (byte) ((r13 >> 6) | 192);
        r3 = r3 + 2;
        r4[r19] = (byte) ((r13 & '?') | 128);
    L48:
        this.f31945e = r3;
    }
}
