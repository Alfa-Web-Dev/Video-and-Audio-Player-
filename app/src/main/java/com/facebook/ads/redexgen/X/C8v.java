package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8v, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8v extends SE {
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public byte[] A07;
    public byte[] A08;
    public final long A09;
    public final long A0A;
    public final short A0B;

    static {
        A0C = new String[]{"diWF70wbb85f1y1G3pwDvAeYx7bFQkWf", "SQiKt6gB", "SwfUuh21OW5mJYm2325gf9kDbNWvzDVM", "nF8yYRS4sAypZN5UiMDrKU4fOn04Ri26", "cX1SXgB2oG7xU7lwCorhHjyTVnR4l8Ve", "gSc0h7rvpPXOLVC7y7mKlU9b0", "Fwh9bCn2xIdbKa8PaCuSHTCtggyvOijj", "Thz7"};
    }

    public C8v() {
        this(150000, 20000, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    public C8v(long r3, long r4, short r6) {
        if (r4 > r3) goto L7;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        this.A09 = r3;
        this.A0A = r4;
        this.A0B = r6;
        this.A07 = N1.A07;
        this.A08 = N1.A07;
        return;
    L7:
        r5 = false;
        goto L5
    }

    private int A00(long r5) {
        return (int) ((((long) this.A05.A03) * r5) / 1000000);
    }

    private int A01(ByteBuffer r5) {
        int r3 = r5.limit() - 2;
    L3:
        int i3 = r5.position();
        if (r3 < i3) goto L10;
        int i4 = r5.getShort(r3);
        int r4 = Math.abs(i4);
        int i5 = this.A0B;
        if (r4 > i5) goto L7;
        r3 = r3 - 2;
        goto L3
    L7:
        int r6 = this.A00;
        int i6 = this.A00;
        int r7 = r6 * (r3 / i6);
        int i7 = this.A00;
        return r7 + i7;
    L10:
        int r8 = r5.position();
        String[] r9 = A0C;
        if (r9[0].charAt(16) != r9[2].charAt(16)) goto L13;
        A0C[3] = "hvdBNGiD0AuV494kDX9Ptot0cNa6Bfvn";
        return r8;
    L13:
        throw new RuntimeException();
    }

    private int A02(ByteBuffer r7) {
        int r4 = r7.position();
    L3:
        int i3 = r7.limit();
        if (r4 >= i3) goto L18;
        int i4 = r7.getShort(r4);
        int r5 = Math.abs(i4);
        short r3 = this.A0B;
        String[] r6 = A0C;
        String r8 = r6[7];
        String r9 = r6[5];
        int r10 = r8.length();
        int i5 = r9.length();
        if (r10 == i5) goto L17;
        String[] r11 = A0C;
        r11[7] = "nwlb";
        r11[5] = "uS7KfhWegN24Ky1LCkVoFZkVs";
        if (r5 > r3) goto L9;
        r4 = r4 + 2;
        goto L3
    L9:
        int r12 = this.A00;
        int i6 = this.A00;
        int r13 = r12 * (r4 / i6);
        String[] r14 = A0C;
        String r15 = r14[7];
        String r16 = r14[5];
        int r17 = r15.length();
        int i7 = r16.length();
        if (r17 == i7) goto L14;
        A0C[3] = "t4kVH1WvsASfXFb99kWsNVyZw9EnatUJ";
        return r13;
    L14:
        String[] r18 = A0C;
        r18[4] = "JT9PNtUh6Dq5xmV9X3DNHeKl703pOb5Q";
        r18[6] = "aaYFiii986wxl2XcPgASH0RmhU32iqa9";
        return r13;
    L17:
        throw new RuntimeException();
    L18:
        int i8 = r7.limit();
        return i8;
    }

    private void A03(ByteBuffer r3) {
        int r4 = r3.remaining();
        A00(r4).put(r3).flip();
        if (r4 <= 0) goto L6;
        this.A06 = true;
        return;
    }

    private void A04(ByteBuffer r9) {
        int r6 = r9.limit();
        int maybeSilenceBufferRemaining = A02(r9);
        int limit = r9.position();
        int maybeSilenceInputSize = maybeSilenceBufferRemaining - limit;
        int noisePosition = this.A07.length;
        int limit2 = this.A01;
        int noisePosition2 = noisePosition - limit2;
        if (maybeSilenceBufferRemaining >= r6) goto L7;
        if (maybeSilenceInputSize >= noisePosition2) goto L7;
        byte[] r3 = this.A07;
        int limit3 = this.A01;
        A08(r3, limit3);
        this.A01 = 0;
        this.A03 = 0;
        return;
    L7:
        int maybeSilenceInputSize2 = Math.min(maybeSilenceInputSize, noisePosition2);
        int limit4 = r9.position();
        r9.limit(limit4 + maybeSilenceInputSize2);
        byte[] r4 = this.A07;
        int limit5 = this.A01;
        r9.get(r4, limit5, maybeSilenceInputSize2);
        int limit6 = this.A01;
        this.A01 = limit6 + maybeSilenceInputSize2;
        int noisePosition3 = this.A01;
        int limit7 = this.A07.length;
        if (noisePosition3 != limit7) goto L17;
        boolean r5 = this.A06;
        String[] r7 = A0C;
        String r8 = r7[4];
        String r10 = r7[6];
        int noisePosition4 = r8.charAt(20);
        int limit8 = r10.charAt(20);
        if (noisePosition4 != limit8) goto L12;
        String[] r11 = A0C;
        r11[0] = "XWBoTklimP7tvVAD35To6kwc9Ig1CWwc";
        r11[2] = "EMUU64nXAhKCRkmf3FS1h4tMrgtGE1z2";
        if (r5 == false) goto L18;
        byte[] r12 = this.A07;
        int limit9 = this.A02;
        A08(r12, limit9);
        long r13 = this.A04;
        int noisePosition5 = this.A01;
        int limit10 = this.A02;
        int noisePosition6 = noisePosition5 - (limit10 * 2);
        int limit11 = this.A00;
        this.A04 = r13 + ((long) (noisePosition6 / limit11));
    L16:
        byte[] r14 = this.A07;
        int limit12 = this.A01;
        A07(r9, r14, limit12);
        this.A01 = 0;
        this.A03 = 2;
        goto L17
    L18:
        long r15 = this.A04;
        String[] r16 = A0C;
        String r17 = r16[4];
        String r18 = r16[6];
        int noisePosition7 = r17.charAt(20);
        int limit13 = r18.charAt(20);
        if (noisePosition7 != limit13) goto L12;
        String[] r19 = A0C;
        r19[0] = "P4Fe3yLzU5WHc5773ON1EP6iF1pfPevB";
        r19[2] = "d3WP6bkO0tpdCXnk33OmiPqViT5NLzuJ";
        int noisePosition8 = this.A01;
        int limit14 = this.A02;
        int noisePosition9 = noisePosition8 - limit14;
        int limit15 = this.A00;
        this.A04 = r15 + ((long) (noisePosition9 / limit15));
    L12:
        throw new RuntimeException();
    L17:
        r9.limit(r6);
    }

    private void A05(ByteBuffer r4) {
        int r3 = r4.limit();
        int r5 = r4.position();
        int limit = this.A07.length;
        int limit2 = Math.min(r3, r5 + limit);
        r4.limit(limit2);
        int noiseLimit = A01(r4);
        int limit3 = r4.position();
        if (noiseLimit != limit3) goto L7;
        this.A03 = 1;
    L5:
        r4.limit(r3);
        return;
    L7:
        r4.limit(noiseLimit);
        A03(r4);
        goto L5
    }

    private void A06(ByteBuffer r7) {
        int r5 = r7.limit();
        int r4 = A02(r7);
        r7.limit(r4);
        long r3 = this.A04;
        int noisyPosition = r7.remaining();
        int limit = this.A00;
        this.A04 = r3 + ((long) (noisyPosition / limit));
        byte[] r6 = this.A08;
        int limit2 = this.A02;
        A07(r7, r6, limit2);
        if (r4 >= r5) goto L6;
        byte[] r8 = this.A08;
        int limit3 = this.A02;
        A08(r8, limit3);
        this.A03 = 0;
        r7.limit(r5);
        return;
    }

    private void A07(ByteBuffer r5, byte[] r6, int r7) {
        int r3 = Math.min(r5.remaining(), this.A02);
        int r4 = this.A02 - r3;
        System.arraycopy(r6, r7 - r4, this.A08, 0, r4);
        int fromInputSize = r5.limit();
        r5.position(fromInputSize - r3);
        r5.get(this.A08, r4, r3);
    }

    private void A08(byte[] r3, int r4) {
        A00(r4).put(r3, 0, r4).flip();
        if (r4 <= 0) goto L6;
        this.A06 = true;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final LX A09(LX r3) throws LY {
        if (r3.A02 != 2) goto L9;
        if (this.A05 == false) goto L10;
        return r3;
    L10:
        return LX.A06;
    L9:
        throw new LY(r3);
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final void A0A() {
        if (this.A05 == false) goto L14;
        this.A00 = this.A05.A00;
        long r3 = this.A09;
        if (A0C[3].charAt(9) != 'A') goto L7;
        String[] r4 = A0C;
        r4[0] = "SeTmjXBZLSN79jOL3ofgHHWOFAAvZkzY";
        r4[2] = "yosJok1L6RiKBynN38EU6Cw34qT0vvEB";
        int r5 = A00(r3) * this.A00;
        int maybeSilenceBufferSize = this.A07.length;
        if (maybeSilenceBufferSize == r5) goto L11;
        this.A07 = new byte[r5];
    L11:
        int r6 = A00(this.A0A);
        int maybeSilenceBufferSize2 = this.A00;
        this.A02 = r6 * maybeSilenceBufferSize2;
        int r7 = this.A08.length;
        int maybeSilenceBufferSize3 = this.A02;
        if (r7 == maybeSilenceBufferSize3) goto L14;
        int maybeSilenceBufferSize4 = this.A02;
        this.A08 = new byte[maybeSilenceBufferSize4];
        goto L14
    L7:
        throw new RuntimeException();
    L14:
        this.A03 = 0;
        this.A04 = 0;
        this.A01 = 0;
        String[] r8 = A0C;
        String r9 = r8[0];
        String r10 = r8[2];
        if (r9.charAt(16) != r10.charAt(16)) goto L17;
        String[] r11 = A0C;
        r11[0] = "BMCfr1fjRmwgWJUC33Tkofk1o3dkqRZM";
        r11[2] = "hWmJtjX7FPu6PGBU3442wAfIarunN4hb";
        this.A06 = false;
        return;
    L17:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final void A0B() {
        if (this.A01 <= 0) goto L10;
        byte[] r3 = this.A07;
        String[] r4 = A0C;
        if (r4[4].charAt(20) != r4[6].charAt(20)) goto L7;
        String[] r5 = A0C;
        r5[7] = "hjO3";
        r5[5] = "dfGQzOW9ytBf0Nb6F0zDQ7Nem";
        A08(r3, this.A01);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (this.A06 == true) goto L13;
        this.A04 += (long) (this.A02 / this.A00);
        return;
    }

    public final long A0C() {
        return this.A04;
    }

    public final void A0D(boolean r3) {
        this.A05 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.SE, com.facebook.ads.redexgen.X.LZ
    public final boolean AB3() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIV(ByteBuffer r3) {
    L3:
        if (r3.hasRemaining() == false) goto L13;
        if (A01() == true) goto L24;
        switch(this.A03) {
            case 0: goto L12;
            case 1: goto L11;
            case 2: goto L10;
            default: goto L9;
        };
    L9:
        throw new IllegalStateException();
    L11:
        A04(r3);
        goto L3
    L12:
        A05(r3);
        goto L3
    L10:
        A06(r3);
        goto L3
    L24:
        return;
    }
}
