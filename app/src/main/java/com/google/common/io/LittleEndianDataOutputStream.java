package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.primitives.Longs;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class LittleEndianDataOutputStream extends FilterOutputStream implements DataOutput {
    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.DataOutput
    public void write(byte[] r3, int r4, int r5) {
        ((FilterOutputStream) this).out.write(r3, r4, r5);
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean r3) {
        ((DataOutputStream) ((FilterOutputStream) this).out).writeBoolean(r3);
    }

    @Override // java.io.DataOutput
    public void writeByte(int r3) {
        ((DataOutputStream) ((FilterOutputStream) this).out).writeByte(r3);
    }

    @Override // java.io.DataOutput
    public void writeBytes(String r3) {
        ((DataOutputStream) ((FilterOutputStream) this).out).writeBytes(r3);
    }

    @Override // java.io.DataOutput
    public void writeChar(int r3) {
        writeShort(r3);
    }

    @Override // java.io.DataOutput
    public void writeChars(String r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.length()) goto L6;
        writeChar(r3.charAt(r4));
        r4 = r4 + 1;
        goto L4
    }

    @Override // java.io.DataOutput
    public void writeDouble(double r3) {
        writeLong(Double.doubleToLongBits(r3));
    }

    @Override // java.io.DataOutput
    public void writeFloat(float r3) {
        writeInt(Float.floatToIntBits(r3));
    }

    @Override // java.io.DataOutput
    public void writeInt(int r3) {
        ((FilterOutputStream) this).out.write(r3 & 255);
        ((FilterOutputStream) this).out.write((r3 >> 8) & 255);
        ((FilterOutputStream) this).out.write((r3 >> 16) & 255);
        ((FilterOutputStream) this).out.write((r3 >> 24) & 255);
    }

    @Override // java.io.DataOutput
    public void writeLong(long r3) {
        byte[] r4 = Longs.l(Long.reverseBytes(r3));
        write(r4, 0, r4.length);
    }

    @Override // java.io.DataOutput
    public void writeShort(int r3) {
        ((FilterOutputStream) this).out.write(r3 & 255);
        ((FilterOutputStream) this).out.write((r3 >> 8) & 255);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String r3) {
        ((DataOutputStream) ((FilterOutputStream) this).out).writeUTF(r3);
    }
}
