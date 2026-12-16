package androidx.media3.container;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ParsableNalUnitBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    private byte[] data;

    public ParsableNalUnitBitArray(byte[] r3, int r4, int r5) {
        reset(r3, r4, r5);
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

    private int readExpGolombCodeNum() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (readBit() == true) goto L6;
        r4 = r4 + 1;
        goto L4
    L6:
        int r5 = (1 << r4) - 1;
        if (r4 <= 0) goto L10;
        r3 = readBits(r4);
    L10:
        return r5 + r3;
    }

    private boolean shouldSkipByte(int r4) {
        if (2 <= r4) goto L5;
        return false;
    L5:
        if (r4 >= this.byteLimit) goto L15;
        byte[] r3 = this.data;
        if (r3[r4] == 3) goto L9;
        return false;
    L9:
        if (r3[r4 - 2] == 0) goto L11;
        return false;
    L11:
        if (r3[r4 - 1] != 0) goto L18;
        return true;
    L18:
        return false;
    L15:
        return false;
    }

    public void byteAlign() {
        int r3 = this.bitOffset;
        if (r3 <= 0) goto L6;
        skipBits(8 - r3);
        return;
    }

    public boolean canReadBits(int r5) {
        int r3 = this.byteOffset;
        int r4 = r5 / 8;
        int r6 = r3 + r4;
        int r7 = (this.bitOffset + r5) - (r4 * 8);
        if (r7 <= 7) goto L6;
        r6 = r6 + 1;
        r7 = r7 - 8;
    L6:
        r3 = r3 + 1;
        if (r3 > r6) goto L13;
        if (r6 >= this.byteLimit) goto L13;
        if (shouldSkipByte(r3) == false) goto L6;
        r6 = r6 + 1;
        r3 = r3 + 2;
    L13:
        int r8 = this.byteLimit;
        if (r6 < r8) goto L26;
        if (r6 != r8) goto L18;
        if (r7 != 0) goto L18;
        return true;
    L18:
        return false;
    L26:
        return true;
    }

    public boolean canReadExpGolombCodedNum() {
        int r3 = this.byteOffset;
        int r4 = this.bitOffset;
        int r5 = 0;
    L4:
        if (this.byteOffset >= this.byteLimit) goto L9;
        if (readBit() == true) goto L9;
        r5 = r5 + 1;
    L9:
        if (this.byteOffset != this.byteLimit) goto L11;
        boolean r6 = true;
    L12:
        this.byteOffset = r3;
        this.bitOffset = r4;
        if (r6 == false) goto L15;
    L17:
        return false;
    L15:
        if (canReadBits((r5 * 2) + 1) == false) goto L17;
        return true;
    L11:
        r6 = false;
        goto L12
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

    public int readBits(int r10) {
        this.bitOffset += r10;
        int r3 = 0;
    L3:
        int r4 = this.bitOffset;
        int r5 = 2;
        if (r4 <= 8) goto L10;
        int r6 = r4 - 8;
        this.bitOffset = r6;
        byte[] r7 = this.data;
        int r8 = this.byteOffset;
        r3 = r3 | ((r7[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r6);
        if (shouldSkipByte(r8 + 1) == true) goto L9;
        r5 = 1;
    L9:
        this.byteOffset = r8 + r5;
        goto L3
    L10:
        byte[] r9 = this.data;
        int r11 = this.byteOffset;
        int r12 = ((-1) >>> (32 - r10)) & (r3 | ((r9[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r4)));
        if (r4 != 8) goto L17;
        this.bitOffset = 0;
        if (shouldSkipByte(r11 + 1) == true) goto L16;
        r5 = 1;
    L16:
        this.byteOffset = r11 + r5;
    L17:
        assertValidOffset();
        return r12;
    }

    public int readSignedExpGolombCodedInt() {
        int r3 = readExpGolombCodeNum();
        if ((r3 % 2) != 0) goto L5;
        int r4 = -1;
    L7:
        return r4 * ((r3 + 1) / 2);
    L5:
        r4 = 1;
        goto L7
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public void reset(byte[] r3, int r4, int r5) {
        this.data = r3;
        this.byteOffset = r4;
        this.byteLimit = r5;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public void skipBit() {
        int r3 = 1;
        int r4 = this.bitOffset + 1;
        this.bitOffset = r4;
        if (r4 != 8) goto L8;
        this.bitOffset = 0;
        int r5 = this.byteOffset;
        if (shouldSkipByte(r5 + 1) == false) goto L7;
        r3 = 2;
    L7:
        this.byteOffset = r5 + r3;
    L8:
        assertValidOffset();
    }

    public void skipBits(int r5) {
        int r3 = this.byteOffset;
        int r4 = r5 / 8;
        int r6 = r3 + r4;
        this.byteOffset = r6;
        int r7 = this.bitOffset + (r5 - (r4 * 8));
        this.bitOffset = r7;
        if (r7 <= 7) goto L5;
        this.byteOffset = r6 + 1;
        this.bitOffset = r7 - 8;
    L5:
        r3 = r3 + 1;
        if (r3 > this.byteOffset) goto L10;
        if (shouldSkipByte(r3) == false) goto L5;
        this.byteOffset++;
        r3 = r3 + 2;
        goto L5
    L10:
        assertValidOffset();
    }
}
