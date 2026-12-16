package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1593cs {
    public static byte[] A08;
    public static String[] A09;
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final C1084Mk A06;
    public final C1092Ms A07;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_PROXY_AUTH_UNSUPPORTED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        byte[] r3 = {-84, -98, -45, -15, -25, -20, -27, -98, -46, -57, -53, -61, -35, -45, -52, -47, -61, -46, -98, -25, -20, -15, -14, -29, -33, -30, -84, -8, 29, 37, 16, 27, 24, 19, -49, 19, 36, 33, 16, 35, 24, 30, 29, -23, -49, 31, 66, 19, 68, 65, 48, 67, 56, 62, 61, 33, 52, 48, 51, 52, 65};
        String[] r4 = A09;
        String r5 = r4[1];
        String r6 = r4[5];
        if (r5.charAt(3) == r6.charAt(3)) goto L7;
        String[] r7 = A09;
        r7[3] = "DLwszj";
        r7[7] = "AjzNR3";
        A08 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A09 = new String[]{"318O8OkEcwhZGEydYVMX7IT15UpUOVWZ", "bdtGgbIvGVOIYPmZlCs6XmXaS7PablCD", "tnFv1jIhrhZ9HkwC0TBjzwsOgBRshj", "LYbU15", "8HUfG1ritw5YDIF9Q4LV2kv", "xlXrPMjS10c7SuSb2A1BJ7epmT5pCUkr", "yT80UfFswE0Zj8DDW1z58VteBlRYjvZs", "hdJD79"};
        A09();
    }

    public C1593cs() {
        this.A07 = new C1092Ms(0);
        this.A01 = -9223372036854775807L;
        this.A02 = -9223372036854775807L;
        this.A00 = -9223372036854775807L;
        this.A06 = new C1084Mk();
    }

    private int A00(Q3 r3) {
        this.A06.A0i(N1.A07);
        this.A03 = true;
        r3.AK4();
        return 0;
    }

    private int A01(Q3 r9, ZH r10) throws IOException {
        int r7 = (int) Math.min(20000, r9.A90());
        if (r9.A9Q() == 0) goto L6;
        r10.A00 = 0;
        return 1;
    L6:
        this.A06.A0d(r7);
        r9.AK4();
        r9.AI7(this.A06.A0l(), 0, r7);
        this.A01 = A04(this.A06);
        this.A04 = true;
        return 0;
    }

    private int A02(Q3 r8, ZH r9) throws IOException {
        long r3 = r8.A90();
        int r6 = (int) Math.min(20000, r3);
        long r4 = r3 - ((long) r6);
        long searchStartPosition = r8.A9Q();
        if (searchStartPosition == r4) goto L6;
        r9.A00 = r4;
        return 1;
    L6:
        this.A06.A0d(r6);
        r8.AK4();
        r8.AI7(this.A06.A0l(), 0, r6);
        long inputLength = A05(this.A06);
        this.A02 = inputLength;
        this.A05 = true;
        return 0;
    }

    private int A03(byte[] r3, int r4) {
        return ((((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private long A04(C1084Mk r8) {
        int r6 = r8.A09();
        int r5 = r8.A0A();
    L3:
        int searchStartPosition = r5 - 3;
        if (r6 >= searchStartPosition) goto L11;
        int searchEndPosition = A03(r8.A0l(), r6);
        if (searchEndPosition != 442) goto L10;
        int searchStartPosition2 = r6 + 4;
        r8.A0f(searchStartPosition2);
        long r3 = A06(r8);
        if (r3 == (-9223372036854775807L)) goto L10;
        return r3;
    L10:
        r6 = r6 + 1;
        goto L3
    L11:
        return -9223372036854775807L;
    }

    private long A05(C1084Mk r8) {
        int r6 = r8.A09();
        int searchStartPosition = r8.A0A();
        int nextStartCode = searchStartPosition - 4;
    L4:
        if (nextStartCode < r6) goto L11;
        int searchEndPosition = A03(r8.A0l(), nextStartCode);
        if (searchEndPosition != 442) goto L10;
        int searchStartPosition2 = nextStartCode + 4;
        r8.A0f(searchStartPosition2);
        long r3 = A06(r8);
        if (r3 == (-9223372036854775807L)) goto L10;
        return r3;
    L10:
        nextStartCode = nextStartCode - 1;
        goto L4
    L11:
        return -9223372036854775807L;
    }

    public static long A06(C1084Mk r6) {
        int r5 = r6.A09();
        if (r6.A07() >= 9) goto L5;
        return -9223372036854775807L;
    L5:
        byte[] r3 = new byte[9];
        int originalPosition = r3.length;
        r6.A0k(r3, 0, originalPosition);
        r6.A0f(r5);
        if (A0A(r3) == true) goto L9;
        return -9223372036854775807L;
    L9:
        return A07(r3);
    }

    public static long A07(byte[] r13) {
        return ((((((((((long) r13[0]) & 56) >> 3) << 30) | ((((long) r13[0]) & 3) << 28)) | ((((long) r13[1]) & 255) << 20)) | (((((long) r13[2]) & 248) >> 3) << 15)) | ((((long) r13[2]) & 3) << 13)) | ((((long) r13[3]) & 255) << 5)) | ((((long) r13[4]) & 248) >> 3);
    }

    public static boolean A0A(byte[] r6) {
        if ((r6[0] & 196) == 68) goto L6;
        return false;
    L6:
        if ((r6[2] & 4) == 4) goto L8;
        return false;
    L8:
        byte r3 = r6[4];
        String[] r4 = A09;
        String r5 = r4[3];
        String r7 = r4[7];
        if (r5.length() != r7.length()) goto L11;
        String[] r8 = A09;
        r8[1] = "PGFudarGjBhPKdFfGCQNmH1gfkOIF2Wv";
        r8[5] = "YThRviVdlqgLYpOaK5Vrg4WvujXAbIDz";
        if ((r3 & 4) == 4) goto L16;
        return false;
    L16:
        if ((r6[5] & 1) == 1) goto L18;
        return false;
    L18:
        byte r9 = r6[8];
        String[] r10 = A09;
        String r11 = r10[6];
        String r12 = r10[0];
        if (r11.charAt(31) == r12.charAt(31)) goto L24;
        String[] r13 = A09;
        r13[2] = "OCxNkKus7sjlW2PbHwhl4NWGFEZGkj";
        r13[4] = "wmhRg8BXm1kD2PULe28uKWU";
        if ((r9 & 3) != 3) goto L27;
    L22:
        return true;
    L27:
        return false;
    L24:
        String[] r14 = A09;
        r14[2] = "ZKZuVTrFMQzQSKzbkYcXRZILONO3Yo";
        r14[4] = "oFqMHW9R9Z0k7FyUHkDUl2m";
        if ((r9 & 2) == 2) goto L22;
        return false;
    L11:
        throw new RuntimeException();
    }

    public final int A0B(Q3 r8, ZH r9) throws IOException {
        if (this.A05 == true) goto L7;
        return A02(r8, r9);
    L7:
        if (this.A02 != (-9223372036854775807L)) goto L11;
        return A00(r8);
    L11:
        if (this.A04 == true) goto L19;
        int r3 = A01(r8, r9);
        String[] r4 = A09;
        if (r4[2].length() == r4[4].length()) goto L17;
        String[] r5 = A09;
        r5[6] = "maNgPKk0XZuyFxNIQ9xAU8YqB0hqOTQs";
        r5[0] = "NFow8jLkqtlvQbFKad3HEI4scV5GHa2R";
        return r3;
    L17:
        throw new RuntimeException();
    L19:
        if (this.A01 == (-9223372036854775807L)) goto L21;
        this.A00 = this.A07.A06(this.A02) - this.A07.A06(this.A01);
        if (this.A00 >= 0) goto L26;
        MV.A07(A08(45, 16, 92), A08(27, 18, 60) + this.A00 + A08(0, 27, 11));
        this.A00 = -9223372036854775807L;
    L26:
        return A00(r8);
    L21:
        return A00(r8);
    }

    public final long A0C() {
        return this.A00;
    }

    public final C1092Ms A0D() {
        return this.A07;
    }

    public final boolean A0E() {
        return this.A03;
    }
}
