package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1079Mf implements NL {
    public static byte[] A0A;
    public static String[] A0B;
    public long A00;
    public long A01;
    public long A02;
    public NX A03;
    public C1698ea A04;
    public File A05;
    public OutputStream A06;
    public final int A07;
    public final long A08;
    public final InterfaceC1673eB A09;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 79);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0A = new byte[]{84, 118, 116, 127, 114, 83, 118, 99, 118, 68, 126, 121, 124, 29, 9, 26, 28, 22, 30, 21, 15, 40, 18, 1, 30, 91, 18, 8, 91, 25, 30, 23, 20, 12, 91, 15, 19, 30, 91, 22, 18, 21, 18, 22, 14, 22, 91, 9, 30, 24, 20, 22, 22, 30, 21, 31, 30, 31, 91, 13, 26, 23, 14, 30, 91, 20, 29, 91, 73, 75, 66, 76, 74, 78, 73, 85, 91, 47, 19, 18, 8, 91, 22, 26, 2, 91, 24, 26, 14, 8, 30, 91, 11, 20, 20, 9, 91, 24, 26, 24, 19, 30, 91, 11, 30, 9, 29, 20, 9, 22, 26, 21, 24, 30, 85, 56, 44, 63, 57, 51, 59, 48, 42, 13, 55, 36, 59, 126, 51, 43, 45, 42, 126, 60, 59, 126, 46, 49, 45, 55, 42, 55, 40, 59, 126, 49, 44, 126, 29, 112, 18, 27, 16, 25, 10, 22, 1, 11, 16, 13, 27, 10, 112};
    }

    static {
        A0B = new String[]{"S3jBe1AnZBAO9fFmqljDrlTiATLd8G7i", "MQ", "TqvHnjyZJZAcHPLwr0XJZBn9OAh7guXr", "kb9niUSg8dUZGiZsU6x6EESMYNcSyAwI", "oNm80KsUFWfPFhTFWMw4FT7xcvpVHBPL", "aXJxY4MD20XbghYIcDsXFSRJsdR3dh3z", "Q1NYpkVyW3f3SUk8jVMG66U91TM", "WIJCLWmxdgAqe4fG4lyzxlu1vsJDVOH"};
        A02();
    }

    public C1079Mf(InterfaceC1673eB r7, long r8, int r10) {
        if (r8 <= 0) goto L5;
    L6:
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A0A(r3, A00(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 48, 17));
        if (r8 != (-1)) goto L10;
    L12:
        this.A09 = (InterfaceC1673eB) AbstractC1062Ln.A01(r7);
        if (r8 != (-1)) goto L15;
        r8 = Long.MAX_VALUE;
    L15:
        this.A08 = r8;
        this.A07 = r10;
        return;
    L10:
        if (r8 >= 2097152) goto L12;
        MV.A07(A00(0, 13, 88), A00(13, 102, 52));
        goto L12
    L5:
        if (r8 == (-1)) goto L6;
        r3 = false;
        goto L7
    }

    private void A01() throws IOException {
        if (this.A06 != null) goto L22;
        return;
    L22:
        this.A06.flush();     // Catch: Throwable -> L16
        N1.A10(this.A06);
        this.A06 = null;
        File r3 = this.A05;
        String[] r4 = A0B;
        String r5 = r4[3];
        String r6 = r4[2];
        if (r5.charAt(19) == r6.charAt(19)) goto L15;
        A0B[4] = "F0yakpM0e0s31RuZIqZK9Sed4G4tdyDQ";
        File r7 = (File) N1.A0f(r3);
        this.A05 = null;
        if (1 == 0) goto L13;
        this.A09.A5e(r7, this.A02);
        return;
    L13:
        r7.delete();
        return;
    L15:
        throw new RuntimeException();
    L16:
        th = move-exception;
        N1.A10(this.A06);
        this.A06 = null;
        File fileToCommit = (File) N1.A0f(this.A05);
        this.A05 = null;
        if (0 == 0) goto L21;
        this.A09.A5e(fileToCommit, this.A02);
    L20:
        throw th;
    L21:
        fileToCommit.delete();
        goto L20
    }

    private void A03(NX r9) throws IOException {
        long r6 = -1;
        if (r9.A03 != (-1)) goto L16;
    L4:
        this.A05 = this.A09.ALS((String) N1.A0f(r9.A08), r9.A04 + this.A00, r6);
        FileOutputStream r3 = new FileOutputStream(this.A05);
        if (this.A07 > 0) goto L7;
        this.A06 = r3;
    L11:
        if (A0B[7].length() != 31) goto L13;
        A0B[1] = "DINaTunZsBLfasiAvgsJ0K8yL";
        this.A02 = 0;
        return;
    L13:
        throw new RuntimeException();
    L7:
        if (this.A04 != null) goto L14;
        this.A04 = new C1698ea(r3, this.A07);
    L9:
        this.A06 = this.A04;
        goto L11
    L14:
        this.A04.A00(r3);
        goto L9
    L16:
        r6 = Math.min(r9.A03 - this.A00, this.A01);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.NL
    public final void AHy(NX r6) throws C1081Mh {
        AbstractC1062Ln.A01(r6.A08);
        if (r6.A03 == (-1)) goto L5;
    L15:
        this.A03 = r6;
        if (r6.A06(4) == false) goto L19;
        long r3 = this.A08;
    L18:
        this.A01 = r3;
        this.A00 = 0;
        A03(r6);     // Catch: IOException -> L21
        return;
    L21:
        e = move-exception;
        throw new C1081Mh(e);
    L19:
        r3 = Long.MAX_VALUE;
        goto L18
    L5:
        if (A0B[6].length() != 27) goto L7;
        String[] r4 = A0B;
        r4[3] = "P5KXrHTHI80nGw08HICucI37BAioyNmr";
        r4[2] = "iCjsqaFtiCagOHwORRVVrWaHLSIsJK3H";
        if (r6.A06(2) == false) goto L15;
        if (A0B[7].length() != 31) goto L7;
        A0B[4] = "jhmCfWfHkRUhpQgY0M3snOIXb3CQqWEE";
        this.A03 = null;
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.NL
    public final void close() throws C1081Mh {
        if (this.A03 != null) goto L10;
        return;
    L10:
        A01();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new C1081Mh(e);
    }

    @Override // com.facebook.ads.redexgen.X.NL
    public final void write(byte[] r9, int r10, int r11) throws C1081Mh {
        NX r7 = this.A03;
        if (r7 != null) goto L5;
        return;
    L5:
        int r6 = 0;
    L6:
        if (r6 >= r11) goto L14;
        if (this.A02 != this.A01) goto L10;
        A01();     // Catch: IOException -> L11
        A03(r7);     // Catch: IOException -> L11
    L10:
        int r4 = (int) Math.min(r11 - r6, this.A01 - this.A02);     // Catch: IOException -> L11
        ((OutputStream) N1.A0f(this.A06)).write(r9, r10 + r6, r4);     // Catch: IOException -> L11
        r6 = r6 + r4;     // Catch: IOException -> L11
        this.A02 += (long) r4;     // Catch: IOException -> L11
        this.A00 += (long) r4;     // Catch: IOException -> L11
    L11:
        e = move-exception;
        throw new C1081Mh(e);
    }
}
