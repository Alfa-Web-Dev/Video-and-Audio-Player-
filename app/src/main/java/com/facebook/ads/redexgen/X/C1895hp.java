package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$DecorView;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1895hp extends ViewGroup {
    public static byte[] A0s;
    public static String[] A0t;
    public static final int[] A0u = null;
    public static final Interpolator A0v = null;
    public static final C1894ho A0w = null;
    public static final Comparator<C1887hh> A0x = null;
    public int A00;
    public AbstractC1867hM A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public Drawable A0S;
    public Parcelable A0T;
    public VelocityTracker A0U;
    public EdgeEffect A0V;
    public EdgeEffect A0W;
    public Scroller A0X;
    public InterfaceC1890hk A0Y;
    public C1892hm A0Z;
    public ClassLoader A0a;
    public ArrayList<View> A0b;
    public List<ViewPager.OnAdapterChangeListener> A0c;
    public List<InterfaceC1890hk> A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public final Rect A0o;
    public final C1887hh A0p;
    public final Runnable A0q;
    public final ArrayList<C1887hh> A0r;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C1887hh A05() {
        int r3 = getClientWidth();
        float r6 = 0.0f;
        if (r3 <= 0) goto L34;
        float r7 = getScrollX() / r3;
    L5:
        if (r3 <= 0) goto L7;
        r6 = this.A0M / r3;
    L7:
        int r9 = -1;
        float r4 = 0.0f;
        float r8 = 0.0f;
        boolean r5 = true;
        C1887hh r10 = null;
        int r11 = 0;
    L9:
        if (r11 >= this.A0r.size()) goto L36;
        C1887hh r12 = this.A0r.get(r11);
        if (r5 == false) goto L13;
    L15:
        r4 = r12.A00;
        float r13 = (r12.A01 + r4) + r6;
        if (r5 == true) goto L24;
        String[] r14 = A0t;
        if (r14[4].length() != r14[5].length()) goto L20;
        String[] r15 = A0t;
        r15[3] = "VrUwTTzuyHD2SkMMCenWDHvarMqbXCCI";
        r15[6] = "LX2NnyEsDXWEx3dFbPH8p7fzI1U1dTZ8";
        if (r7 >= r4) goto L24;
        return r10;
    L20:
        throw new RuntimeException();
    L24:
        if (r7 < r13) goto L29;
        int r16 = this.A0r.size() - 1;
        String[] r17 = A0t;
        if (r17[3].charAt(15) == r17[6].charAt(15)) goto L30;
        A0t[2] = "sbP3P6ChvdnfvWI";
        if (r11 == r16) goto L29;
    L33:
        r5 = false;
        r9 = r12.A02;
        r8 = r12.A01;
        r10 = r12;
        r11 = r11 + 1;
        goto L9
    L30:
        A0t[1] = "kvGf4Zg53U8bz7GLeUNnCLzy4o";
        if (r11 != r16) goto L33;
    L29:
        return r12;
    L13:
        if (r12.A02 == (r9 + 1)) goto L15;
        r12 = this.A0p;
        r12.A00 = (r4 + r8) + r6;
        r12.A02 = r9 + 1;
        r12.A01 = this.A01.A00(r12.A02);
        r11 = r11 - 1;
        goto L15
    L36:
        return r10;
    L34:
        r7 = 0.0f;
        goto L5
    }

    public static String A0A(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0s, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 104);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0E() {
        A0s = new byte[]{-99, -70, -69, -99, -62, -14, 3, 9, 7, 20, -62, 5, 14, 3, 21, 21, -36, -62, -48, 0, 17, 23, 21, 34, -48, 25, 20, -22, -48, -34, 14, 48, 45, 32, 42, 35, 43, 31, 50, 39, 33, -34, 31, 34, 31, 46, 50, 35, 48, -8, -34, -30, 54, 49, 49, -30, 53, 47, 35, 46, 46, -3, -30, 38, 39, 40, 35, 55, 46, 54, 43, 48, 41, -30, 54, 49, -30, -66, -78, -8, 1, 7, 0, -10, -52, -78, -69, -39, -26, -26, -25, -20, -104, -39, -36, -36, -104, -24, -39, -33, -35, -22, -104, -36, -35, -37, -25, -22, -104, -18, -31, -35, -17, -104, -36, -19, -22, -31, -26, -33, -104, -28, -39, -15, -25, -19, -20, -10, 9, 21, 25, 9, 23, 24, 9, 8, -60, 19, 10, 10, 23, 7, 22, 9, 9, 18, -60, 20, 5, 11, 9, -60, 16, 13, 17, 13, 24, -60, -10, 10, 7, -62, 3, 18, 18, 14, 11, 5, 3, 22, 11, 17, 16, -55, 21, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -62, 5, 10, 3, 16, 9, 7, 6, -62, 22, 10, 7, -62, 3, 6, 3, 18, 22, 7, 20, -55, 21, -62, 5, 17, 16, 22, 7, 16, 22, 21, -62, 25, 11, 22, 10, 17, 23, 22, -62, 5, 3, 14, 14, 11, 16, 9, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -59, 16, 17, 22, 11, 8, 27, -26, 3, 22, 3, -11, 7, 22, -27, 10, 3, 16, 9, 7, 6, -61, -62, -25, 26, 18, 7, 5, 22, 7, 6, -62, 3, 6, 3, 18, 22, 7, 20, -62, 11, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -62, -19, 0, -4, 14, -25, -8, -2, -4, 9, 25, 42, 42, 39, 47, 11, 27, 42, 39, 36, 36, -40, 44, 42, 33, 29, 28, -40, 44, 39, -40, 30, 33, 38, 28, -40, 30, 39, 27, 45, 43, -40, 26, 25, 43, 29, 28, -40, 39, 38, -40, 38, 39, 38, -27, 27, 32, 33, 36, 28, -40, 27, 45, 42, 42, 29, 38, 44, -40, 30, 39, 27, 45, 43, 29, 28, -40, 46, 33, 29, 47, -40, 76, 75, 30, 65, 62, 77, 81, 66, 79, 32, 69, 62, 75, 68, 66, 65, 19, 18, -12, 5, 11, 9, -9, 7, 22, 19, 16, 16, 9, 8, -60, 8, 13, 8, -60, 18, 19, 24, -60, 7, 5, 16, 16, -60, 23, 25, 20, 9, 22, 7, 16, 5, 23, 23, -60, 13, 17, 20, 16, 9, 17, 9, 18, 24, 5, 24, 13, 19, 18, 85, 83, 66, 79, 84, 71, 80, 83, 78, 49, 66, 72, 70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A0L(int r14, int r15, int r16) {
        if (getChildCount() != 0) goto L7;
        setScrollingCacheEnabled(false);
        return;
    L7:
        if (this.A0X != null) goto L9;
    L23:
        boolean r3 = false;
    L11:
        if (r3 == true) goto L13;
        int r8 = getScrollX();
    L16:
        int r9 = getScrollY();
        int r10 = r14 - r8;
        int r11 = r15 - r9;
        if (r10 != 0) goto L24;
        if (r11 != 0) goto L24;
        A0T(false);
        A0h();
        setScrollState(0);
        return;
    L24:
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int r4 = getClientWidth();
        int r7 = r4 / 2;
        float r6 = r7 + (r7 * A02(Math.min(1.0f, (Math.abs(r10) * 1.0f) / r4)));
        int r5 = Math.abs(r16);
        if (r5 <= 0) goto L31;
        float r12 = r6 / r5;
        if (A0t[1].length() == 12) goto L33;
        String[] r13 = A0t;
        r13[4] = "";
        r13[5] = "";
        int r17 = Math.round(Math.abs(r12) * 1000.0f) * 4;
    L29:
        int r18 = Math.min(r17, 600);
        this.A0j = false;
        this.A0X.startScroll(r8, r9, r10, r11, r18);
        AbstractC1882hb.A07(this);
        return;
    L33:
        throw new RuntimeException();
    L31:
        r17 = (int) ((1.0f + (Math.abs(r10) / (this.A0M + (r4 * this.A01.A00(this.A00))))) * 100.0f);
        goto L29
    L13:
        if (this.A0j == false) goto L21;
        r8 = this.A0X.getCurrX();
    L15:
        this.A0X.abortAnimation();
        setScrollingCacheEnabled(false);
        goto L16
    L21:
        r8 = this.A0X.getStartX();
        goto L15
    L9:
        if (this.A0X.isFinished() == true) goto L23;
        r3 = true;
        goto L11
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> r5) {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L13;
        View r4 = getChildAt(r3);
        if (r4.getVisibility() != 0) goto L12;
        C1887hh r6 = A09(r4);
        if (r6 == null) goto L12;
        if (r6.A02 != this.A00) goto L12;
        r4.addTouchables(r5);
    L12:
        r3 = r3 + 1;
        goto L4
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View
    public void onMeasure(int r16, int r17) {
        setMeasuredDimension(getDefaultSize(0, r16), getDefaultSize(0, r17));
        int r3 = getMeasuredWidth();
        this.A0I = Math.min(r3 / 10, this.A0E);
        int r4 = (r3 - getPaddingLeft()) - getPaddingRight();
        int r5 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r7 = getChildCount();
        int r6 = 0;
    L4:
        if (r6 >= r7) goto L51;
        View r8 = getChildAt(r6);
        if (r8.getVisibility() == 8) goto L40;
        C1888hi r9 = (C1888hi) r8.getLayoutParams();
        if (A0t[1].length() == 12) goto L62;
        String[] r10 = A0t;
        r10[4] = "";
        r10[5] = "";
        if (r9 == null) goto L40;
        if (r9.A05 == false) goto L40;
        int r11 = r9.A04 & 7;
        int r12 = r9.A04 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        int r13 = Integer.MIN_VALUE;
        int r14 = Integer.MIN_VALUE;
        if (r12 != 48) goto L16;
    L17:
        boolean r15 = true;
    L19:
        if (r11 != 3) goto L21;
    L22:
        boolean r18 = true;
    L23:
        if (r15 == false) goto L47;
        r13 = 1073741824;
    L26:
        if (r9.width == (-2)) goto L46;
        r13 = 1073741824;
        if (r9.width == (-1)) goto L45;
        int r19 = r9.width;
    L31:
        if (r9.height == (-2)) goto L44;
        r14 = 1073741824;
        if (r9.height == (-1)) goto L43;
        int r20 = r9.height;
        if (A0t[1].length() == 12) goto L37;
        A0t[1] = "VKsSzAx6pk9J5wmYrW5ACp";
    L37:
        r8.measure(View.MeasureSpec.makeMeasureSpec(r19, r13), View.MeasureSpec.makeMeasureSpec(r20, r14));
        if (r15 == false) goto L41;
        r5 = r5 - r8.getMeasuredHeight();
        goto L40
    L41:
        if (r18 == false) goto L40;
        r4 = r4 - r8.getMeasuredWidth();
        goto L40
    L43:
        r20 = r5;
        goto L37
    L44:
        r20 = r5;
        goto L37
    L45:
        r19 = r4;
        goto L31
    L46:
        r19 = r4;
        goto L31
    L47:
        if (r18 == false) goto L26;
        r14 = 1073741824;
        goto L26
    L21:
        if (r11 == 5) goto L22;
        r18 = false;
        goto L23
    L16:
        if (r12 == 80) goto L17;
        r15 = false;
    L62:
        throw new RuntimeException();
    L40:
        r6 = r6 + 1;
        goto L4
    L51:
        this.A0B = View.MeasureSpec.makeMeasureSpec(r4, 1073741824);
        this.A0A = View.MeasureSpec.makeMeasureSpec(r5, 1073741824);
        this.A0h = true;
        A0h();
        this.A0h = false;
        int r21 = getChildCount();
        int r22 = 0;
    L52:
        if (r22 >= r21) goto L65;
        View r23 = getChildAt(r22);
        if (r23.getVisibility() == 8) goto L64;
        C1888hi r110 = (C1888hi) r23.getLayoutParams();
        if (r110 != null) goto L58;
    L59:
        float r111 = r4;
        String[] r24 = A0t;
        if (r24[4].length() != r24[5].length()) goto L62;
        A0t[1] = "11cm9STM7FlxGR3";
        r23.measure(View.MeasureSpec.makeMeasureSpec((int) (r111 * r110.A00), 1073741824), this.A0A);
        goto L64
    L58:
        if (r110.A05 == false) goto L59;
    L64:
        r22 = r22 + 1;
        goto L52
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r10) {
        if (this.A0f == false) goto L6;
        return true;
    L6:
        if (r10.getAction() != 0) goto L11;
        if (r10.getEdgeFlags() == 0) goto L11;
        return false;
    L11:
        if (this.A01 != null) goto L13;
    L14:
        return false;
    L13:
        if (this.A01.A01() == 0) goto L14;
        if (this.A0U != null) goto L18;
        this.A0U = VelocityTracker.obtain();
    L18:
        this.A0U.addMovement(r10);
        boolean r7 = false;
        switch((r10.getAction() & 255)) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L29;
            case 3: goto L26;
            case 4: goto L20;
            case 5: goto L24;
            case 6: goto L23;
            default: goto L20;
        };
    L20:
        if (r7 == false) goto L22;
        AbstractC1882hb.A07(this);
    L22:
        return true;
    L23:
        A0R(r10);
        this.A05 = r10.getX(r10.findPointerIndex(this.A08));
        goto L20
    L24:
        int r3 = r10.getActionIndex();
        this.A05 = r10.getX(r3);
        this.A08 = r10.getPointerId(r3);
        goto L20
    L50:
        this.A0X.abortAnimation();
        this.A0m = false;
        A0h();
        float r4 = r10.getX();
        this.A03 = r4;
        this.A05 = r4;
        float r5 = r10.getY();
        this.A04 = r5;
        this.A06 = r5;
        this.A08 = r10.getPointerId(0);
        goto L20
    L26:
        if (this.A0i == false) goto L20;
        A0O(this.A00, true, 0, false);
        r7 = A0W();
        goto L20
    L29:
        if (this.A0i == true) goto L44;
        int r6 = r10.findPointerIndex(this.A08);
        if (r6 != (-1)) goto L33;
        r7 = A0W();
        goto L20
    L33:
        float r8 = r10.getX(r6);
        float r9 = Math.abs(r8 - this.A05);
        float r11 = r10.getY(r6);
        float r12 = Math.abs(r11 - this.A06);
        if (r9 <= this.A0R) goto L44;
        if (r9 <= r12) goto L44;
        this.A0i = true;
        A0V(true);
        if ((r8 - this.A03) <= 0.0f) goto L46;
        float r13 = this.A03 + this.A0R;
    L40:
        this.A05 = r13;
        this.A06 = r11;
        setScrollState(1);
        setScrollingCacheEnabled(true);
        ViewParent r14 = getParent();
        if (r14 == null) goto L44;
        r14.requestDisallowInterceptTouchEvent(true);
        goto L44
    L46:
        r13 = this.A03 - this.A0R;
    L44:
        if (this.A0i == false) goto L20;
        r7 = false | A0Z(r10.getX(r10.findPointerIndex(this.A08)));
        goto L20
    L48:
        if (this.A0i == false) goto L20;
        VelocityTracker r15 = this.A0U;
        r15.computeCurrentVelocity(1000, this.A0J);
        int r16 = (int) r15.getXVelocity(this.A08);
        this.A0m = true;
        int r17 = getClientWidth();
        int r18 = getScrollX();
        C1887hh r19 = A05();
        A0Q(A03(r19.A02, ((r18 / r17) - r19.A00) / (r19.A01 + (this.A0M / r17)), r16, (int) (r10.getX(r10.findPointerIndex(this.A08)) - this.A03)), true, true, r16);
        r7 = A0W();
        goto L20
    }

    static {
        A0t = new String[]{"Pb5dMBpLoD8olSqqN3M1wt71s6WfJWWx", "mawes8eGWKEfT5kg0DwbKE", "yCX0UAcI", "nBGVAWTalDrx8Q3Q0HTp4hPpqgaJoZ5h", "", "", "gKpLqM1fc4CgqUT7jB7tIrf4xsKdVFyY", "wKHjR3FqXT8StRIGs0zAAfuJmbbhub4H"};
        A0E();
        A0u = new int[]{R.attr.layout_gravity};
        A0x = new C1884hd();
        A0v = new InterpolatorC1885he();
        A0w = new C1894ho();
    }

    public C1895hp(Context r3) {
        super(r3);
        this.A0r = new ArrayList();
        this.A0p = new C1887hh();
        this.A0o = new Rect();
        this.A0O = -1;
        this.A0T = null;
        this.A0a = null;
        this.A02 = -3.4028235E38f;
        this.A07 = Float.MAX_VALUE;
        this.A0L = 1;
        this.A08 = -1;
        this.A0g = true;
        this.A0l = false;
        this.A0q = new RunnableC1886hf(this);
        this.A0P = 0;
        A0F();
    }

    private final float A02(float r4) {
        return (float) Math.sin((r4 - 0.5f) * 0.47123894f);
    }

    private int A03(int r4, float r5, int r6, int r7) {
        if (Math.abs(r7) > this.A0H) goto L5;
    L12:
        int targetPage = this.A00;
        if (r4 < targetPage) goto L16;
        float truncator = 0.4f;
    L15:
        r4 = ((int) (r5 + truncator)) + r4;
    L7:
        int targetPage2 = this.A0r.size();
        if (targetPage2 <= 0) goto L17;
        C1887hh lastItem = this.A0r.get(0);
        ArrayList<C1887hh> r3 = this.A0r;
        int targetPage3 = this.A0r.size();
        C1887hh r8 = r3.get(targetPage3 - 1);
        int r9 = lastItem.A02;
        int targetPage4 = r8.A02;
        return Math.max(r9, Math.min(r4, targetPage4));
    L17:
        return r4;
    L16:
        truncator = 0.6f;
        goto L15
    L5:
        if (Math.abs(r6) <= this.A0K) goto L12;
        if (r6 > 0) goto L7;
        r4 = r4 + 1;
        goto L7
    }

    private Rect A04(Rect r4, View r5) {
        if (r4 != null) goto L4;
        r4 = new Rect();
    L4:
        if (r5 != null) goto L7;
        r4.set(0, 0, 0, 0);
        return r4;
    L7:
        r4.left = r5.getLeft();
        r4.right = r5.getRight();
        r4.top = r5.getTop();
        r4.bottom = r5.getBottom();
        ViewParent r3 = r5.getParent();
    L9:
        if ((r3 instanceof ViewGroup) == false) goto L12;
        if (r3 == this) goto L12;
        ViewGroup r6 = (ViewGroup) r3;
        r4.left += r6.getLeft();
        r4.right += r6.getRight();
        r4.top += r6.getTop();
        r4.bottom += r6.getBottom();
        r3 = r6.getParent();
    L12:
        return r4;
    }

    private final C1887hh A06(int r4) {
        int r3 = 0;
    L3:
        int i3 = this.A0r.size();
        if (r3 >= i3) goto L9;
        C1887hh ii = this.A0r.get(r3);
        int i4 = ii.A02;
        if (i4 == r4) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return ii;
    L9:
        return null;
    }

    private final C1887hh A07(int r3, int r4) {
        C1887hh r5 = new C1887hh();
        r5.A02 = r3;
        r5.A03 = this.A01.A04(this, r3);
        r5.A01 = this.A01.A00(r3);
        if (r4 >= 0) goto L5;
    L6:
        this.A0r.add(r5);
    L7:
        return r5;
    L5:
        if (r4 >= this.A0r.size()) goto L6;
        this.A0r.add(r4, r5);
        goto L7
    }

    private final C1887hh A08(View r3) {
    L2:
        Object r4 = r3.getParent();
        if (r4 == this) goto L11;
        if (r4 == null) goto L7;
        if ((r4 instanceof View) == false) goto L15;
        r3 = (View) r4;
        goto L2
    L15:
        return null;
    L7:
        return null;
    L11:
        return A09(r3);
    }

    private final C1887hh A09(View r5) {
        int r3 = 0;
    L3:
        int i3 = this.A0r.size();
        if (r3 >= i3) goto L9;
        C1887hh r4 = this.A0r.get(r3);
        if (this.A01.A08(r5, r4.A03) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return r4;
    L9:
        String[] r6 = A0t;
        String r7 = r6[4];
        String r8 = r6[5];
        if (r7.length() != r8.length()) goto L12;
        A0t[1] = "T6ty";
        return null;
    L12:
        throw new RuntimeException();
    }

    private void A0B() {
        this.A0i = false;
        this.A0k = false;
        if (this.A0U == null) goto L10;
        this.A0U.recycle();
        String[] r3 = A0t;
        String r4 = r3[7];
        String r5 = r3[0];
        if (r4.charAt(10) != r5.charAt(10)) goto L7;
        A0t[1] = "yoRarqzFlsm2scdQtgnfRphmjo";
        this.A0U = null;
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0C() {
        int r3 = 0;
    L3:
        int i3 = getChildCount();
        if (r3 >= i3) goto L9;
        if (((C1888hi) getChildAt(r3).getLayoutParams()).A05 == true) goto L8;
        removeViewAt(r3);
        r3 = r3 - 1;
    L8:
        r3 = r3 + 1;
        goto L3
    }

    private void A0D() {
        if (this.A0F != 0) goto L5;
        return;
    L5:
        if (this.A0b != null) goto L10;
        this.A0b = new ArrayList();
    L7:
        int r3 = getChildCount();
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L11;
        View r5 = getChildAt(r4);
        this.A0b.add(r5);
        r4 = r4 + 1;
        goto L8
    L11:
        Collections.sort(this.A0b, A0w);
        return;
    L10:
        this.A0b.clear();
        goto L7
    }

    private final void A0F() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        setSaveEnabled(false);
        Context r4 = getContext();
        this.A0X = new Scroller(r4, A0v);
        ViewConfiguration r3 = ViewConfiguration.get(r4);
        float r5 = r4.getResources().getDisplayMetrics().density;
        this.A0R = r3.getScaledPagingTouchSlop();
        this.A0K = (int) (400.0f * r5);
        this.A0J = r3.getScaledMaximumFlingVelocity();
        this.A0V = new EdgeEffect(r4);
        this.A0W = new EdgeEffect(r4);
        this.A0H = (int) (25.0f * r5);
        this.A0C = (int) (2.0f * r5);
        this.A0E = (int) (16.0f * r5);
        AbstractC1882hb.A0B(this, new JD(this));
        if (AbstractC1882hb.A00(this) != 0) goto L5;
        AbstractC1882hb.A09(this, 1);
    L5:
        AbstractC1882hb.A0C(this, new JE(this));
    }

    private void A0G(int r4) {
        if (this.A0d == null) goto L7;
        int r3 = 0;
        int z2 = this.A0d.size();
    L5:
        if (r3 >= z2) goto L9;
        this.A0d.get(r3);
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    private void A0H(int r4) {
        if (this.A0d == null) goto L7;
        int r3 = 0;
        int z2 = this.A0d.size();
    L5:
        if (r3 >= z2) goto L9;
        this.A0d.get(r3);
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    private final void A0I(int r17) {
        C1887hh curItem = null;
        if (this.A00 == r17) goto L6;
        curItem = A06(this.A00);
        this.A00 = r17;
    L6:
        if (this.A01 != null) goto L10;
        A0D();
        return;
    L10:
        if (this.A0m == false) goto L14;
        A0D();
        return;
    L14:
        if (getWindowToken() != null) goto L16;
        return;
    L16:
        int r3 = this.A0L;
        int pos = Math.max(0, this.A00 - r3);
        int startPos = this.A01.A01();
        int endPos = Math.min(startPos - 1, this.A00 + r3);
        if (startPos != this.A0G) goto L164;
        C1887hh r6 = null;
        if (A0t[2].length() == 14) goto L126;
        A0t[1] = "Tot0RAE";
        int pageLimit = 0;
    L21:
        int curIndex = this.A0r.size();
        if (pageLimit >= curIndex) goto L28;
        C1887hh r4 = this.A0r.get(pageLimit);
        int r5 = r4.A02;
        int curIndex2 = this.A00;
        if (r5 >= curIndex2) goto L25;
        pageLimit = pageLimit + 1;
        goto L21
    L25:
        int r7 = r4.A02;
        int curIndex3 = this.A00;
        if (r7 != curIndex3) goto L28;
        r6 = r4;
    L28:
        if (r6 != null) goto L33;
        if (startPos <= 0) goto L33;
        int N = this.A00;
        if (A0t[1].length() == 12) goto L112;
        A0t[2] = "0";
        r6 = A07(N, pageLimit);
        goto L33
    L112:
        String[] r8 = A0t;
        r8[4] = "";
        r8[5] = "";
        r6 = A07(N, pageLimit);
    L33:
        if (r6 == null) goto L62;
        float r15 = 0.0f;
        int r9 = pageLimit - 1;
        if (r9 < 0) goto L111;
        C1887hh r11 = this.A0r.get(r9);
        String[] r10 = A0t;
        String r12 = r10[3];
        String r13 = r10[6];
        int r14 = r12.charAt(15);
        int curIndex4 = r13.charAt(15);
        if (r14 == curIndex4) goto L126;
        A0t[1] = "VNMCyWdkMCax4jTa2KYBa9F64T8dlp";
        C1887hh r16 = r11;
    L39:
        int r18 = getClientWidth();
        if (r18 > 0) goto L110;
        float r19 = 0.0f;
    L42:
        int curIndex5 = this.A00;
        int itemIndex = curIndex5 - 1;
    L43:
        if (itemIndex < 0) goto L48;
        if (r15 < r19) goto L120;
        if (itemIndex >= pos) goto L120;
        if (r16 == null) goto L48;
        int curIndex6 = r16.A02;
        if (itemIndex != curIndex6) goto L134;
        if (r16.A04 == true) goto L134;
        this.A0r.remove(r9);
        this.A01.A07(this, itemIndex, r16.A03);
        r9 = r9 - 1;
        pageLimit = pageLimit - 1;
        if (r9 < 0) goto L109;
        r16 = this.A0r.get(r9);
        goto L134
    L109:
        r16 = null;
    L134:
        itemIndex = itemIndex - 1;
    L120:
        if (r16 != null) goto L122;
    L127:
        r15 = r15 + A07(itemIndex, r9 + 1).A01;
        pageLimit = pageLimit + 1;
        if (r9 < 0) goto L130;
        r16 = this.A0r.get(r9);
        goto L134
    L130:
        r16 = null;
        goto L134
    L122:
        if (itemIndex != r16.A02) goto L127;
        r15 = r15 + r16.A01;
        String[] r20 = A0t;
        if (r20[7].charAt(10) != r20[0].charAt(10)) goto L126;
        String[] r21 = A0t;
        r21[4] = "";
        r21[5] = "";
        r9 = r9 - 1;
        if (r9 < 0) goto L135;
        r16 = this.A0r.get(r9);
        goto L134
    L135:
        r16 = null;
    L48:
        float r110 = r6.A01;
        int r111 = pageLimit + 1;
        if (r110 >= 2.0f) goto L61;
        int curIndex7 = this.A0r.size();
        if (r111 >= curIndex7) goto L101;
        C1887hh ii = this.A0r.get(r111);
    L53:
        if (r18 > 0) goto L96;
        float leftWidthNeeded = 0.0f;
    L55:
        int curIndex8 = this.A00;
        int r22 = curIndex8 + 1;
    L56:
        if (r22 >= startPos) goto L61;
        if (r110 < leftWidthNeeded) goto L84;
        if (r22 <= endPos) goto L84;
        if (ii == null) goto L61;
        int curIndex9 = ii.A02;
        if (r22 != curIndex9) goto L90;
        if (ii.A04 == true) goto L90;
        this.A0r.remove(r111);
        this.A01.A07(this, r22, ii.A03);
        int curIndex10 = this.A0r.size();
        if (r111 >= curIndex10) goto L83;
        C1887hh ii2 = this.A0r.get(r111);
        ii = ii2;
        goto L90
    L83:
        ii = null;
    L90:
        r22 = r22 + 1;
    L84:
        if (ii == null) goto L92;
        int curIndex11 = ii.A02;
        if (r22 != curIndex11) goto L92;
        r110 = r110 + ii.A01;
        r111 = r111 + 1;
        int curIndex12 = this.A0r.size();
        if (r111 >= curIndex12) goto L91;
        C1887hh ii3 = this.A0r.get(r111);
        ii = ii3;
        goto L90
    L91:
        ii = null;
    L92:
        C1887hh r23 = A07(r22, r111);
        r111 = r111 + 1;
        r110 = r110 + r23.A01;
        int curIndex13 = this.A0r.size();
        if (r111 >= curIndex13) goto L95;
        C1887hh ii4 = this.A0r.get(r111);
        ii = ii4;
        goto L90
    L95:
        ii = null;
        goto L90
    L96:
        int curIndex14 = getPaddingRight();
        float r24 = curIndex14;
        float rightWidthNeeded = r18;
        String[] r25 = A0t;
        String r26 = r25[4];
        String r27 = r25[5];
        int r28 = r26.length();
        int curIndex15 = r27.length();
        if (r28 != curIndex15) goto L99;
        String[] r29 = A0t;
        r29[4] = "";
        r29[5] = "";
        leftWidthNeeded = (r24 / rightWidthNeeded) + 2.0f;
        goto L55
    L99:
        throw new RuntimeException();
    L101:
        ii = null;
    L61:
        A0S(r6, pageLimit, curItem);
        goto L62
    L110:
        float r112 = 2.0f - r6.A01;
        int curIndex16 = getPaddingLeft();
        r19 = r112 + (curIndex16 / r18);
        goto L42
    L111:
        r16 = null;
    L62:
        int N2 = getChildCount();
        int r30 = 0;
    L63:
        if (r30 >= N2) goto L136;
        View r31 = getChildAt(r30);
        C1888hi r32 = (C1888hi) r31.getLayoutParams();
        r32.A01 = r30;
        if (r32.A05 == true) goto L72;
        if (r32.A00 != 0.0f) goto L72;
        C1887hh r33 = A09(r31);
        String[] r34 = A0t;
        String r35 = r34[7];
        String r36 = r34[0];
        int r37 = r35.charAt(10);
        int curIndex17 = r36.charAt(10);
        if (r37 == curIndex17) goto L73;
        if (r33 == null) goto L72;
    L71:
        r32.A00 = r33.A01;
        int curIndex18 = r33.A02;
        r32.A02 = curIndex18;
        goto L72
    L73:
        A0t[1] = "EEa7ILjnbFiKaMBJBW0FEjvS9loAIL";
        if (r33 != null) goto L71;
    L72:
        r30 = r30 + 1;
        goto L63
    L136:
        A0D();
        String[] r38 = A0t;
        String r39 = r38[4];
        String resName = r38[5];
        if (r39.length() != resName.length()) goto L139;
        String[] r40 = A0t;
        r40[7] = "fAvJTe45YQ8jwRLJzle6w88GhXZAW5fe";
        r40[0] = "XHTmtVqtTM8ykl9XiQ4ZuPNQzfhQsr72";
        if (hasFocus() == false) goto L159;
        View currentFocused = findFocus();
        String[] r41 = A0t;
        if (r41[3].charAt(15) == r41[6].charAt(15)) goto L163;
        String[] r42 = A0t;
        r42[3] = "98nQxxcA6vj5924MyChW7mkeiNJnWKv2";
        r42[6] = "ju5RZqhAYuaQhiOPGNIJcLOaoEeV3OP8";
        if (currentFocused == null) goto L161;
        C1887hh r43 = A08(currentFocused);
    L147:
        if (r43 != null) goto L149;
    L150:
        int r44 = 0;
    L152:
        if (r44 >= getChildCount()) goto L201;
        View r45 = getChildAt(r44);
        C1887hh r46 = A09(r45);
        if (r46 == null) goto L160;
        if (r46.A02 != this.A00) goto L160;
        if (r45.requestFocus(2) == false) goto L160;
        return;
    L160:
        r44 = r44 + 1;
        goto L152
    L201:
        return;
    L149:
        if (r43.A02 != this.A00) goto L150;
        return;
    L161:
        r43 = null;
        goto L147
    L163:
        throw new RuntimeException();
    L159:
        return;
    L139:
        throw new RuntimeException();
    L126:
        throw new RuntimeException();
    L164:
        Resources r47 = getResources();     // Catch: Resources.NotFoundException -> L115
        int curIndex19 = getId();     // Catch: Resources.NotFoundException -> L115
        String r48 = r47.getResourceName(curIndex19);     // Catch: Resources.NotFoundException -> L115
    L118:
        StringBuilder r49 = new StringBuilder();
        String resName2 = A0A(158, 142, 58);
        StringBuilder r50 = r49.append(resName2).append(this.A0G);
        String resName3 = A0A(77, 9, 42);
        StringBuilder r51 = r50.append(resName3).append(startPos);
        String resName4 = A0A(18, 11, 72);
        StringBuilder r52 = r51.append(resName4).append(r48);
        String resName5 = A0A(4, 14, 58);
        StringBuilder r53 = r52.append(resName5).append(getClass());
        String resName6 = A0A(29, 22, 86);
        throw new IllegalStateException(r53.append(resName6).append(this.A01.getClass()).toString());
    L115:
        int curIndex20 = getId();
        r48 = Integer.toHexString(curIndex20);
        if (A0t[2].length() == 14) goto L126;
        A0t[2] = "3cJ8G";
        goto L118
    }

    private void A0J(int r4, float r5, int r6) {
        if (this.A0d == null) goto L7;
        int r3 = 0;
        int z2 = this.A0d.size();
    L5:
        if (r3 >= z2) goto L9;
        this.A0d.get(r3);
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    private final void A0K(int childLeft, float r11, int r12) {
        if (this.A0D <= 0) goto L22;
        int hgrav = getScrollX();
        int width = getPaddingLeft();
        int r7 = getPaddingRight();
        if (A0t[1].length() == 12) goto L21;
        String[] r3 = A0t;
        r3[3] = "hSwONVQ9BwzgmNPK4tziO3X6uj4eQvsQ";
        r3[6] = "gKhZoL4mhYlFRC9fFMXnjqdiW6EOuKfZ";
        int paddingLeft = getWidth();
        int scrollX = getChildCount();
        int childCount = 0;
    L7:
        if (childCount >= scrollX) goto L22;
        View r5 = getChildAt(childCount);
        C1888hi r6 = (C1888hi) r5.getLayoutParams();
        if (r6.A05 == false) goto L10;
        int paddingRight = r6.A04;
        switch((paddingRight & 7)) {
            case 1: goto L19;
            case 2: goto L13;
            case 3: goto L18;
            case 4: goto L13;
            case 5: goto L17;
            default: goto L13;
        };
    L13:
        int r8 = width;
    L14:
        int paddingRight2 = r5.getLeft();
        int r9 = (r8 + hgrav) - paddingRight2;
        if (r9 == 0) goto L10;
        r5.offsetLeftAndRight(r9);
        goto L10
    L17:
        int paddingRight3 = r5.getMeasuredWidth();
        r8 = (paddingLeft - r7) - paddingRight3;
        int paddingRight4 = r5.getMeasuredWidth();
        r7 = r7 + paddingRight4;
        goto L14
    L18:
        r8 = width;
        int paddingRight5 = r5.getWidth();
        width = width + paddingRight5;
        goto L14
    L19:
        int paddingRight6 = r5.getMeasuredWidth();
        r8 = Math.max((paddingLeft - paddingRight6) / 2, width);
    L10:
        childCount = childCount + 1;
        goto L7
    L21:
        throw new RuntimeException();
    L22:
        A0J(childLeft, r11, r12);
        if (0 == 0) goto L31;
        getScrollX();
        int r4 = getChildCount();
        int i3 = 0;
    L25:
        if (i3 >= r4) goto L31;
        View r10 = getChildAt(i3);
        if (((C1888hi) r10.getLayoutParams()).A05 == false) goto L29;
        i3 = i3 + 1;
        goto L25
    L29:
        r10.getLeft();
        getClientWidth();
        throw new NullPointerException(A0A(450, 13, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
    L31:
        this.A0e = true;
    }

    private void A0M(int r5, int r6, int r7, int r8) {
        if (r6 <= 0) goto L7;
        ArrayList<C1887hh> r3 = this.A0r;
        String[] r4 = A0t;
        if (r4[7].charAt(10) != r4[0].charAt(10)) goto L6;
        A0t[1] = "xS6wP2kv8Ukjp2mlI4OFB7EI";
        if (r3.isEmpty() == true) goto L7;
        boolean r9 = this.A0X.isFinished();
        if (A0t[1].length() == 12) goto L24;
        A0t[2] = "M3IvNYMGgF0qb538wmgDMK0nNkgqAt";
        if (r9 == true) goto L21;
        this.A0X.setFinalX(getCurrentItem() * getClientWidth());
        return;
    L21:
        int r10 = ((r5 - getPaddingLeft()) - getPaddingRight()) + r7;
        int widthWithMargin = getPaddingLeft();
        int r11 = r6 - widthWithMargin;
        int widthWithMargin2 = getPaddingRight();
        int r12 = (r11 - widthWithMargin2) + r8;
        int widthWithMargin3 = getScrollX();
        int oldWidthWithMargin = (int) (r10 * (widthWithMargin3 / r12));
        int widthWithMargin4 = getScrollY();
        scrollTo(oldWidthWithMargin, widthWithMargin4);
        return;
    L24:
        throw new RuntimeException();
    L6:
        throw new RuntimeException();
    L7:
        C1887hh ii = A06(this.A00);
        if (ii == null) goto L22;
        float scrollOffset = Math.min(ii.A00, this.A07);
    L10:
        int r13 = (int) (((r5 - getPaddingLeft()) - getPaddingRight()) * scrollOffset);
        if (r13 == getScrollX()) goto L25;
        A0T(false);
        scrollTo(r13, getScrollY());
        return;
    L25:
        return;
    L22:
        scrollOffset = 0.0f;
        goto L10
    }

    private final void A0N(int r3, boolean r4) {
        this.A0m = false;
        A0P(r3, r4, false);
    }

    private void A0O(int r6, boolean r7, int r8, boolean r9) {
        C1887hh r3 = A06(r6);
        int r4 = 0;
        if (r3 == null) goto L5;
        r4 = (int) (getClientWidth() * Math.max(this.A02, Math.min(r3.A00, this.A07)));
    L5:
        int destX = A0t[2].length();
        if (destX == 14) goto L17;
        String[] r5 = A0t;
        r5[3] = "qWyJthdIKprwmupmlWytZXkwKuTz6nwm";
        r5[6] = "fDmSwMvEmt93O90vXMKXMmFP8biUMO95";
        if (r7 == false) goto L13;
        A0L(r4, 0, r8);
        if (r9 == false) goto L18;
        A0G(r6);
        return;
    L18:
        return;
    L13:
        if (r9 == false) goto L15;
        A0G(r6);
    L15:
        A0T(false);
        scrollTo(r4, 0);
        A0b(r4);
        return;
    L17:
        throw new RuntimeException();
    }

    private final void A0P(int r3, boolean r4, boolean r5) {
        A0Q(r3, r4, r5, 0);
    }

    private final void A0Q(int r8, boolean r9, boolean r10, int r11) {
        boolean r3 = false;
        if (this.A01 != null) goto L5;
    L6:
        setScrollingCacheEnabled(false);
        return;
    L5:
        if (this.A01.A01() <= 0) goto L6;
        if (r10 == true) goto L16;
        if (this.A00 != r8) goto L16;
        if (this.A0r.size() == 0) goto L16;
        setScrollingCacheEnabled(false);
        return;
    L16:
        if (r8 >= 0) goto L25;
        r8 = 0;
    L18:
        int r6 = this.A0L;
        if (r8 > (this.A00 + r6)) goto L29;
        int r5 = this.A00;
        String[] r4 = A0t;
        if (r4[7].charAt(10) != r4[0].charAt(10)) goto L23;
        String[] r7 = A0t;
        r7[3] = "HdD8kb8A1NTv0LjA3C8pNf8B8Uhf5Rjf";
        r7[6] = "hEPxY7plOgAB5ujpSYVhyDABeqG0KedF";
        if (r8 < (r5 - r6)) goto L29;
    L34:
        if (this.A00 == r8) goto L36;
        r3 = true;
    L36:
        boolean dispatchSelected = this.A0g;
        if (dispatchSelected == false) goto L43;
        this.A00 = r8;
        if (r3 == false) goto L41;
        A0G(r8);
    L41:
        requestLayout();
        return;
    L43:
        A0I(r8);
        A0O(r8, r9, r11, r3);
        return;
    L23:
        throw new RuntimeException();
    L29:
        int r12 = 0;
    L31:
        if (r12 >= this.A0r.size()) goto L34;
        this.A0r.get(r12).A04 = true;
        r12 = r12 + 1;
        goto L31
    L25:
        if (r8 < this.A01.A01()) goto L18;
        r8 = this.A01.A01() - 1;
        goto L18
    }

    private void A0R(MotionEvent r5) {
        int r3 = r5.getActionIndex();
        int pointerId = r5.getPointerId(r3);
        int pointerIndex = this.A08;
        if (pointerId != pointerIndex) goto L15;
        if (r3 != 0) goto L10;
        int r4 = 1;
    L6:
        this.A05 = r5.getX(r4);
        String[] r6 = A0t;
        String r7 = r6[4];
        String r8 = r6[5];
        int pointerId2 = r7.length();
        int pointerIndex2 = r8.length();
        if (pointerId2 != pointerIndex2) goto L9;
        String[] r9 = A0t;
        r9[4] = "";
        r9[5] = "";
        int pointerIndex3 = r5.getPointerId(r4);
        this.A08 = pointerIndex3;
        if (this.A0U == null) goto L16;
        this.A0U.clear();
        return;
    L16:
        return;
    L9:
        throw new RuntimeException();
    L10:
        r4 = 0;
        goto L6
    }

    private void A0S(C1887hh r13, int r14, C1887hh r15) {
        int r11 = this.A01.A01();
        int width = getClientWidth();
        if (width <= 0) goto L25;
        int N = this.A0M;
        float r3 = N / width;
    L5:
        if (r15 == null) goto L48;
        int width2 = r15.A02;
        int N2 = r13.A02;
        if (width2 >= N2) goto L28;
        int r5 = 0;
        float r4 = (r15.A00 + r15.A01) + r3;
        int r6 = width2 + 1;
    L9:
        int N3 = r13.A02;
        if (r6 > N3) goto L48;
        int N4 = this.A0r.size();
        if (r5 >= N4) goto L48;
        C1887hh r7 = this.A0r.get(r5);
    L14:
        C1887hh r8 = r7;
        int N5 = r8.A02;
        if (r6 <= N5) goto L19;
        int N6 = this.A0r.size();
        if (r5 >= (N6 - 1)) goto L19;
        r5 = r5 + 1;
        r7 = this.A0r.get(r5);
    L19:
        int N7 = r8.A02;
        if (r6 >= N7) goto L24;
        AbstractC1867hM r9 = this.A01;
        if (A0t[2].length() == 14) goto L27;
        A0t[2] = "unjnr1JPHveRA3A";
        r4 = r4 + (r9.A00(r6) + r3);
        r6 = r6 + 1;
        goto L19
    L27:
        throw new RuntimeException();
    L24:
        r8.A00 = r4;
        r4 = r4 + (r8.A01 + r3);
        r6 = r6 + 1;
        goto L9
    L28:
        int N8 = r13.A02;
        if (width2 <= N8) goto L48;
        int N9 = this.A0r.size();
        int r10 = N9 - 1;
        float r12 = r15.A00;
        int r16 = width2 - 1;
    L31:
        int N10 = r13.A02;
        if (r16 < N10) goto L48;
        if (r10 < 0) goto L48;
        C1887hh r17 = this.A0r.get(r10);
    L35:
        C1887hh r18 = r17;
        int N11 = r18.A02;
        if (r16 >= N11) goto L39;
        if (r10 <= 0) goto L39;
        r10 = r10 - 1;
        r17 = this.A0r.get(r10);
    L39:
        int r19 = r18.A02;
        String[] r20 = A0t;
        String r21 = r20[4];
        String r22 = r20[5];
        int width3 = r21.length();
        int N12 = r22.length();
        if (width3 == N12) goto L44;
        A0t[1] = "tUoZSKhLB59JJ";
        if (r16 > r19) goto L43;
    L47:
        r12 = r12 - (r18.A01 + r3);
        r18.A00 = r12;
        r16 = r16 - 1;
    L43:
        r12 = r12 - (this.A01.A00(r16) + r3);
        r16 = r16 - 1;
        goto L39
    L44:
        A0t[2] = "eK1wjFwqyv9CJUk";
        if (r16 <= r19) goto L47;
    L48:
        int i3 = this.A0r.size();
        float offset = r13.A00;
        int N13 = r13.A02;
        int pos = N13 - 1;
        int N14 = r13.A02;
        if (N14 != 0) goto L65;
        float r23 = r13.A00;
    L51:
        this.A02 = r23;
        int N15 = r11 - 1;
        if (r13.A02 != N15) goto L64;
        float r24 = (r13.A00 + r13.A01) - 1.0f;
    L54:
        this.A07 = r24;
        int r25 = r14 - 1;
    L55:
        if (r25 < 0) goto L66;
        C1887hh r26 = this.A0r.get(r25);
    L57:
        int N16 = r26.A02;
        if (pos <= N16) goto L60;
        offset = offset - (this.A01.A00(pos) + r3);
        pos = pos - 1;
        goto L57
    L60:
        offset = offset - (r26.A01 + r3);
        r26.A00 = offset;
        int N17 = r26.A02;
        if (N17 != 0) goto L63;
        this.A02 = offset;
    L63:
        r25 = r25 - 1;
        pos = pos - 1;
        goto L55
    L66:
        float offset2 = r13.A00;
        float offset3 = (offset2 + r13.A01) + r3;
        int N18 = r13.A02;
        int r27 = N18 + 1;
        int r28 = r14 + 1;
    L67:
        if (r28 >= i3) goto L81;
        C1887hh r29 = this.A0r.get(r28);
    L69:
        int N19 = r29.A02;
        if (r27 >= N19) goto L72;
        offset3 = offset3 + (this.A01.A00(r27) + r3);
        r27 = r27 + 1;
        goto L69
    L72:
        int r30 = r29.A02;
        if (A0t[2].length() == 14) goto L78;
        String[] r31 = A0t;
        r31[3] = "LKMrFShf3NXE5XfaxsCGHUW3hns0S8Wh";
        r31[6] = "xptjAJKkekqR5TDnJjimQZvUd22mQJJ9";
        int N20 = r11 - 1;
        if (r30 != N20) goto L77;
    L76:
        this.A07 = (r29.A01 + offset3) - 1.0f;
    L77:
        r29.A00 = offset3;
        offset3 = offset3 + (r29.A01 + r3);
        r28 = r28 + 1;
        r27 = r27 + 1;
        goto L67
    L78:
        int N21 = r11 - 1;
        if (r30 != N21) goto L77;
    L81:
        this.A0l = false;
        return;
    L64:
        r24 = Float.MAX_VALUE;
        goto L54
    L65:
        r23 = -3.4028235E38f;
        goto L51
    L25:
        r3 = 0.0f;
        goto L5
    }

    private void A0T(boolean r7) {
        if (this.A0P != 2) goto L23;
        boolean r5 = true;
    L5:
        if (r5 == false) goto L16;
        setScrollingCacheEnabled(false);
        boolean needPopulate = this.A0X.isFinished();
        if ((!needPopulate) == false) goto L16;
        this.A0X.abortAnimation();
        if (A0t[1].length() == 12) goto L30;
        A0t[1] = "La7";
        int r3 = getScrollX();
        int oldX = getScrollY();
        int r4 = this.A0X.getCurrX();
        int r6 = this.A0X.getCurrY();
        if (r3 != r4) goto L13;
        if (oldX == r6) goto L16;
    L13:
        scrollTo(r4, r6);
        if (r4 == r3) goto L16;
        A0b(r4);
        goto L16
    L30:
        throw new RuntimeException();
    L16:
        this.A0m = false;
        int r8 = 0;
    L18:
        if (r8 >= this.A0r.size()) goto L24;
        C1887hh r9 = this.A0r.get(r8);
        boolean needPopulate2 = r9.A04;
        if (needPopulate2 == false) goto L22;
        r5 = true;
        r9.A04 = false;
    L22:
        r8 = r8 + 1;
        goto L18
    L24:
        if (r5 == false) goto L34;
        if (r7 == false) goto L28;
        AbstractC1882hb.A0D(this, this.A0q);
        return;
    L28:
        this.A0q.run();
        return;
    L34:
        return;
    L23:
        r5 = false;
        goto L5
    }

    private void A0U(boolean r6) {
        int r4 = getChildCount();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L8;
        if (r6 == false) goto L7;
        int layerType = this.A0N;
    L6:
        getChildAt(r3).setLayerType(layerType, null);
        r3 = r3 + 1;
        goto L3
    L7:
        layerType = 0;
        goto L6
    }

    private void A0V(boolean r3) {
        ViewParent parent = getParent();
        if (parent == null) goto L6;
        parent.requestDisallowInterceptTouchEvent(r3);
        return;
    }

    private boolean A0W() {
        this.A08 = -1;
        A0B();
        this.A0V.onRelease();
        this.A0W.onRelease();
        if (this.A0V.isFinished() == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A0W.isFinished() == true) goto L6;
        return false;
    }

    private final boolean A0X() {
        if (this.A00 <= 0) goto L6;
        A0N(this.A00 - 1, true);
        return true;
    L6:
        return false;
    }

    private final boolean A0Y() {
        if (this.A01 == null) goto L9;
        if (this.A00 >= (this.A01.A01() - 1)) goto L9;
        A0N(this.A00 + 1, true);
        return true;
    L9:
        if (A0t[2].length() == 14) goto L13;
        String[] r3 = A0t;
        r3[7] = "AXA5EDUbYu85ntxkUdYhY3hIIlQIUQar";
        r3[0] = "7HhQN1X94o8BEMOAnE9vO9t08zapWTmy";
        return false;
    L13:
        throw new RuntimeException();
    }

    private boolean A0Z(float r13) {
        boolean r11 = false;
        float r3 = this.A05 - r13;
        this.A05 = r13;
        float scrollX = getScrollX() + r3;
        int r8 = getClientWidth();
        float r6 = r8 * this.A02;
        float deltaX = r8;
        float deltaX2 = deltaX * this.A07;
        boolean rightAbsolute = true;
        boolean leftAbsolute = true;
        C1887hh r4 = this.A0r.get(0);
        C1887hh r7 = this.A0r.get(this.A0r.size() - 1);
        if (r4.A02 == 0) goto L8;
        rightAbsolute = false;
        float r9 = r4.A00;
        if (A0t[1].length() == 12) goto L26;
        A0t[1] = "a";
        r6 = r9 * r8;
        goto L8
    L26:
        throw new RuntimeException();
    L8:
        if (r7.A02 == (this.A01.A01() - 1)) goto L11;
        leftAbsolute = false;
        float deltaX3 = r7.A00;
        deltaX2 = deltaX3 * r8;
    L11:
        if (scrollX >= r6) goto L18;
        if (rightAbsolute == false) goto L14;
        this.A0V.onPull(Math.abs(r6 - scrollX) / r8);
        r11 = true;
    L14:
        scrollX = r6;
    L15:
        this.A05 += scrollX - ((int) scrollX);
        scrollTo((int) scrollX, getScrollY());
        A0b((int) scrollX);
        return r11;
    L18:
        if (scrollX <= deltaX2) goto L15;
        if (leftAbsolute == false) goto L23;
        EdgeEffect r10 = this.A0W;
        float r12 = Math.abs(scrollX - deltaX2);
        float scrollX2 = r8;
        String[] r5 = A0t;
        if (r5[4].length() == r5[5].length()) goto L24;
        r10.onPull(r12 / scrollX2);
        r11 = true;
        goto L23
    L24:
        A0t[1] = "TwKB2lBmR";
        r10.onPull(r12 / scrollX2);
        r11 = true;
    L23:
        scrollX = deltaX2;
        goto L15
    }

    private final boolean A0a(float r5, float r6) {
        if (r5 >= this.A0I) goto L7;
        if (r6 <= 0.0f) goto L7;
    L12:
        return true;
    L7:
        if (r5 > (getWidth() - this.A0I)) goto L9;
    L14:
        return false;
    L9:
        if (A0t[2].length() == 14) goto L16;
        String[] r3 = A0t;
        r3[3] = "LoLbwLodEQ0RZhoADzk4YxqyeMxGbPNe";
        r3[6] = "uXFtlpuRRgamX4n9Zkql1HjWorEkSQ7b";
        if (r6 >= 0.0f) goto L14;
    L16:
        throw new RuntimeException();
    }

    private boolean A0b(int r10) {
        int r5 = this.A0r.size();
        String r3 = A0A(397, 53, 60);
        if (r5 == 0) goto L5;
        C1887hh r8 = A05();
        int r7 = getClientWidth();
        int currentPage = this.A0M + r7;
        float marginOffset = this.A0M / r7;
        int r4 = r8.A02;
        float r6 = ((r10 / r7) - r8.A00) / (r8.A01 + marginOffset);
        this.A0e = false;
        A0K(r4, r6, (int) (currentPage * r6));
        if (this.A0e == false) goto L21;
        return true;
    L21:
        throw new IllegalStateException(r3);
    L5:
        if (this.A0g == false) goto L7;
        return false;
    L7:
        this.A0e = false;
        A0K(0, 0.0f, 0);
        String[] r9 = A0t;
        if (r9[4].length() != r9[5].length()) goto L10;
        A0t[2] = "c3ramapljB1reDSufYjA";
        if (this.A0e == false) goto L15;
        return false;
    L15:
        throw new IllegalStateException(r3);
    L10:
        throw new RuntimeException();
    }

    private final boolean A0c(int r6) {
        View r3 = findFocus();
        if (r3 != this) goto L31;
        r3 = null;
    L5:
        boolean r4 = false;
        View nextFocused = FocusFinder.getInstance().findNextFocus(this, r3, r6);
        if (nextFocused == null) goto L23;
        if (nextFocused == r3) goto L23;
        if (r6 != 17) goto L17;
        int r5 = A04(this.A0o, nextFocused).left;
        int r7 = A04(this.A0o, r3).left;
        if (r3 == null) goto L16;
        if (r5 < r7) goto L16;
        r4 = A0X();
    L13:
        if (r4 == false) goto L15;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r6));
    L15:
        return r4;
    L16:
        r4 = nextFocused.requestFocus();
        goto L13
    L17:
        if (r6 != 66) goto L13;
        int r8 = A04(this.A0o, nextFocused).left;
        int r9 = A04(this.A0o, r3).left;
        if (r3 == null) goto L22;
        if (r8 > r9) goto L22;
        r4 = A0Y();
    L22:
        r4 = nextFocused.requestFocus();
    L23:
        if (r6 != 17) goto L25;
    L26:
        r4 = A0X();
        goto L13
    L25:
        if (r6 == 1) goto L26;
        if (r6 != 66) goto L29;
    L30:
        r4 = A0Y();
        goto L13
    L29:
        if (r6 != 2) goto L13;
    L31:
        if (r3 == null) goto L5;
        boolean r10 = false;
        ViewParent r11 = r3.getParent();
    L34:
        if ((r11 instanceof ViewGroup) == false) goto L37;
        if (r11 == this) goto L36;
        r11 = r11.getParent();
        goto L34
    L36:
        r10 = true;
    L37:
        if (r10 == true) goto L5;
        StringBuilder r12 = new StringBuilder();
        r12.append(r3.getClass().getSimpleName());
        ViewParent parent = r3.getParent();
    L40:
        if ((parent instanceof ViewGroup) == false) goto L43;
        r12.append(A0A(0, 4, 21)).append(parent.getClass().getSimpleName());
        parent = parent.getParent();
        goto L40
    L43:
        Log.e(A0A(300, 9, 47), A0A(309, 72, 80) + r12.toString());
        r3 = null;
        goto L5
    }

    private final boolean A0d(KeyEvent r5) {
        if (r5.getAction() == 0) goto L5;
        return false;
    L5:
        switch(r5.getKeyCode()) {
            case 21: goto L21;
            case 22: goto L13;
            case 61: goto L7;
            default: goto L25;
        };
    L7:
        boolean handled = r5.hasNoModifiers();
        if (handled == true) goto L26;
        boolean handled2 = r5.hasModifiers(1);
        if (handled2 == true) goto L28;
        return false;
    L28:
        return A0c(1);
    L26:
        return A0c(2);
    L13:
        boolean r3 = r5.hasModifiers(2);
        String[] r4 = A0t;
        String r6 = r4[4];
        String r7 = r4[5];
        if (r6.length() != r7.length()) goto L16;
        A0t[1] = "lC1XoLB2bpdljamdt6Vm";
        if (r3 == false) goto L30;
        return A0Y();
    L30:
        return A0c(66);
    L16:
        throw new RuntimeException();
    L21:
        boolean handled3 = r5.hasModifiers(2);
        if (handled3 == false) goto L32;
        return A0X();
    L32:
        return A0c(17);
    L25:
        return false;
    }

    public static boolean A0e(View r3) {
        if (r3.getClass().getAnnotation(ViewPager$DecorView.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0f(View r17, boolean r18, int r19, int r20, int r21) {
        if ((r17 instanceof ViewGroup) == false) goto L22;
        ViewGroup r3 = (ViewGroup) r17;
        int r8 = r17.getScrollX();
        int r7 = r17.getScrollY();
        int r4 = r3.getChildCount() - 1;
    L5:
        if (r4 < 0) goto L22;
        View r11 = r3.getChildAt(r4);
        if ((r20 + r8) < r11.getLeft()) goto L19;
        if ((r20 + r8) >= r11.getRight()) goto L19;
        if ((r21 + r7) < r11.getTop()) goto L19;
        if ((r21 + r7) >= r11.getBottom()) goto L19;
        int r14 = (r20 + r8) - r11.getLeft();
        int r15 = r21 + r7;
        int i3 = r11.getTop();
        if (A0t[1].length() == 12) goto L21;
        String[] r5 = A0t;
        r5[4] = "";
        r5[5] = "";
        if (A0f(r11, true, r19, r14, r15 - i3) == false) goto L19;
        return true;
    L21:
        throw new RuntimeException();
    L19:
        r4 = r4 - 1;
    L22:
        if (r18 == true) goto L24;
    L26:
        return false;
    L24:
        if (r17.canScrollHorizontally(-r19) == false) goto L26;
        return true;
    }

    public final void A0g() {
        int r3 = this.A01.A01();
        this.A0G = r3;
        int r4 = this.A0r.size();
        int adapterCount = this.A0L;
        if (r4 >= ((adapterCount * 2) + 1)) goto L27;
        int adapterCount2 = this.A0r.size();
        if (adapterCount2 >= r3) goto L27;
        boolean r10 = true;
    L7:
        int i3 = this.A00;
        boolean r9 = false;
        int newCurrItem = 0;
    L8:
        int adapterCount3 = this.A0r.size();
        if (newCurrItem >= adapterCount3) goto L28;
        C1887hh r8 = this.A0r.get(newCurrItem);
        int r7 = this.A01.A02(r8.A03);
        if (r7 == (-1)) goto L12;
        if (r7 != (-2)) goto L21;
        this.A0r.remove(newCurrItem);
        newCurrItem = newCurrItem - 1;
        if (r9 == true) goto L18;
        r9 = true;
    L18:
        this.A01.A07(this, r8.A02, r8.A03);
        r10 = true;
        int r5 = this.A00;
        int adapterCount4 = r8.A02;
        if (r5 != adapterCount4) goto L12;
        int adapterCount5 = r3 - 1;
        i3 = Math.max(0, Math.min(this.A00, adapterCount5));
        r10 = true;
        goto L12
    L21:
        int adapterCount6 = r8.A02;
        if (adapterCount6 == r7) goto L12;
        int r6 = r8.A02;
        int adapterCount7 = this.A00;
        if (r6 != adapterCount7) goto L26;
        i3 = r7;
    L26:
        r8.A02 = r7;
        r10 = true;
    L12:
        newCurrItem = newCurrItem + 1;
        goto L8
    L28:
        Collections.sort(this.A0r, A0x);
        if (r10 == false) goto L51;
        int r11 = getChildCount();
        int newCurrItem2 = 0;
    L31:
        if (newCurrItem2 >= r11) goto L36;
        C1888hi r12 = (C1888hi) getChildAt(newCurrItem2).getLayoutParams();
        if (r12.A05 == true) goto L35;
        r12.A00 = 0.0f;
    L35:
        newCurrItem2 = newCurrItem2 + 1;
        goto L31
    L36:
        A0P(i3, false, true);
        if (A0t[2].length() == 14) goto L41;
        A0t[2] = "iBz2AIJ6C";
        requestLayout();
        return;
    L41:
        throw new RuntimeException();
    L51:
        return;
    L27:
        r10 = false;
        goto L7
    }

    public final void A0h() {
        A0I(this.A00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> r7, int r8, int r9) {
        int r5 = r7.size();
        int r4 = getDescendantFocusability();
        if (r4 == 393216) goto L16;
        int r3 = 0;
    L5:
        int focusableCount = getChildCount();
        if (r3 >= focusableCount) goto L16;
        View r6 = getChildAt(r3);
        int focusableCount2 = r6.getVisibility();
        if (focusableCount2 != 0) goto L14;
        C1887hh r10 = A09(r6);
        if (r10 == null) goto L14;
        int descendantFocusability = r10.A02;
        int focusableCount3 = this.A00;
        if (descendantFocusability != focusableCount3) goto L14;
        r6.addFocusables(r7, r8, r9);
    L14:
        r3 = r3 + 1;
    L16:
        if (r4 != 262144) goto L20;
        int focusableCount4 = r7.size();
        if (r5 == focusableCount4) goto L20;
        return;
    L20:
        if (isFocusable() == true) goto L22;
        return;
    L22:
        int descendantFocusability2 = r9 & 1;
        if (descendantFocusability2 == 1) goto L25;
    L29:
        if (r7 == null) goto L38;
        r7.add(this);
        return;
    L38:
        return;
    L25:
        if (isInTouchMode() == false) goto L29;
        if (isFocusableInTouchMode() == true) goto L29;
    }

    @Override // android.view.ViewGroup
    public final void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        if (checkLayoutParams(r6) == true) goto L5;
        r6 = generateLayoutParams(r6);
    L5:
        C1888hi r3 = (C1888hi) r6;
        r3.A05 |= A0e(r4);
        if (this.A0h == false) goto L14;
        if (r3 != null) goto L9;
    L10:
        r3.A03 = true;
        if (A0t[2].length() == 14) goto L16;
        A0t[1] = "XL6oa3uLuKs2IOpHyjfCXdHiJnTalh";
        addViewInLayout(r4, r5, r6);
        return;
    L16:
        throw new RuntimeException();
    L9:
        if (r3.A05 == false) goto L10;
        throw new IllegalStateException(A0A(86, 41, 16));
    L14:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r5) {
        if (this.A01 != null) goto L5;
        return false;
    L5:
        int width = getClientWidth();
        int scrollX = getScrollX();
        if (r5 < 0) goto L8;
        if (r5 > 0) goto L13;
        return false;
    L13:
        if (scrollX >= ((int) (width * this.A07))) goto L18;
        return true;
    L18:
        return false;
    L8:
        if (scrollX <= ((int) (width * this.A02))) goto L17;
        return true;
    L17:
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof C1888hi) == true) goto L5;
    L8:
        return false;
    L5:
        if (super.checkLayoutParams(r3) == false) goto L8;
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.A0j = true;
        if (this.A0X.isFinished() == false) goto L5;
    L14:
        A0T(true);
        return;
    L5:
        if (this.A0X.computeScrollOffset() == false) goto L14;
        int r4 = getScrollX();
        int y2 = getScrollY();
        int x2 = this.A0X.getCurrX();
        int oldY = this.A0X.getCurrY();
        if (r4 != x2) goto L9;
        if (y2 != oldY) goto L9;
    L12:
        AbstractC1882hb.A07(this);
        return;
    L9:
        scrollTo(x2, oldY);
        if (A0b(x2) == true) goto L12;
        this.A0X.abortAnimation();
        scrollTo(0, oldY);
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r3) {
        if (super.dispatchKeyEvent(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (A0d(r3) == true) goto L6;
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r8) {
        if (r8.getEventType() == 4096) goto L5;
        int r5 = getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L23;
        View r6 = getChildAt(r4);
        int childCount = r6.getVisibility();
        if (childCount != 0) goto L22;
        C1887hh r3 = A09(r6);
        if (r3 == null) goto L22;
        int r7 = r3.A02;
        String[] r9 = A0t;
        String r10 = r9[7];
        String r11 = r9[0];
        int i3 = r10.charAt(10);
        int childCount2 = r11.charAt(10);
        if (i3 != childCount2) goto L15;
        String[] r12 = A0t;
        r12[4] = "";
        r12[5] = "";
        int childCount3 = this.A00;
        if (r7 != childCount3) goto L22;
        if (r6.dispatchPopulateAccessibilityEvent(r8) == false) goto L22;
        return true;
    L15:
        throw new RuntimeException();
    L22:
        r4 = r4 + 1;
        goto L7
    L23:
        return false;
    L5:
        return super.dispatchPopulateAccessibilityEvent(r8);
    }

    @Override // android.view.View
    public final void draw(Canvas r8) {
        super.draw(r8);
        boolean r6 = false;
        int r3 = getOverScrollMode();
        if (r3 != 0) goto L5;
    L14:
        boolean r4 = this.A0V.isFinished();
        int overScrollMode = A0t[1].length();
        if (overScrollMode == 12) goto L25;
        A0t[1] = "sR19g1oBfMrUqPxbyG4ArbsnA";
        if (r4 == true) goto L19;
    L18:
        int r5 = r8.save();
        int width = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int height = getWidth();
        r8.rotate(270.0f);
        int overScrollMode2 = -width;
        r8.translate(overScrollMode2 + getPaddingTop(), this.A02 * height);
        this.A0V.setSize(width, height);
        boolean needsInvalidate = this.A0V.draw(r8);
        r6 = false | needsInvalidate;
        r8.restoreToCount(r5);
    L19:
        boolean needsInvalidate2 = this.A0W.isFinished();
        if (needsInvalidate2 == true) goto L22;
        int width2 = r8.save();
        int r7 = getWidth();
        int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        r8.rotate(90.0f);
        r8.translate(-getPaddingTop(), (-(this.A07 + 1.0f)) * r7);
        this.A0W.setSize(height2, r7);
        boolean needsInvalidate3 = this.A0W.draw(r8);
        r6 = r6 | needsInvalidate3;
        r8.restoreToCount(width2);
    L22:
        if (r6 == false) goto L29;
        AbstractC1882hb.A07(this);
        return;
    L29:
        return;
    L25:
        String[] r9 = A0t;
        r9[4] = "";
        r9[5] = "";
        if (r4 == true) goto L19;
    L5:
        if (r3 != 1) goto L28;
        AbstractC1867hM r10 = this.A01;
        String[] r11 = A0t;
        String r12 = r11[7];
        String r13 = r11[0];
        int overScrollMode3 = r12.charAt(10);
        if (overScrollMode3 != r13.charAt(10)) goto L9;
        A0t[1] = "uCo1AgFx4bPu4bwpitwpleYcuNfeFds";
        if (r10 == null) goto L28;
        if (this.A01.A01() <= 1) goto L28;
    L9:
        throw new RuntimeException();
    L28:
        this.A0V.finish();
        this.A0W.finish();
        goto L22
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r3 = this.A0S;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStateful() == false) goto L9;
        r3.setState(getDrawableState());
        return;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1888hi();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new C1888hi(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return generateDefaultLayoutParams();
    }

    public AbstractC1867hM getAdapter() {
        return this.A01;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r3, int r4) {
        if (this.A0F != 2) goto L7;
        int result = (r3 - 1) - r4;
    L5:
        int index = ((C1888hi) this.A0b.get(result).getLayoutParams()).A01;
        return index;
    L7:
        result = r4;
        goto L5
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public int getCurrentItem() {
        return this.A00;
    }

    public int getOffscreenPageLimit() {
        return this.A0L;
    }

    public int getPageMargin() {
        return this.A0M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.A0q);
        if (this.A0X != null) goto L5;
    L7:
        super.onDetachedFromWindow();
        return;
    L5:
        if (this.A0X.isFinished() == true) goto L7;
        this.A0X.abortAnimation();
        goto L7
    }

    @Override // android.view.View
    public final void onDraw(Canvas r18) {
        super.onDraw(r18);
        if (this.A0M > 0) goto L5;
        return;
    L5:
        if (this.A0S != null) goto L7;
        return;
    L7:
        if (this.A0r.size() > 0) goto L9;
        return;
    L9:
        if (this.A01 == null) goto L45;
        int lastPos = getScrollX();
        int firstPos = getWidth();
        float r7 = this.A0M / firstPos;
        int r6 = 0;
        C1887hh r3 = this.A0r.get(0);
        float r4 = r3.A00;
        int r5 = this.A0r.size();
        int itemIndex = r3.A02;
        int r8 = this.A0r.get(r5 - 1).A02;
    L12:
        if (itemIndex >= r8) goto L47;
    L14:
        if (itemIndex <= r3.A02) goto L22;
        if (r6 >= r5) goto L22;
        r6 = r6 + 1;
        C1887hh r9 = this.A0r.get(r6);
        String[] r12 = A0t;
        String r10 = r12[7];
        String r13 = r12[0];
        int scrollX = r10.charAt(10);
        if (scrollX != r13.charAt(10)) goto L19;
        A0t[2] = "Qpfq";
        r3 = r9;
    L19:
        throw new RuntimeException();
    L22:
        if (itemIndex != r3.A02) goto L35;
        float r14 = (r3.A00 + r3.A01) * firstPos;
        r4 = (r3.A00 + r3.A01) + r7;
    L25:
        if ((this.A0M + r14) <= lastPos) goto L29;
        Drawable r15 = this.A0S;
        int r16 = Math.round(r14);
        int r17 = this.A0Q;
        int scrollX2 = Math.round(this.A0M + r14);
        r15.setBounds(r16, r17, scrollX2, this.A09);
        Drawable r19 = this.A0S;
        String[] r110 = A0t;
        String r11 = r110[7];
        String r111 = r110[0];
        int scrollX3 = r11.charAt(10);
        if (scrollX3 == r111.charAt(10)) goto L34;
        A0t[1] = "";
        r19.draw(r18);
        goto L29
    L34:
        String[] r112 = A0t;
        r112[4] = "";
        r112[5] = "";
        r19.draw(r18);
    L29:
        int r113 = lastPos + firstPos;
        int scrollX4 = A0t[1].length();
        if (scrollX4 == 12) goto L19;
        A0t[1] = "DrXdt";
        if (r14 > r113) goto L46;
        itemIndex = itemIndex + 1;
        goto L12
    L46:
        return;
    L35:
        float r20 = this.A01.A00(itemIndex);
        r14 = (r4 + r20) * firstPos;
        r4 = r4 + (r20 + r7);
        goto L25
    L47:
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r17) {
        int r3 = r17.getAction() & 255;
        if (r3 != 3) goto L5;
    L6:
        A0W();
        String[] r4 = A0t;
        if (r4[4].length() != r4[5].length()) goto L9;
        A0t[2] = "iW5W";
        return false;
    L9:
        throw new RuntimeException();
    L5:
        if (r3 == 1) goto L6;
        if (r3 != 0) goto L14;
    L19:
        switch(r3) {
            case 0: goto L59;
            case 1: goto L20;
            case 2: goto L28;
            case 3: goto L20;
            case 4: goto L20;
            case 5: goto L20;
            case 6: goto L27;
            default: goto L20;
        };
    L20:
        VelocityTracker r5 = this.A0U;
        if (A0t[2].length() == 14) goto L66;
        String[] r6 = A0t;
        r6[3] = "qZEBvpK5WM51NnTYZj9Wv9V85vPNkfCF";
        r6[6] = "8DoAZte0LwUXg2aXlHvSBWFBy3vUeqDy";
        if (r5 != null) goto L25;
        this.A0U = VelocityTracker.obtain();
    L25:
        this.A0U.addMovement(r17);
        return this.A0i;
    L66:
        throw new RuntimeException();
    L27:
        A0R(r17);
        goto L20
    L28:
        int r7 = this.A08;
        if (r7 == (-1)) goto L20;
        int r8 = r17.findPointerIndex(r7);
        float r9 = r17.getX(r8);
        float r10 = r9 - this.A05;
        float y2 = Math.abs(r10);
        float y3 = r17.getY(r8);
        float r11 = Math.abs(y3 - this.A04);
        if (r10 == 0.0f) goto L40;
        if (A0a(this.A05, r10) == true) goto L40;
        if (A0f(this, false, (int) r10, (int) r9, (int) y3) == false) goto L40;
        this.A05 = r9;
        this.A06 = y3;
        this.A0k = true;
        return false;
    L40:
        if (y2 <= this.A0R) goto L57;
        if ((0.5f * y2) <= r11) goto L57;
        this.A0i = true;
        A0V(true);
        setScrollState(1);
        if (r10 <= 0.0f) goto L55;
        float r12 = this.A03;
        int r13 = this.A0R;
        String[] r14 = A0t;
        if (r14[7].charAt(10) == r14[0].charAt(10)) goto L54;
        float r15 = r12 + r13;
    L48:
        this.A05 = r15;
        this.A06 = y3;
        setScrollingCacheEnabled(true);
    L50:
        if (this.A0i == false) goto L20;
        if (A0Z(r9) == false) goto L20;
        AbstractC1882hb.A07(this);
        goto L20
    L54:
        String[] r16 = A0t;
        r16[7] = "WpQimEPBWZ8vG05HKhTxshBMY3NNEur0";
        r16[0] = "BEtp4ufX6D8x3OZlDxdpMoFh1oKQqP0t";
        r15 = r12 + r13;
        goto L48
    L55:
        r15 = this.A03 - this.A0R;
    L57:
        if (r11 <= this.A0R) goto L50;
        this.A0k = true;
        goto L50
    L59:
        float r18 = r17.getX();
        this.A03 = r18;
        this.A05 = r18;
        float r19 = r17.getY();
        this.A04 = r19;
        this.A06 = r19;
        this.A08 = r17.getPointerId(0);
        this.A0k = false;
        this.A0j = true;
        this.A0X.computeScrollOffset();
        if (this.A0P == 2) goto L62;
    L64:
        A0T(false);
        this.A0i = false;
        goto L20
    L62:
        if (Math.abs(this.A0X.getFinalX() - this.A0X.getCurrX()) <= this.A0C) goto L64;
        this.A0X.abortAnimation();
        this.A0m = false;
        A0h();
        this.A0i = true;
        A0V(true);
        setScrollState(1);
        goto L20
    L14:
        if (this.A0i == false) goto L17;
        return true;
    L17:
        if (this.A0k == false) goto L19;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        int paddingLeft = getChildCount();
        int paddingRight = r22 - r20;
        int r5 = r23 - r21;
        int scrollX = getPaddingLeft();
        int decorCount = getPaddingTop();
        int childLeft = getPaddingRight();
        int r16 = getPaddingBottom();
        int hgrav = getScrollX();
        int paddingBottom = 0;
        int i3 = 0;
    L3:
        int r13 = 8;
        String[] r3 = A0t;
        String r4 = r3[4];
        String r6 = r3[5];
        int count = r4.length();
        if (count != r6.length()) goto L6;
        A0t[1] = "";
        if (i3 >= paddingLeft) goto L29;
        View r11 = getChildAt(i3);
        if (r11.getVisibility() == 8) goto L19;
        C1888hi r7 = (C1888hi) r11.getLayoutParams();
        if (r7.A05 == false) goto L19;
        int count2 = r7.A04 & 7;
        int childTop = r7.A04 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        switch(count2) {
            case 1: goto L28;
            case 2: goto L15;
            case 3: goto L27;
            case 4: goto L15;
            case 5: goto L23;
            default: goto L15;
        };
    L15:
        int r12 = scrollX;
    L16:
        switch(childTop) {
            case 16: goto L22;
            case 48: goto L21;
            case 80: goto L20;
            default: goto L17;
        };
    L17:
        int count3 = decorCount;
    L18:
        int r14 = r12 + hgrav;
        int width = r14 + r11.getMeasuredWidth();
        r11.layout(r14, count3, width, r11.getMeasuredHeight() + count3);
        paddingBottom = paddingBottom + 1;
        goto L19
    L20:
        int count4 = r5 - r16;
        count3 = count4 - r11.getMeasuredHeight();
        r16 = r16 + r11.getMeasuredHeight();
        goto L18
    L21:
        count3 = decorCount;
        decorCount = decorCount + r11.getMeasuredHeight();
        goto L18
    L22:
        count3 = Math.max((r5 - r11.getMeasuredHeight()) / 2, decorCount);
        goto L18
    L23:
        int r15 = paddingRight - childLeft;
        int r17 = r11.getMeasuredWidth();
        String[] r8 = A0t;
        String r9 = r8[7];
        String r10 = r8[0];
        int count5 = r9.charAt(10);
        if (count5 != r10.charAt(10)) goto L6;
        A0t[1] = "51Hkg";
        r12 = r15 - r17;
        childLeft = childLeft + r11.getMeasuredWidth();
        goto L16
    L27:
        r12 = scrollX;
        scrollX = scrollX + r11.getMeasuredWidth();
        goto L16
    L28:
        r12 = Math.max((paddingRight - r11.getMeasuredWidth()) / 2, scrollX);
    L19:
        i3 = i3 + 1;
        goto L3
    L29:
        int paddingRight2 = (paddingRight - scrollX) - childLeft;
        int i4 = 0;
    L30:
        if (i4 >= paddingLeft) goto L42;
        View r18 = getChildAt(i4);
        if (r18.getVisibility() == r13) goto L41;
        C1888hi r24 = (C1888hi) r18.getLayoutParams();
        if (r24.A05 == true) goto L41;
        C1887hh r25 = A09(r18);
        if (r25 == null) goto L41;
        int childWidth = scrollX + ((int) (paddingRight2 * r25.A00));
        if (r24.A03 == false) goto L40;
        r24.A03 = false;
        int widthSpec = View.MeasureSpec.makeMeasureSpec((int) (paddingRight2 * r24.A00), 1073741824);
        r18.measure(widthSpec, View.MeasureSpec.makeMeasureSpec((r5 - decorCount) - r16, 1073741824));
    L40:
        int heightSpec = r18.getMeasuredWidth();
        int widthSpec2 = r18.getMeasuredHeight();
        int r26 = decorCount;
        r18.layout(childWidth, r26, heightSpec + childWidth, widthSpec2 + r26);
    L41:
        i4 = i4 + 1;
        r13 = 8;
        goto L30
    L42:
        this.A0Q = decorCount;
        this.A09 = r5 - r16;
        this.A0D = paddingBottom;
        if (this.A0g == false) goto L48;
        int r27 = this.A00;
        boolean r28 = false;
        String[] r29 = A0t;
        if (r29[4].length() != r29[5].length()) goto L47;
        String[] r30 = A0t;
        r30[4] = "";
        r30[5] = "";
        A0O(r27, false, 0, false);
    L50:
        this.A0g = r28;
        return;
    L47:
        throw new RuntimeException();
    L48:
        r28 = false;
    L6:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r8, Rect r9) {
        int i3 = getChildCount();
        int count = r8 & 2;
        if (count == 0) goto L19;
        int end = 0;
        int r6 = 1;
    L5:
        if (end == i3) goto L22;
        View child = getChildAt(end);
        int index = A0t[2].length();
        if (index == 14) goto L21;
        String[] r3 = A0t;
        r3[3] = "wvs0VrXDMEHK1ZrgMliCmQkmYIqFRPYZ";
        r3[6] = "yeuyy9yC0QSIfk9tyj8D1No5khczL5F7";
        int count2 = child.getVisibility();
        if (count2 != 0) goto L18;
        C1887hh r4 = A09(child);
        if (r4 == null) goto L18;
        int index2 = r4.A02;
        int count3 = this.A00;
        if (index2 != count3) goto L18;
        if (child.requestFocus(r8, r9) == false) goto L18;
        return true;
    L18:
        end = end + r6;
        goto L5
    L21:
        throw new RuntimeException();
    L22:
        return false;
    L19:
        end = i3 - 1;
        r6 = -1;
        i3 = -1;
        goto L5
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r5) {
        if ((r5 instanceof WrappedParcelable) == true) goto L6;
        super.onRestoreInstanceState(r5);
        return;
    L6:
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) goto L11;
        Context r3 = getContext();
        String[] r4 = A0t;
        String r6 = r4[3];
        String r7 = r4[6];
        if (r6.charAt(15) == r7.charAt(15)) goto L21;
        String[] r8 = A0t;
        r8[7] = "Ly8LvMv3iU8o2fiJAVqvd6K7Aqz3gZKY";
        r8[0] = "HcNmsPXina8Ul250FP3kUGj1pgK53N1r";
        classLoader = r3.getClassLoader();
        goto L11
    L21:
        throw new RuntimeException();
    L11:
        Parcelable state = ((WrappedParcelable) r5).unwrap(classLoader);
        if ((state instanceof ViewPager$SavedState) == true) goto L15;
        super.onRestoreInstanceState(state);
        return;
    L15:
        ViewPager$SavedState r9 = (ViewPager$SavedState) state;
        super.onRestoreInstanceState(r9.A04());
        if (this.A01 == null) goto L19;
        A0P(r9.A00, false, true);
        return;
    L19:
        this.A0O = r9.A00;
        this.A0T = r9.A01;
        this.A0a = r9.A02;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable superState = super.onSaveInstanceState();
        ViewPager$SavedState ss = new ViewPager$SavedState(superState);
        ss.A00 = this.A00;
        if (this.A01 == null) goto L5;
        Parcelable superState2 = this.A01.A03();
        ss.A01 = superState2;
    L5:
        Parcelable superState3 = new WrappedParcelable(ss);
        return superState3;
    }

    @Override // android.view.View
    public final void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (r3 == r5) goto L6;
        A0M(r3, r5, this.A0M, this.A0M);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View r3) {
        if (this.A0h == false) goto L6;
        removeViewInLayout(r3);
        return;
    L6:
        super.removeView(r3);
    }

    public void setAdapter(AbstractC1867hM r7) {
        if (this.A01 == null) goto L9;
        this.A01.A06(null);
        int r5 = 0;
    L5:
        int i3 = this.A0r.size();
        if (r5 >= i3) goto L8;
        C1887hh r3 = this.A0r.get(r5);
        this.A01.A07(this, r3.A02, r3.A03);
        r5 = r5 + 1;
        goto L5
    L8:
        this.A0r.clear();
        A0C();
        this.A00 = 0;
        scrollTo(0, 0);
    L9:
        this.A01 = r7;
        this.A0G = 0;
        AbstractC1867hM oldAdapter = this.A01;
        if (oldAdapter == null) goto L18;
        if (this.A0Z != null) goto L14;
        this.A0Z = new C1892hm(this);
    L14:
        this.A01.A06(this.A0Z);
        this.A0m = false;
        boolean r4 = this.A0g;
        this.A0g = true;
        AbstractC1867hM oldAdapter2 = this.A01;
        this.A0G = oldAdapter2.A01();
        if (this.A0O < 0) goto L25;
        A0P(this.A0O, false, true);
        this.A0O = -1;
        this.A0T = null;
        this.A0a = null;
        goto L18
    L25:
        if (r4 == true) goto L27;
        A0h();
        goto L18
    L27:
        requestLayout();
    L18:
        if (this.A0c != null) goto L20;
        return;
    L20:
        if (this.A0c.isEmpty() == false) goto L22;
        return;
    L22:
        if (0 >= this.A0c.size()) goto L31;
        this.A0c.get(0);
        throw new NullPointerException(A0A(381, 16, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
    }

    public void setCurrentItem(int r3) {
        this.A0m = false;
        A0P(r3, !this.A0g, false);
    }

    public void setOffscreenPageLimit(int r6) {
        if (r6 >= 1) goto L6;
        Log.w(A0A(300, 9, 47), A0A(127, 31, 60) + r6 + A0A(51, 26, 90) + 1);
        r6 = 1;
    L6:
        if (r6 == this.A0L) goto L9;
        this.A0L = r6;
        A0h();
        return;
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC1890hk r3) {
        this.A0Y = r3;
    }

    public void setPageMargin(int r3) {
        int width = this.A0M;
        this.A0M = r3;
        int oldMargin = getWidth();
        A0M(oldMargin, oldMargin, r3, width);
        requestLayout();
    }

    public void setPageMarginDrawable(int r3) {
        setPageMarginDrawable(AbstractC1838gs.A00(getContext(), r3));
    }

    public void setPageMarginDrawable(Drawable r3) {
        this.A0S = r3;
        if (r3 == null) goto L5;
        refreshDrawableState();
    L5:
        if (r3 != null) goto L9;
        boolean r4 = true;
    L7:
        setWillNotDraw(r4);
        invalidate();
        return;
    L9:
        r4 = false;
        goto L7
    }

    public void setScrollState(int r3) {
        if (this.A0P != r3) goto L5;
        return;
    L5:
        this.A0P = r3;
        if (0 == 0) goto L10;
        if (r3 == 0) goto L12;
        boolean r4 = true;
    L9:
        A0U(r4);
        goto L10
    L12:
        r4 = false;
    L10:
        A0H(r3);
    }

    private void setScrollingCacheEnabled(boolean r3) {
        if (this.A0n == r3) goto L6;
        this.A0n = r3;
        return;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (r3 == this.A0S) goto L6;
        return false;
    }
}
