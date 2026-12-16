package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        byte[] r3 = this.data;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.length;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (char) ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5);
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public void readBytes(ParsableBitArray r3, int r4) {
        readBytes(r3.data, 0, r4);
        r3.setPosition(0);
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        int r6 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r5;
        int r7 = r4 + 3;
        int r8 = r6 | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.position = r4 + 4;
        return (r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r8;
    }

    public int readInt24() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        int r6 = r4 + 2;
        int r7 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        this.position = r4 + 3;
        return (r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r7;
    }

    public String readLine() {
        if (bytesLeft() != 0) goto L6;
        return null;
    L6:
        int r3 = this.position;
    L8:
        if (r3 >= this.limit) goto L12;
        if (Util.isLinebreak(this.data[r3]) == true) goto L12;
        r3 = r3 + 1;
    L12:
        int r4 = this.position;
        if ((r3 - r4) < 3) goto L21;
        byte[] r5 = this.data;
        if (r5[r4] != (-17)) goto L21;
        if (r5[r4 + 1] != (-69)) goto L21;
        if (r5[r4 + 2] != (-65)) goto L21;
        this.position = r4 + 3;
    L21:
        byte[] r6 = this.data;
        int r7 = this.position;
        String r8 = Util.fromUtf8Bytes(r6, r7, r3 - r7);
        this.position = r3;
        int r9 = this.limit;
        if (r3 == r9) goto L32;
        byte[] r10 = this.data;
        if (r10[r3] != 13) goto L29;
        int r11 = r3 + 1;
        this.position = r11;
        if (r11 == r9) goto L32;
    L29:
        int r12 = this.position;
        if (r10[r12] != 10) goto L32;
        this.position = r12 + 1;
    L32:
        return r8;
    }

    public int readLittleEndianInt() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        int r7 = r4 + 3;
        int r8 = r6 | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.position = r4 + 4;
        return ((r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r8;
    }

    public int readLittleEndianInt24() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 2;
        int r7 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        this.position = r4 + 3;
        return ((r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r7;
    }

    public long readLittleEndianLong() {
        byte[] r3 = this.data;
        int r4 = this.position;
        long r5 = (((long) r3[r4]) & 255) | ((((long) r3[r4 + 1]) & 255) << 8);
        long r6 = r5 | ((((long) r3[r4 + 2]) & 255) << 16);
        long r7 = r6 | ((((long) r3[r4 + 3]) & 255) << 24);
        long r8 = r7 | ((((long) r3[r4 + 4]) & 255) << 32);
        long r9 = r8 | ((((long) r3[r4 + 5]) & 255) << 40);
        int r10 = r4 + 7;
        long r11 = r9 | ((((long) r3[r4 + 6]) & 255) << 48);
        this.position = r4 + 8;
        return ((((long) r3[r10]) & 255) << 56) | r11;
    }

    public short readLittleEndianShort() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = r4 + 2;
        return (short) (((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 3;
        long r6 = ((((long) r3[r4]) & 255) | ((((long) r3[r4 + 1]) & 255) << 8)) | ((((long) r3[r4 + 2]) & 255) << 16);
        this.position = r4 + 4;
        return ((((long) r3[r5]) & 255) << 24) | r6;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 2;
        int r7 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        this.position = r4 + 3;
        return ((r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r7;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int r3 = readLittleEndianInt();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public int readLittleEndianUnsignedShort() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = r4 + 2;
        return ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
    }

    public long readLong() {
        byte[] r3 = this.data;
        int r4 = this.position;
        long r5 = (((((long) r3[r4]) & 255) << 56) | ((((long) r3[r4 + 1]) & 255) << 48)) | ((((long) r3[r4 + 2]) & 255) << 40);
        long r6 = r5 | ((((long) r3[r4 + 3]) & 255) << 32);
        long r7 = r6 | ((((long) r3[r4 + 4]) & 255) << 24);
        long r8 = r7 | ((((long) r3[r4 + 5]) & 255) << 16);
        int r9 = r4 + 7;
        long r10 = r8 | ((((long) r3[r4 + 6]) & 255) << 8);
        this.position = r4 + 8;
        return (((long) r3[r9]) & 255) | r10;
    }

    public String readNullTerminatedString(int r4) {
        if (r4 != 0) goto L5;
        return "";
    L5:
        int r3 = this.position;
        int r5 = (r3 + r4) - 1;
        if (r5 < this.limit) goto L8;
    L10:
        int r6 = r4;
    L11:
        String r7 = Util.fromUtf8Bytes(this.data, r3, r6);
        this.position += r4;
        return r7;
    L8:
        if (this.data[r5] != 0) goto L10;
        r6 = r4 - 1;
        goto L11
    }

    public short readShort() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = r4 + 2;
        return (short) ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6);
    }

    public String readString(int r3) {
        return readString(r3, Charset.forName("UTF-8"));
    }

    public int readSynchSafeInt() {
        int r3 = readUnsignedByte();
        int r4 = readUnsignedByte();
        int r5 = readUnsignedByte();
        int r6 = ((r3 << 21) | (r4 << 14)) | (r5 << 7);
        return r6 | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] r3 = this.data;
        int r4 = this.position;
        this.position = r4 + 1;
        return r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r6 = (r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
        this.position = r4 + 4;
        return r6;
    }

    public long readUnsignedInt() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 3;
        long r6 = (((((long) r3[r4]) & 255) << 24) | ((((long) r3[r4 + 1]) & 255) << 16)) | ((((long) r3[r4 + 2]) & 255) << 8);
        this.position = r4 + 4;
        return (((long) r3[r5]) & 255) | r6;
    }

    public int readUnsignedInt24() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r6 = r4 + 2;
        int r7 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        this.position = r4 + 3;
        return (r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r7;
    }

    public int readUnsignedIntToInt() {
        int r3 = readInt();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public long readUnsignedLongToLong() {
        long r3 = readLong();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public int readUnsignedShort() {
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = r4 + 2;
        return (r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
    }

    public long readUtf8EncodedLong() {
        long r3 = this.data[this.position];
        int r4 = 7;
    L3:
        int r5 = 1;
        if (r4 < 0) goto L12;
        int r6 = 1 << r4;
        if ((((long) r6) & r3) == 0) goto L7;
        r4 = r4 - 1;
        goto L3
    L7:
        if (r4 >= 6) goto L9;
        r3 = r3 & ((long) (r6 - 1));
        int r7 = 7 - r4;
    L13:
        if (r7 == 0) goto L23;
    L14:
        if (r5 >= r7) goto L20;
        byte r8 = this.data[this.position + r5];
        if ((r8 & 192) != 128) goto L19;
        r3 = (r3 << 6) | ((long) (r8 & 63));
        r5 = r5 + 1;
        goto L14
    L19:
        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + r3);
    L20:
        this.position += r7;
        return r3;
    L23:
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + r3);
    L9:
        if (r4 != 7) goto L12;
        r7 = 1;
    L12:
        r7 = 0;
        goto L13
    }

    public void reset(int r3) {
        if (capacity() >= r3) goto L5;
        byte[] r4 = new byte[r3];
    L6:
        reset(r4, r3);
        return;
    L5:
        r4 = this.data;
        goto L6
    }

    public void setLimit(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        boolean r4 = false;
    L7:
        Assertions.checkArgument(r4);
        this.limit = r3;
        return;
    L4:
        if (r3 > this.data.length) goto L6;
        r4 = true;
        goto L7
    }

    public void setPosition(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        boolean r4 = false;
    L7:
        Assertions.checkArgument(r4);
        this.position = r3;
        return;
    L4:
        if (r3 > this.limit) goto L6;
        r4 = true;
        goto L7
    }

    public void skipBytes(int r3) {
        setPosition(this.position + r3);
    }

    public ParsableByteArray(int r3) {
        this.data = new byte[r3];
        this.limit = r3;
    }

    public String readString(int r4, Charset r5) {
        String r3 = new String(this.data, this.position, r4, r5);
        this.position += r4;
        return r3;
    }

    public void reset(byte[] r3, int r4) {
        this.data = r3;
        this.limit = r4;
        this.position = 0;
    }

    public void readBytes(byte[] r3, int r4, int r5) {
        System.arraycopy(this.data, this.position, r3, r4, r5);
        this.position += r5;
    }

    public ParsableByteArray(byte[] r3) {
        this.data = r3;
        this.limit = r3.length;
    }

    public void readBytes(ByteBuffer r3, int r4) {
        r3.put(this.data, this.position, r4);
        this.position += r4;
    }

    public void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public String readNullTerminatedString() {
        if (bytesLeft() != 0) goto L6;
        return null;
    L6:
        int r3 = this.position;
    L8:
        if (r3 >= this.limit) goto L12;
        if (this.data[r3] == 0) goto L12;
        r3 = r3 + 1;
    L12:
        byte[] r4 = this.data;
        int r5 = this.position;
        String r6 = Util.fromUtf8Bytes(r4, r5, r3 - r5);
        this.position = r3;
        if (r3 >= this.limit) goto L15;
        this.position = r3 + 1;
    L15:
        return r6;
    }

    public ParsableByteArray(byte[] r3, int r4) {
        this.data = r3;
        this.limit = r4;
    }
}
