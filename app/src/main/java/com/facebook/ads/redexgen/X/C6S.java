package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C6S extends FrameLayout implements InterfaceC0865Ds {
    public static byte[] A0A;
    public static String[] A0B;
    public C1518bf A00;
    public final int A01;
    public final AbstractC1043Ks A02;
    public final C0952Hc A03;
    public final InterfaceC2226nG A04;
    public final C2419qT A05;
    public final InterfaceC2762w1 A06;
    public final AnonymousClass30 A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0A = new byte[]{118, 84, 91, 18, 65, 21, 70, 65, 84, 71, 65, 21, 116, 64, 81, 92, 80, 91, 86, 80, 123, 80, 65, 66, 90, 71, 94, 116, 86, 65, 92, 67, 92, 65, 76, 27, 21, 120, 84, 94, 80, 21, 70, 64, 71, 80, 21, 65, 93, 84, 65, 21, 92, 65, 18, 70, 21, 92, 91, 21, 76, 90, 64, 71, 21, 116, 91, 81, 71, 90, 92, 81, 120, 84, 91, 92, 83, 80, 70, 65, 27, 77, 88, 89, 21, 83, 92, 89, 80, 27, 30, 26, 25, 45, 60, 49, 61, 54, 59, 61, 22, 61, 44, 47, 55, 42, 51, 54, 57, 8, 54, 52, 35, 62, 33, 62, 35, 46, 77, 66, 71, 77, 69, 113, 93, 65, 91, 92, 77, 75, 55, 56, 45, 48, 47, 60, 24, 61, 29, 56, 45, 56, 27, 44, 55, 61, 53, 60, 33, 39, 49, 38, 55, 56, 61, 55, 63, 22, 9, 5, 23, 52, 25, 16, 5};
    }

    static {
        A0B = new String[]{"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
        A02();
    }

    public C6S(C0952Hc r8, InterfaceC2226nG r9, InterfaceC2762w1 r10, AbstractC1043Ks r11, String r12, int r13, C2419qT r14) {
        super(r8);
        this.A03 = r8;
        this.A04 = r9;
        this.A02 = r11;
        this.A08 = r12;
        this.A06 = r10;
        this.A01 = r13;
        AnonymousClass30 preloadedDynamicWebViewController = C2D.A02(r11.A1r());
        if (preloadedDynamicWebViewController == null) goto L13;
        this.A07 = preloadedDynamicWebViewController;
        this.A09 = true;
    L5:
        if (r14 == null) goto L12;
        this.A05 = r14;
        this.A07.A0f(r14);
    L7:
        this.A07.A0i(new C0872Dz(this));
        this.A07.A0g(r10);
        EnumC2394q3.A04(this, EnumC2394q3.A0A);
        if (C2205mv.A1z(r8) == false) goto L10;
        r8.A0B().AMA(this.A07.A0Q(), r11.A37(), false, false, true);
    L10:
        A04();
        return;
    L12:
        this.A05 = this.A07.A0N();
        goto L7
    L13:
        this.A07 = new AnonymousClass30(this.A03, r11, r9, r13);
        C2D.A03(r11, this.A07);
        this.A09 = false;
        goto L5
    }

    public static /* synthetic */ InterfaceC2762w1 A00(C6S r3) {
        return r3.A06;
    }

    private final void A03() {
        this.A07.A0j(this);
        if (this.A09 == true) goto L7;
        this.A03.A0F().A6f();
        this.A07.A0a();
    L5:
        A08();
        return;
    L7:
        this.A03.A0F().A6g();
        String[] r3 = A0B;
        String r4 = r3[6];
        String r5 = r3[4];
        if (r4.length() != r5.length()) goto L10;
        String[] r6 = A0B;
        r6[6] = "EW3rEVX7vA8fzU";
        r6[4] = "ztAtYR2DvpL08d";
        if (this.A07.A0u() == false) goto L5;
        if (this.A01 == 4) goto L16;
        ALX();
        goto L5
    L16:
        if (this.A06 == null) goto L19;
        this.A06.AEo(this);
    L19:
        if (C2205mv.A1z(this.A03) == false) goto L5;
        this.A03.A0B().AEc();
        goto L5
    L10:
        throw new RuntimeException();
    }

    private final void A04() {
        AnonymousClass30.A0C().incrementAndGet();
        A03();
        this.A07.A0d();
    }

    private void A05(Intent r4, AbstractC1043Ks r5) {
        r4.putExtra(A01(157, 8, 17), EnumC2297oR.A08);
        r4.putExtra(A01(130, 18, 40), r5);
        r4.addFlags(268435456);
    }

    private final void A06(AbstractC1043Ks r8) {
        AdActivityIntent r3 = C2339p8.A06(this.A03);
        A05(r3, r8);
        C2339p8.A0D(this.A03, r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        InterfaceC2127le r6 = this.A03.A08();
        int r4 = AbstractC2128lf.A0D;
        C2129lg r5 = new C2129lg(e);
        r6.ABz(A01(107, 11, 38), r4, r5);
        Log.e(A01(90, 17, 41), A01(0, 90, 68), e);
    }

    private void A07(String r12, String r13) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return;
    L5:
        C2645u8 r4 = new C2645u8(this.A03, this.A08, this.A00, this.A05, this.A04, this.A02.A33());
        r4.A0A(this.A02);
        HashMap r3 = new HashMap();
        if (TextUtils.isEmpty(r13) == false) goto L8;
        r13 = A01(148, 9, 37);
    L8:
        r3.put(A01(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 12, 95), r13);
        r4.A06(this.A02.A37(), r12, r3);
    }

    public final void A08() {
        AbstractC2428qc.A0K(this.A07.A0Q());
        addView(this.A07.A0Q(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAJ(String r3) {
        A07(this.A02.A32().A0K().A06(), r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAK(String r3, String r4) {
        A07(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAO() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void ABU() {
        new Handler(Looper.getMainLooper()).post(new C0871Dy(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AF3() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AF7() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AFz(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AH7() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AHi(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AHk(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AI2(String r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void ALX() {
        if (this.A06 == null) goto L6;
        this.A06.AEo(this);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void close() {
    }

    public InterfaceC2226nG getAdEventManager() {
        return this.A04;
    }

    public AnonymousClass30 getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r3) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(r3);
    }

    public void setAdViewabilityChecker(C1518bf r3) {
        this.A00 = r3;
        this.A07.A0l(r3);
    }
}
