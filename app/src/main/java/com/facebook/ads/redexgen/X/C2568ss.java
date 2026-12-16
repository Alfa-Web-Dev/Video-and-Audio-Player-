package com.facebook.ads.redexgen.X;

import android.animation.LayoutTransition;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2568ss extends LinearLayout {
    public static String[] A0I;
    public ImageView A00;
    public ImageView A01;
    public InterfaceC2569st A02;
    public Runnable A03;
    public boolean A04;
    public final int A05;
    public final Bitmap A06;
    public final Bitmap A07;
    public final Bitmap A08;
    public final Bitmap A09;
    public final Bitmap A0A;
    public final Bitmap A0B;
    public final AbstractC1043Ks A0C;
    public final C0952Hc A0D;
    public final C2234nO A0E;
    public final InterfaceC2461r9 A0F;
    public final EnumC2571sv A0G;
    public final EnumC2574sy A0H;

    public static /* synthetic */ void A0I(C2568ss r3) {
        r3.A03();
    }

    public static /* synthetic */ void A0J(C2568ss r3) {
        r3.A02();
    }

    static {
        A0I = new String[]{"kYky", "Ytyb6EqPolkd3IBPRyelkKTSOwPpDK", "T7mJgPxrQO7oXK5", "ntUdAWqKDjSpARXDvSYNWruqLRNJVSnQ", "EUE8AWSPEnh2CCxvEJvcwP9LMDnlI69H", "1sRbwp1vEOWpoihmxUd6HSpJGtNrEdLQ", "KMlCf6mmSTXsWQ", "wQ59sdNYsDWf07oSSS0IvkK4b2nAfpeC"};
    }

    public C2568ss(C0952Hc r9, boolean r10, AbstractC1043Ks r11, C2234nO r12, InterfaceC2461r9 r13, EnumC2571sv r14, InterfaceC2569st r15, EnumC2574sy r16) {
        this(r9, r10, r11, r12, r13, r14, r16);
        this.A02 = r15;
    }

    public C2568ss(C0952Hc r3, boolean r4, AbstractC1043Ks r5, C2234nO r6, InterfaceC2461r9 r7, EnumC2571sv r8, EnumC2574sy r9) {
        super(r3);
        this.A07 = AbstractC2440qo.A01(EnumC2439qn.A0X);
        this.A06 = AbstractC2440qo.A01(EnumC2439qn.A0W);
        this.A04 = false;
        this.A08 = AbstractC2440qo.A01(EnumC2439qn.A0A);
        this.A09 = AbstractC2440qo.A01(EnumC2439qn.A0B);
        this.A0A = AbstractC2440qo.A01(EnumC2439qn.A0E);
        this.A0B = AbstractC2440qo.A01(EnumC2439qn.A0Z);
        this.A05 = r5.A2z();
        this.A0E = r6;
        this.A0F = r7;
        this.A0G = r8;
        this.A0D = r3;
        this.A0C = r5;
        this.A0H = r9;
        A05();
        A0K(r4);
    }

    public static /* synthetic */ ImageView A00(C2568ss r3) {
        return r3.A01;
    }

    public static /* synthetic */ EnumC2574sy A01(C2568ss r3) {
        return r3.A0H;
    }

    private void A02() {
        AbstractC2428qc.A0N(this.A00, 1.0f, 0.0f, 100);
        A0E(3, 300, new F4(this), new C2564so(this));
        postDelayed(new RunnableC2559sj(this), 100);
    }

    private void A03() {
        A0E(2, 300, new F5(this), new C2562sm(this));
        AbstractC2428qc.A0N(this.A00, 0.0f, 1.0f, 0);
        AbstractC2428qc.A0P(this.A00, 0);
    }

    private void A04() {
        if (this.A04 == true) goto L5;
        return;
    L5:
        if (this.A03 == null) goto L9;
        A06();
        A02();
        return;
    }

    private void A05() {
        switch(C2567sr.A00[this.A0H.ordinal()]) {
            case 1: goto L6;
            case 2: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        AbstractC2570su.A02(this.A0D, this.A0G);
        return;
    L6:
        AbstractC2570su.A03(this.A0D, this.A0G);
    }

    private void A06() {
        if (this.A04 == true) goto L5;
    L7:
        this.A04 = false;
        return;
    L5:
        if (this.A03 == null) goto L7;
        removeCallbacks(this.A03);
        this.A03 = null;
        goto L7
    }

    private void A07() {
        switch(C2567sr.A00[this.A0H.ordinal()]) {
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        AbstractC2428qc.A0O(this, -870569165);
        return;
    L6:
        AbstractC2428qc.A0O(this, -859190839);
    }

    private void A08() {
        switch(C2567sr.A00[this.A0H.ordinal()]) {
            case 2: goto L7;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        this.A01.setPadding(AbstractC2386pv.A0K, AbstractC2386pv.A00, AbstractC2386pv.A0B, AbstractC2386pv.A00);
        return;
    L6:
        this.A01.setPadding(AbstractC2386pv.A0U, AbstractC2386pv.A00, AbstractC2386pv.A0U, AbstractC2386pv.A00);
        this.A01.setVisibility(8);
        return;
    L7:
        this.A01.setPadding(AbstractC2386pv.A0U, AbstractC2386pv.A00, AbstractC2386pv.A0B, AbstractC2386pv.A00);
    }

    private void A09() {
        switch(C2567sr.A00[this.A0H.ordinal()]) {
            case 2: goto L7;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        A0F(this.A00, this.A06, AbstractC2386pv.A00, AbstractC2386pv.A0B, AbstractC2386pv.A0U, AbstractC2386pv.A0B, -2, 1125);
        return;
    L6:
        A0F(this.A00, this.A0B, AbstractC2386pv.A02, AbstractC2386pv.A00, AbstractC2386pv.A02, AbstractC2386pv.A00, -2, 1126);
        return;
    L7:
        A0F(this.A00, this.A09, AbstractC2386pv.A00, AbstractC2386pv.A01, AbstractC2386pv.A0U, AbstractC2386pv.A01, AbstractC2386pv.A0X, 1123);
    }

    private void A0A() {
        switch(C2567sr.A00[this.A0H.ordinal()]) {
            case 2: goto L11;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        A0F(this.A01, this.A07, AbstractC2386pv.A0K, AbstractC2386pv.A00, AbstractC2386pv.A0K, AbstractC2386pv.A00, -2, 1124);
        return;
    L6:
        ImageView r3 = this.A01;
        Bitmap r4 = this.A0A;
        int r5 = AbstractC2386pv.A0U;
        if (A0I[6].length() != 14) goto L9;
        String[] r6 = A0I;
        r6[4] = "BfuGKUtJXOjLFO9TkfLBBgMAfanlH5m0";
        r6[7] = "PCZaCPjK2uAoJJ2LfmWPR1QmBonTi8PG";
        A0F(r3, r4, r5, AbstractC2386pv.A00, AbstractC2386pv.A0U, AbstractC2386pv.A00, -2, 1127);
        return;
    L9:
        throw new RuntimeException();
    L11:
        ImageView r7 = this.A01;
        Bitmap r8 = this.A08;
        int r9 = AbstractC2386pv.A0K;
        int r10 = AbstractC2386pv.A00;
        int r11 = AbstractC2386pv.A0K;
        if (A0I[6].length() == 14) goto L14;
        A0F(r7, r8, r9, r10, r11, AbstractC2386pv.A00, AbstractC2386pv.A0X, 1122);
        return;
    L14:
        A0I[1] = "3V7eP7xG7WTZc9MDvH5LSGfpfKaqXB";
        A0F(r7, r8, r9, r10, r11, AbstractC2386pv.A00, AbstractC2386pv.A0X, 1122);
    }

    private void A0B() {
        this.A03 = new RunnableC2558si(this);
        postDelayed(this.A03, this.A05);
    }

    private void A0C() {
        this.A04 = true;
        AbstractC2428qc.A0P(this.A00, 0);
        A0B();
    }

    private final void A0D() {
        AbstractC2428qc.A0P(this.A00, 8);
        AbstractC2428qc.A0P(this.A01, 0);
        if (this.A0H != EnumC2574sy.A04) goto L6;
        this.A01.setPadding(AbstractC2386pv.A0U, AbstractC2386pv.A00, AbstractC2386pv.A0U, AbstractC2386pv.A00);
        return;
    L6:
        this.A01.setPadding(AbstractC2386pv.A0K, AbstractC2386pv.A00, AbstractC2386pv.A0K, AbstractC2386pv.A00);
    }

    private void A0E(int r3, int r4, InterfaceC2555sf r5, LayoutTransition.TransitionListener r6) {
        LayoutTransition r7 = new LayoutTransition();
        r7.setAnimator(r3, new C2566sq(this, r4, r5));
        r7.addTransitionListener(r6);
        setLayoutTransition(r7);
    }

    private void A0F(ImageView r3, Bitmap r4, int r5, int r6, int r7, int r8, int r9, int r10) {
        AbstractC2428qc.A0H(r10, r3);
        r3.setImageBitmap(r4);
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r3.setAdjustViewBounds(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, r9);
        r3.setPadding(r5, r6, r7, r8);
        r3.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void A0G(C2568ss r3) {
        r3.A08();
    }

    public static /* synthetic */ void A0H(C2568ss r3) {
        r3.A0B();
    }

    private void A0K(boolean r6) {
        setOrientation(0);
        setPadding(AbstractC2386pv.A00, AbstractC2386pv.A0K, AbstractC2386pv.A00, AbstractC2386pv.A0K);
        setClipToPadding(false);
        setGravity(17);
        A07();
        setCornerRadius(AbstractC2386pv.A0D);
        this.A01 = new ImageView(getContext());
        A0A();
        addView(this.A01);
        if (this.A0H != EnumC2574sy.A04) goto L5;
        this.A01.setVisibility(8);
    L5:
        this.A00 = new ImageView(getContext());
        A09();
        addView(this.A00);
        A0L(r6);
        setOnClickListener(new ViewOnClickListenerC2557sh(this));
    }

    private void A0L(boolean r3) {
        if (r3 == true) goto L4;
    L9:
        AbstractC2428qc.A0P(this.A00, 8);
        AbstractC2428qc.A0P(this.A01, 0);
        return;
    L4:
        if (this.A0H != EnumC2574sy.A03) goto L6;
    L7:
        A0C();
        return;
    L6:
        if (this.A0H != EnumC2574sy.A04) goto L9;
        goto L7
    }

    public static /* synthetic */ boolean A0M(C2568ss r3) {
        return r3.A04;
    }

    public static /* synthetic */ boolean A0N(C2568ss r3, boolean r4) {
        r3.A04 = r4;
        return r4;
    }

    public final void A0O() {
        A06();
    }

    public final void A0P() {
        A06();
        A0D();
    }

    public final void A0Q() {
        this.A04 = true;
        post(new RunnableC2560sk(this));
    }

    public final /* synthetic */ void A0R() {
        AbstractC2428qc.A0P(this.A00, 8);
    }

    public final /* synthetic */ void A0S() {
        postDelayed(new RunnableC2556sg(this), 300);
    }

    public final /* synthetic */ void A0T(View r6) {
        if (this.A04 == true) goto L5;
        AbstractC2570su.A01(this.A0C, this.A0G, this.A0D);
        A0Q();
        return;
    L5:
        if (this.A0H != EnumC2574sy.A04) goto L7;
        return;
    L7:
        A04();
        if (this.A02 == null) goto L11;
        this.A02.AEX(r6);
        return;
    L11:
        AbstractC2570su.A08(this.A0E, this.A0D, this.A0F, this.A0C, this.A0G);
    }

    public final /* synthetic */ void A0U(Object r4, long r5) {
        ((View) r4).animate().translationX(getWidth()).setDuration(r5).setInterpolator(new InterpolatorC2350pL(1.5f)).setListener(new C2565sp(this)).start();
    }

    public final /* synthetic */ void A0V(Object r4, long r5) {
        View r6 = (View) r4;
        r6.setTranslationX(getWidth());
        r6.animate().translationX(0.0f).setDuration(r5).setListener(new C2563sn(this)).setInterpolator(new InterpolatorC2351pM(1.5f)).start();
    }

    private void setCornerRadius(float r3) {
        setOutlineProvider(new C2561sl(this, r3));
        setClipToOutline(true);
    }
}
