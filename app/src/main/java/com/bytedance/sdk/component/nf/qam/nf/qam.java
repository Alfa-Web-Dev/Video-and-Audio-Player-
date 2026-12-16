package com.bytedance.sdk.component.nf.qam.nf;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class qam implements lej, nf, Cloneable, ByteChannel {
    private static final byte[] lej = null;
    long nf;
    jdl qam;

    static {
        lej = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    public qam() {
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return sh();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object r14) {
        if (this != r14) goto L6;
        return true;
    L6:
        if ((r14 instanceof qam) == true) goto L8;
        return false;
    L8:
        qam r15 = (qam) r14;
        long r3 = this.nf;
        if (r3 == r15.nf) goto L11;
        return false;
    L11:
        long r5 = 0;
        if (r3 != 0) goto L14;
        return true;
    L14:
        jdl r4 = this.qam;
        jdl r16 = r15.qam;
        int r6 = r4.nf;
        int r7 = r16.nf;
    L16:
        if (r5 >= this.nf) goto L31;
        long r8 = Math.min(r4.lej - r6, r16.lej - r7);
        int r9 = 0;
    L19:
        if (r9 >= r8) goto L25;
        int r11 = r6 + 1;
        int r12 = r7 + 1;
        if (r4.qam[r6] != r16.qam[r7]) goto L22;
        r9 = r9 + 1;
        r6 = r11;
        r7 = r12;
        goto L19
    L22:
        return false;
    L25:
        if (r6 != r4.lej) goto L28;
        r4 = r4.wc;
        r6 = r4.nf;
    L28:
        if (r7 != r16.lej) goto L30;
        r16 = r16.wc;
        r7 = r16.nf;
    L30:
        r5 = r5 + r8;
        goto L16
    L31:
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        jdl r3 = this.qam;
        if (r3 != null) goto L6;
        return 0;
    L6:
        int r4 = 1;
    L7:
        int r5 = r3.nf;
        int r6 = r3.lej;
    L8:
        if (r5 >= r6) goto L10;
        r4 = (r4 * 31) + r3.qam[r5];
        r5 = r5 + 1;
        goto L8
    L10:
        r3 = r3.wc;
        if (r3 != this.qam) goto L7;
        return r4;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final sh jdl() {
        long r3 = this.nf;
        if (r3 > 2147483647L) goto L7;
        return sh((int) r3);
    L7:
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.nf);
    }

    public String lej() {
        return qam(this.nf, xi.qam);
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bCrM=", "efsrkwau", "SesskTaob58=", 54);
        throw new AssertionError(e);
    }

    public byte nf() {
        long r3 = this.nf;
        if (r3 == 0) goto L11;
        jdl r4 = this.qam;
        int r5 = r4.nf;
        int r6 = r4.lej;
        int r7 = r5 + 1;
        byte r8 = r4.qam[r5];
        this.nf = r3 - 1;
        if (r7 != r6) goto L8;
        this.qam = r4.nf();
        wc.qam(r4);
        return r8;
    L8:
        r4.nf = r7;
        return r8;
    L11:
        throw new IllegalStateException("size == 0");
    }

    public boolean qam() {
        if (this.nf != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r7) throws IOException {
        jdl r3 = this.qam;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r4 = Math.min(r7.remaining(), r3.lej - r3.nf);
        r7.put(r3.qam, r3.nf, r4);
        int r8 = r3.nf + r4;
        r3.nf = r8;
        this.nf -= (long) r4;
        if (r8 != r3.lej) goto L9;
        this.qam = r3.nf();
        wc.qam(r3);
    L9:
        return r4;
    }

    public qam sh() {
        qam r3 = new qam();
        if (this.nf != 0) goto L5;
        return r3;
    L5:
        jdl r4 = this.qam.qam();
        r3.qam = r4;
        r4.no = r4;
        r4.wc = r4;
        jdl r5 = this.qam;
    L6:
        r5 = r5.wc;
        if (r5 == this.qam) goto L9;
        r3.qam.no.qam(r5.qam());
        goto L6
    L9:
        r3.nf = this.nf;
        return r3;
    }

    public String toString() {
        return jdl().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r7) throws IOException {
        if (r7 == null) goto L9;
        int r3 = r7.remaining();
        int r4 = r3;
    L4:
        if (r4 <= 0) goto L6;
        jdl r5 = lej(1);
        int r6 = Math.min(r4, 8192 - r5.lej);
        r7.get(r5.qam, r5.lej, r6);
        r4 = r4 - r6;
        r5.lej += r6;
        goto L4
    L6:
        this.nf += (long) r3;
        return r3;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    public String qam(long r7, Charset r9) throws EOFException {
        xi.qam(this.nf, 0, r7);
        if (r9 == null) goto L21;
        if (r7 > 2147483647L) goto L19;
        if (r7 != 0) goto L10;
        return "";
    L10:
        jdl r8 = this.qam;
        int r10 = r8.nf;
        if ((((long) r10) + r7) > r8.lej) goto L13;
        String r3 = new String(r8.qam, r10, (int) r7, r9);
        int r11 = (int) (((long) r8.nf) + r7);
        r8.nf = r11;
        this.nf -= r7;
        if (r11 != r8.lej) goto L17;
        this.qam = r8.nf();
        wc.qam(r8);
    L17:
        return r3;
    L13:
        return new String(qam(r7), r9);
    L19:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(r7)));
    L21:
        throw new IllegalArgumentException("charset == null");
    }

    jdl lej(int r4) {
        if (r4 <= 0) goto L18;
        if (r4 > 8192) goto L18;
        jdl r3 = this.qam;
        if (r3 != null) goto L9;
        jdl r5 = wc.qam();
        this.qam = r5;
        r5.no = r5;
        r5.wc = r5;
        return r5;
    L9:
        jdl r6 = r3.no;
        if ((r6.lej + r4) > 8192) goto L16;
        if (r6.jdl == false) goto L16;
        return r6;
    L16:
        return r6.qam(wc.qam());
    L18:
        throw new IllegalArgumentException();
    }

    public final sh sh(int r3) {
        if (r3 != 0) goto L6;
        return sh.lej;
    L6:
        return new no(this, r3);
    }

    public qam nf(byte[] r8, int r9, int r10) {
        if (r8 == null) goto L9;
        long r5 = r10;
        xi.qam(r8.length, r9, r5);
        int r11 = r10 + r9;
    L4:
        if (r9 >= r11) goto L6;
        jdl r3 = lej(1);
        int r4 = Math.min(r11 - r9, 8192 - r3.lej);
        System.arraycopy(r8, r9, r3.qam, r3.lej, r4);
        r9 = r9 + r4;
        r3.lej += r4;
        goto L4
    L6:
        this.nf += r5;
        return this;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    public byte[] qam(long r7) throws EOFException {
        xi.qam(this.nf, 0, r7);
        if (r7 > 2147483647L) goto L7;
        byte[] r8 = new byte[(int) r7];
        qam(r8);
        return r8;
    L7:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(r7)));
    }

    public qam nf(int r5) {
        jdl r3 = lej(1);
        byte[] r4 = r3.qam;
        int r6 = r3.lej;
        r3.lej = r6 + 1;
        r4[r6] = (byte) r5;
        this.nf++;
        return this;
    }

    public void qam(byte[] r4) throws EOFException {
        int r3 = 0;
    L4:
        if (r3 >= r4.length) goto L10;
        int r5 = qam(r4, r3, r4.length - r3);
        if (r5 == (-1)) goto L9;
        r3 = r3 + r5;
        goto L4
    L9:
        throw new EOFException();
    }

    public qam nf(long r10) {
        if (r10 == 0) goto L5;
        int r3 = (Long.numberOfTrailingZeros(Long.highestOneBit(r10)) / 4) + 1;
        jdl r4 = lej(r3);
        byte[] r5 = r4.qam;
        int r6 = r4.lej;
        int r7 = (r6 + r3) - 1;
    L7:
        if (r7 < r6) goto L9;
        r5[r7] = lej[(int) (15 & r10)];
        r10 = r10 >>> 4;
        r7 = r7 - 1;
        goto L7
    L9:
        r4.lej += r3;
        this.nf += (long) r3;
        return this;
    L5:
        return nf(48);
    }

    public int qam(byte[] r8, int r9, int r10) {
        xi.qam(r8.length, r9, r10);
        jdl r3 = this.qam;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r11 = Math.min(r10, r3.lej - r3.nf);
        System.arraycopy(r3.qam, r3.nf, r8, r9, r11);
        int r12 = r3.nf + r11;
        r3.nf = r12;
        this.nf -= (long) r11;
        if (r12 != r3.lej) goto L9;
        this.qam = r3.nf();
        wc.qam(r3);
    L9:
        return r11;
    }

    public qam qam(String r3) {
        return qam(r3, 0, r3.length());
    }

    public qam qam(String r8, int r9, int r10) {
        if (r8 == null) goto L47;
        if (r9 < 0) goto L45;
        if (r10 < r9) goto L43;
        if (r10 > r8.length()) goto L41;
    L7:
        if (r9 >= r10) goto L39;
        char r3 = r8.charAt(r9);
        if (r3 < 128) goto L10;
        if (r3 < 2048) goto L19;
        if (r3 < 55296) goto L38;
        if (r3 > 57343) goto L38;
        int r4 = r9 + 1;
        if (r4 >= r10) goto L29;
        char r5 = r8.charAt(r4);
    L31:
        if (r3 > 56319) goto L37;
        if (r5 < 56320) goto L37;
        if (r5 > 57343) goto L37;
        int r6 = (((r3 & 10239) << 10) | (9215 & r5)) + 65536;
        nf((r6 >> 18) | 240);
        nf(((r6 >> 12) & 63) | 128);
        nf(((r6 >> 6) & 63) | 128);
        nf((r6 & 63) | 128);
        r9 = r9 + 2;
    L37:
        nf(63);
        r9 = r4;
        goto L7
    L29:
        r5 = 0;
    L38:
        nf((r3 >> '\f') | 224);
        nf(((r3 >> 6) & 63) | 128);
        nf((r3 & '?') | 128);
    L20:
        r9 = r9 + 1;
        goto L7
    L19:
        nf((r3 >> 6) | 192);
        nf((r3 & '?') | 128);
        goto L20
    L10:
        jdl r7 = lej(1);
        byte[] r11 = r7.qam;
        int r12 = r7.lej - r9;
        int r13 = Math.min(r10, 8192 - r12);
        int r14 = r9 + 1;
        r11[r9 + r12] = (byte) r3;
    L11:
        r9 = r14;
        if (r9 >= r13) goto L16;
        char r15 = r8.charAt(r9);
        if (r15 >= 128) goto L16;
        r14 = r9 + 1;
        r11[r9 + r12] = (byte) r15;
    L16:
        int r16 = r7.lej;
        int r17 = (r12 + r9) - r16;
        r7.lej = r16 + r17;
        this.nf += (long) r17;
        goto L7
    L39:
        return this;
    L41:
        throw new IllegalArgumentException("endIndex > string.length: " + r10 + " > " + r8.length());
    L43:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r10 + " < " + r9);
    L45:
        throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(r9)));
    L47:
        throw new IllegalArgumentException("string == null");
    }

    public qam qam(int r4) {
        if (r4 >= 128) goto L7;
        nf(r4);
        return this;
    L7:
        if (r4 >= 2048) goto L11;
        nf((r4 >> 6) | 192);
        nf((r4 & 63) | 128);
        return this;
    L11:
        if (r4 >= 65536) goto L21;
        if (r4 >= 55296) goto L15;
    L18:
        nf((r4 >> 12) | 224);
        nf(((r4 >> 6) & 63) | 128);
        nf((r4 & 63) | 128);
        return this;
    L15:
        if (r4 > 57343) goto L18;
        nf(63);
        return this;
    L21:
        if (r4 > 1114111) goto L25;
        nf((r4 >> 18) | 240);
        nf(((r4 >> 12) & 63) | 128);
        nf(((r4 >> 6) & 63) | 128);
        nf((r4 & 63) | 128);
        return this;
    L25:
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(r4));
    }

    public qam qam(String r3, int r4, int r5, Charset r6) {
        if (r3 == null) goto L23;
        if (r4 < 0) goto L21;
        if (r5 < r4) goto L19;
        if (r5 > r3.length()) goto L17;
        if (r6 == null) goto L15;
        if (r6.equals(xi.qam) == true) goto L11;
        byte[] r7 = r3.substring(r4, r5).getBytes(r6);
        return nf(r7, 0, r7.length);
    L11:
        return qam(r3, r4, r5);
    L15:
        throw new IllegalArgumentException("charset == null");
    L17:
        throw new IllegalArgumentException("endIndex > string.length: " + r5 + " > " + r3.length());
    L19:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r5 + " < " + r4);
    L21:
        throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(r4)));
    L23:
        throw new IllegalArgumentException("string == null");
    }
}
