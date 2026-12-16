package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class VorbisBitArray {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public VorbisBitArray(byte[] r3) {
        this.data = r3;
        this.byteLimit = r3.length;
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

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public boolean readBit() {
        if ((((this.data[this.byteOffset] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.bitOffset) & 1) != 1) goto L5;
        boolean r3 = true;
    L6:
        skipBits(1);
        return r3;
    L5:
        r3 = false;
        goto L6
    }

    public int readBits(int r7) {
        int r3 = this.byteOffset;
        int r4 = Math.min(r7, 8 - this.bitOffset);
        int r5 = r3 + 1;
        int r6 = ((this.data[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.bitOffset) & (255 >> (8 - r4));
    L3:
        if (r4 >= r7) goto L5;
        int r8 = r5 + 1;
        r6 = r6 | ((this.data[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r4);
        r4 = r4 + 8;
        r5 = r8;
        goto L3
    L5:
        int r9 = r6 & ((-1) >>> (32 - r7));
        skipBits(r7);
        return r9;
    }

    public void reset() {
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    public void setPosition(int r3) {
        int r4 = r3 / 8;
        this.byteOffset = r4;
        this.bitOffset = r3 - (r4 * 8);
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
}
