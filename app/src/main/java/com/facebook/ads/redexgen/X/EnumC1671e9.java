package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final enum EnumC1671e9 extends Enum<EnumC1671e9> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1671e9[] A01 = null;
    public static final EnumC1671e9 A02 = null;
    public static final EnumC1671e9 A03 = null;
    public static final EnumC1671e9 A04 = null;
    public static final EnumC1671e9 A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 29);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{35, 36, 35, 62, 53, 57, 47, 45, 39, 47, 36, 62, 46, 50, 63, 39, 60, 63, 61, 53, 26, 24, 15, 12, 15, 30, 9, 2, 49, 42, 47, 42, 43, 51, 42};
    }

    static {
        A01();
        A04 = new EnumC1671e9(A00(20, 8, 87), 0);
        A03 = new EnumC1671e9(A00(12, 8, 99), 1);
        A05 = new EnumC1671e9(A00(28, 7, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), 2);
        A02 = new EnumC1671e9(A00(0, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 3);
        A01 = A02();
    }

    public EnumC1671e9(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1671e9[] A02() {
        return new EnumC1671e9[]{A04, A03, A05, A02};
    }

    public static EnumC1671e9 valueOf(String r3) {
        return (EnumC1671e9) Enum.valueOf(EnumC1671e9.class, r3);
    }

    public static EnumC1671e9[] values() {
        return (EnumC1671e9[]) A01.clone();
    }
}
