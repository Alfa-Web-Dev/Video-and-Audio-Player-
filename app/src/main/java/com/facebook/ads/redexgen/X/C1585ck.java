package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1585ck {
    public static byte[] A05;
    public static String[] A06;
    public static final byte[] A07 = null;
    public int A00;
    public int A01;
    public byte[] A02;
    public int A03;
    public boolean A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SOCKS_CONNECTION_HOST_UNREACHABLE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{47, 25, 29, 26, 57, 76, 72, 75, 76, 89, -47, -22, -31, -12, -20, -31, -33, -16, -31, -32, -100, -17, -16, -35, -18, -16, -100, -33, -21, -32, -31, -100, -14, -35, -24, -15, -31};
    }

    static {
        A06 = new String[]{"", "Ztslnazxor8je3yQ", "LrjEQgLfXaVfUrfJ3FsNA", "g0PlC4cClPaJK", "gqtai4aqees8ko4uRasZLq", "cwDsCyJmQ2vNzOgiixEsI2pICzxZGVFY", "eA3BPdFTk5Npb5ccD3G94", ""};
        A01();
        A07 = new byte[]{0, 0, 1};
    }

    public C1585ck(int r3) {
        this.A02 = new byte[r3];
    }

    public final void A02() {
        this.A04 = false;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A03(byte[] r5, int r6, int r7) {
        if (this.A04 == true) goto L5;
        return;
    L5:
        int r8 = r7 - r6;
        int r3 = this.A02.length;
        int readLength = this.A00;
        if (r3 >= (readLength + r8)) goto L8;
        byte[] r4 = this.A02;
        int readLength2 = this.A00;
        this.A02 = Arrays.copyOf(r4, (readLength2 + r8) * 2);
    L8:
        byte[] r9 = this.A02;
        int readLength3 = this.A00;
        System.arraycopy(r5, r6, r9, readLength3, r8);
        int r10 = this.A00;
        if (A06[4].length() == 11) goto L13;
        String[] r11 = A06;
        r11[2] = "w1mJkV58ydwmQGDuAB0J9";
        r11[3] = "C0zHqlOqkd4hB";
        this.A00 = r10 + r8;
        return;
    L13:
        throw new RuntimeException();
    }

    public final boolean A04(int r8, int r9) {
        int r6 = this.A03;
        String r4 = A00(10, 27, 3);
        String r3 = A00(0, 10, 110);
        switch(r6) {
            case 0: goto L23;
            case 1: goto L19;
            case 2: goto L16;
            case 3: goto L7;
            case 4: goto L11;
            default: goto L5;
        };
    L19:
        if (r8 == 181) goto L21;
        MV.A07(r3, r4);
        A02();
    L25:
        A03(A07, 0, A07.length);
        return false;
    L21:
        this.A03 = 2;
        goto L25
    L5:
        throw new IllegalStateException();
    L7:
        if ((r8 & 240) == 32) goto L9;
        MV.A07(r3, r4);
        A02();
        goto L25
    L9:
        this.A01 = this.A00;
        this.A03 = 4;
        goto L25
    L11:
        if (r8 == 179) goto L13;
        if (r8 != 181) goto L25;
    L13:
        this.A00 -= r9;
        this.A04 = false;
        return true;
    L16:
        if (r8 <= 31) goto L18;
        MV.A07(r3, r4);
        A02();
        goto L25
    L18:
        this.A03 = 3;
        goto L25
    L23:
        if (r8 != 176) goto L25;
        this.A03 = 1;
        this.A04 = true;
        goto L25
    }
}
