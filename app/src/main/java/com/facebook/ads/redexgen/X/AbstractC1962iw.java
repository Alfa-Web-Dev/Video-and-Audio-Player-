package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1962iw {
    public static byte[] A0I;
    public static String[] A0J;
    public int A00;
    public C1926iK A01;
    public AbstractC1975j9 A02;
    public C7N A03;
    public C1985jJ A04;
    public C1985jJ A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public boolean A0E;
    public boolean A0F;
    public final InterfaceC1983jH A0G;
    public final InterfaceC1983jH A0H;

    public static String A14(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A15() {
        byte[] r3 = {-2, 33, 33, 34, 33, -35, 19, 38, 34, 52, -35, 37, 30, 48, -35, 15, 34, 32, 54, 32, 41, 34, 47, 19, 38, 34, 52, -35, 30, 48, -35, 45, 30, 47, 34, 43, 49, -35, 31, 50, 49, -35, 51, 38, 34, 52, -35, 38, 48, -35, 43, 44, 49, -35, 30, -35, 47, 34, 30, 41, -35, 32, 37, 38, 41, 33, -21, -35, 18, 43, 35, 38, 41, 49, 34, 47, 34, 33, -35, 38, 43, 33, 34, 53, -9, -35, -5, 8, 8, 9, 14, -70, 7, 9, 16, -1, -70, -5, -70, -3, 2, 3, 6, -2, -70, 0, 12, 9, 7, -70, 8, 9, 8, -57, -1, 18, 3, 13, 14, 3, 8, 1, -70, 3, 8, -2, -1, 18, -44};
        String[] r4 = A0J;
        String r5 = r4[2];
        String r6 = r4[4];
        if (r5.length() == r6.length()) goto L7;
        A0J[6] = "kyP20liVKsmkdJ";
        A0I = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    public abstract int A1g(int r3, C1970j4 r4, C1977jB r5);

    public abstract int A1h(int r3, C1970j4 r4, C1977jB r5);

    public abstract int A1r(C1977jB r3);

    public abstract int A1s(C1977jB r3);

    public abstract int A1t(C1977jB r3);

    public abstract int A1u(C1977jB r3);

    public abstract int A1v(C1977jB r3);

    public abstract int A1w(C1977jB r3);

    public abstract Parcelable A1x();

    public abstract View A23(View r3, int r4, C1970j4 r5, C1977jB r6);

    public abstract C1963ix A24();

    public abstract void A2B(int r3);

    public abstract void A2F(int r3, int r4, C1977jB r5, InterfaceC1960iu r6);

    public abstract void A2G(int r3, InterfaceC1960iu r4);

    public abstract void A2J(Parcelable r3);

    public abstract void A2Z(C1970j4 r3, C1977jB r4);

    public abstract void A2o(C7N r3, C1977jB r4, int r5);

    public abstract boolean A2u();

    public abstract boolean A2v();

    public abstract boolean A2w();

    public abstract boolean A2x();

    static {
        A0J = new String[]{"NGwI4w5wjKKwr8vIXUEBgcadgt82Mvhc", "UEWVJJvMFTFlt7hH7ERCIJOXwkHPD", "VrTEPZjwbsMyuvHOm", "2WwBzOWctlsBfaK16SO", "SN9IkStz5", "kDHla2kaeJhueA2usdy0jZceB2KGO", "Oz8ehwpCKAgd43CqPtwSSE9zN5", "pRsAYaXPUkY6EiG3qKZOmbtQ8"};
        A15();
    }

    public AbstractC1962iw() {
        this.A0G = new C0976Ia(this);
        this.A0H = new IZ(this);
        this.A04 = new C1985jJ(this.A0G);
        this.A05 = new C1985jJ(this.A0H);
        this.A09 = false;
        this.A07 = false;
        this.A06 = false;
        this.A0F = true;
        this.A0E = true;
    }

    public static int A0x(int r3, int r4, int r5) {
        int mode = View.MeasureSpec.getMode(r3);
        int size = View.MeasureSpec.getSize(r3);
        switch(mode) {
            case -2147483648: goto L7;
            case 1073741824: goto L6;
            default: goto L4;
        };
    L4:
        int mode2 = Math.max(r4, r5);
        return mode2;
    L6:
        return size;
    L7:
        int mode3 = Math.max(r4, r5);
        return Math.min(size, mode3);
    }

    public static int A0y(int r4, int r5, int r6, int r7, boolean r8) {
        int r9 = Math.max(0, r4 - r6);
        int r3 = 0;
        int resultMode = 0;
        if (r8 == false) goto L19;
        if (r7 < 0) goto L9;
        r3 = r7;
        String[] r10 = A0J;
        String r11 = r10[5];
        String r12 = r10[1];
        int resultSize = r11.length();
        int size = r12.length();
        if (resultSize != size) goto L8;
        A0J[6] = "ru0BYCJI67FO4KgBABZqajada";
        resultMode = 1073741824;
    L31:
        int size2 = View.MeasureSpec.makeMeasureSpec(r3, resultMode);
        return size2;
    L8:
        throw new RuntimeException();
    L9:
        if (r7 != (-1)) goto L17;
        switch(r5) {
            case -2147483648: goto L16;
            case 0: goto L12;
            case 1073741824: goto L16;
            default: goto L31;
        };
    L12:
        r3 = 0;
        int resultSize2 = A0J[3].length();
        if (resultSize2 == 28) goto L15;
        A0J[7] = "Nw";
        resultMode = 0;
        goto L31
    L15:
        resultMode = 0;
        goto L31
    L16:
        r3 = r9;
        resultMode = r5;
        goto L31
    L17:
        if (r7 != (-2)) goto L31;
        r3 = 0;
        resultMode = 0;
        goto L31
    L19:
        if (r7 < 0) goto L21;
        r3 = r7;
        resultMode = 1073741824;
        goto L31
    L21:
        if (r7 != (-1)) goto L23;
        r3 = r9;
        resultMode = r5;
        goto L31
    L23:
        if (r7 != (-2)) goto L31;
        r3 = r9;
        if (r5 != Integer.MIN_VALUE) goto L27;
    L28:
        resultMode = Integer.MIN_VALUE;
        goto L31
    L27:
        if (r5 == 1073741824) goto L28;
        resultMode = 0;
        goto L31
    }

    private final int A0z(View r3) {
        return ((C1963ix) r3.getLayoutParams()).A03.bottom;
    }

    private final int A10(View r3) {
        return ((C1963ix) r3.getLayoutParams()).A03.left;
    }

    private final int A11(View r3) {
        return ((C1963ix) r3.getLayoutParams()).A03.right;
    }

    private final int A12(View r3) {
        return ((C1963ix) r3.getLayoutParams()).A03.top;
    }

    private final int A13(C1970j4 r3, C1977jB r4) {
        return 0;
    }

    private final void A16(int r3) {
        A19(r3, A20(r3));
    }

    private final void A17(int r3) {
        View child = A20(r3);
        if (child == null) goto L6;
        this.A01.A0D(r3);
        return;
    }

    private final void A18(int r5, int r6) {
        View view = A20(r5);
        if (view == null) goto L7;
        A16(r5);
        A1B(view, r6);
        return;
    L7:
        throw new IllegalArgumentException(A14(85, 44, 79) + r5 + this.A03.toString());
    }

    private void A19(int r3, View r4) {
        this.A01.A0C(r3);
    }

    private final void A1A(View r3) {
        this.A01.A0F(r3);
    }

    private final void A1B(View r3, int r4) {
        A1C(r3, r4, (C1963ix) r3.getLayoutParams());
    }

    private final void A1C(View r6, int r7, C1963ix r8) {
        AbstractC1980jE r4 = C7N.A0F(r6);
        if (r4.A0n() == false) goto L7;
        this.A03.A0t.A09(r4);
    L5:
        this.A01.A0H(r6, r7, r8, r4.A0n());
        return;
    L7:
        C1988jM r3 = this.A03.A0t;
        String[] r5 = A0J;
        String r9 = r5[5];
        String r10 = r5[1];
        if (r9.length() != r10.length()) goto L10;
        A0J[0] = "mtQ3Ck4zhf6OC1ISSa3eadAcnNcPftbe";
        r3.A0A(r4);
        goto L5
    L10:
        throw new RuntimeException();
    }

    private void A1D(View r9, int r10, boolean r11) {
        AbstractC1980jE r3 = C7N.A0F(r9);
        if (r11 == false) goto L5;
    L6:
        this.A03.A0t.A09(r3);
    L7:
        C1963ix r5 = (C1963ix) r9.getLayoutParams();
        if (r3.A0t() == true) goto L12;
        if (r3.A0o() == true) goto L12;
        ViewParent r7 = r9.getParent();
        C7N r6 = this.A03;
        String[] r4 = A0J;
        if (r4[5].length() != r4[1].length()) goto L23;
        A0J[7] = "5ABI9jSeQ";
        if (r7 != r6) goto L32;
        int currentIndex = this.A01.A07(r9);
        if (r10 != (-1)) goto L29;
        r10 = this.A01.A05();
    L29:
        if (currentIndex == (-1)) goto L39;
        if (currentIndex == r10) goto L16;
        this.A03.A06.A18(currentIndex, r10);
    L16:
        if (r5.A02 == false) goto L40;
        r3.A0H.invalidate();
        r5.A02 = false;
        return;
    L40:
        return;
    L39:
        throw new IllegalStateException(A14(0, 85, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE) + this.A03.indexOfChild(r9) + this.A03.A1L());
    L32:
        this.A01.A0I(r9, r10, false);
        r5.A01 = true;
        if (this.A02 == null) goto L16;
        if (this.A02.A0O() == false) goto L16;
        this.A02.A0K(r9);
        goto L16
    L23:
        throw new RuntimeException();
    L12:
        if (r3.A0o() == false) goto L19;
        r3.A0d();
    L14:
        this.A01.A0H(r9, r10, r9.getLayoutParams(), false);
        goto L16
    L19:
        r3.A0Z();
        goto L14
    L5:
        if (r3.A0n() == true) goto L6;
        this.A03.A0t.A0A(r3);
        goto L7
    }

    private final void A1E(View r3, Rect r4) {
        C7N.A0o(r3, r4);
    }

    public static /* synthetic */ void A1F(AbstractC1962iw r3, AbstractC1975j9 r4) {
        r3.A1J(r4);
    }

    private void A1G(C1970j4 r3, int r4, View r5) {
        AbstractC1980jE r6 = C7N.A0F(r5);
        if (r6.A0s() == false) goto L6;
        return;
    L6:
        if (r6.A0m() == true) goto L8;
    L13:
        A16(r4);
        r3.A0X(r5);
        this.A03.A0t.A0C(r6);
        return;
    L8:
        if (r6.A0n() == true) goto L13;
        if (this.A03.A04.A0O() == true) goto L13;
        A17(r4);
        r3.A0c(r6);
    }

    private final void A1H(C1970j4 r5, C1977jB r6, AccessibilityEvent r7) {
        if (this.A03 == null) goto L5;
        if (r7 == null) goto L28;
        C7N r3 = this.A03;
        if (A0J[6].length() == 1) goto L27;
        String[] r4 = A0J;
        r4[2] = "A1LbQwkKC8kdEmdjm";
        r4[4] = "mpAFCzQjd";
        boolean r8 = true;
        if (r3.canScrollVertically(1) == false) goto L11;
    L16:
        r7.setScrollable(r8);
        if (A0J[7].length() == 8) goto L23;
        A0J[0] = "LKoEdNrfwYhRE769hHSL4lsoF7TmWWKx";
        if (this.A03.A04 == null) goto L29;
    L20:
        r7.setItemCount(this.A03.A04.A0B());
        return;
    L29:
        return;
    L23:
        if (this.A03.A04 != null) goto L20;
        return;
    L11:
        if (this.A03.canScrollVertically(-1) == true) goto L16;
        if (this.A03.canScrollHorizontally(-1) == true) goto L16;
        if (this.A03.canScrollHorizontally(1) == true) goto L16;
        r8 = false;
        goto L16
    L27:
        throw new RuntimeException();
    L28:
        return;
    }

    private final void A1I(C1970j4 r5, C1977jB r6, C1906i0 r7) {
        if (this.A03.canScrollVertically(-1) == false) goto L5;
    L6:
        r7.A0N(8192);
        r7.A0R(true);
    L8:
        if (this.A03.canScrollVertically(1) == false) goto L10;
    L11:
        r7.A0N(4096);
        String[] r3 = A0J;
        String r4 = r3[5];
        String r8 = r3[1];
        if (r4.length() != r8.length()) goto L14;
        String[] r9 = A0J;
        r9[2] = "WKK7ZU1nOyoZ4isR3";
        r9[4] = "S1xUaVTVF";
        r7.A0R(true);
    L16:
        C1903hx collectionInfo = C1903hx.A00(A1q(r5, r6), A1p(r5, r6), A1M(r5, r6), A13(r5, r6));
        r7.A0P(collectionInfo);
        return;
    L14:
        throw new RuntimeException();
    L10:
        if (this.A03.canScrollHorizontally(1) == false) goto L16;
    L5:
        if (this.A03.canScrollHorizontally(-1) == false) goto L8;
        goto L6
    }

    private void A1J(AbstractC1975j9 r3) {
        if (this.A02 != r3) goto L6;
        this.A02 = null;
        return;
    }

    private final boolean A1K() {
        if (this.A02 != null) goto L5;
    L8:
        return false;
    L5:
        if (this.A02.A0O() == false) goto L8;
        return true;
    }

    public static boolean A1L(int r4, int r5, int r6) {
        int r3 = View.MeasureSpec.getMode(r5);
        int r7 = View.MeasureSpec.getSize(r5);
        if (r6 <= 0) goto L7;
        if (r4 == r6) goto L7;
        return false;
    L7:
        switch(r3) {
            case -2147483648: goto L13;
            case 0: goto L12;
            case 1073741824: goto L9;
            default: goto L8;
        };
    L8:
        return false;
    L9:
        if (r7 != r4) goto L16;
        return true;
    L16:
        return false;
    L12:
        return true;
    L13:
        if (r7 < r4) goto L17;
        return true;
    L17:
        return false;
    }

    private final boolean A1M(C1970j4 r3, C1977jB r4) {
        return false;
    }

    private final boolean A1N(C1970j4 r8, C1977jB r9, int r10, Bundle r11) {
        if (this.A03 != null) goto L5;
        return false;
    L5:
        int r5 = 0;
        int r4 = 0;
        switch(r10) {
            case 4096: goto L17;
            case 8192: goto L11;
            default: goto L7;
        };
    L7:
        if (r5 != 0) goto L22;
        if (r4 != 0) goto L22;
        return false;
    L22:
        C7N r3 = this.A03;
        if (A0J[7].length() == 8) goto L27;
        A0J[7] = "6TTpYbQ6a4";
        r3.scrollBy(r4, r5);
        return true;
    L27:
        throw new RuntimeException();
    L11:
        if (this.A03.canScrollVertically(-1) == false) goto L14;
        int r6 = A1U();
        int vScroll = A1d();
        int r7 = r6 - vScroll;
        int vScroll2 = A1a();
        r5 = -(r7 - vScroll2);
    L14:
        if (this.A03.canScrollHorizontally(-1) == false) goto L7;
        int r12 = A1e();
        int vScroll3 = A1b();
        int r13 = r12 - vScroll3;
        int vScroll4 = A1c();
        r4 = -(r13 - vScroll4);
        goto L7
    L17:
        if (this.A03.canScrollVertically(1) == false) goto L20;
        int r14 = A1U();
        int vScroll5 = A1d();
        int r15 = r14 - vScroll5;
        int vScroll6 = A1a();
        r5 = r15 - vScroll6;
    L20:
        if (this.A03.canScrollHorizontally(1) == false) goto L7;
        int r16 = A1e();
        int vScroll7 = A1b();
        int r17 = r16 - vScroll7;
        int vScroll8 = A1c();
        r4 = r17 - vScroll8;
        goto L7
    }

    private final boolean A1O(C1970j4 r3, C1977jB r4, View r5, int r6, Bundle r7) {
        return false;
    }

    private boolean A1P(C7N r9, int r10, int r11) {
        View r7 = r9.getFocusedChild();
        if (r7 != null) goto L5;
        return false;
    L5:
        int parentBottom = A1b();
        int parentRight = A1d();
        int parentTop = A1e();
        int parentTop2 = parentTop - A1c();
        int parentLeft = A1U();
        int parentLeft2 = parentLeft - A1a();
        Rect r3 = this.A03.A0p;
        A1E(r7, r3);
        if ((r3.left - r10) < parentTop2) goto L8;
    L13:
        return false;
    L8:
        if ((r3.right - r10) <= parentBottom) goto L13;
        if ((r3.top - r11) >= parentLeft2) goto L13;
        if ((r3.bottom - r11) <= parentRight) goto L13;
        if (A0J[3].length() == 28) goto L19;
        A0J[0] = "D1nd79aIos3YYe4Hq7EzCaafqnQh2NEe";
        return true;
    L19:
        throw new RuntimeException();
    }

    @Deprecated
    private final boolean A1Q(C7N r3, View r4, View r5) {
        if (A1K() == false) goto L5;
    L6:
        return true;
    L5:
        if (r3.A1z() == true) goto L6;
        return false;
    }

    private int[] A1R(View r15, Rect r16) {
        int[] r4 = new int[2];
        int offScreenRight = A1b();
        int offScreenTop = A1d();
        int dy = A1e() - A1c();
        int offScreenLeft = A1U() - A1a();
        int childBottom = (r15.getLeft() + r16.left) - r15.getScrollX();
        int childRight = (r15.getTop() + r16.top) - r15.getScrollY();
        int childTop = r16.width() + childBottom;
        int parentLeft = r16.height();
        int childLeft = Math.min(0, childBottom - offScreenRight);
        int parentBottom = Math.min(0, childRight - offScreenTop);
        int parentTop = Math.max(0, childTop - dy);
        int parentLeft2 = Math.max(0, (parentLeft + childRight) - offScreenLeft);
        if (A1X() != 1) goto L12;
        if (parentTop == 0) goto L11;
    L5:
        if (parentBottom == 0) goto L10;
    L6:
        r4[0] = parentTop;
        r4[1] = parentBottom;
        if (A0J[0].charAt(31) == 'p') goto L16;
        A0J[0] = "97vXAXgJ0WxvI5IvBZpOR2Ky1DZNuVnu";
        return r4;
    L16:
        throw new RuntimeException();
    L10:
        parentBottom = Math.min(childRight - offScreenTop, parentLeft2);
        goto L6
    L11:
        parentTop = Math.max(childLeft, childTop - dy);
        goto L5
    L12:
        if (childLeft == 0) goto L14;
        parentTop = childLeft;
        goto L5
    L14:
        parentTop = Math.min(childBottom - offScreenRight, parentTop);
        goto L5
    }

    public final int A1S() {
        return -1;
    }

    public final int A1T() {
        if (this.A01 != null) goto L5;
        return 0;
    L5:
        return this.A01.A05();
    }

    public final int A1U() {
        return this.A0A;
    }

    public final int A1V() {
        return this.A0B;
    }

    public final int A1W() {
        if (this.A03 == null) goto L9;
        AbstractC1950ik a3 = this.A03.getAdapter();
    L5:
        if (a3 != null) goto L7;
        return 0;
    L7:
        return a3.A0B();
    L9:
        a3 = null;
        goto L5
    }

    public final int A1X() {
        return AbstractC1882hb.A01(this.A03);
    }

    public final int A1Y() {
        return AbstractC1882hb.A02(this.A03);
    }

    public final int A1Z() {
        return AbstractC1882hb.A03(this.A03);
    }

    public final int A1a() {
        if (this.A03 != null) goto L5;
        return 0;
    L5:
        return this.A03.getPaddingBottom();
    }

    public final int A1b() {
        if (this.A03 != null) goto L5;
        return 0;
    L5:
        return this.A03.getPaddingLeft();
    }

    public final int A1c() {
        if (this.A03 != null) goto L5;
        return 0;
    L5:
        return this.A03.getPaddingRight();
    }

    public final int A1d() {
        if (this.A03 != null) goto L5;
        return 0;
    L5:
        return this.A03.getPaddingTop();
    }

    public final int A1e() {
        return this.A0C;
    }

    public final int A1f() {
        return this.A0D;
    }

    public final int A1i(View r3) {
        return r3.getBottom() + A0z(r3);
    }

    public final int A1j(View r3) {
        return r3.getLeft() - A10(r3);
    }

    public final int A1k(View r4) {
        Rect r3 = ((C1963ix) r4.getLayoutParams()).A03;
        return (r4.getMeasuredHeight() + r3.top) + r3.bottom;
    }

    public final int A1l(View r4) {
        Rect r3 = ((C1963ix) r4.getLayoutParams()).A03;
        return (r4.getMeasuredWidth() + r3.left) + r3.right;
    }

    public final int A1m(View r3) {
        return r3.getRight() + A11(r3);
    }

    public final int A1n(View r3) {
        return r3.getTop() - A12(r3);
    }

    public final int A1o(View r3) {
        return ((C1963ix) r3.getLayoutParams()).A00();
    }

    public int A1p(C1970j4 r3, C1977jB r4) {
        if (this.A03 != null) goto L5;
    L6:
        return 1;
    L5:
        if (this.A03.A04 == null) goto L6;
        if (A2v() == true) goto L10;
        return 1;
    L10:
        return this.A03.A04.A0B();
    }

    public int A1q(C1970j4 r3, C1977jB r4) {
        if (this.A03 != null) goto L5;
    L6:
        return 1;
    L5:
        if (this.A03.A04 == null) goto L6;
        if (A2w() == true) goto L10;
        return 1;
    L10:
        return this.A03.A04.A0B();
    }

    public final View A1y() {
        if (this.A03 != null) goto L5;
        return null;
    L5:
        View r3 = this.A03.getFocusedChild();
        String[] r4 = A0J;
        String r5 = r4[5];
        String r6 = r4[1];
        if (r5.length() != r6.length()) goto L8;
        A0J[3] = "iiKud1wfkCloFGZ1U";
        if (r3 == null) goto L15;
        C1926iK r7 = this.A01;
        String[] r8 = A0J;
        String r9 = r8[5];
        String r10 = r8[1];
        if (r9.length() == r10.length()) goto L16;
        A0J[0] = "7ET4ZuKdeEmot2qkcvXky1gJdqYIXUUX";
        if (r7.A0K(r3) == true) goto L15;
    L19:
        return r3;
    L16:
        A0J[7] = "xPYIlKgRfeB9qWlMIQGlIgoODb";
        if (r7.A0K(r3) == false) goto L19;
    L15:
        return null;
    L8:
        throw new RuntimeException();
    }

    public View A1z(int r6) {
        int r4 = A1T();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L16;
        View child = A20(r3);
        AbstractC1980jE r5 = C7N.A0F(child);
        if (r5 == null) goto L6;
        int childCount = r5.A0T();
        if (childCount != r6) goto L6;
        if (r5.A0s() == true) goto L6;
        if (this.A03.A0s.A07() == true) goto L15;
        if (r5.A0n() == true) goto L6;
    L15:
        return child;
    L6:
        r3 = r3 + 1;
        goto L3
    L16:
        return null;
    }

    public final View A20(int r3) {
        if (this.A01 != null) goto L5;
        return null;
    L5:
        return this.A01.A09(r3);
    }

    public final View A21(View r4) {
        if (this.A03 != null) goto L5;
        return null;
    L5:
        View r3 = this.A03.A1G(r4);
        if (r3 != null) goto L9;
        return null;
    L9:
        if (this.A01.A0K(r3) == false) goto L11;
        return null;
    L11:
        return r3;
    }

    public final View A22(View r3, int r4) {
        return null;
    }

    public C1963ix A25(Context r3, AttributeSet r4) {
        return new C1963ix(r3, r4);
    }

    public C1963ix A26(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof C1963ix) == false) goto L7;
        return new C1963ix((C1963ix) r3);
    L7:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new C1963ix((ViewGroup.MarginLayoutParams) r3);
    L11:
        return new C1963ix(r3);
    }

    public final void A27() {
        if (this.A02 == null) goto L6;
        this.A02.A0F();
        return;
    }

    public final void A28() {
        if (this.A03 == null) goto L6;
        this.A03.requestLayout();
        return;
    }

    public final void A29(int r3) {
        if (this.A03 == null) goto L6;
        this.A03.A1X(r3);
        return;
    }

    public final void A2A(int r3) {
        if (this.A03 == null) goto L6;
        this.A03.A1Y(r3);
        return;
    }

    public final void A2C(int r3, int r4) {
        this.A0C = View.MeasureSpec.getSize(r3);
        this.A0D = View.MeasureSpec.getMode(r3);
        if (this.A0D == 0) goto L5;
    L7:
        this.A0A = View.MeasureSpec.getSize(r4);
        this.A0B = View.MeasureSpec.getMode(r4);
        if (this.A0B == 0) goto L10;
        return;
    L10:
        if (C7N.A1B == true) goto L14;
        this.A0A = 0;
        return;
    L14:
        return;
    L5:
        if (C7N.A1B == true) goto L7;
        this.A0C = 0;
        goto L7
    }

    public final void A2D(int r10, int r11) {
        int r8 = A1T();
        if (r8 != 0) goto L6;
        this.A03.A1e(r10, r11);
        return;
    L6:
        int r6 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxX = Integer.MIN_VALUE;
        int r7 = 0;
    L7:
        if (r7 >= r8) goto L21;
        View r3 = A20(r7);
        Rect r4 = this.A03.A0p;
        A1E(r3, r4);
        int count = r4.left;
        if (count >= r6) goto L11;
        r6 = r4.left;
    L11:
        int count2 = r4.right;
        if (count2 <= maxY) goto L14;
        maxY = r4.right;
    L14:
        int count3 = r4.top;
        if (count3 >= i3) goto L17;
        i3 = r4.top;
    L17:
        int count4 = r4.bottom;
        if (count4 <= maxX) goto L20;
        maxX = r4.bottom;
    L20:
        r7 = r7 + 1;
        goto L7
    L21:
        this.A03.A0p.set(r6, i3, maxY, maxX);
        String[] r5 = A0J;
        String r9 = r5[2];
        String r12 = r5[4];
        int minX = r9.length();
        int count5 = r12.length();
        if (minX == count5) goto L26;
        String[] r13 = A0J;
        r13[2] = "hT857kPIBtMq0qM94";
        r13[4] = "qfhhOTku3";
        A2I(this.A03.A0p, r10, r11);
        return;
    L26:
        throw new RuntimeException();
    }

    public final void A2E(int r3, int r4) {
        C7N.A0w(this.A03, r3, r4);
    }

    public final void A2H(int r3, C1970j4 r4) {
        View view = A20(r3);
        A17(r3);
        r4.A0Y(view);
    }

    public void A2I(Rect r4, int r5, int r6) {
        int usedHeight = (r4.width() + A1b()) + A1c();
        int r3 = r4.height();
        int usedWidth = A1d();
        int r7 = r3 + usedWidth;
        int usedWidth2 = A1a();
        int width = r7 + usedWidth2;
        int usedWidth3 = A1Z();
        int usedHeight2 = A0x(r5, usedHeight, usedWidth3);
        int usedWidth4 = A1Y();
        A2E(usedHeight2, A0x(r6, width, usedWidth4));
    }

    public final void A2K(View r3) {
        A2M(r3, -1);
    }

    public final void A2L(View r3) {
        A2N(r3, -1);
    }

    public final void A2M(View r3, int r4) {
        A1D(r3, r4, true);
    }

    public final void A2N(View r3, int r4) {
        A1D(r3, r4, false);
    }

    public final void A2O(View r8, int r9, int r10) {
        C1963ix r6 = (C1963ix) r8.getLayoutParams();
        Rect r3 = this.A03.A1F(r8);
        int r11 = r9 + (r3.left + r3.right);
        int r12 = r10 + (r3.top + r3.bottom);
        int r5 = A0y(A1e(), A1f(), (((A1b() + A1c()) + r6.leftMargin) + r6.rightMargin) + r11, r6.width, A2v());
        int r4 = A1U();
        int r7 = A1V();
        int widthSpec = A1d();
        int r13 = A0y(r4, r7, (((widthSpec + A1a()) + r6.topMargin) + r6.bottomMargin) + r12, r6.height, A2w());
        if (A2z(r8, r5, r13, r6) == false) goto L6;
        r8.measure(r5, r13);
        return;
    }

    public final void A2P(View r6, int r7, int r8, int r9, int r10) {
        C1963ix r4 = (C1963ix) r6.getLayoutParams();
        Rect r3 = r4.A03;
        r6.layout((r3.left + r7) + r4.leftMargin, (r3.top + r8) + r4.topMargin, (r9 - r3.right) - r4.rightMargin, (r10 - r3.bottom) - r4.bottomMargin);
    }

    public final void A2Q(View r3, Rect r4) {
        if (this.A03 != null) goto L6;
        r4.set(0, 0, 0, 0);
        return;
    L6:
        Rect insets = this.A03.A1F(r3);
        r4.set(insets);
    }

    public final void A2R(View r4, C1906i0 r5) {
        AbstractC1980jE r3 = C7N.A0F(r4);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.A0n() == false) goto L7;
        return;
    L7:
        if (this.A01.A0K(r3.A0H) == true) goto L12;
        A2b(this.A03.A0r, this.A03.A0s, r4, r5);
        return;
    }

    public final void A2S(View r3, C1970j4 r4) {
        A1A(r3);
        r4.A0Y(r3);
    }

    public final void A2T(View r8, boolean r9, Rect r10) {
        if (r9 == false) goto L14;
        Rect r5 = ((C1963ix) r8.getLayoutParams()).A03;
        r10.set(-r5.left, -r5.top, r8.getWidth() + r5.right, r8.getHeight() + r5.bottom);
    L5:
        if (this.A03 == null) goto L16;
        Matrix r3 = r8.getMatrix();
        if (r3 == null) goto L16;
        if (r3.isIdentity() == true) goto L16;
        RectF r6 = this.A03.A0q;
        r6.set(r10);
        r3.mapRect(r6);
        int r7 = (int) Math.floor(r6.left);
        int r4 = (int) Math.floor(r6.top);
        float r11 = r6.right;
        String[] r12 = A0J;
        if (r12[5].length() != r12[1].length()) goto L13;
        A0J[7] = "WbBFuKAltYM";
        r10.set(r7, r4, (int) Math.ceil(r11), (int) Math.ceil(r6.bottom));
        goto L16
    L13:
        throw new RuntimeException();
    L16:
        r10.offset(r8.getLeft(), r8.getTop());
        return;
    L14:
        r10.set(0, 0, r8.getWidth(), r8.getHeight());
        goto L5
    }

    public void A2U(AccessibilityEvent r3) {
        A1H(this.A03.A0r, this.A03.A0s, r3);
    }

    public final void A2V(C1906i0 r3) {
        A1I(this.A03.A0r, this.A03.A0s, r3);
    }

    public final void A2W(C1970j4 r7) {
        int r5 = r7.A0E();
        int r4 = r5 - 1;
    L3:
        if (r4 < 0) goto L14;
        View r3 = r7.A0G(r4);
        AbstractC1980jE r6 = C7N.A0F(r3);
        if (r6.A0s() == true) goto L6;
        r6.A0k(false);
        if (r6.A0p() == false) goto L11;
        this.A03.removeDetachedView(r3, false);
    L11:
        if (this.A03.A05 == null) goto L13;
        this.A03.A05.A0L(r6);
    L13:
        r6.A0k(true);
        r7.A0W(r3);
    L6:
        r4 = r4 - 1;
        goto L3
    L14:
        r7.A0M();
        if (r5 <= 0) goto L21;
        this.A03.invalidate();
        return;
    }

    public final void A2X(C1970j4 r3) {
        int childCount = A1T();
        int i3 = childCount - 1;
    L3:
        if (i3 < 0) goto L5;
        A1G(r3, i3, A20(i3));
        i3 = i3 - 1;
        goto L3
    }

    public final void A2Y(C1970j4 r3) {
        int r4 = A1T() - 1;
    L3:
        if (r4 < 0) goto L8;
        if (C7N.A0F(A20(r4)).A0s() == true) goto L7;
        A2H(r4, r3);
    L7:
        r4 = r4 - 1;
        goto L3
    }

    public void A2a(C1970j4 r3, C1977jB r4, int r5, int r6) {
        this.A03.A1e(r5, r6);
    }

    public void A2b(C1970j4 r10, C1977jB r11, View r12, C1906i0 r13) {
        if (A2w() == false) goto L13;
        int r3 = A1o(r12);
    L6:
        if (A2v() == false) goto L12;
        int r5 = A1o(r12);
    L8:
        String[] r4 = A0J;
        String r6 = r4[5];
        String r7 = r4[1];
        if (r6.length() != r7.length()) goto L11;
        A0J[3] = "h476R5jl";
        C1904hy itemInfo = C1904hy.A00(r3, 1, r5, 1, false, false);
        r13.A0Q(itemInfo);
        return;
    L11:
        throw new RuntimeException();
    L12:
        r5 = 0;
        goto L8
    L13:
        r3 = 0;
        goto L6
    }

    public final void A2c(AbstractC1975j9 r3) {
        if (this.A02 != null) goto L5;
    L9:
        this.A02 = r3;
        this.A02.A0M(this.A03, this);
        return;
    L5:
        if (r3 == this.A02) goto L9;
        if (this.A02.A0O() == false) goto L9;
        this.A02.A0F();
        goto L9
    }

    public void A2d(C1977jB r3) {
    }

    public void A2e(C7N r3) {
    }

    public final void A2f(C7N r3) {
        this.A07 = true;
    }

    public final void A2g(C7N r4) {
        A2C(View.MeasureSpec.makeMeasureSpec(r4.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r4.getHeight(), 1073741824));
    }

    public final void A2h(C7N r3) {
        if (r3 != null) goto L6;
        this.A03 = null;
        this.A01 = null;
        this.A0C = 0;
        this.A0A = 0;
    L4:
        this.A0D = 1073741824;
        this.A0B = 1073741824;
        return;
    L6:
        this.A03 = r3;
        this.A01 = r3.A01;
        this.A0C = r3.getWidth();
        this.A0A = r3.getHeight();
        goto L4
    }

    public void A2i(C7N r3, int r4, int r5) {
    }

    public void A2j(C7N r3, int r4, int r5) {
    }

    public void A2k(C7N r3, int r4, int r5, int r6) {
    }

    public void A2l(C7N r3, int r4, int r5, Object r6) {
    }

    public void A2m(C7N r3, C1970j4 r4) {
    }

    public final void A2n(C7N r3, C1970j4 r4) {
        this.A07 = false;
        A2m(r3, r4);
    }

    public void A2p(String r3) {
        if (this.A03 == null) goto L6;
        this.A03.A1u(r3);
        return;
    }

    public final void A2q(boolean r3) {
        this.A06 = r3;
    }

    public final boolean A2r() {
        int r3 = A1T();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        ViewGroup.LayoutParams r5 = A20(r4).getLayoutParams();
        int childCount = r5.width;
        if (childCount >= 0) goto L10;
        int childCount2 = r5.height;
        if (childCount2 >= 0) goto L10;
        return true;
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        return false;
    }

    public final boolean A2s() {
        if (this.A03 != null) goto L5;
    L8:
        return false;
    L5:
        if (this.A03.A0B == false) goto L8;
        return true;
    }

    public final boolean A2t() {
        return this.A0E;
    }

    public final boolean A2y(int r3, Bundle r4) {
        return A1N(this.A03.A0r, this.A03.A0s, r3, r4);
    }

    public final boolean A2z(View r3, int r4, int r5, C1963ix r6) {
        if (r3.isLayoutRequested() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.A0F == false) goto L10;
        if (A1L(r3.getWidth(), r4, r6.width) == false) goto L10;
        if (A1L(r3.getHeight(), r5, r6.height) == false) goto L10;
        return false;
    }

    public final boolean A30(View r5, int r6, int r7, C1963ix r8) {
        if (this.A0F == false) goto L10;
        boolean r3 = A1L(r5.getMeasuredWidth(), r6, r8.width);
        if (A0J[3].length() == 28) goto L14;
        A0J[3] = "C2e";
        if (r3 == false) goto L10;
        if (A1L(r5.getMeasuredHeight(), r7, r8.height) == false) goto L10;
        return false;
    L14:
        throw new RuntimeException();
    L10:
        return true;
    }

    public final boolean A31(View r7, int r8, Bundle r9) {
        return A1O(this.A03.A0r, this.A03.A0s, r7, r8, r9);
    }

    public final boolean A32(View r4, boolean r5, boolean r6) {
        if (this.A04.A01(r4, 24579) == true) goto L5;
    L9:
        boolean r3 = false;
    L7:
        if (r5 == false) goto L10;
        return r3;
    L10:
        if (r3 == true) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (this.A05.A01(r4, 24579) == false) goto L9;
        r3 = true;
        goto L7
    }

    public boolean A33(C1963ix r3) {
        if (r3 == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A34(C7N r7, View r8, Rect r9, boolean r10) {
        return A35(r7, r8, r9, r10, false);
    }

    public final boolean A35(C7N r6, View r7, Rect r8, boolean r9, boolean r10) {
        int[] scrollAmount = A1R(r7, r8);
        int r3 = scrollAmount[0];
        int r4 = scrollAmount[1];
        if (r10 == true) goto L5;
    L6:
        if (r3 != 0) goto L8;
        if (r4 != 0) goto L8;
    L12:
        return false;
    L8:
        if (r9 == false) goto L11;
        r6.scrollBy(r3, r4);
    L10:
        return true;
    L11:
        r6.A1i(r3, r4);
        goto L10
    L5:
        if (A1P(r6, r3, r4) == false) goto L12;
        goto L6
    }

    public final boolean A36(C7N r3, C1977jB r4, View r5, View r6) {
        return A1Q(r3, r5, r6);
    }

    public final boolean A37(C7N r3, ArrayList<View> views, int r4, int r5) {
        return false;
    }
}
