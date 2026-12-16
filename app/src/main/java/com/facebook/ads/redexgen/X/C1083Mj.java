package com.facebook.ads.redexgen.X;

import androidx.core.view.MotionEventCompat;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1083Mj {
    public static String[] A04;
    public byte[] A00;
    public int A01;
    public int A02;
    public int A03;

    static {
        A04 = new String[]{"rMt1I356ueIBDE68MYXbn2EVnvts", "wU", "v2Yv3LzPKZXJhbMNQixR4IBvtNHFoSFU", "6OUSCbqiAH8R5VVPkyB4KttvyMfPytLK", "IemrjtbdoaI1kypKaNW4j3lqR9iFNGi3", "zeNTu4R0nEhCkOkh", "jbfJ1c3LKvoINt", "hdOOjyZmlcyyz5KLyPzSXlLetjOh9QLA"};
    }

    public C1083Mj() {
    }

    public C1083Mj(byte[] r3) {
        this(r3, r3.length);
    }

    public C1083Mj(byte[] r3, int r4) {
        this.A00 = r3;
        this.A02 = r4;
    }

    private void A00() {
        if (this.A03 >= 0) goto L5;
    L12:
        boolean r3 = false;
    L16:
        AbstractC1062Ln.A08(r3);
        return;
    L5:
        if (this.A03 >= this.A02) goto L7;
    L15:
        r3 = true;
        goto L16
    L7:
        if (this.A03 != this.A02) goto L12;
        int r4 = this.A01;
        if (A04[7].charAt(22) != 'L') goto L11;
        A04[7] = "pJ56PwA6laSZx6xCuhYEOMLokYheYDwQ";
        if (r4 != 0) goto L12;
    L11:
        throw new RuntimeException();
    }

    public final int A01() {
        return ((this.A02 - this.A03) * 8) - this.A01;
    }

    public final int A02() {
        if (this.A01 != 0) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        return this.A03;
    L7:
        r3 = false;
        goto L5
    }

    public final int A03() {
        return (this.A03 * 8) + this.A01;
    }

    public final int A04(int r7) {
        if (r7 != 0) goto L5;
        return 0;
    L5:
        int r5 = 0;
        this.A01 += r7;
    L7:
        if (this.A01 <= 8) goto L13;
        this.A01 -= 8;
        byte[] r3 = this.A00;
        int returnValue = this.A03;
        this.A03 = returnValue + 1;
        int r4 = r3[returnValue] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        String[] r6 = A04;
        String r8 = r6[4];
        String r9 = r6[2];
        int returnValue2 = r8.charAt(27);
        if (returnValue2 != r9.charAt(27)) goto L11;
        A04[3] = "Kphbx3dUgKBlMUErkgsMwgfxOw85NZFA";
        r5 = r5 | (r4 << this.A01);
        goto L7
    L11:
        throw new RuntimeException();
    L13:
        int returnValue3 = this.A00[this.A03] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r10 = r5 | (returnValue3 >> (8 - this.A01));
        int returnValue4 = 32 - r7;
        int r11 = r10 & ((-1) >>> returnValue4);
        if (this.A01 != 8) goto L16;
        this.A01 = 0;
        this.A03++;
    L16:
        A00();
        return r11;
    }

    public final long A05(int r4) {
        if (r4 > 32) goto L7;
        return N1.A0M(A04(r4));
    L7:
        return N1.A0N(A04(r4 - 32), A04(32));
    }

    public final void A06() {
        if (this.A01 != 0) goto L5;
        return;
    L5:
        this.A01 = 0;
        this.A03++;
        A00();
    }

    public final void A07() {
        int r3 = this.A01 + 1;
        this.A01 = r3;
        if (r3 != 8) goto L5;
        this.A01 = 0;
        this.A03++;
    L5:
        A00();
    }

    public final void A08(int r3) {
        this.A03 = r3 / 8;
        this.A01 = r3 - (this.A03 * 8);
        A00();
    }

    public final void A09(int r4) {
        int r3 = r4 / 8;
        int numBytes = this.A03;
        this.A03 = numBytes + r3;
        int numBytes2 = r3 * 8;
        this.A01 += r4 - numBytes2;
        if (this.A01 <= 7) goto L5;
        int numBytes3 = this.A03;
        this.A03 = numBytes3 + 1;
        int numBytes4 = this.A01;
        this.A01 = numBytes4 - 8;
    L5:
        A00();
    }

    public final void A0A(int r3) {
        if (this.A01 != 0) goto L7;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A08(r4);
        this.A03 += r3;
        A00();
        return;
    L7:
        r4 = false;
        goto L5
    }

    public final void A0B(int r10, int r11) {
        if (r11 >= 32) goto L5;
        int remainingBitsToRead = 1 << r11;
        r10 = r10 & (remainingBitsToRead - 1);
    L5:
        int remainingBitsToRead2 = this.A01;
        int r7 = Math.min(8 - remainingBitsToRead2, r11);
        int remainingBitsToRead3 = this.A01;
        int firstByteInputBits = (8 - remainingBitsToRead3) - r7;
        int remainingBitsToRead4 = this.A01;
        int r5 = MotionEventCompat.ACTION_POINTER_INDEX_MASK >> remainingBitsToRead4;
        int remainingBitsToRead5 = 1 << firstByteInputBits;
        int firstByteBitmask = r5 | (remainingBitsToRead5 - 1);
        byte[] r4 = this.A00;
        int r3 = this.A03;
        byte[] r6 = this.A00;
        int remainingBitsToRead6 = this.A03;
        r4[r3] = (byte) (r6[remainingBitsToRead6] & firstByteBitmask);
        int remainingBitsToRead7 = r11 - r7;
        int firstByteBitmask2 = r10 >>> remainingBitsToRead7;
        byte[] r8 = this.A00;
        int r9 = this.A03;
        byte[] r12 = this.A00;
        int remainingBitsToRead8 = this.A03;
        r8[r9] = (byte) (r12[remainingBitsToRead8] | (firstByteBitmask2 << firstByteInputBits));
        int firstByteBitmask3 = r11 - r7;
        int firstByteRightPaddingSize = this.A03;
        int firstByteRightPaddingSize2 = firstByteRightPaddingSize + 1;
    L6:
        if (firstByteBitmask3 <= 8) goto L8;
        int firstByteReadSize = firstByteRightPaddingSize2 + 1;
        int remainingBitsToRead9 = firstByteBitmask3 - 8;
        this.A00[firstByteRightPaddingSize2] = (byte) (r10 >>> remainingBitsToRead9);
        firstByteBitmask3 = firstByteBitmask3 - 8;
        firstByteRightPaddingSize2 = firstByteReadSize;
        goto L6
    L8:
        int lastByteRightPaddingSize = 8 - firstByteBitmask3;
        byte[] r13 = this.A00;
        int firstByteReadSize2 = this.A00[firstByteRightPaddingSize2];
        int remainingBitsToRead10 = 1 << lastByteRightPaddingSize;
        r13[firstByteRightPaddingSize2] = (byte) (firstByteReadSize2 & (remainingBitsToRead10 - 1));
        int remainingBitsToRead11 = 1 << firstByteBitmask3;
        int r14 = r10 & (remainingBitsToRead11 - 1);
        byte[] r15 = this.A00;
        int remainingBitsToRead12 = this.A00[firstByteRightPaddingSize2];
        r15[firstByteRightPaddingSize2] = (byte) (remainingBitsToRead12 | (r14 << lastByteRightPaddingSize));
        A09(r11);
        A00();
    }

    public final void A0C(C1084Mk r3) {
        A0E(r3.A0l(), r3.A0A());
        A08(r3.A09() * 8);
    }

    public final void A0D(byte[] r3) {
        A0E(r3, r3.length);
    }

    public final void A0E(byte[] r3, int r4) {
        this.A00 = r3;
        this.A03 = 0;
        this.A01 = 0;
        this.A02 = r4;
    }

    public final void A0F(byte[] r9, int r10, int r11) {
        int r3 = (r11 >> 3) + r10;
    L4:
        if (r10 >= r3) goto L6;
        byte[] r5 = this.A00;
        int i3 = this.A03;
        int to = i3 + 1;
        this.A03 = to;
        int i4 = r5[i3];
        int to2 = this.A01;
        r9[r10] = (byte) (i4 << to2);
        byte r6 = r9[r10];
        byte[] r4 = this.A00;
        int to3 = this.A03;
        int r7 = 255 & r4[to3];
        int to4 = this.A01;
        r9[r10] = (byte) ((r7 >> (8 - to4)) | r6);
        r10 = r10 + 1;
        goto L4
    L6:
        int r8 = r11 & 7;
        if (r8 != 0) goto L9;
        return;
    L9:
        int bitsLeft = r9[r3];
        int to5 = 255 >> r8;
        r9[r3] = (byte) (bitsLeft & to5);
        int to6 = this.A01;
        if ((to6 + r8) <= 8) goto L12;
        byte r12 = r9[r3];
        byte[] r13 = this.A00;
        int bitsLeft2 = this.A03;
        int to7 = bitsLeft2 + 1;
        this.A03 = to7;
        int bitsLeft3 = r13[bitsLeft2] & 255;
        int to8 = this.A01;
        r9[r3] = (byte) (r12 | (bitsLeft3 << to8));
        int to9 = this.A01;
        this.A01 = to9 - 8;
    L12:
        int to10 = this.A01;
        this.A01 = to10 + r8;
        byte[] r14 = this.A00;
        int to11 = this.A03;
        int r15 = 255 & r14[to11];
        int to12 = this.A01;
        int r16 = r15 >> (8 - to12);
        int bitsLeft4 = r9[r3];
        int to13 = 8 - r8;
        int to14 = (byte) (r16 << to13);
        r9[r3] = (byte) (bitsLeft4 | to14);
        int to15 = this.A01;
        if (to15 != 8) goto L15;
        this.A01 = 0;
        int to16 = this.A03;
        this.A03 = to16 + 1;
    L15:
        A00();
    }

    public final void A0G(byte[] r5, int r6, int r7) {
        if (this.A01 != 0) goto L9;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        System.arraycopy(this.A00, this.A03, r5, r6, r7);
        int r4 = this.A03 + r7;
        if (A04[3].charAt(16) != 'k') goto L8;
        A04[7] = "YNzhZr5BwzwXOMmsuEZqMlLYdAQhAUBX";
        this.A03 = r4;
        A00();
        return;
    L8:
        throw new RuntimeException();
    L9:
        r3 = false;
        goto L5
    }

    public final boolean A0H() {
        if ((this.A00[this.A03] & (128 >> this.A01)) == 0) goto L7;
        boolean returnValue = true;
    L5:
        A07();
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }
}
