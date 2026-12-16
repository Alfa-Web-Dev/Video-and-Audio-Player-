package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class ByteBufferReadWriteBuf implements ReadWriteBuf {
    private final ByteBuffer buffer;

    public ByteBufferReadWriteBuf(ByteBuffer r3) {
        this.buffer = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte[] data() {
        return this.buffer.array();
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte get(int r3) {
        return this.buffer.get(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public boolean getBoolean(int r3) {
        if (get(r3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public double getDouble(int r3) {
        return this.buffer.getDouble(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public float getFloat(int r3) {
        return this.buffer.getFloat(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public int getInt(int r3) {
        return this.buffer.getInt(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public long getLong(int r3) {
        return this.buffer.getLong(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public short getShort(int r3) {
        return this.buffer.getShort(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public String getString(int r3, int r4) {
        return Utf8Safe.decodeUtf8Buffer(this.buffer, r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf, androidx.emoji2.text.flatbuffer.ReadBuf
    public int limit() {
        return this.buffer.limit();
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte[] r3, int r4, int r5) {
        this.buffer.put(r3, r4, r5);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putBoolean(boolean r3) {
        this.buffer.put(r3 ? 1 : 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putDouble(double r3) {
        this.buffer.putDouble(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putFloat(float r3) {
        this.buffer.putFloat(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putInt(int r3) {
        this.buffer.putInt(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putLong(long r3) {
        this.buffer.putLong(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putShort(short r3) {
        this.buffer.putShort(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public boolean requestCapacity(int r3) {
        if (r3 > this.buffer.limit()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int r3, byte r4) {
        requestCapacity(r3 + 1);
        this.buffer.put(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setBoolean(int r3, boolean r4) {
        set(r3, r4 ? 1 : 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setDouble(int r3, double r4) {
        requestCapacity(r3 + 8);
        this.buffer.putDouble(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setFloat(int r3, float r4) {
        requestCapacity(r3 + 4);
        this.buffer.putFloat(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setInt(int r3, int r4) {
        requestCapacity(r3 + 4);
        this.buffer.putInt(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setLong(int r3, long r4) {
        requestCapacity(r3 + 8);
        this.buffer.putLong(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setShort(int r3, short r4) {
        requestCapacity(r3 + 2);
        this.buffer.putShort(r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public int writePosition() {
        return this.buffer.position();
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte r3) {
        this.buffer.put(r3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int r3, byte[] r4, int r5, int r6) {
        requestCapacity((r6 - r5) + r3);
        int r7 = this.buffer.position();
        this.buffer.position(r3);
        this.buffer.put(r4, r5, r6);
        this.buffer.position(r7);
    }
}
