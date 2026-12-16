package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum XR extends Enum<XR> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC05640p A01 = null;
    public static final /* synthetic */ XR[] A02 = null;
    public static final XR A03 = null;
    public static final XR A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{15, 17, 4, 0, 11, 11, 14, 2, 0, 19, 4, -1, -14, -5, -15, -14, -1, -14, -1};
    }

    public static final /* synthetic */ XR[] A02() {
        return new XR[]{A03, A04};
    }

    public static XR valueOf(String r3) {
        return (XR) Enum.valueOf(XR.class, r3);
    }

    public static XR[] values() {
        return (XR[]) A02.clone();
    }

    static {
        A01();
        A03 = new XR(A00(0, 11, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), 0);
        A04 = new XR(A00(11, 8, 99), 1);
        A02 = A02();
        A01 = C1p.A01(A02);
    }

    public XR(String r3, int r4) {
        super(r3, r4);
    }
}
