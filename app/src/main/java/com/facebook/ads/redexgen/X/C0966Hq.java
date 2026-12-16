package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0966Hq {
    public static byte[] A02;
    public static final String A03 = null;
    public final InterfaceC2057kT A00;
    public final C2088kz A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 112);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{50, 84, 71, 78, 81, 67, 70, 75, 80, 73, 2, 7, 70, 2, 67, 85, 85, 71, 86, 85, 58, 92, 79, 86, 89, 75, 78, 83, 88, 81, 10, 83, 87, 75, 81, 79, 36, 10, 15, 93, 35, 69, 56, 63, 66, 52, 55, 60, 65, 58, -13, 64, 52, 69, 62, 72, 67, 13, -13, -8, 70, 25, 59, 46, 53, 56, 42, 45, 50, 55, 48, -23, 63, 50, 45, 46, 56, 3, -23, -18, 60, -33, -82, -31, -31, -79, -78, -81, -81, -88, -35, -77, -82, -83, -88, -84, -84, -32, -76, -88, -36, -83, -36, -82, -88, -83, -36, -83, -36, -32, -83, -33, -35, -34, -34, -32, -81, 58, 60, 47, 48, 47, 62, 45, 50, 19, 12, 9, 12, 13, 21, 12};
    }

    static {
        A02();
        A03 = C0966Hq.class.getSimpleName();
    }

    public C0966Hq(InterfaceC2057kT r3, C0951Hb r4) {
        this.A00 = r3;
        this.A00.A4Q(new C0968Hs(this));
        this.A01 = new C2088kz(r4);
        A01();
    }

    private void A01() {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(0, 20, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), new Object[]{Integer.valueOf(this.A00.A7X().size())});
    L5:
        Iterator<InterfaceC2060kW> r3 = this.A00.A7X().iterator();
    L7:
        if (r3.hasNext() == false) goto L14;
        InterfaceC2060kW r4 = r3.next();
        switch(C2056kS.A00[r4.AA1().ordinal()]) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            default: goto L7;
        };
    L11:
        A05(r4.getUrl());
        goto L7
    L12:
        A06(r4.getUrl());
        goto L7
    L13:
        A04(r4.getUrl());
        goto L7
    L14:
        this.A01.A0X(new C0967Hr(this), new C2081ks(A00(81, 36, 11), A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 7, 46)));
    }

    public static /* synthetic */ void A03(C0966Hq r3) {
        r3.A01();
    }

    private void A04(String r11) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(20, 20, 122), new Object[]{r11});
    L5:
        C2086kx r4 = new C2086kx(r11, -1, -1, A00(81, 36, 11), A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 7, 46));
        r4.A02 = A00(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 8, 90);
        this.A01.A0c(r4);
    }

    private void A05(String r7) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(40, 21, 99), new Object[]{r7});
    L5:
        C2084kv r3 = new C2084kv(r7, A00(81, 36, 11), A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 7, 46));
        r3.A04 = true;
        r3.A02 = A00(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 8, 90);
        this.A01.A0Y(r3);
    }

    private void A06(String r7) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(61, 20, 89), new Object[]{r7});
    L5:
        C2084kv r3 = new C2084kv(r7, A00(81, 36, 11), A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 7, 46));
        r3.A04 = false;
        r3.A02 = A00(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 8, 90);
        this.A01.A0b(r3);
    }
}
