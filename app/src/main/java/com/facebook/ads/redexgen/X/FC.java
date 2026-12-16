package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class FC implements InterfaceC2462rA {
    public static byte[] A0D;
    public int A00;
    public C0803Bi A01;
    public C5Y A02;
    public String A03;
    public final C0952Hc A04;
    public final InterfaceC2226nG A05;
    public final InterfaceC2461r9 A06;
    public final InterfaceC2512ry A07;
    public final C0798Bd A08;
    public final BL A09;
    public final BJ A0A;
    public final BF A0B;
    public final BD A0C;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0D, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 38);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0D = new byte[]{-19, 1, 0, -5, -4, -8, -19, 5, -86, -77, -80, -84, -75, -69, -101, -74, -78, -84, -75, -74, -76, -90, -113, -94, -75, -86, -73, -90, -124, -75, -94, -125, -74, -75, -75, -80, -81, -99, -112, -117, -116, -106, 112, -107, -101, -116, -103, -102, -101, -112, -101, -120, -109, 108, -99, -116, -107, -101, -2, -15, -20, -19, -9, -44, -9, -17, -17, -19, -6, 24, 11, 6, 7, 17, -17, -14, -26, -66, -79, -84, -83, -73, -101, -83, -83, -77, -100, -79, -75, -83, 19, 6, 1, 2, 12, -14, -17, -23};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStart() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStop() {
    }

    public FC(C0952Hc r6, InterfaceC2512ry r7, InterfaceC2226nG r8, InterfaceC2461r9 r9) {
        this.A0C = new C07026u(this);
        this.A0B = new C07016t(this);
        this.A09 = new C07006s(this);
        this.A0A = new C06996r(this);
        this.A03 = A02(0, 0, 72);
        this.A04 = r6;
        this.A05 = r8;
        this.A07 = r7;
        this.A08 = new C0798Bd(r6);
        this.A08.A0g(new C5L(r6));
        this.A08.getEventBus().A03(new AbstractC2174mQ[]{this.A0C, this.A0B, this.A09, this.A0A});
        this.A06 = r9;
        this.A08.setIsFullScreen(true);
        this.A08.setVolume(1.0f);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(15);
        r9.A4V(this.A08, r3);
        C2470rI closeButton = new C2470rI(r6);
        closeButton.setOnClickListener(new ViewOnClickListenerC2510rw(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        r9.A4V(closeButton, params);
    }

    public static /* synthetic */ InterfaceC2461r9 A00(FC r3) {
        return r3.A06;
    }

    public static /* synthetic */ InterfaceC2512ry A01(FC r3) {
        return r3.A07;
    }

    public final void A04(int r3) {
        this.A08.setVideoProgressReportIntervalMs(r3);
    }

    public final void A05(View r3) {
        this.A08.setControlsAnchorView(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void ABc(Intent r12, Bundle r13, C2000jY r14) {
        String r3 = A02(0, 0, 72);
        String ctaText = A02(8, 11, 33);
        if (r13 != null) goto L24;
        String r4 = r12.getStringExtra(ctaText);
        if (r4 == null) goto L7;
        r3 = r4;
    L7:
        this.A03 = r3;
    L8:
        String r5 = r12.getStringExtra(A02(19, 18, 27));
        if (r5 != null) goto L11;
    L13:
        this.A00 = r12.getIntExtra(A02(77, 13, 34), 0);
        this.A02 = new C5Y(this.A04, this.A05, this.A08, this.A03, r12.getBundleExtra(A02(58, 11, 98)), null);
        if (C2205mv.A20(this.A04) == false) goto L23;
        this.A01 = new C0803Bi(this.A04, this.A05, this.A08, this.A03, false, this.A02, null);
    L16:
        this.A08.setVideoMPD(r12.getStringExtra(A02(69, 8, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)));
        this.A08.setVideoURI(r12.getStringExtra(A02(90, 8, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)));
        if (this.A00 <= 0) goto L20;
        this.A08.A0b(this.A00);
    L20:
        if (r12.getBooleanExtra(A02(0, 8, 102), false) == false) goto L28;
        this.A08.A0f(EnumC1658dw.A05, 17);
        return;
    L28:
        return;
    L23:
        this.A01 = null;
        goto L16
    L11:
        if (r5.isEmpty() == true) goto L13;
        C2296oQ r6 = new C2296oQ(this.A04, r5);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int r7 = (int) (16.0f * AbstractC2388px.A02);
        layoutParams.setMargins(r7, r7, r7, r7);
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        r6.setOnClickListener(new ViewOnClickListenerC2511rx(this));
        this.A06.A4V(r6, layoutParams);
        goto L13
    L24:
        String ctaText2 = r13.getString(ctaText);
        if (ctaText2 == null) goto L27;
        r3 = ctaText2;
    L27:
        this.A03 = r3;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGG(boolean r6) {
        InterfaceC2461r9 r4 = this.A06;
        BH r3 = new BH();
        r4.A5D(A02(37, 21, 1), r3);
        this.A08.A0Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGq(boolean r6) {
        InterfaceC2461r9 r4 = this.A06;
        BG r3 = new BG();
        r4.A5D(A02(37, 21, 1), r3);
        if (this.A08.A0p() == true) goto L6;
        this.A08.A0f(EnumC1658dw.A05, 18);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AKE(Bundle r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final boolean onActivityResult(int r3, int r4, Intent r5) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void onDestroy() {
        InterfaceC2461r9 r4 = this.A06;
        B9 r3 = new B9(this.A00, this.A08.getCurrentPositionInMillis());
        r4.A5D(A02(37, 21, 1), r3);
        if (this.A02 == null) goto L6;
        this.A02.A0j(this.A08.getCurrentPositionInMillis());
    L6:
        if (this.A01 == null) goto L8;
        this.A01.A08();
    L8:
        this.A08.A0c(1);
        this.A08.A0X();
    }
}
