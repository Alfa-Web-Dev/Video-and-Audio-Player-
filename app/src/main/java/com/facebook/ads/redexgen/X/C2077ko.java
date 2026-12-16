package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2077ko {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06 = null;
    public final C2078kp A00;
    public final C2079kq A01;
    public final C0951Hb A02;
    public final InterfaceC1394Ze A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{46, 56, 19, 41, 52, 56, 62, 45, 63};
    }

    static {
        A01();
        A06 = C2077ko.class.getSimpleName();
    }

    public C2077ko(C0951Hb r3, AG r4, C2078kp r5, C2079kq r6) {
        this.A02 = r3;
        this.A03 = r4.A63(EnumC1393Zd.A06);
        this.A00 = r5;
        this.A01 = r6;
        this.A03.A4R(new C0960Hk(this));
        A02();
    }

    private synchronized void A02() {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (AbstractC2313oi.A02(this) == false) goto L29;
        monitor-exit(this);
        return;
    L29:
    L22:
        th = move-exception;
        AbstractC2313oi.A00(th, this);     // Catch: Throwable -> L26
        return;
    L9:
        if (this.A03.ABM() == true) goto L13;
        this.A02.A05().AB6();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L13:
        String btExtras = this.A03.A8J().optString(A00(0, 9, 62));     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(btExtras) == true) goto L20;
        this.A00.A04(this.A02, btExtras);     // Catch: Throwable -> L22
        if (A04 == true) goto L18;
    L19:
        A04 = true;     // Catch: Throwable -> L22
        this.A01.A07();     // Catch: Throwable -> L22
        goto L20
    L18:
        if (C2205mv.A0h(this.A02) == true) goto L19;
    L20:
        monitor-exit(this);
    }

    public static /* synthetic */ void A03(C2077ko r3) {
        r3.A02();
    }
}
