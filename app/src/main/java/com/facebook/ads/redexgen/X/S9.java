package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class S9 implements LZ {
    public static String[] A0F;
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public long A04;
    public LX A05;
    public LX A06;
    public LX A07;
    public LX A08;
    public RM A09;
    public ByteBuffer A0A;
    public ByteBuffer A0B;
    public ShortBuffer A0C;
    public boolean A0D;
    public boolean A0E;

    static {
        A0F = new String[]{"dhS3EYKV", "ZkkY5XWjpO2rnywOvnQfCYWScHtgGtJO", "XcwM0lzTMpq3p6ymY", "r7nZn1oUqSfsnhbPbu2WD", "wNHOr", "BxeRJqP6XhEVpWkzyw3uNFzDy", "fbdBK7sycU7doRnSqGZcCfHncNuEGw", "vcClEFFqzd6zAeZQK"};
    }

    public S9() {
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        this.A07 = LX.A06;
        this.A08 = LX.A06;
        this.A05 = LX.A06;
        this.A06 = LX.A06;
        this.A0A = LZ.A00;
        this.A0C = this.A0A.asShortBuffer();
        this.A0B = LZ.A00;
        this.A02 = -1;
    }

    public final long A00(long r11) {
        if (this.A04 < 1024) goto L10;
        long r6 = this.A03 - ((long) ((RM) AbstractC1062Ln.A01(this.A09)).A0I());
        if (this.A06.A03 != this.A05.A03) goto L8;
        long processedInputBytes = N1.A0U(r11, r6, this.A04);
        return processedInputBytes;
    L8:
        long processedInputBytes2 = this.A06.A03;
        long r7 = r6 * processedInputBytes2;
        long r8 = this.A04;
        long processedInputBytes3 = this.A05.A03;
        return N1.A0U(r11, r7, r8 * processedInputBytes3);
    L10:
        return (long) (((double) this.A01) * r11);
    }

    public final void A01(float r3) {
        if (this.A00 == r3) goto L6;
        this.A00 = r3;
        this.A0E = true;
        return;
    }

    public final void A02(float r3) {
        if (this.A01 == r3) goto L6;
        this.A01 = r3;
        this.A0E = true;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final LX A5g(LX r5) throws LY {
        if (r5.A02 != 2) goto L11;
        if (this.A02 != (-1)) goto L9;
        int r3 = r5.A03;
    L7:
        this.A07 = r5;
        this.A08 = new LX(r3, r5.A01, 2);
        this.A0E = true;
        return this.A08;
    L9:
        r3 = this.A02;
        goto L7
    L11:
        throw new LY(r5);
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final ByteBuffer A9G() {
        RM r3 = this.A09;
        if (r3 == null) goto L12;
        int r4 = r3.A0H();
        if (r4 <= 0) goto L12;
        if (this.A0A.capacity() >= r4) goto L16;
        this.A0A = ByteBuffer.allocateDirect(r4).order(ByteOrder.nativeOrder());
        String[] r5 = A0F;
        String r6 = r5[4];
        String r7 = r5[3];
        int outputSize = r6.length();
        if (outputSize == r7.length()) goto L20;
        A0F[6] = "dGp8WEdlV5CJICa8jyuboIHhKMygSb";
        this.A0C = this.A0A.asShortBuffer();
    L11:
        r3.A0L(this.A0C);
        this.A04 += (long) r4;
        this.A0A.limit(r4);
        this.A0B = this.A0A;
        goto L12
    L20:
        throw new RuntimeException();
    L16:
        this.A0A.clear();
        this.A0C.clear();
    L12:
        ByteBuffer r8 = this.A0B;
        ByteBuffer r9 = LZ.A00;
        String[] r10 = A0F;
        if (r10[0].length() == r10[5].length()) goto L17;
        String[] r11 = A0F;
        r11[2] = "EwZnRW8jwNgGiOEeq";
        r11[7] = "QFYMmx3pjGehFge66";
        this.A0B = r9;
        return r8;
    L17:
        this.A0B = r9;
        return r8;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final boolean AB3() {
        if (this.A08.A03 != (-1)) goto L5;
    L12:
        return false;
    L5:
        if (Math.abs(this.A01 - 1.0f) < 1.0E-4f) goto L7;
    L10:
        return true;
    L7:
        if (Math.abs(this.A00 - 1.0f) >= 1.0E-4f) goto L10;
        if (this.A08.A03 == this.A07.A03) goto L12;
        goto L10
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final boolean AB7() {
        if (this.A0D == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A09 != null) goto L7;
    L8:
        return true;
    L7:
        if (this.A09.A0H() != 0) goto L10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIU() {
        if (this.A09 == null) goto L5;
        this.A09.A0K();
    L5:
        this.A0D = true;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIV(ByteBuffer r8) {
        if (r8.hasRemaining() == true) goto L5;
        return;
    L5:
        Object r6 = AbstractC1062Ln.A01(this.A09);
        String[] r3 = A0F;
        if (r3[2].length() != r3[7].length()) goto L8;
        String[] r4 = A0F;
        r4[0] = "Xkk0f5fX";
        r4[5] = "TqJqqQyzPne5TkQERIStxTko6";
        ShortBuffer r5 = r8.asShortBuffer();
        int r7 = r8.remaining();
        this.A03 += (long) r7;
        ((RM) r6).A0M(r5);
        r8.position(r8.position() + r7);
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void flush() {
        if (AB3() == false) goto L7;
        this.A05 = this.A07;
        this.A06 = this.A08;
        if (this.A0E == false) goto L10;
        this.A09 = new RM(this.A05.A03, this.A05.A01, this.A01, this.A00, this.A06.A03);
        goto L7
    L10:
        if (this.A09 == null) goto L7;
        this.A09.A0J();
    L7:
        this.A0B = LZ.A00;
        this.A03 = 0;
        this.A04 = 0;
        this.A0D = false;
    }
}
