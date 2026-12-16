package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC1901hv extends Enum<EnumC1901hv> {
    public static byte[] A01;
    public static final C1905hz A02 = null;
    public static final /* synthetic */ InterfaceC05640p A03 = null;
    public static final /* synthetic */ EnumC1901hv[] A04 = null;
    public static final EnumC1901hv A05 = null;
    public static final EnumC1901hv A06 = null;
    public static final EnumC1901hv A07 = null;
    public final String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 32);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static InterfaceC05640p<EnumC1901hv> A02() {
        return A03;
    }

    public static void A03() {
        A01 = new byte[]{116, 114, -125, -128, -122, -124, 118, 125, -124, -64, -56, -65, -57, -68, -46, -68, -64, -76, -70, -72, -57, -67, -62, -69, -64, -71, -45, -67, -63, -75, -69, -71, -2, -4, 13, 10, 16, 14, 0, 7, 14, -88, -80, -89, -81, -92, -102, -92, -88, -100, -94, -96, -18, -28, -23, -30, -25, -32, -38, -28, -24, -36, -30, -32};
    }

    public static final /* synthetic */ EnumC1901hv[] A04() {
        return new EnumC1901hv[]{A07, A06, A05};
    }

    public static EnumC1901hv valueOf(String r3) {
        return (EnumC1901hv) Enum.valueOf(EnumC1901hv.class, r3);
    }

    public static EnumC1901hv[] values() {
        return (EnumC1901hv[]) A04.clone();
    }

    static {
        A03();
        String r3 = A01(52, 12, 91);
        A07 = new EnumC1901hv(A01(20, 12, 84), 0, r3);
        String r4 = A01(41, 11, 27);
        A06 = new EnumC1901hv(A01(9, 11, 83), 1, r4);
        String r5 = A01(32, 9, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        A05 = new EnumC1901hv(A01(0, 9, 17), 2, r5);
        A04 = A04();
        A03 = C1p.A01(A04);
        A02 = new C1905hz(null);
    }

    public EnumC1901hv(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    @JvmStatic
    public static final EnumC1901hv A00(String r3) {
        return A02.A02(r3);
    }

    public final String A05() {
        return this.A00;
    }
}
