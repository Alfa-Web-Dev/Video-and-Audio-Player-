package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2228nI extends Enum<EnumC2228nI> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC2228nI[] A03 = null;
    public static final EnumC2228nI A04 = null;
    public static final EnumC2228nI A05 = null;
    public final int A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) + NetError.ERR_BAD_SSL_CLIENT_AUTH_CERT;
        String[] r9 = A02;
        String r10 = r9[0];
        String r11 = r9[4];
        if (r10.charAt(4) != r11.charAt(4)) goto L8;
        A02[3] = "h3cU3OwhzzGY5RqiQjzUPbB5XZb13N8z";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{-62, -61, -60, -61, -48, -48, -61, -62, -7, -3, -3, -11, -12, -7, -15, 4, -11};
    }

    static {
        A02 = new String[]{"oiwcgQDD2Kh2jNi2Ca2cNMgwHOvPe1SO", "yCbh3JWABSPWXJzi8IqNfGSw4JUwRc1Z", "TDKikcySDZ1IILIigFVmatsXCwa", "mxQFgn0FH0MMkOxHpkkDQyVpPhA2Zhda", "dru3glT9ekJ0g4QSSusKvICYyzfTBGaa", "dAZiojPQaZCECwqg1LvdEmP9Ue6", "ejQSO991EpDhDVu4zMofsruN7P1", "5bejy9B"};
        A01();
        A05 = new EnumC2228nI(A00(8, 9, 59), 0, 0);
        A04 = new EnumC2228nI(A00(0, 8, 9), 1, 1);
        A03 = A02();
    }

    public EnumC2228nI(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC2228nI[] A02() {
        return new EnumC2228nI[]{A05, A04};
    }

    public static EnumC2228nI valueOf(String r3) {
        return (EnumC2228nI) Enum.valueOf(EnumC2228nI.class, r3);
    }

    public static EnumC2228nI[] values() {
        return (EnumC2228nI[]) A03.clone();
    }
}
