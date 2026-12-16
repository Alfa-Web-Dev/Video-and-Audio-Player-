package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC2307oc extends Enum<EnumC2307oc> {
    public static byte[] A00;
    public static String[] A01;
    public static final C2306ob A02 = null;
    public static final /* synthetic */ InterfaceC05640p A03 = null;
    public static final /* synthetic */ EnumC2307oc[] A04 = null;
    public static final EnumC2307oc A05 = null;
    public static final EnumC2307oc A06 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {72, 73, 74, 77, 89, 64, 88, 2, 15, 3, 13, 2, 30, 21, 12, 3, 18, 15, 14};
        String[] r4 = A01;
        String r5 = r4[6];
        String r6 = r4[4];
        if (r5.length() == r6.length()) goto L7;
        String[] r7 = A01;
        r7[0] = "dN8FoAuDr24ELo9qSnoC8B5JTkL20HEN";
        r7[3] = "YHQ0rUgJUPLUOpQpbOGpF0ByxGm2CRO5";
        A00 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    public static final /* synthetic */ EnumC2307oc[] A02() {
        String[] r3 = A01;
        if (r3[1].charAt(18) != r3[2].charAt(18)) goto L5;
        String[] r4 = A01;
        r4[0] = "vSmIYiL2i4R94AHhIaASjau9DqJRdTIt";
        r4[3] = "ugLcAnDs83RUnbpapSGq4HiPCMfpqcp8";
        return new EnumC2307oc[]{A05, A06};
    L5:
        throw new RuntimeException();
    }

    public static EnumC2307oc valueOf(String r3) {
        return (EnumC2307oc) Enum.valueOf(EnumC2307oc.class, r3);
    }

    public static EnumC2307oc[] values() {
        Object r3 = A04.clone();
        String[] r4 = A01;
        String r5 = r4[5];
        String r6 = r4[7];
        if (r5.charAt(12) == r6.charAt(12)) goto L7;
        String[] r7 = A01;
        r7[1] = "RaATeNT0Z2oMPEiJGdaJ39Cy7DHMpl7D";
        r7[2] = "Yy87Txsw0tUdDZLf0XaJ9I7PpXqD3WEv";
        return (EnumC2307oc[]) r3;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"OmjeWy8As8fgqm5pJTsevVOMoc4T7JgN", "Iy83URH4qag0055NEvaIf7WzknKwrfKt", "WMonQfgPDl0SEyykkIaVWd1q0buOsSnQ", "EwIddWkNCvWsaf5oGkWD9OBL6TrF0WJd", "5o2KY4BHqaWyFocNQSU1tqZi2a0STG", "xJqSHhTAy0Nda6OEryPxu7bdCfSF6cW9", "5KfENbw5", "WcRohfdVmiuV1GpL88bGHEOa5pelTVCR"};
        A01();
        A05 = new EnumC2307oc(A00(0, 7, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), 0);
        A06 = new EnumC2307oc(A00(7, 12, 58), 1);
        A04 = A02();
        A03 = C1p.A01(A04);
        A02 = new C2306ob(null);
    }

    public EnumC2307oc(String r3, int r4) {
        super(r3, r4);
    }
}
