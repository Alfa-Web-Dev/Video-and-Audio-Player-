package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2340p9 implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C0952Hc A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{97, 122, 125, 98, 97, 99, 104, 99, 116, 111, 101};
    }

    public RunnableC2340p9(C0952Hc r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        C2129lg otsl = new C2129lg(A00(0, 4, 88));     // Catch: Throwable -> L8
        otsl.A05(1);     // Catch: Throwable -> L8
        otsl.A06(1);     // Catch: Throwable -> L8
        otsl.A0A(false);     // Catch: Throwable -> L8
        this.A00.A08().AC0(A00(4, 7, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), AbstractC2128lf.A1Y, otsl);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
