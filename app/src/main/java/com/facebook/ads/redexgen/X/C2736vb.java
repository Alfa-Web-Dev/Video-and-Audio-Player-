package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2736vb {
    public static byte[] A07;
    public static final int A08 = 0;
    public static final C2732vX A09 = null;
    public AbstractC0990Io A00;
    public JF A01;
    public JQ A02;
    public boolean A03;
    public final C0952Hc A04;
    public final InterfaceC2735va A05;
    public final EJ A06;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A07 = new byte[]{9, 12, 43, 7, 6, 28, 13, 16, 28, 63, 26, 9, 24, 24, 13, 26, 63, 48, 58, 44, 49, 55, 58, 112, 55, 48, 42, 59, 48, 42, 112, 63, 61, 42, 55, 49, 48, 112, 8, 23, 27, 9, 62, 59, 33, 38, 55, 60, 55, 32, 14, 24, 9, 45, 28, 30, 22, 28, 26, 24, 85, 83, 83, 83, 84, 56, 63, 33};
    }

    static {
        A04();
        A09 = new C2732vX(null);
        A08 = 94532;
    }

    public C2736vb(C0952Hc r4, InterfaceC2735va r5) {
        C1g.A09(r4, A03(0, 16, 27));
        C1g.A09(r5, A03(42, 8, 33));
        this.A04 = r4;
        this.A05 = r5;
        this.A06 = new EJ(this);
    }

    public static final /* synthetic */ C0952Hc A00(C2736vb r3) {
        return r3.A04;
    }

    public static final /* synthetic */ InterfaceC2735va A01(C2736vb r3) {
        return r3.A05;
    }

    public static final /* synthetic */ EJ A02(C2736vb r3) {
        return r3.A06;
    }

    public static final /* synthetic */ void A05(C2736vb r3, AbstractC0990Io r4) {
        r3.A00 = r4;
    }

    public static final /* synthetic */ void A06(C2736vb r3, JQ r4) {
        r3.A02 = r4;
    }

    public static final /* synthetic */ void A07(C2736vb r3, boolean r4) {
        r3.A03 = r4;
    }

    public static final /* synthetic */ boolean A08(C2736vb r3) {
        return r3.A03;
    }

    public static final /* synthetic */ boolean A09(C2736vb r3, String r4, int r5, int r6) {
        return r3.A0A(r4, r5, r6);
    }

    private final boolean A0A(String r6, int r7, int r8) {
        J0 r4 = new J0(this.A02);
        r4.A09(true);
        if (r7 <= 0) goto L5;
        r4.A08(r7, 1);
    L5:
        if (r8 <= 0) goto L7;
        r4.A07(r8);
    L7:
        Uri r3 = AbstractC2354pP.A00(r6);
        if (r3 != null) goto L10;
        return false;
    L10:
        Activity r5 = this.A04.A0E();
        if (r5 != null) goto L14;
        return false;
    L14:
        return r4.A0A().A03(r5, r3);
    }

    public final void A0B() {
        JF r3 = this.A01;
        if (r3 != null) goto L8;
    L5:
        this.A01 = null;
        this.A00 = null;
        this.A02 = null;
        return;
    L8:
        this.A04.unbindService(r3);     // Catch: Exception -> L7
        goto L5
    }

    public final void A0C() {
        Activity r3 = this.A04.A0E();
        if (r3 != null) goto L5;
        return;
    L5:
        r3.finishActivity(94532);
    }

    public final boolean A0D(String r7, int r8, int r9) {
        C1g.A09(r7, A03(65, 3, 62));
        String r3 = AbstractC0990Io.A03(this.A04.getApplicationContext(), null);
        if (r3 != null) goto L5;
        return false;
    L5:
        Uri r4 = AbstractC2354pP.A00(r7);
        if (r4 != null) goto L8;
        return false;
    L8:
        Intent r5 = new Intent(A03(16, 26, 45), r4).setPackage(r3);
        String cctPackage = A03(50, 15, 14);
        C1g.A08(r5, cctPackage);
        if (r5.resolveActivity(this.A04.getApplicationContext().getPackageManager()) != null) goto L11;
        return false;
    L11:
        this.A01 = new EI(this, r7, r8, r9);
        C0952Hc r6 = this.A04;
        JF r10 = this.A01;
        C1g.A06(r10);
        if (AbstractC0990Io.A06(r6, r3, r10) == false) goto L14;
    L17:
        this.A04.A0F().A5R();
        return true;
    L14:
        if (A0A(r7, r8, r9) == true) goto L17;
        A0B();
        return false;
    }
}
