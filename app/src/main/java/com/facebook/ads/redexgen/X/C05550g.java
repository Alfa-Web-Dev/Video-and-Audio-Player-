package com.facebook.ads.redexgen.X;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C05550g {
    public static byte[] A0F;
    public static String[] A0G;
    public static final int A0H = 0;
    public ValueAnimator A00;
    public Drawable A01;
    public LinearLayout A02;
    public F2 A03;
    public C2592tG A04;
    public C0897Ey A05;
    public C2736vb A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final ViewGroup A0A;
    public final C0952Hc A0B;
    public final C1I A0C;
    public final InterfaceC05740z A0D;
    public final String A0E;

    public static String A0F(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0F, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 5);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0J() {
        A0F = new byte[]{44, 43, 53, 48, 49, 26, 40, 32, 49, 45, 42, 33, 6, 3, 4, 1};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0O(final View r12, final View r13) {
        final int r8 = this.A0A.getHeight();
        if (r8 > 0) goto L5;
    L6:
        this.A0A.post(new C1E(this));
        return;
    L5:
        if (this.A02 == null) goto L6;
        final int r7 = (int) (r8 * 0.25f);
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-1, r8 - r7);
        r3.topMargin = r8;
        this.A0A.addView(this.A02, r3);
        final int r6 = A01(r12, r8);
        ValueAnimator r4 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r4.setDuration(300);
        r4.setInterpolator(new AccelerateDecelerateInterpolator());
        r4.addUpdateListener(new C1C(this, r6, r7, r8, r12, r13));
        r4.addListener(new C1B(this));
        this.A00 = r4;
        r4.start();
    }

    static {
        A0G = new String[]{"ciowXTSxQuaQyhX8rTWn7", "DisJvu9swd0CTHGF6BHCnvyyZ00xPQ7", "xWuTPxfBqCH2dyc8Xjmnr", "mVrZvJxjJfjXpwc", "kKC5x3rSafb3nIMchNhd1pvl93FRCFvc", "ZA2PBwyvmzkm1gxveKbqyoWIeaWpUzlq", "u6w7uuViu7j5rX2E05gRaqN2X5PX0NqK", "ZjaSE0KB14"};
        A0J();
        A0H = C2736vb.A08;
    }

    public C05550g(C0952Hc r3, ViewGroup r4, InterfaceC05740z r5, String r6, C1I r7) {
        this.A0B = r3;
        this.A0A = r4;
        this.A0D = r5;
        this.A0E = r6;
        this.A0C = r7;
    }

    public static int A00(int r3) {
        return (int) (r3 * 0.25f);
    }

    public static int A01(View r5, int r6) {
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        if (r7 != null) goto L5;
        return r6;
    L5:
        int r4 = r7.height;
        if (A0G[4].charAt(8) == 'U') goto L12;
        A0G[0] = "403xTAizHvzCxqGBYbXL8";
        if (r4 != (-1)) goto L13;
        return r6;
    L13:
        return r7.height;
    L12:
        throw new RuntimeException();
    }

    public static /* synthetic */ ValueAnimator A02(C05550g r3) {
        return r3.A00;
    }

    public static /* synthetic */ ValueAnimator A03(C05550g r3, ValueAnimator r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ Drawable A04(C05550g r3) {
        return r3.A01;
    }

    public static /* synthetic */ Drawable A05(C05550g r3, Drawable r4) {
        r3.A01 = r4;
        return r4;
    }

    public static /* synthetic */ ViewGroup A06(C05550g r3) {
        return r3.A0A;
    }

    public static /* synthetic */ LinearLayout A07(C05550g r3) {
        return r3.A02;
    }

    public static /* synthetic */ C0952Hc A08(C05550g r3) {
        return r3.A0B;
    }

    public static /* synthetic */ F2 A09(C05550g r3) {
        return r3.A03;
    }

    public static /* synthetic */ C2592tG A0A(C05550g r3) {
        return r3.A04;
    }

    public static /* synthetic */ C0897Ey A0B(C05550g r3) {
        return r3.A05;
    }

    public static /* synthetic */ C2736vb A0C(C05550g r3, C2736vb r4) {
        r3.A06 = r4;
        return r4;
    }

    public static /* synthetic */ C1I A0D(C05550g r3) {
        return r3.A0C;
    }

    public static /* synthetic */ InterfaceC05740z A0E(C05550g r3) {
        return r3.A0D;
    }

    public static String A0G(String r3) {
        String link = AbstractC2354pP.A00(r3).getQueryParameter(A0F(12, 4, 111));     // Catch: Exception -> L11
        if (TextUtils.isEmpty(link) == true) goto L5;
        return link;
    L5:
        String[] r4 = A0G;
        String link2 = r4[2];
        String r5 = r4[3];
        if (link2.length() == r5.length()) goto L10;
        A0G[0] = "xKmsJxvhrCmXlS6GSREeo";
        return null;
    L10:
        throw new RuntimeException();
    }

    private void A0H() {
        LinearLayout r6 = new LinearLayout(this.A0B);
        r6.setOrientation(1);
        r6.setBackgroundColor(-1);
        AbstractC2428qc.A0L(r6);
        InterfaceC2601tP browserListener = new C0862Dp(this, null);
        if (this.A0B.A0E() == null) goto L7;
        C0897Ey r4 = new C0897Ey(this.A0B, this.A0B.A0E(), browserListener);
    L5:
        final InputMethodManager r3 = (InputMethodManager) this.A0B.getSystemService(A0F(0, 12, 64));
        r4.setOnTouchListener(new C1D(this, r3));
        F2 r7 = new F2(this.A0B, r4, true);
        r7.setListener(new C0863Dq(this));
        r4.setBrowserNavigationListener(r7.getBrowserNavigationListener());
        C2592tG r5 = new C2592tG(this.A0B, null, R.attr.progressBarStyleHorizontal);
        r6.addView(r7, new LinearLayout.LayoutParams(-1, -2));
        r6.addView(r5, new LinearLayout.LayoutParams(-1, -2));
        r6.addView(r4, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.A02 = r6;
        this.A05 = r4;
        this.A03 = r7;
        this.A04 = r5;
        return;
    L7:
        r4 = new C0897Ey(this.A0B, browserListener);
        goto L5
    }

    private void A0I() {
        if (this.A00 == null) goto L6;
        ValueAnimator r3 = this.A00;
        this.A00 = null;
        r3.cancel();
        return;
    }

    public static void A0K(View r3) {
        A0L(r3, -1);
    }

    public static void A0L(View r3, int r4) {
        ViewGroup.LayoutParams raw = r3.getLayoutParams();
        if (raw != null) goto L5;
        return;
    L5:
        raw.height = r4;
        r3.setLayoutParams(raw);
    }

    public static void A0M(View r3, int r4) {
        ViewGroup.LayoutParams raw = r3.getLayoutParams();
        if ((raw instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ((ViewGroup.MarginLayoutParams) raw).topMargin = r4;
        r3.setLayoutParams(raw);
        return;
    }

    public static /* synthetic */ void A0N(View r3, int r4) {
        A0M(r3, r4);
    }

    private void A0P(View r3, View r4) {
        A0I();
        A0K(r3);
        if (r4 == null) goto L6;
        A0K(r4);
    L6:
        if (this.A09 == false) goto L8;
        this.A0D.AEG();
        this.A0B.A0F().A5E(EnumC2301oW.A03.name());
    L8:
        A0W();
    }

    public static /* synthetic */ void A0Q(C05550g r3) {
        r3.A0H();
    }

    public static /* synthetic */ void A0R(C05550g r3, View r4, View r5) {
        r3.A0O(r4, r5);
    }

    public static /* synthetic */ boolean A0S(C05550g r3) {
        return r3.A07;
    }

    public static /* synthetic */ boolean A0T(C05550g r3, boolean r4) {
        r3.A09 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0U(C05550g r3, boolean r4) {
        r3.A07 = r4;
        return r4;
    }

    private boolean A0V(String r7, View r8, View r9) {
        int r5 = this.A0A.getHeight();
        if (r5 <= 0) goto L9;
        int r3 = r5 - A00(r5);
    L5:
        C2736vb r4 = new C2736vb(this.A0B, new C0864Dr(this, r7, r8, r9));
        this.A06 = r4;
        this.A09 = true;
        if (r4.A0D(r7, r3, 0) == true) goto L10;
        this.A06 = null;
        this.A09 = false;
        return false;
    L10:
        if (r5 <= 0) goto L14;
        int totalHeight = A00(r5);
        A0L(r8, totalHeight);
        if (r9 == null) goto L14;
        A0L(r9, totalHeight);
    L14:
        this.A01 = this.A0A.getBackground();
        this.A07 = true;
        this.A0A.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.A0D.AHs();
        return true;
    L9:
        r3 = 0;
        goto L5
    }

    public final void A0W() {
        A0I();
        this.A0C.A0A();
        if (this.A06 == null) goto L5;
        this.A06.A0C();
        this.A06.A0B();
        this.A06 = null;
    L5:
        this.A09 = false;
        if (this.A07 == false) goto L9;
        this.A0A.setBackground(this.A01);
        this.A01 = null;
        this.A07 = false;
    L9:
        if (this.A05 == null) goto L12;
        this.A05.destroy();
        this.A05 = null;
    L12:
        if (this.A02 == null) goto L14;
        this.A0A.removeView(this.A02);
        this.A02 = null;
    L14:
        this.A03 = null;
        this.A04 = null;
        this.A08 = false;
        if (A0G[1].length() == 21) goto L19;
        String[] r3 = A0G;
        r3[5] = "hg1KE4zK5w2BHZt1j0mAEsFo1Ca2P6ES";
        r3[7] = "jvmP8GFAvD";
        return;
    L19:
        throw new RuntimeException();
    }

    public final /* synthetic */ void A0X() {
        this.A0D.AHs();
    }

    public final boolean A0Y() {
        return this.A08;
    }

    public final boolean A0Z() {
        return this.A09;
    }

    public final boolean A0a(View r3, View r4) {
        if (this.A08 == true) goto L6;
        return false;
    L6:
        A0P(r3, r4);
        return true;
    }

    public final boolean A0b(String r7, String r8, View r9, View r10) {
        if (this.A08 == false) goto L5;
        return true;
    L5:
        String r5 = A0G(r7);
        if (TextUtils.isEmpty(r5) == true) goto L8;
        this.A08 = true;
        this.A0C.A0C(r7, r8);
        String browseUrl = this.A0E;
        EnumC2305oa r3 = EnumC2305oa.A00(browseUrl);
        EnumC2301oW r4 = C2303oY.A00(r3, this.A0B);
        InterfaceC1642df r6 = this.A0B.A0F();
        String r11 = r3.name();
        String browseUrl2 = r4.name();
        r6.A5G(r11, browseUrl2);
        if (r4 == EnumC2301oW.A03) goto L16;
    L19:
        A0H();
        C0897Ey r12 = this.A05;
        if (r12 == null) goto L22;
        r12.loadUrl(r5);
    L22:
        A0O(r9, r10);
        InterfaceC1642df r13 = this.A0B.A0F();
        String browseUrl3 = EnumC2301oW.A05.name();
        r13.A5F(browseUrl3);
        return true;
    L16:
        if (A0V(r5, r9, r10) == false) goto L19;
        InterfaceC1642df r14 = this.A0B.A0F();
        String browseUrl4 = EnumC2301oW.A03.name();
        r14.A5F(browseUrl4);
        return true;
    L8:
        if (A0G[6].charAt(19) == 'Y') goto L12;
        String[] r15 = A0G;
        r15[2] = "fwbeb2FCQpi0JJdWiGAwU";
        r15[3] = "Dg22k7OnvXWiLp3";
        return false;
    L12:
        throw new RuntimeException();
    }
}
