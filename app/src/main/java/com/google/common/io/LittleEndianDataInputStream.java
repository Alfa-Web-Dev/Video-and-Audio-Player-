package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class LittleEndianDataInputStream extends FilterInputStream implements DataInput {
    private byte d() {
        int r3 = ((FilterInputStream) this).in.read();
        if ((-1) == r3) goto L7;
        return (byte) r3;
    L7:
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        if (readUnsignedByte() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return (byte) readUnsignedByte();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return (char) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] r3) {
        ByteStreams.f(this, r3);
    }

    @Override // java.io.DataInput
    public int readInt() {
        byte r3 = d();
        byte r4 = d();
        byte r5 = d();
        return Ints.i(d(), r5, r4, r3);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine is not supported");
    }

    @Override // java.io.DataInput
    public long readLong() {
        byte r7 = d();
        byte r6 = d();
        byte r5 = d();
        byte r4 = d();
        byte r3 = d();
        byte r8 = d();
        byte r9 = d();
        return Longs.f(d(), r9, r8, r3, r4, r5, r6, r7);
    }

    @Override // java.io.DataInput
    public short readShort() {
        return (short) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return new DataInputStream(((FilterInputStream) this).in).readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        int r3 = ((FilterInputStream) this).in.read();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        byte r3 = d();
        return Ints.i((byte) 0, (byte) 0, d(), r3);
    }

    @Override // java.io.DataInput
    public int skipBytes(int r4) {
        return (int) ((FilterInputStream) this).in.skip(r4);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] r3, int r4, int r5) {
        ByteStreams.g(this, r3, r4, r5);
    }
}
