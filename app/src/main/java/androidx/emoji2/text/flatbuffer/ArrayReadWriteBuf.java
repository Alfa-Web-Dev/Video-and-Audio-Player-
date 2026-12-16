package androidx.emoji2.text.flatbuffer;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArrayReadWriteBuf implements ReadWriteBuf {
    private byte[] buffer;
    private int writePos;

    public ArrayReadWriteBuf() {
        this(10);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte[] data() {
        return this.buffer;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte get(int r3) {
        return this.buffer[r3];
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public boolean getBoolean(int r3) {
        if (this.buffer[r3] == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public double getDouble(int r3) {
        return Double.longBitsToDouble(getLong(r3));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public float getFloat(int r3) {
        return Float.intBitsToFloat(getInt(r3));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public int getInt(int r4) {
        byte[] r3 = this.buffer;
        int r5 = ((r3[r4 + 3] << 24) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public long getLong(int r10) {
        byte[] r3 = this.buffer;
        long r4 = ((((long) r3[r10]) & 255) | ((((long) r3[r10 + 1]) & 255) << 8)) | ((((long) r3[r10 + 2]) & 255) << 16);
        long r5 = r4 | ((((long) r3[r10 + 3]) & 255) << 24);
        long r6 = r5 | ((((long) r3[r10 + 4]) & 255) << 32);
        int r7 = r10 + 6;
        long r8 = r6 | ((((long) r3[r10 + 5]) & 255) << 40);
        return (r8 | ((((long) r3[r7]) & 255) << 48)) | (((long) r3[r10 + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public short getShort(int r3) {
        byte[] r4 = this.buffer;
        int r5 = r4[r3 + 1] << 8;
        return (short) ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public String getString(int r3, int r4) {
        return Utf8Safe.decodeUtf8Array(this.buffer, r3, r4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf, androidx.emoji2.text.flatbuffer.ReadBuf
    public int limit() {
        return this.writePos;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte[] r3, int r4, int r5) {
        set(this.writePos, r3, r4, r5);
        this.writePos += r5;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putBoolean(boolean r3) {
        setBoolean(this.writePos, r3);
        this.writePos++;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putDouble(double r3) {
        setDouble(this.writePos, r3);
        this.writePos += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putFloat(float r3) {
        setFloat(this.writePos, r3);
        this.writePos += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putInt(int r3) {
        setInt(this.writePos, r3);
        this.writePos += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putLong(long r3) {
        setLong(this.writePos, r3);
        this.writePos += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putShort(short r3) {
        setShort(this.writePos, r3);
        this.writePos += 2;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public boolean requestCapacity(int r4) {
        byte[] r3 = this.buffer;
        if (r3.length <= r4) goto L5;
        return true;
    L5:
        int r5 = r3.length;
        this.buffer = Arrays.copyOf(r3, r5 + (r5 >> 1));
        return true;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int r3, byte r4) {
        requestCapacity(r3 + 1);
        this.buffer[r3] = r4;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setBoolean(int r3, boolean r4) {
        set(r3, r4 ? 1 : 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setDouble(int r6, double r7) {
        requestCapacity(r6 + 8);
        long r8 = Double.doubleToRawLongBits(r7);
        int r3 = (int) r8;
        byte[] r4 = this.buffer;
        r4[r6] = (byte) (r3 & 255);
        r4[r6 + 1] = (byte) ((r3 >> 8) & 255);
        r4[r6 + 2] = (byte) ((r3 >> 16) & 255);
        r4[r6 + 3] = (byte) ((r3 >> 24) & 255);
        int r9 = (int) (r8 >> 32);
        r4[r6 + 4] = (byte) (r9 & 255);
        int r5 = r6 + 6;
        r4[r6 + 5] = (byte) ((r9 >> 8) & 255);
        r4[r5] = (byte) ((r9 >> 16) & 255);
        r4[r6 + 7] = (byte) ((r9 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setFloat(int r5, float r6) {
        requestCapacity(r5 + 4);
        int r7 = Float.floatToRawIntBits(r6);
        byte[] r3 = this.buffer;
        r3[r5] = (byte) (r7 & 255);
        int r4 = r5 + 2;
        r3[r5 + 1] = (byte) ((r7 >> 8) & 255);
        r3[r4] = (byte) ((r7 >> 16) & 255);
        r3[r5 + 3] = (byte) ((r7 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setInt(int r5, int r6) {
        requestCapacity(r5 + 4);
        byte[] r3 = this.buffer;
        r3[r5] = (byte) (r6 & 255);
        int r4 = r5 + 2;
        r3[r5 + 1] = (byte) ((r6 >> 8) & 255);
        r3[r4] = (byte) ((r6 >> 16) & 255);
        r3[r5 + 3] = (byte) ((r6 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setLong(int r6, long r7) {
        requestCapacity(r6 + 8);
        int r3 = (int) r7;
        byte[] r4 = this.buffer;
        r4[r6] = (byte) (r3 & 255);
        r4[r6 + 1] = (byte) ((r3 >> 8) & 255);
        r4[r6 + 2] = (byte) ((r3 >> 16) & 255);
        r4[r6 + 3] = (byte) ((r3 >> 24) & 255);
        int r8 = (int) (r7 >> 32);
        r4[r6 + 4] = (byte) (r8 & 255);
        int r5 = r6 + 6;
        r4[r6 + 5] = (byte) ((r8 >> 8) & 255);
        r4[r5] = (byte) ((r8 >> 16) & 255);
        r4[r6 + 7] = (byte) ((r8 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setShort(int r4, short r5) {
        requestCapacity(r4 + 2);
        byte[] r3 = this.buffer;
        r3[r4] = (byte) (r5 & 255);
        r3[r4 + 1] = (byte) ((r5 >> 8) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public int writePosition() {
        return this.writePos;
    }

    public ArrayReadWriteBuf(int r3) {
        this(new byte[r3]);
    }

    public ArrayReadWriteBuf(byte[] r3) {
        this.buffer = r3;
        this.writePos = 0;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte r3) {
        set(this.writePos, r3);
        this.writePos++;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int r3, byte[] r4, int r5, int r6) {
        requestCapacity((r6 - r5) + r3);
        System.arraycopy(r4, r5, this.buffer, r3, r6);
    }

    public ArrayReadWriteBuf(byte[] r3, int r4) {
        this.buffer = r3;
        this.writePos = r4;
    }
}
