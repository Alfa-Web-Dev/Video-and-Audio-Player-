package androidx.media3.common.util;

import androidx.core.view.MotionEventCompat;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CheckReturnValue;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
@UnstableApi
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    private void assertValidOffset() {
        int r3 = this.byteOffset;
        if (r3 < 0) goto L10;
        int r4 = this.byteLimit;
        if (r3 < r4) goto L9;
        if (r3 != r4) goto L10;
        if (this.bitOffset != 0) goto L10;
    L9:
        boolean r5 = true;
    L11:
        Preconditions.z(r5);
        return;
    L10:
        r5 = false;
        goto L11
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public void byteAlign() {
        if (this.bitOffset != 0) goto L5;
        return;
    L5:
        this.bitOffset = 0;
        this.byteOffset++;
        assertValidOffset();
    }

    public int getBytePosition() {
        if (this.bitOffset != 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        return this.byteOffset;
    L5:
        r3 = false;
        goto L6
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public void putInt(int r9, int r10) {
        if (r10 >= 32) goto L5;
        r9 = r9 & ((1 << r10) - 1);
    L5:
        int r3 = Math.min(8 - this.bitOffset, r10);
        int r4 = this.bitOffset;
        int r5 = (8 - r4) - r3;
        int r6 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> r4) | ((1 << r5) - 1);
        byte[] r7 = this.data;
        int r8 = this.byteOffset;
        byte r11 = (byte) (r6 & r7[r8]);
        r7[r8] = r11;
        int r12 = r10 - r3;
        r7[r8] = (byte) (r11 | ((r9 >>> r12) << r5));
        int r13 = r8 + 1;
    L6:
        if (r12 <= 8) goto L8;
        this.data[r13] = (byte) (r9 >>> (r12 - 8));
        r12 = r12 - 8;
        r13 = r13 + 1;
        goto L6
    L8:
        int r14 = 8 - r12;
        byte[] r15 = this.data;
        byte r16 = (byte) (r15[r13] & ((1 << r14) - 1));
        r15[r13] = r16;
        r15[r13] = (byte) (((r9 & ((1 << r12) - 1)) << r14) | r16);
        skipBits(r10);
        assertValidOffset();
    }

    public boolean readBit() {
        if ((this.data[this.byteOffset] & (128 >> this.bitOffset)) == 0) goto L5;
        boolean r3 = true;
    L6:
        skipBit();
        return r3;
    L5:
        r3 = false;
        goto L6
    }

    public int readBits(int r8) {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        this.bitOffset += r8;
        int r3 = 0;
    L6:
        int r4 = this.bitOffset;
        if (r4 <= 8) goto L9;
        int r5 = r4 - 8;
        this.bitOffset = r5;
        byte[] r6 = this.data;
        int r7 = this.byteOffset;
        this.byteOffset = r7 + 1;
        r3 = r3 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r5);
        goto L6
    L9:
        byte[] r9 = this.data;
        int r10 = this.byteOffset;
        int r11 = ((-1) >>> (32 - r8)) & (r3 | ((r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r4)));
        if (r4 != 8) goto L12;
        this.bitOffset = 0;
        this.byteOffset = r10 + 1;
    L12:
        assertValidOffset();
        return r11;
    }

    public long readBitsToLong(int r3) {
        if (r3 > 32) goto L7;
        return Util.toUnsignedLong(readBits(r3));
    L7:
        return Util.toLong(readBits(r3 - 32), readBits(32));
    }

    public void readBytes(byte[] r3, int r4, int r5) {
        if (this.bitOffset != 0) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.z(r6);
        System.arraycopy(this.data, this.byteOffset, r3, r4, r5);
        this.byteOffset += r5;
        assertValidOffset();
        return;
    L5:
        r6 = false;
        goto L6
    }

    public String readBytesAsString(int r3) {
        return readBytesAsString(r3, StandardCharsets.UTF_8);
    }

    public void reset(byte[] r3) {
        reset(r3, r3.length);
    }

    public void setPosition(int r3) {
        int r4 = r3 / 8;
        this.byteOffset = r4;
        this.bitOffset = r3 - (r4 * 8);
        assertValidOffset();
    }

    public void skipBit() {
        int r3 = this.bitOffset + 1;
        this.bitOffset = r3;
        if (r3 != 8) goto L5;
        this.bitOffset = 0;
        this.byteOffset++;
    L5:
        assertValidOffset();
    }

    public void skipBits(int r4) {
        int r3 = r4 / 8;
        int r5 = this.byteOffset + r3;
        this.byteOffset = r5;
        int r6 = this.bitOffset + (r4 - (r3 * 8));
        this.bitOffset = r6;
        if (r6 <= 7) goto L5;
        this.byteOffset = r5 + 1;
        this.bitOffset = r6 - 8;
    L5:
        assertValidOffset();
    }

    public void skipBytes(int r3) {
        if (this.bitOffset != 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.z(r4);
        this.byteOffset += r3;
        assertValidOffset();
        return;
    L5:
        r4 = false;
        goto L6
    }

    public String readBytesAsString(int r3, Charset r4) {
        byte[] r5 = new byte[r3];
        readBytes(r5, 0, r3);
        return new String(r5, r4);
    }

    public void reset(ParsableByteArray r3) {
        reset(r3.getData(), r3.limit());
        setPosition(r3.getPosition() * 8);
    }

    public ParsableBitArray(byte[] r3) {
        this(r3, r3.length);
    }

    public ParsableBitArray(byte[] r3, int r4) {
        this.data = r3;
        this.byteLimit = r4;
    }

    public void reset(byte[] r3, int r4) {
        this.data = r3;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = r4;
    }

    public void readBits(byte[] r8, int r9, int r10) {
        int r3 = (r10 >> 3) + r9;
    L4:
        if (r9 >= r3) goto L6;
        byte[] r4 = this.data;
        int r5 = this.byteOffset;
        int r6 = r5 + 1;
        this.byteOffset = r6;
        byte r7 = r4[r5];
        int r11 = this.bitOffset;
        byte r12 = (byte) (r7 << r11);
        r8[r9] = r12;
        r8[r9] = (byte) (((255 & r4[r6]) >> (8 - r11)) | r12);
        r9 = r9 + 1;
        goto L4
    L6:
        int r13 = r10 & 7;
        if (r13 != 0) goto L9;
        return;
    L9:
        byte r14 = (byte) (r8[r3] & (255 >> r13));
        r8[r3] = r14;
        int r15 = this.bitOffset;
        if ((r15 + r13) <= 8) goto L12;
        byte[] r16 = this.data;
        int r17 = this.byteOffset;
        this.byteOffset = r17 + 1;
        r8[r3] = (byte) (r14 | ((r16[r17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r15));
        this.bitOffset = r15 - 8;
    L12:
        int r18 = this.bitOffset + r13;
        this.bitOffset = r18;
        byte[] r19 = this.data;
        int r20 = this.byteOffset;
        int r21 = (255 & r19[r20]) >> (8 - r18);
        byte r22 = (byte) (r21 << (8 - r13));
        r8[r3] = (byte) (r22 | r8[r3]);
        if (r18 != 8) goto L15;
        this.bitOffset = 0;
        this.byteOffset = r20 + 1;
    L15:
        assertValidOffset();
    }
}
