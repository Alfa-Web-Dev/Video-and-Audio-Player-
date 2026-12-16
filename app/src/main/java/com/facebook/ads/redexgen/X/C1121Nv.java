package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1121Nv implements InterfaceC1604d3 {
    public static byte[] A0C;
    public static String[] A0D;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public C1092Ms A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C1083Mj A0A;
    public final InterfaceC1582ch A0B;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0C, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 16);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0C = new byte[]{105, -74, -72, -69, -82, 105, -85, -62, -67, -82, -68, -51, -10, -4, -11, -21, -89, -11, -20, -18, -24, -5, -16, -3, -20, -89, -9, -24, -22, -14, -20, -5, -89, -9, -24, 0, -13, -10, -24, -21, -89, -6, -16, 1, -20, -63, -89, 103, 124, -118, 105, 124, 120, 123, 124, -119, 114, -117, -126, -107, -115, -126, -128, -111, -126, -127, 61, -112, -111, 126, -113, -111, 61, -128, -116, -127, -126, 61, -115, -113, -126, -125, -122, -107, 87, 61, 111, -120, 127, -110, -118, 127, 125, -114, 127, 126, 58, -115, -114, 123, -116, -114, 58, -125, -120, 126, -125, 125, 123, -114, -119, -116, 58, -116, 127, 123, 126, -125, -120, -127, 58, 127, -110, -114, 127, -120, 126, 127, 126, 58, -126, 127, 123, 126, 127, -116, -74, -49, -58, -39, -47, -58, -60, -43, -58, -59, -127, -44, -43, -62, -45, -43, -127, -54, -49, -59, -54, -60, -62, -43, -48, -45, -101, -127, -58, -39, -47, -58, -60, -43, -58, -59, -127};
    }

    static {
        A0D = new String[]{"s1OLgDpLhwU6S3ev2LG7370P1S1hgRKL", "ZlUa", "q8uvNR0LmWicI4Royxvt1Zty1bBi2yMt", "lN3rpYNXmWWD132XUlN2ThtdYynBh6B0", "DemfNCPv02gD7OuapGlPMaBjpYQUBs9I", "lBsGkgfsHAkvf0DthDZ1e", "lPkycUi8aQ8EQdlpq3OxMzwckgLEoe", "P0z8XJzQz6G5COmoNubq0j8sI0uUWshp"};
        A02();
    }

    public C1121Nv(InterfaceC1582ch r3) {
        this.A0B = r3;
        this.A0A = new C1083Mj(new byte[10]);
        this.A03 = 0;
    }

    @RequiresNonNull
    private void A01() {
        this.A0A.A08(0);
        this.A04 = -9223372036854775807L;
        if (this.A08 == false) goto L11;
        this.A0A.A09(4);
        long r3 = ((long) this.A0A.A04(3)) << 30;
        this.A0A.A09(1);
        long pts = this.A0A.A04(15) << 15;
        long r4 = r3 | pts;
        this.A0A.A09(1);
        long pts2 = this.A0A.A04(15);
        long r5 = r4 | pts2;
        this.A0A.A09(1);
        if (this.A09 == false) goto L7;
    L9:
        this.A04 = this.A05.A06(r5);
        return;
    L7:
        if (this.A07 == false) goto L9;
        this.A0A.A09(4);
        long pts3 = this.A0A.A04(3);
        this.A0A.A09(1);
        long pts4 = (pts3 << 30) | ((long) (this.A0A.A04(15) << 15));
        this.A0A.A09(1);
        long pts5 = pts4 | ((long) this.A0A.A04(15));
        this.A0A.A09(1);
        this.A05.A06(pts5);
        this.A09 = true;
        goto L9
    }

    private void A03(int r3) {
        this.A03 = r3;
        this.A00 = 0;
    }

    private boolean A04() {
        this.A0A.A08(0);
        int r8 = this.A0A.A04(24);
        String r6 = A00(47, 9, 7);
        if (r8 == 1) goto L6;
        MV.A07(r6, A00(56, 30, 13) + r8);
        this.A02 = -1;
        return false;
    L6:
        this.A0A.A09(8);
        int r3 = this.A0A.A04(16);
        this.A0A.A09(5);
        this.A06 = this.A0A.A0H();
        this.A0A.A09(2);
        this.A08 = this.A0A.A0H();
        this.A07 = this.A0A.A0H();
        this.A0A.A09(6);
        int startCodePrefix = this.A0A.A04(8);
        this.A01 = startCodePrefix;
        if (r3 != 0) goto L10;
        this.A02 = -1;
    L9:
        return true;
    L10:
        int startCodePrefix2 = r3 + 6;
        int packetLength = startCodePrefix2 - 9;
        int startCodePrefix3 = this.A01;
        this.A02 = packetLength - startCodePrefix3;
        int startCodePrefix4 = this.A02;
        if (startCodePrefix4 >= 0) goto L9;
        StringBuilder r4 = new StringBuilder().append(A00(11, 36, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        int startCodePrefix5 = this.A02;
        MV.A07(r6, r4.append(startCodePrefix5).toString());
        this.A02 = -1;
        goto L9
    }

    private boolean A05(C1084Mk r4, byte[] r5, int r6) {
        int r3 = Math.min(r4.A07(), r6 - this.A00);
        if (r3 > 0) goto L5;
        return true;
    L5:
        if (r5 != null) goto L11;
        r4.A0g(r3);
    L7:
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + r3;
        int bytesToRead2 = this.A00;
        if (bytesToRead2 != r6) goto L10;
        return true;
    L10:
        return false;
    L11:
        int bytesToRead3 = this.A00;
        r4.A0k(r5, bytesToRead3, r3);
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void A5k(C1084Mk r8, int r9) throws L9 {
        AbstractC1062Ln.A02(this.A05);
        if ((r9 & 1) == 0) goto L15;
        int r6 = this.A03;
        String r5 = A00(47, 9, 7);
        switch(r6) {
            case 0: goto L13;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L9;
            default: goto L7;
        };
    L12:
        MV.A07(r5, A00(86, 50, 10));
    L13:
        A03(1);
        goto L15
    L7:
        throw new IllegalStateException();
    L9:
        if (this.A02 == (-1)) goto L11;
        MV.A07(r5, A00(136, 37, 81) + this.A02 + A00(0, 11, 57));
    L11:
        this.A0B.AI3();
    L15:
        if (r8.A07() <= 0) goto L49;
        int r7 = 0;
        switch(this.A03) {
            case 0: goto L46;
            case 1: goto L41;
            case 2: goto L31;
            case 3: goto L20;
            default: goto L19;
        };
    L19:
        throw new IllegalStateException();
    L31:
        if (A05(r8, this.A0A.A00, Math.min(10, this.A01)) == false) goto L15;
        int r10 = this.A01;
        String[] r3 = A0D;
        String r4 = r3[7];
        String r11 = r3[0];
        int r12 = r4.charAt(13);
        int readLength = r11.charAt(13);
        if (r12 == readLength) goto L48;
        String[] r13 = A0D;
        r13[7] = "La2ywzQaUlSKJwW2oa92KpQQSNBVqlsm";
        r13[0] = "Lmwsgxnc2XnvTDKag3jwqZ0KvySkQZYo";
        if (A05(r8, null, r10) == false) goto L15;
        A01();
        if (this.A06 == false) goto L39;
        r7 = 4;
    L39:
        r9 = r9 | r7;
        this.A0B.AI4(this.A04, r9);
        A03(3);
        goto L15
    L48:
        throw new RuntimeException();
    L41:
        if (A05(r8, this.A0A.A00, 9) == false) goto L15;
        if (A04() == false) goto L45;
        r7 = 2;
    L45:
        A03(r7);
        goto L15
    L46:
        r8.A0g(r8.A07());
        goto L15
    L20:
        int r14 = r8.A07();
        int readLength2 = this.A02;
        if (readLength2 != (-1)) goto L29;
    L22:
        if (r7 <= 0) goto L24;
        r14 = r14 - r7;
        int readLength3 = r8.A09();
        r8.A0e(readLength3 + r14);
    L24:
        this.A0B.A5j(r8);
        int readLength4 = this.A02;
        if (readLength4 == (-1)) goto L15;
        int readLength5 = this.A02;
        this.A02 = readLength5 - r14;
        int readLength6 = this.A02;
        if (readLength6 != 0) goto L15;
        this.A0B.AI3();
        A03(1);
        goto L15
    L29:
        int readLength7 = this.A02;
        r7 = r14 - readLength7;
        goto L22
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void AAo(C1092Ms r3, InterfaceC1386Yw r4, C1603d2 r5) {
        this.A05 = r3;
        this.A0B.A6B(r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void AKO() {
        this.A03 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A0B.AKO();
    }
}
