package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class ByteStreams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final OutputStream f37600a = null;

    private static class ByteArrayDataInputStream implements ByteArrayDataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataInput f37601a;

        @Override // java.io.DataInput
        public boolean readBoolean() {
            return this.f37601a.readBoolean();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public byte readByte() {
            return this.f37601a.readByte();
        L6:
            e = move-exception;
            throw new IllegalStateException(e);
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataInput
        public char readChar() {
            return this.f37601a.readChar();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return this.f37601a.readDouble();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return this.f37601a.readFloat();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3) {
            this.f37601a.readFully(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public int readInt() {
            return this.f37601a.readInt();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public String readLine() {
            return this.f37601a.readLine();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public long readLong() {
            return this.f37601a.readLong();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public short readShort() {
            return this.f37601a.readShort();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            return this.f37601a.readUTF();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            return this.f37601a.readUnsignedByte();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            return this.f37601a.readUnsignedShort();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public int skipBytes(int r3) {
            return this.f37601a.skipBytes(r3);
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3, int r4, int r5) {
            this.f37601a.readFully(r3, r4, r5);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }
    }

    private static class ByteArrayDataOutputStream implements ByteArrayDataOutput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataOutput f37602a;

        @Override // java.io.DataOutput
        public void write(int r3) {
            this.f37602a.write(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeBoolean(boolean r3) {
            this.f37602a.writeBoolean(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeByte(int r3) {
            this.f37602a.writeByte(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeBytes(String r3) {
            this.f37602a.writeBytes(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeChar(int r3) {
            this.f37602a.writeChar(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeChars(String r3) {
            this.f37602a.writeChars(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeDouble(double r3) {
            this.f37602a.writeDouble(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeFloat(float r3) {
            this.f37602a.writeFloat(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeInt(int r3) {
            this.f37602a.writeInt(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeLong(long r3) {
            this.f37602a.writeLong(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeShort(int r3) {
            this.f37602a.writeShort(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void writeUTF(String r3) {
            this.f37602a.writeUTF(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void write(byte[] r3) {
            this.f37602a.write(r3);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        @Override // java.io.DataOutput
        public void write(byte[] r3, int r4, int r5) {
            this.f37602a.write(r3, r4, r5);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }
    }

    private static final class LimitedInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f37603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f37604b;

        LimitedInputStream(InputStream r3, long r4) {
            super(r3);
            this.f37604b = -1;
            Preconditions.t(r3);
            if (r4 < 0) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.e(r5, "limit must be non-negative");
            this.f37603a = r4;
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f37603a);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int r3) {
            monitor-enter(this);
            ((FilterInputStream) this).in.mark(r3);     // Catch: Throwable -> L6
            this.f37604b = this.f37603a;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            if (this.f37603a != 0) goto L5;
            return -1;
        L5:
            int r3 = ((FilterInputStream) this).in.read();
            if (r3 == (-1)) goto L8;
            this.f37603a--;
        L8:
            return r3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (((FilterInputStream) this).in.markSupported() == false) goto L15;
            if (this.f37604b == (-1)) goto L13;
            ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L10
            this.f37603a = this.f37604b;     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new IOException("Mark not set");     // Catch: Throwable -> L10
        L15:
            throw new IOException("Mark not supported");     // Catch: Throwable -> L10
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long r3) {
            long r4 = ((FilterInputStream) this).in.skip(Math.min(r3, this.f37603a));
            this.f37603a -= r4;
            return r4;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r7, int r8, int r9) {
            long r3 = this.f37603a;
            if (r3 != 0) goto L5;
            return -1;
        L5:
            int r10 = ((FilterInputStream) this).in.read(r7, r8, (int) Math.min(r9, r3));
            if (r10 == (-1)) goto L8;
            this.f37603a -= (long) r10;
        L8:
            return r10;
        }
    }

    static {
        f37600a = new AnonymousClass1();
    }

    private static byte[] a(Queue r6, int r7) {
        if (r6.isEmpty() == true) goto L5;
        byte[] r3 = (byte[]) r6.remove();
        if (r3.length != r7) goto L9;
        return r3;
    L9:
        int r4 = r7 - r3.length;
        byte[] r5 = Arrays.copyOf(r3, r7);
    L10:
        if (r4 <= 0) goto L12;
        byte[] r8 = (byte[]) r6.remove();
        int r9 = Math.min(r4, r8.length);
        System.arraycopy(r8, 0, r5, r7 - r4, r9);
        r4 = r4 - r9;
        goto L10
    L12:
        return r5;
    L5:
        return new byte[0];
    }

    public static long b(InputStream r5, OutputStream r6) {
        Preconditions.t(r5);
        Preconditions.t(r6);
        byte[] r3 = c();
        long r4 = 0;
    L3:
        int r7 = r5.read(r3);
        if (r7 == (-1)) goto L5;
        r6.write(r3, 0, r7);
        r4 = r4 + ((long) r7);
        goto L3
    L5:
        return r4;
    }

    static byte[] c() {
        return new byte[8192];
    }

    public static InputStream d(InputStream r3, long r4) {
        return new LimitedInputStream(r3, r4);
    }

    public static int e(InputStream r3, byte[] r4, int r5, int r6) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        if (r6 < 0) goto L12;
        Preconditions.y(r5, r5 + r6, r4.length);
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L10;
        int r8 = r3.read(r4, r5 + r7, r6 - r7);
        if (r8 == (-1)) goto L10;
        r7 = r7 + r8;
    L10:
        return r7;
    L12:
        throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", new Object[]{Integer.valueOf(r6)}));
    }

    public static void f(InputStream r3, byte[] r4) {
        g(r3, r4, 0, r4.length);
    }

    public static void g(InputStream r3, byte[] r4, int r5, int r6) {
        int r7 = e(r3, r4, r5, r6);
        if (r7 != r6) goto L6;
        return;
    L6:
        throw new EOFException("reached end of stream after reading " + r7 + " bytes; " + r6 + " bytes expected");
    }

    private static long h(InputStream r3, long r4) {
        int r5 = r3.available();
        if (r5 != 0) goto L7;
        return 0;
    L7:
        return r3.skip(Math.min(r5, r4));
    }

    static long i(InputStream r10, long r11) {
        byte[] r3 = null;
        long r4 = 0;
    L4:
        if (r4 >= r11) goto L14;
        long r5 = r11 - r4;
        long r7 = h(r10, r5);
        if (r7 != 0) goto L13;
        int r6 = (int) Math.min(r5, 8192);
        if (r3 != null) goto L10;
        r3 = new byte[r6];
    L10:
        r7 = r10.read(r3, 0, r6);
        if (r7 == (-1)) goto L14;
    L13:
        r4 = r4 + r7;
    L14:
        return r4;
    }

    public static byte[] j(InputStream r3) {
        Preconditions.t(r3);
        return l(r3, new ArrayDeque(20), 0);
    }

    static byte[] k(InputStream r6, long r7) {
        if (r7 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.i(r3, "expectedSize (%s) must be non-negative", r7);
        if (r7 > 2147483639) goto L22;
        int r8 = (int) r7;
        byte[] r9 = new byte[r8];
        int r4 = r8;
    L10:
        if (r4 <= 0) goto L16;
        int r5 = r8 - r4;
        int r10 = r6.read(r9, r5, r4);
        if (r10 == (-1)) goto L14;
        r4 = r4 - r10;
        goto L10
    L14:
        return Arrays.copyOf(r9, r5);
    L16:
        int r11 = r6.read();
        if (r11 != (-1)) goto L19;
        return r9;
    L19:
        ArrayDeque r12 = new ArrayDeque(22);
        r12.add(r9);
        r12.add(new byte[]{(byte) r11});
        return l(r6, r12, r8 + 1);
    L22:
        throw new OutOfMemoryError(r7 + " bytes is too large to fit in a byte array");
    L5:
        r3 = false;
        goto L6
    }

    private static byte[] l(InputStream r7, Queue r8, int r9) {
        int r3 = Math.min(8192, Math.max(128, Integer.highestOneBit(r9) * 2));
    L4:
        if (r9 >= 2147483639) goto L18;
        int r4 = Math.min(r3, 2147483639 - r9);
        byte[] r5 = new byte[r4];
        r8.add(r5);
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L13;
        int r10 = r7.read(r5, r6, r4 - r6);
        if (r10 == (-1)) goto L10;
        r6 = r6 + r10;
        r9 = r9 + r10;
        goto L6
    L10:
        return a(r8, r9);
    L13:
        if (r3 >= 4096) goto L15;
        int r11 = 4;
    L16:
        r3 = IntMath.j(r3, r11);
        goto L4
    L15:
        r11 = 2;
        goto L16
    L18:
        if (r7.read() != (-1)) goto L22;
        return a(r8, 2147483639);
    L22:
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
