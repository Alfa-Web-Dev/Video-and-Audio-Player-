package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class NalUnitTargetBuffer {
    private boolean isCompleted;
    private boolean isFilling;
    public byte[] nalData;
    public int nalLength;
    private final int targetType;

    public NalUnitTargetBuffer(int r3, int r4) {
        this.targetType = r3;
        byte[] r5 = new byte[r4 + 3];
        this.nalData = r5;
        r5[2] = 1;
    }

    public void appendToNalUnit(byte[] r4, int r5, int r6) {
        if (this.isFilling == true) goto L5;
        return;
    L5:
        int r7 = r6 - r5;
        byte[] r3 = this.nalData;
        int r8 = r3.length;
        int r9 = this.nalLength + r7;
        if (r8 >= r9) goto L8;
        this.nalData = Arrays.copyOf(r3, r9 * 2);
    L8:
        System.arraycopy(r4, r5, this.nalData, this.nalLength, r7);
        this.nalLength += r7;
    }

    public boolean endNalUnit(int r3) {
        if (this.isFilling == true) goto L5;
        return false;
    L5:
        this.nalLength -= r3;
        this.isFilling = false;
        this.isCompleted = true;
        return true;
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void reset() {
        this.isFilling = false;
        this.isCompleted = false;
    }

    public void startNalUnit(int r4) {
        boolean r3 = true;
        Assertions.checkState(!this.isFilling);
        if (r4 == this.targetType) goto L6;
        r3 = false;
    L6:
        this.isFilling = r3;
        if (r3 == false) goto L10;
        this.nalLength = 3;
        this.isCompleted = false;
        return;
    }
}
