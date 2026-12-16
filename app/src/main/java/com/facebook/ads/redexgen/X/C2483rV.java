package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2483rV extends FrameLayout {
    public static byte[] A0D;
    public static String[] A0E;
    public static final int A0F = 0;
    public boolean A00;
    public final LA A01;
    public final AbstractC1043Ks A02;
    public final C0952Hc A03;
    public final InterfaceC2226nG A04;
    public final C2234nO A05;
    public final C2419qT A06;
    public final FZ A07;
    public final FX A08;
    public final AbstractC1528bp A09;
    public final C1518bf A0A;
    public final String A0B;
    public final WeakReference<InterfaceC2482rU> A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C2483rV(C0952Hc r9, InterfaceC2226nG r10, C2088kz r11, WeakReference<InterfaceC2482rU> r12, int r13, int r14, int r15, int r16, LA r17, String r18) {
        super(r9);
        this.A06 = new C2419qT();
        this.A03 = r9;
        this.A04 = r10;
        this.A01 = r17;
        this.A0C = r12;
        this.A0B = r18;
        AbstractC1043Ks r7 = this.A01.A0F();
        if (r7 == null) goto L10;
        this.A02 = this.A01.A0F();
        AbstractC2428qc.A0O(this, -1);
        this.A05 = new C2234nO(this.A01.A7z(), this.A04);
        this.A09 = A06();
        this.A0A = A07(r13, r16, r14, r15);
        LinearLayout r6 = new LinearLayout(r9);
        r6.setOrientation(1);
        addView(r6, new FrameLayout.LayoutParams(-1, -1));
        this.A08 = A04(r11);
        if (this.A08 == null) goto L7;
        r6.addView(this.A08, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    L7:
        this.A07 = A02(r7);
        r6.addView(this.A07, new LinearLayout.LayoutParams(-1, -2));
        return;
    L10:
        throw new IllegalStateException(A09(0, 32, 99));
    }

    public static String A09(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0D, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 49);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0F() {
        A0D = new byte[]{19, 54, 114, 54, 51, 38, 51, 114, 48, 39, 60, 54, 62, 55, 114, 59, 33, 114, 49, 51, 60, 60, 61, 38, 114, 48, 55, 114, 60, 39, 62, 62, 82, 94, 92, 31, 87, 80, 82, 84, 83, 94, 94, 90, 31, 80, 85, 66, 31, 83, 80, 95, 95, 84, 67, 31, 82, 93, 88, 82, 90, 84, 85};
    }

    static {
        A0E = new String[]{"tbDze41vR57WitlKMZyAWwQAPr5W6UnI", "IuZs1YJSi1bHFsg6mzMK9q5xKMO6o7or", "hodcQuDmNahPcJfuRDFyg3Dt7ywQDJlo", "pe0GQOvuFh5pg2TnQbBafefGr0TJwnl9", "GBdfSPafrBJGpom", "dBimmGt7g4heT7CXoRBe25ieDEtLBdAn", "Fd20gvJSvkSAp5OFhbQMjKnWZcr", "I2dHkzrwBjQ3AOP"};
        A0F();
        A0F = (int) (AbstractC2388px.A02 * 40.0f);
    }

    public static /* synthetic */ C0952Hc A00(C2483rV r3) {
        return r3.A03;
    }

    public static /* synthetic */ C2419qT A01(C2483rV r3) {
        return r3.A06;
    }

    private FZ A02(AbstractC1043Ks r18) {
        C1737fE r5 = r18.A32();
        AbstractC0905Fh r13 = new C07046w(this);
        if (getOrientation() != 1) goto L9;
        C1746fN r9 = r18.A31().A01();
    L5:
        C0952Hc r7 = this.A03;
        int r8 = A0F;
        boolean r10 = r5.A0K().A07();
        InterfaceC2226nG r12 = this.A04;
        C1518bf r14 = this.A0A;
        C2419qT r15 = this.A06;
        C1752fT r16 = r18.A33();
        FZ r6 = new FZ(r7, r8, r9, r10, A09(32, 31, 0), r12, r13, r14, r15, r16);
        r6.getCTAButton().getCtaActionHelper().A0A(r18);
        r6.setInfo(r5.A0J(), r5.A0K(), this.A01.A7z(), r18.A35().A01(), null, null);
        if (C2205mv.A1N(this.A03) == false) goto L8;
        r6.A0k();
    L8:
        return r6;
    L9:
        r9 = r18.A31().A00();
        goto L5
    }

    public static /* synthetic */ FZ A03(C2483rV r3) {
        return r3.A07;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.70] */
    private FX A04(C2088kz r13) {
        final ViewOnClickListenerC2480rS r6 = new ViewOnClickListenerC2480rS(this);
        String videoUrl = this.A01.A0e();
        String r9 = null;
        if (A0H(r13, this.A01) == false) goto L16;
        if (videoUrl == null) goto L16;
        C07056x r3 = new C07056x(this.A03, this.A04, r13, this.A05, r6, this.A02);
        String r7 = this.A01.A7z();
        if (this.A01.A0H() == null) goto L8;
        r9 = this.A01.A0H().getUrl();
    L8:
        C07056x r4 = r3.A0J(r7, videoUrl, r9, this.A01.A0R(), this.A01.A0Q());
        C0952Hc r5 = this.A03;
        if (A0E[0].charAt(8) != 'R') goto L11;
        A0E[0] = "77qnFvJsRWmRKk6JBgJBKEGWiyh1GlxA";
        if (C2205mv.A1R(r5) == false) goto L15;
        setViewAsCTA(r4);
    L15:
        return r4;
    L11:
        throw new RuntimeException();
    L16:
        C2254ni r8 = this.A01.A0H();
        if (r8 == null) goto L22;
        final C0952Hc r10 = this.A03;
        final C2234nO r11 = this.A05;
        final AbstractC1043Ks r12 = this.A02;
        AnonymousClass70 r14 = new AnonymousClass70(r10, r6, r11, r12).A0J(r8.getUrl());
        if (C2205mv.A1P(this.A03) == false) goto L21;
        setViewAsCTA(r14);
    L21:
        return r14;
    L22:
        return null;
    }

    public static /* synthetic */ FX A05(C2483rV r3) {
        return r3.A08;
    }

    private FU A06() {
        return new FU(this);
    }

    private C1518bf A07(int r9, int r10, int r11, int r12) {
        C1518bf r3 = new C1518bf(this, r9, r10, true, new WeakReference(this.A09), this.A03);
        r3.A0W(r11);
        r3.A0X(r12);
        return r3;
    }

    public static /* synthetic */ C1518bf A08(C2483rV r3) {
        return r3.A0A;
    }

    public static /* synthetic */ String A0A(C2483rV r3) {
        return r3.A0B;
    }

    public static /* synthetic */ WeakReference A0B(C2483rV r3) {
        return r3.A0C;
    }

    private void A0C() {
        String r3 = this.A01.A0M();
        if (TextUtils.isEmpty(r3) == true) goto L6;
        C2349pK r4 = new C2349pK();
        C0952Hc r5 = this.A03;
        Uri r6 = AbstractC2354pP.A00(r3);
        String adChoicesLinkUrl = this.A01.A7z();
        C2349pK.A0P(r4, r5, r6, adChoicesLinkUrl);
        return;
    }

    private void A0D() {
        this.A05.A04(EnumC2233nN.A0A, null);
        if (AbstractC1821gb.A00(this.A03.A02()).A0O(this.A03, false) == true) goto L6;
        A0C();
        return;
    L6:
        AbstractC2526sC r3 = AbstractC2527sD.A01(this.A03, this.A04, this.A01.A7z(), this);
        if (r3 != null) goto L10;
        A0C();
        return;
    L10:
        AbstractC2428qc.A0X(this);
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
        r3.A0N();
    }

    private void A0E() {
        if (getVisibility() == 0) goto L5;
    L10:
        C1518bf r3 = this.A0A;
        String[] r4 = A0E;
        String r5 = r4[2];
        String r6 = r4[3];
        if (r5.charAt(4) != r6.charAt(4)) goto L13;
        A0E[5] = "SgvS5kp7YWZNPSZIgTDwR2Me85gfZWHQ";
        r3.A0V();
        return;
    L13:
        throw new RuntimeException();
    L5:
        if (this.A00 == false) goto L10;
        if (hasWindowFocus() == false) goto L10;
        this.A0A.A0U();
    }

    public static /* synthetic */ void A0G(C2483rV r3) {
        r3.A0D();
    }

    public static boolean A0H(C2088kz r3, LA r4) {
        String r5 = r4.A0e();
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return false;
    L6:
        String r6 = r3.A0T(r5);
        String videoUrl = A0E[6];
        if (videoUrl.length() == 10) goto L11;
        A0E[6] = "4EiEXi";
        return !TextUtils.isEmpty(r6);
    L11:
        throw new RuntimeException();
    }

    public final void A0I() {
        if (this.A08 == null) goto L6;
        this.A08.A0E();
    L6:
        if (this.A0A == null) goto L8;
        this.A0A.A0V();
    L8:
        AbstractC2428qc.A0K(this);
    }

    public final void A0J() {
        if (this.A08 == null) goto L6;
        this.A08.A0F();
        return;
    }

    private int getOrientation() {
        Activity activity = this.A03.A0E();
        if (activity != null) goto L5;
        return 1;
    L5:
        return activity.getResources().getConfiguration().orientation;
    }

    public C1518bf getViewabilityChecker() {
        return this.A0A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A00 = true;
        A0E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00 = false;
        A0E();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r3) {
        this.A06.A06(this.A03, r3, this, this);
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        A0E();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        A0E();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r3) {
        super.onWindowVisibilityChanged(r3);
        if (r3 != 0) goto L8;
        InterfaceC1642df r4 = this.A03.A0F();
        if (AbstractC2505rr.A01(r4.getId()) == false) goto L9;
        r4.A5E(EnumC2301oW.A04.name());
        return;
    L9:
        return;
    }

    private void setViewAsCTA(View r3) {
        r3.setOnClickListener(new ViewOnClickListenerC2481rT(this));
    }
}
