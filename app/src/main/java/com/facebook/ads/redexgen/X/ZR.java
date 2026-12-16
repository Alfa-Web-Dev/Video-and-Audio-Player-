package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZR {
    public int A00;
    public int A01;
    public final int A02;
    public final byte[] A03;

    public ZR(byte[] r3) {
        this.A03 = r3;
        this.A02 = r3.length;
    }

    private void A00() {
        if (this.A01 >= 0) goto L5;
    L13:
        boolean r3 = false;
    L11:
        AbstractC1062Ln.A08(r3);
        return;
    L5:
        if (this.A01 >= this.A02) goto L7;
    L10:
        r3 = true;
        goto L11
    L7:
        if (this.A01 != this.A02) goto L13;
        if (this.A00 != 0) goto L13;
        goto L10
    }

    public final int A01() {
        return (this.A01 * 8) + this.A00;
    }

    public final int A02(int r7) {
        int bitsRead = this.A01;
        int tempByteOffset = this.A00;
        int tempByteOffset2 = Math.min(r7, 8 - tempByteOffset);
        int r4 = bitsRead + 1;
        int tempByteOffset3 = this.A03[bitsRead];
        int tempByteOffset4 = ((tempByteOffset3 & 255) >> this.A00) & (255 >> (8 - tempByteOffset2));
    L3:
        if (tempByteOffset2 >= r7) goto L5;
        int returnValue = this.A03[r4];
        tempByteOffset4 = tempByteOffset4 | ((returnValue & 255) << tempByteOffset2);
        tempByteOffset2 = tempByteOffset2 + 8;
        r4 = r4 + 1;
        goto L3
    L5:
        int returnValue2 = (-1) >>> (32 - r7);
        int tempByteOffset5 = tempByteOffset4 & returnValue2;
        A03(r7);
        return tempByteOffset5;
    }

    public final void A03(int r4) {
        int r3 = r4 / 8;
        int numBytes = this.A01;
        this.A01 = numBytes + r3;
        int numBytes2 = r3 * 8;
        this.A00 += r4 - numBytes2;
        if (this.A00 <= 7) goto L5;
        int numBytes3 = this.A01;
        this.A01 = numBytes3 + 1;
        int numBytes4 = this.A00;
        this.A00 = numBytes4 - 8;
    L5:
        A00();
    }

    public final boolean A04() {
        if ((((this.A03[this.A01] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.A00) & 1) != 1) goto L7;
        boolean returnValue = true;
    L5:
        A03(1);
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }
}
