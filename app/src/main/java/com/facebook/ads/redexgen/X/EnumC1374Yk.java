package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1374Yk extends Enum<EnumC1374Yk> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1374Yk[] A03 = null;
    public static final EnumC1374Yk A04 = null;
    public static final EnumC1374Yk A05 = null;
    public String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 102);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{21, 23, 31, -34, 3, 11, -10, 1, -2, -7, -75, 8, -6, 7, 11, -6, 7, -75, 7, -6, 8, 5, 4, 3, 8, -6, -49, -75, -70, 8, -6, -13, -16, -13, -12, -4, -13, 29, 31, 39, 80, 73, 70, 73, 74, 82, 73};
    }

    static {
        A02 = new String[]{"kIaQKGqX2ZTqEjvfJkZOl1WwOBoH9uFY", "x", "Fa9eXDyIy4elyWfec912IKE0nqoR5HQV", "", "DfNaQJeOEpNPwVx", "9", "0vF5Kqqkw0y14nBhXHX4F0aBgr7OScbz", ""};
        A02();
        A04 = new EnumC1374Yk(A01(0, 3, 110), 0, A01(37, 3, 86));
        A05 = new EnumC1374Yk(A01(30, 7, 63), 1, A01(40, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        A03 = A03();
    }

    public EnumC1374Yk(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC1374Yk A00(String r6) {
        EnumC1374Yk[] r4 = values();
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        EnumC1374Yk r7 = r4[r5];
        if (r7.A00.equals(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new IllegalArgumentException(String.format(Locale.US, A01(3, 27, 47), new Object[]{r6}));
    }

    public static /* synthetic */ EnumC1374Yk[] A03() {
        return new EnumC1374Yk[]{A04, A05};
    }

    public static EnumC1374Yk valueOf(String r3) {
        return (EnumC1374Yk) Enum.valueOf(EnumC1374Yk.class, r3);
    }

    public static EnumC1374Yk[] values() {
        EnumC1374Yk[] r3 = (EnumC1374Yk[]) A03.clone();
        String[] r4 = A02;
        String r5 = r4[7];
        String r6 = r4[3];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A02;
        r7[7] = "";
        r7[3] = "";
        return r3;
    L5:
        throw new RuntimeException();
    }
}
