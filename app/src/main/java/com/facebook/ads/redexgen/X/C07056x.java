package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07056x extends FX {
    public static String[] A0F;
    public C5Y A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public final ViewGroup A04;
    public final C2088kz A05;
    public final InterfaceC2226nG A06;
    public final C0798Bd A07;
    public final BL A08;
    public final BJ A09;
    public final C0789Au A0A;
    public final ViewOnClickListenerC0786Ar A0B;
    public final C0785Aq A0C;
    public final AbstractC1528bp A0D;
    public final C1518bf A0E;

    static {
        A0F = new String[]{"Wig1hLPkKRVxVmj3WWn5TJs0oa9CPoof", "nXJy7w8xrBopQigqFpns", "L9zf6W9Mlj7Zg9Gn", "g2eJG", "3uE", "W6oSc", "Ua6HLBUtKyHuD7Z", "bgivUb39KQdrYsEepiJJw5K7MLLYT62o"};
    }

    public C07056x(C0952Hc r4, InterfaceC2226nG r5, C2088kz r6, C2234nO r7, View.OnClickListener r8, AbstractC1043Ks r9) {
        super(r4, r8, r7, r9);
        this.A03 = false;
        this.A02 = false;
        this.A08 = new C07076z(this);
        this.A09 = new C07066y(this);
        this.A06 = r5;
        this.A05 = r6;
        this.A0D = A00();
        this.A0E = A07();
        this.A04 = new FrameLayout(r4);
        addView(this.A04, new RelativeLayout.LayoutParams(-1, -1));
        this.A07 = A01(r7);
        this.A0B = A04();
        this.A0A = A03();
        this.A0C = A06(r7);
        AbstractC2428qc.A0L(this.A0C);
        A0G();
    }

    private FW A00() {
        return new FW(this);
    }

    private C0798Bd A01(C2234nO r6) {
        C0798Bd r4 = new C0798Bd(this.A08);
        AbstractC2428qc.A0L(r4);
        r4.setFunnelLoggingHandler(r6);
        r4.getEventBus().A03(new AbstractC2174mQ[]{this.A08, this.A09});
        if (C2205mv.A1V(this.A08) == false) goto L5;
        r4.setVolume(0.0f);
    L5:
        boolean r3 = C2205mv.A1Q(this.A08);
        if (A0F[4].length() != 3) goto L8;
        A0F[5] = "REocw";
        if (r3 == true) goto L12;
        r4.setOnClickListener(new ViewOnClickListenerC2479rR(this));
    L12:
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(r4, videoLayoutParams);
        return r4;
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ C0798Bd A02(C07056x r3) {
        return r3.A07;
    }

    private C0789Au A03() {
        C0789Au r3 = new C0789Au(this.A08);
        r3.setTextColor(-1);
        AbstractC2428qc.A0b(r3, false, 12);
        r3.setGravity(17);
        this.A07.A0g(r3);
        return r3;
    }

    private ViewOnClickListenerC0786Ar A04() {
        ViewOnClickListenerC0786Ar r3 = new ViewOnClickListenerC0786Ar(this.A08);
        this.A07.A0g(r3);
        return r3;
    }

    public static /* synthetic */ ViewOnClickListenerC0786Ar A05(C07056x r3) {
        return r3.A0B;
    }

    private C0785Aq A06(C2234nO r4) {
        C0785Aq r3 = new C0785Aq(this.A08, r4, true);
        r3.setBackgroundPaintColor(855638016);
        this.A07.A0g(r3);
        return r3;
    }

    private C1518bf A07() {
        return new C1518bf(this, 50, true, new WeakReference(this.A0D), this.A08);
    }

    public static /* synthetic */ String A08(C07056x r3) {
        return r3.A01;
    }

    private void A09() {
        if (getVisibility() != 0) goto L11;
        if (this.A02 == false) goto L11;
        if (hasWindowFocus() == false) goto L11;
        this.A0E.A0U();
        return;
    L11:
        if (this.A05 == null) goto L13;
        this.A05.A0P();
    L13:
        this.A0E.A0V();
    }

    public static /* synthetic */ boolean A0A(C07056x r3) {
        return r3.A03;
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public final void A0E() {
        this.A0E.A0V();
        this.A07.getEventBus().A04(new AbstractC2174mQ[]{this.A08, this.A09});
        this.A07.A0X();
        if (this.A05 == null) goto L5;
        this.A05.A0O();
    L5:
        C0798Bd r3 = this.A07;
        String[] r4 = A0F;
        if (r4[3].length() == r4[1].length()) goto L12;
        A0F[5] = "m52FM";
        AbstractC2428qc.A0K(r3);
        if (this.A00 == null) goto L13;
        this.A00.A0p();
        return;
    L13:
        return;
    L12:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public final void A0F() {
        super.A0F();
        this.A0C.A09();
        this.A03 = true;
        this.A0E.A0U();
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public final void A0G() {
        super.A0G();
        if (C2205mv.A1W(this.A08) == false) goto L6;
        AbstractC2428qc.A0K(this.A0B);
        this.A0B.setLayoutParams(A0D(true, false));
        addView(this.A0B);
    L6:
        if (C2205mv.A1S(this.A08) == false) goto L9;
        AbstractC2428qc.A0K(this.A0A);
        this.A0A.setLayoutParams(A0D(true, true));
        addView(this.A0A);
    L9:
        if (C2205mv.A1U(this.A08) == false) goto L12;
        AbstractC2428qc.A0K(this.A0C);
        this.A0C.setLayoutParams(A0D(false, false));
        addView(this.A0C);
    L12:
        if (this.A04 == null) goto L19;
        AbstractC2428qc.A0K(this.A04);
        if (C2205mv.A1U(this.A08) == false) goto L18;
        this.A04.setLayoutParams(FX.A0B(this.A0C));
    L16:
        addView(this.A04);
        return;
    L18:
        this.A04.setLayoutParams(FX.A0B(null));
        goto L16
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public final boolean A0H() {
        return this.A07.A0m();
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public final boolean A0I() {
        if (getMeasuredWidth() > 0) goto L5;
    L6:
        return true;
    L5:
        if (this.A07.getMeasuredWidth() <= 0) goto L6;
        int r3 = (int) (((double) (getMeasuredWidth() - this.A07.getMeasuredWidth())) / 2.0d);
        int r4 = FX.A0C;
        int widthGap = FX.A0B;
        if (r3 <= (r4 + (widthGap * 2))) goto L10;
        return true;
    L10:
        return false;
    }

    public final C07056x A0J(String r5, String r6, String r7, String r8, String r9) {
        this.A01 = r6;
        String r3 = this.A05.A0T(r6);
        this.A07.setVideoURI(r3);
        this.A00 = new C5Y(this.A08, this.A06, this.A07, r5);
        if (r7 == null) goto L9;
        boolean r4 = TextUtils.isEmpty(r7);
        String[] r10 = A0F;
        String r11 = r10[3];
        String cachedVideoUrl = r10[1];
        if (r11.length() == cachedVideoUrl.length()) goto L15;
        A0F[6] = "ntVhLGQ5bthREmR";
        if (r4 == true) goto L9;
        new AsyncTaskC0886En(this.A04, this.A08).A05(this.A04.getHeight(), this.A04.getWidth()).A06(new FV(this)).A07(r7);
        goto L9
    L15:
        throw new RuntimeException();
    L9:
        if (r9 == null) goto L11;
        this.A0B.setPlayAccessibilityLabel(r8);
    L11:
        if (r9 == null) goto L13;
        this.A0B.setPauseAccessibilityLabel(r9);
    L13:
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.FX
    public int getMediaViewId() {
        return this.A07.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A02 = true;
        A09();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A02 = false;
        A09();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        A09();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        A09();
    }
}
