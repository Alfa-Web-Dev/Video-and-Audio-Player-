package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1761fc extends Enum<EnumC1761fc> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1761fc[] A02 = null;
    public static final EnumC1761fc A03 = null;
    public static final EnumC1761fc A04 = null;
    public static final EnumC1761fc A05 = null;
    public final String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 32);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, 27, 1, 14, 12, 27, 29, 31, 29, 22, 27, 3, 1, 28, 11, 10, 12, 3, 1, 22, 16, 18, 16, 27, 22, 119, 101, 98, 118, 105, 101, 119, 127, 112, 114, 101, 99, 97, 99, 104, 101};
    }

    static {
        A02();
        String r3 = A01(27, 16, 0);
        A05 = new EnumC1761fc(r3, 0, r3);
        String r4 = A01(13, 14, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        A04 = new EnumC1761fc(r4, 1, r4);
        String r5 = A01(0, 13, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        A03 = new EnumC1761fc(r5, 2, r5);
        A02 = A03();
    }

    public EnumC1761fc(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC1761fc A00(String r5) {
        EnumC1761fc[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        EnumC1761fc r7 = r4[r6];
        if (r7.A00.equalsIgnoreCase(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return A03;
    }

    public static /* synthetic */ EnumC1761fc[] A03() {
        return new EnumC1761fc[]{A05, A04, A03};
    }

    public static EnumC1761fc valueOf(String r3) {
        return (EnumC1761fc) Enum.valueOf(EnumC1761fc.class, r3);
    }

    public static EnumC1761fc[] values() {
        return (EnumC1761fc[]) A02.clone();
    }
}
