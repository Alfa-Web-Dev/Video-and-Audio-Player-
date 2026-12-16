package com.bytedance.adsdk.ugeno.xi;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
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
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends ViewGroup {
    private static final qgq eet = null;
    private static final Comparator<nf> jdl = null;
    static final int[] nf = null;
    private static final Interpolator wc = null;
    private List<sh> aqc;
    private int as;
    private int bb;
    private int bko;
    private boolean cd;
    private int cnh;
    private Parcelable dvi;
    private int ev;
    private float fa;
    private float fj;
    private int fko;
    private EdgeEffect fx;
    private boolean ge;
    private int gml;
    private boolean gow;
    private sh hg;
    private boolean hvj;
    private float il;
    private float jgs;
    private int js;
    private boolean jyv;
    private final Runnable kjw;
    private int kk;
    com.bytedance.adsdk.ugeno.xi.nf lej;
    private jdl ln;
    private EdgeEffect mru;
    private Scroller mug;
    private int nih;
    private final ArrayList<nf> no;
    private int ny;
    private ClassLoader oe;
    private float ouv;
    private List<Object> pg;
    private int qam;
    private final nf qgq;
    private wc qi;
    private int qxk;
    private int qz;
    private int rmk;
    private int rmr;
    private sh rr;
    int sh;
    private boolean sks;
    private int sn;
    private ArrayList<View> ssg;
    private int ssv;
    private boolean sum;
    private boolean szh;
    private boolean vkm;
    private float vpf;
    private VelocityTracker wr;
    private int xb;
    private boolean xg;
    private final Rect xi;
    private Drawable xp;
    private int yfq;

    public interface jdl {
        void qam(View r3, float r4);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.xi.lej$lej, reason: collision with other inner class name */
    public static class C0048lej extends ViewGroup.LayoutParams {
        int jdl;
        float lej;
        public int nf;
        public boolean qam;
        boolean sh;
        int wc;

        public C0048lej() {
            super(-1, -1);
            this.lej = 0.0f;
        }

        public C0048lej(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.lej = 0.0f;
            TypedArray r5 = r3.obtainStyledAttributes(r4, lej.nf);
            this.nf = r5.getInteger(0, 48);
            r5.recycle();
        }
    }

    static class nf {
        float jdl;
        boolean lej;
        int nf;
        Object qam;
        float sh;

        nf() {
        }
    }

    public static class no extends com.bytedance.adsdk.ugeno.xi.qam {
        public static final Parcelable.Creator<no> CREATOR = null;
        Parcelable lej;
        int nf;
        ClassLoader sh;

        static {
            CREATOR = new AnonymousClass1();
        }

        public no(Parcelable r3) {
            super(r3);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.nf + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.xi.qam, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.nf);
            r3.writeParcelable(this.lej, r4);
        }

        no(Parcel r3, ClassLoader r4) {
            super(r3, r4);
            if (r4 != null) goto L5;
            r4 = getClass().getClassLoader();
        L5:
            this.nf = r3.readInt();
            this.lej = r3.readParcelable(r4);
            this.sh = r4;
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface qam {
    }

    static class qgq implements Comparator<View> {
        qgq() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(View r3, View r4) {
            return qam(r3, r4);
        }

        public int qam(View r3, View r4) {
            C0048lej r5 = (C0048lej) r3.getLayoutParams();
            C0048lej r6 = (C0048lej) r4.getLayoutParams();
            boolean r7 = r5.qam;
            if (r7 == r6.qam) goto L10;
            if (r7 == false) goto L7;
            return 1;
        L7:
            return -1;
        L10:
            return r5.jdl - r6.jdl;
        }
    }

    public interface sh {
        void mug(int r3);

        void oe(int r3);

        void qam(int r3, float r4, int r5);
    }

    private class wc extends DataSetObserver {
        final /* synthetic */ lej qam;

        wc(lej r3) {
            this.qam = r3;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            this.qam.nf();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            this.qam.nf();
        }
    }

    static {
        nf = new int[]{R.attr.layout_gravity};
        jdl = new AnonymousClass1();
        wc = new AnonymousClass2();
        eet = new qgq();
    }

    public lej(Context r3) {
        super(r3);
        this.no = new ArrayList();
        this.qgq = new nf();
        this.xi = new Rect();
        this.nih = -1;
        this.dvi = null;
        this.oe = null;
        this.vpf = -3.4028235E38f;
        this.jgs = Float.MAX_VALUE;
        this.xb = 1;
        this.sn = -1;
        this.ge = true;
        this.sum = false;
        this.kjw = new AnonymousClass3(this);
        this.qxk = 0;
        qam();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void jdl(int r4) {
        sh r3 = this.hg;
        if (r3 == null) goto L5;
        r3.oe(r4);
    L5:
        List<sh> r5 = this.aqc;
        if (r5 == null) goto L13;
        int r6 = r5.size();
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L13;
        sh r8 = this.aqc.get(r7);
        if (r8 == null) goto L12;
        r8.oe(r4);
    L12:
        r7 = r7 + 1;
    L13:
        sh r9 = this.rr;
        if (r9 == null) goto L20;
        r9.oe(r4);
        return;
    }

    private void nih() {
        this.hvj = false;
        this.xg = false;
        VelocityTracker r3 = this.wr;
        if (r3 == null) goto L6;
        r3.recycle();
        this.wr = null;
        return;
    }

    private void no() {
        if (this.js == 0) goto L14;
        ArrayList<View> r3 = this.ssg;
        if (r3 != null) goto L7;
        this.ssg = new ArrayList();
    L8:
        int r4 = getChildCount();
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L11;
        View r6 = getChildAt(r5);
        this.ssg.add(r6);
        r5 = r5 + 1;
        goto L9
    L11:
        Collections.sort(this.ssg, eet);
        return;
    L7:
        r3.clear();
        goto L8
    }

    private boolean qgq() {
        this.sn = -1;
        nih();
        this.fx.onRelease();
        this.mru.onRelease();
        if (this.fx.isFinished() == false) goto L5;
        return true;
    L5:
        if (this.mru.isFinished() == true) goto L11;
        return false;
    L11:
        return true;
    }

    private void setScrollingCacheEnabled(boolean r3) {
        if (this.gow == r3) goto L6;
        this.gow = r3;
        return;
    }

    private boolean sh(int r8) {
        if (this.no.size() == 0) goto L5;
        nf r3 = xi();
        int r4 = getClientWidth();
        int r5 = this.rmk;
        int r6 = r4 + r5;
        float r7 = r4;
        int r9 = r3.nf;
        float r10 = ((r8 / r7) - r3.jdl) / (r3.sh + (r5 / r7));
        this.vkm = false;
        qam(r9, r10, (int) (r6 * r10));
        if (this.vkm == false) goto L17;
        return true;
    L17:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    L5:
        if (this.ge == false) goto L7;
        return false;
    L7:
        this.vkm = false;
        qam(0, 0.0f, 0);
        if (this.vkm == false) goto L11;
        return false;
    L11:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void wc() {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L9;
        if (((C0048lej) getChildAt(r3).getLayoutParams()).qam == true) goto L8;
        removeViewAt(r3);
        r3 = r3 - 1;
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private nf xi() {
        int r3 = getClientWidth();
        float r4 = 0.0f;
        if (r3 <= 0) goto L5;
        float r5 = getScrollX() / r3;
    L6:
        if (r3 <= 0) goto L8;
        float r6 = this.rmk / r3;
    L9:
        int r8 = 0;
        boolean r9 = true;
        nf r7 = null;
        int r10 = -1;
        float r11 = 0.0f;
    L11:
        if (r8 >= this.no.size()) goto L28;
        nf r12 = this.no.get(r8);
        if (r9 == true) goto L17;
        int r13 = r10 + 1;
        if (r12.nf == r13) goto L17;
        r12 = this.qgq;
        r12.jdl = (r4 + r11) + r6;
        r12.nf = r13;
        r12.sh = this.lej.qam(r13);
        r8 = r8 - 1;
    L17:
        nf r14 = r12;
        r4 = r14.jdl;
        float r15 = (r14.sh + r4) + r6;
        if (r9 == true) goto L22;
        if (r5 < r4) goto L28;
    L22:
        if (r5 < r15) goto L27;
        if (r8 == (this.no.size() - 1)) goto L27;
        int r16 = r14.nf;
        float r17 = r14.sh;
        r8 = r8 + 1;
        r10 = r16;
        r11 = r17;
        r7 = r14;
        r9 = false;
    L27:
        return r14;
    L28:
        return r7;
    L8:
        r6 = 0.0f;
        goto L9
    L5:
        r5 = 0.0f;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r7, int r8, int r9) {
        int r3 = r7.size();
        int r4 = getDescendantFocusability();
        if (r4 == 393216) goto L16;
        int r5 = 0;
    L6:
        if (r5 >= getChildCount()) goto L16;
        View r6 = getChildAt(r5);
        if (r6.getVisibility() != 0) goto L14;
        nf r10 = qam(r6);
        if (r10 == null) goto L14;
        if (r10.nf != this.sh) goto L14;
        r6.addFocusables(r7, r8, r9);
    L14:
        r5 = r5 + 1;
    L16:
        if (r4 != 262144) goto L20;
        if (r3 == r7.size()) goto L20;
        return;
    L20:
        if (isFocusable() == true) goto L23;
        return;
    L23:
        if ((r9 & 1) == 1) goto L25;
    L29:
        r7.add(this);
        return;
    L25:
        if (isInTouchMode() == false) goto L29;
        if (isFocusableInTouchMode() == true) goto L29;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> r5) {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L13;
        View r4 = getChildAt(r3);
        if (r4.getVisibility() != 0) goto L12;
        nf r6 = qam(r4);
        if (r6 == null) goto L12;
        if (r6.nf != this.sh) goto L12;
        r4.addTouchables(r5);
    L12:
        r3 = r3 + 1;
        goto L4
    }

    @Override // android.view.ViewGroup
    public void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        if (checkLayoutParams(r6) == true) goto L5;
        r6 = generateLayoutParams(r6);
    L5:
        C0048lej r3 = (C0048lej) r6;
        boolean r7 = r3.qam | lej(r4);
        r3.qam = r7;
        if (this.sks == false) goto L12;
        if (r7 == true) goto L11;
        r3.sh = true;
        addViewInLayout(r4, r5, r6);
        return;
    L11:
        throw new IllegalStateException("Cannot add pager decor view during layout");
    L12:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r5) {
        if (this.lej != null) goto L5;
        return false;
    L5:
        int r3 = getClientWidth();
        int r4 = getScrollX();
        if (r5 < 0) goto L8;
        if (r5 > 0) goto L13;
    L15:
        return false;
    L13:
        if (r4 >= ((int) (r3 * this.jgs))) goto L15;
        return true;
    L8:
        if (r4 <= ((int) (r3 * this.vpf))) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof C0048lej) == true) goto L5;
        return false;
    L5:
        if (super.checkLayoutParams(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.cd = true;
        if (this.mug.isFinished() == false) goto L5;
    L14:
        qam(true);
        return;
    L5:
        if (this.mug.computeScrollOffset() == false) goto L14;
        int r3 = getScrollX();
        int r4 = getScrollY();
        int r5 = this.mug.getCurrX();
        int r6 = this.mug.getCurrY();
        if (r3 != r5) goto L9;
        if (r4 != r6) goto L9;
    L12:
        postInvalidateOnAnimation();
        return;
    L9:
        scrollTo(r5, r6);
        if (sh(r5) == true) goto L12;
        this.mug.abortAnimation();
        scrollTo(0, r6);
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r3) {
        if (super.dispatchKeyEvent(r3) == false) goto L5;
        return true;
    L5:
        if (qam(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r7) {
        if (r7.getEventType() == 4096) goto L5;
        int r3 = getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L19;
        View r5 = getChildAt(r4);
        if (r5.getVisibility() != 0) goto L18;
        nf r6 = qam(r5);
        if (r6 == null) goto L18;
        if (r6.nf != this.sh) goto L18;
        if (r5.dispatchPopulateAccessibilityEvent(r7) == false) goto L18;
        return true;
    L18:
        r4 = r4 + 1;
        goto L7
    L19:
        return false;
    L5:
        return super.dispatchPopulateAccessibilityEvent(r7);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        int r3 = getOverScrollMode();
        boolean r4 = false;
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L11;
        com.bytedance.adsdk.ugeno.xi.nf r5 = this.lej;
        if (r5 == null) goto L11;
        if (r5.qam() > 1) goto L13;
    L11:
        this.fx.finish();
        this.mru.finish();
    L18:
        if (r4 == false) goto L21;
        postInvalidateOnAnimation();
        return;
    L21:
        return;
    L13:
        if (this.fx.isFinished() == true) goto L16;
        int r6 = r8.save();
        int r7 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r9 = getWidth();
        r8.rotate(270.0f);
        r8.translate((-r7) + getPaddingTop(), this.vpf * r9);
        this.fx.setSize(r7, r9);
        r4 = this.fx.draw(r8);
        r8.restoreToCount(r6);
    L16:
        if (this.mru.isFinished() == true) goto L18;
        int r10 = r8.save();
        int r11 = getWidth();
        int r12 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        r8.rotate(90.0f);
        r8.translate(-getPaddingTop(), (-(this.jgs + 1.0f)) * r11);
        this.mru.setSize(r12, r11);
        r4 = r4 | this.mru.draw(r8);
        r8.restoreToCount(r10);
        goto L18
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r3 = this.xp;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStateful() == false) goto L9;
        r3.setState(getDrawableState());
        return;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0048lej();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.xi.nf getAdapter() {
        return this.lej;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r3, int r4) {
        if (this.js != 2) goto L6;
        r4 = (r3 - 1) - r4;
    L6:
        return ((C0048lej) this.ssg.get(r4).getLayoutParams()).wc;
    }

    public int getCurrentItem() {
        return this.sh;
    }

    public int getOffscreenPageLimit() {
        return this.xb;
    }

    public int getPageMargin() {
        return this.rmk;
    }

    void lej() {
        qam(this.sh);
    }

    public void nf(sh r3) {
        List<sh> r4 = this.aqc;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ge = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.kjw);
        Scroller r3 = this.mug;
        if (r3 != null) goto L5;
    L7:
        super.onDetachedFromWindow();
        return;
    L5:
        if (r3.isFinished() == true) goto L7;
        this.mug.abortAnimation();
        goto L7
    }

    @Override // android.view.View
    protected void onDraw(Canvas r18) {
        super.onDraw(r18);
        if (this.rmk > 0) goto L5;
        return;
    L5:
        if (this.xp != null) goto L7;
        return;
    L7:
        if (this.no.size() > 0) goto L9;
        return;
    L9:
        if (this.lej == null) goto L33;
        int r3 = getScrollX();
        int r4 = getWidth();
        float r5 = r4;
        float r6 = this.rmk / r5;
        int r7 = 0;
        nf r8 = this.no.get(0);
        float r9 = r8.jdl;
        int r10 = this.no.size();
        int r11 = r8.nf;
        int r12 = this.no.get(r10 - 1).nf;
    L11:
        if (r11 >= r12) goto L34;
    L12:
        int r13 = r8.nf;
        if (r11 <= r13) goto L16;
        if (r7 >= r10) goto L16;
        r7 = r7 + 1;
        r8 = this.no.get(r7);
    L16:
        if (r11 != r13) goto L18;
        float r14 = r8.jdl;
        float r15 = r8.sh;
        float r16 = (r14 + r15) * r5;
        r9 = (r14 + r15) + r6;
    L20:
        if ((this.rmk + r16) <= r3) goto L24;
        this.xp.setBounds(Math.round(r16), this.qz, Math.round(this.rmk + r16), this.bb);
        this.xp.draw(r18);
    L24:
        if (r16 > (r3 + r4)) goto L35;
        r11 = r11 + 1;
        r3 = r3;
        goto L11
    L35:
        return;
    L18:
        float r17 = this.lej.qam(r11);
        r16 = (r9 + r17) * r5;
        r9 = r9 + (r17 + r6);
        goto L20
    L34:
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r14) {
        int r3 = r14.getAction() & 255;
        if (r3 != 3) goto L5;
    L61:
        qgq();
        return false;
    L5:
        if (r3 == 1) goto L61;
        if (r3 == 0) goto L15;
        if (this.hvj == false) goto L12;
        return true;
    L12:
        if (this.xg == false) goto L15;
        return false;
    L15:
        if (r3 == 0) goto L50;
        if (r3 != 2) goto L18;
        int r4 = this.sn;
        if (r4 == (-1)) goto L57;
        int r5 = r14.findPointerIndex(r4);
        if (r5 == (-1)) goto L57;
        float r8 = r14.getX(r5);
        float r6 = r8 - this.fj;
        float r9 = Math.abs(r6);
        float r10 = r14.getY(r5);
        float r11 = Math.abs(r10 - this.il);
        if (r6 != 0.0f) goto L28;
    L33:
        int r7 = this.kk;
        if (r9 <= r7) goto L43;
        if ((r9 * 0.5f) <= r11) goto L43;
        this.hvj = true;
        lej(true);
        setScrollState(1);
        if (r6 <= 0.0f) goto L40;
        float r12 = this.fa + this.kk;
    L41:
        this.fj = r12;
        this.ouv = r10;
        setScrollingCacheEnabled(true);
    L46:
        if (this.hvj == false) goto L57;
        if (nf(r8) == false) goto L57;
        postInvalidateOnAnimation();
        goto L57
    L40:
        r12 = this.fa - this.kk;
    L43:
        if (r11 <= r7) goto L46;
        this.xg = true;
        goto L46
    L28:
        if (qam(this.fj, r6) == true) goto L33;
        if (qam(this, false, (int) r6, (int) r8, (int) r10) == false) goto L33;
        this.fj = r8;
        this.ouv = r10;
        this.xg = true;
        return false;
    L57:
        if (this.wr != null) goto L59;
        this.wr = VelocityTracker.obtain();
    L59:
        this.wr.addMovement(r14);
        return this.hvj;
    L18:
        if (r3 != 6) goto L57;
        qam(r14);
        goto L57
    L50:
        float r13 = r14.getX();
        this.fa = r13;
        this.fj = r13;
        float r15 = r14.getY();
        this.il = r15;
        this.ouv = r15;
        this.sn = r14.getPointerId(0);
        this.xg = false;
        this.cd = true;
        this.mug.computeScrollOffset();
        if (this.qxk == 2) goto L53;
    L55:
        qam(false);
        this.hvj = false;
        goto L57
    L53:
        if (Math.abs(this.mug.getFinalX() - this.mug.getCurrX()) <= this.ny) goto L55;
        this.mug.abortAnimation();
        this.szh = false;
        lej();
        this.hvj = true;
        lej(true);
        setScrollState(1);
        goto L57
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        int r3 = getChildCount();
        int r4 = r22 - r20;
        int r5 = r23 - r21;
        int r6 = getPaddingLeft();
        int r7 = getPaddingTop();
        int r8 = getPaddingRight();
        int r9 = getPaddingBottom();
        int r10 = getScrollX();
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r11 >= r3) goto L33;
        View r13 = getChildAt(r11);
        if (r13.getVisibility() == 8) goto L32;
        C0048lej r14 = (C0048lej) r13.getLayoutParams();
        if (r14.qam == false) goto L32;
        int r15 = r14.nf;
        int r16 = r15 & 7;
        int r17 = r15 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r16 != 1) goto L12;
        int r18 = Math.max((r4 - r13.getMeasuredWidth()) / 2, r6);
    L17:
        int r110 = r18;
        int r111 = r6;
        r6 = r110;
    L21:
        if (r17 != 16) goto L23;
        int r112 = Math.max((r5 - r13.getMeasuredHeight()) / 2, r7);
    L28:
        int r113 = r112;
        int r114 = r7;
        r7 = r113;
    L31:
        int r24 = r6 + r10;
        r13.layout(r24, r7, r13.getMeasuredWidth() + r24, r7 + r13.getMeasuredHeight());
        r12 = r12 + 1;
        r7 = r114;
        r6 = r111;
        goto L32
    L23:
        if (r17 != 48) goto L25;
        r114 = r13.getMeasuredHeight() + r7;
        goto L31
    L25:
        if (r17 == 80) goto L27;
        r114 = r7;
        goto L31
    L27:
        r112 = (r5 - r9) - r13.getMeasuredHeight();
        r9 = r9 + r13.getMeasuredHeight();
        goto L28
    L12:
        if (r16 != 3) goto L14;
        r111 = r13.getMeasuredWidth() + r6;
        goto L21
    L14:
        if (r16 == 5) goto L16;
        r111 = r6;
        goto L21
    L16:
        r18 = (r4 - r8) - r13.getMeasuredWidth();
        r8 = r8 + r13.getMeasuredWidth();
    L32:
        r11 = r11 + 1;
        goto L4
    L33:
        int r25 = (r4 - r6) - r8;
        int r26 = 0;
    L34:
        if (r26 >= r3) goto L46;
        View r27 = getChildAt(r26);
        if (r27.getVisibility() == 8) goto L45;
        C0048lej r28 = (C0048lej) r27.getLayoutParams();
        if (r28.qam == true) goto L45;
        nf r115 = qam(r27);
        if (r115 == null) goto L45;
        float r116 = r25;
        int r117 = ((int) (r115.jdl * r116)) + r6;
        if (r28.sh == false) goto L44;
        r28.sh = false;
        r27.measure(View.MeasureSpec.makeMeasureSpec((int) (r116 * r28.lej), 1073741824), View.MeasureSpec.makeMeasureSpec((r5 - r7) - r9, 1073741824));
    L44:
        r27.layout(r117, r7, r27.getMeasuredWidth() + r117, r27.getMeasuredHeight() + r7);
    L45:
        r26 = r26 + 1;
        goto L34
    L46:
        this.qz = r7;
        this.bb = r5 - r9;
        this.cnh = r12;
        if (this.ge == false) goto L49;
        boolean r118 = false;
        qam(this.sh, false, 0, false);
    L50:
        this.ge = r118;
        return;
    L49:
        r118 = false;
        goto L50
    }

    @Override // android.view.View
    protected void onMeasure(int r14, int r15) {
        int r3 = 0;
        setMeasuredDimension(View.getDefaultSize(0, r14), View.getDefaultSize(0, r15));
        int r16 = getMeasuredWidth();
        this.fko = Math.min(r16 / 10, this.ssv);
        int r17 = (r16 - getPaddingLeft()) - getPaddingRight();
        int r18 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r4 = getChildCount();
        int r5 = 0;
    L3:
        boolean r6 = true;
        int r7 = 1073741824;
        if (r5 >= r4) goto L48;
        View r8 = getChildAt(r5);
        if (r8.getVisibility() == 8) goto L47;
        C0048lej r9 = (C0048lej) r8.getLayoutParams();
        if (r9 == null) goto L47;
        if (r9.qam == false) goto L47;
        int r10 = r9.nf;
        int r11 = r10 & 7;
        int r12 = r10 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r12 != 48) goto L14;
    L17:
        boolean r13 = true;
    L19:
        if (r11 != 3) goto L21;
    L24:
        int r19 = Integer.MIN_VALUE;
        if (r13 == false) goto L27;
        int r20 = Integer.MIN_VALUE;
        r19 = 1073741824;
    L30:
        int r110 = ((ViewGroup.LayoutParams) r9).width;
        if (r110 == (-2)) goto L35;
        if (r110 == (-1)) goto L34;
    L33:
        r19 = 1073741824;
    L36:
        int r21 = ((ViewGroup.LayoutParams) r9).height;
        if (r21 == (-2)) goto L41;
        if (r21 != (-1)) goto L42;
        r21 = r18;
    L42:
        r8.measure(View.MeasureSpec.makeMeasureSpec(r110, r19), View.MeasureSpec.makeMeasureSpec(r21, r7));
        if (r13 == false) goto L45;
        r18 = r18 - r8.getMeasuredHeight();
        goto L47
    L45:
        if (r6 == false) goto L47;
        r17 = r17 - r8.getMeasuredWidth();
        goto L47
    L41:
        r21 = r18;
        r7 = r20;
        goto L42
    L34:
        r110 = r17;
        goto L33
    L35:
        r110 = r17;
        goto L36
    L27:
        if (r6 == false) goto L29;
        r20 = 1073741824;
        goto L30
    L29:
        r20 = Integer.MIN_VALUE;
        goto L30
    L21:
        if (r11 == 5) goto L24;
        r6 = false;
        goto L24
    L14:
        if (r12 == 80) goto L17;
        r13 = false;
    L47:
        r5 = r5 + 1;
        goto L3
    L48:
        this.ev = View.MeasureSpec.makeMeasureSpec(r17, 1073741824);
        this.as = View.MeasureSpec.makeMeasureSpec(r18, 1073741824);
        this.sks = true;
        lej();
        this.sks = false;
        int r111 = getChildCount();
    L49:
        if (r3 >= r111) goto L58;
        View r22 = getChildAt(r3);
        if (r22.getVisibility() == 8) goto L57;
        C0048lej r23 = (C0048lej) r22.getLayoutParams();
        if (r23 != null) goto L55;
    L56:
        r22.measure(View.MeasureSpec.makeMeasureSpec((int) (r17 * r23.lej), 1073741824), this.as);
        goto L57
    L55:
        if (r23.qam == false) goto L56;
    L57:
        r3 = r3 + 1;
        goto L49
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r9, Rect r10) {
        int r3 = getChildCount();
        if ((r9 & 2) == 0) goto L5;
        int r4 = r3;
        int r5 = 0;
        int r6 = 1;
    L6:
        if (r5 == r4) goto L17;
        View r7 = getChildAt(r5);
        if (r7.getVisibility() != 0) goto L16;
        nf r8 = qam(r7);
        if (r8 == null) goto L16;
        if (r8.nf != this.sh) goto L16;
        if (r7.requestFocus(r9, r10) == false) goto L16;
        return true;
    L16:
        r5 = r5 + r6;
        goto L6
    L17:
        return false;
    L5:
        r5 = r3 - 1;
        r4 = -1;
        r6 = -1;
        goto L6
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof no) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        no r4 = (no) r3;
        super.onRestoreInstanceState(r4.qam());
        if (this.lej == null) goto L10;
        qam(r4.nf, false, true);
        return;
    L10:
        this.nih = r4.nf;
        this.dvi = r4.lej;
        this.oe = r4.sh;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        no r3 = new no(super.onSaveInstanceState());
        r3.nf = this.sh;
        com.bytedance.adsdk.ugeno.xi.nf r4 = this.lej;
        if (r4 == null) goto L5;
        r3.lej = r4.nf();
    L5:
        return r3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (r3 == r5) goto L6;
        int r7 = this.rmk;
        qam(r3, r5, r7, r7);
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r10) {
        if (this.jyv == false) goto L5;
        return true;
    L5:
        boolean r3 = false;
        if (r10.getAction() == 0) goto L8;
    L10:
        com.bytedance.adsdk.ugeno.xi.nf r4 = this.lej;
        if (r4 != null) goto L13;
    L70:
        return false;
    L13:
        if (r4.qam() == 0) goto L70;
        if (this.wr != null) goto L18;
        this.wr = VelocityTracker.obtain();
    L18:
        this.wr.addMovement(r10);
        int r5 = r10.getAction() & 255;
        if (r5 != 0) goto L21;
        this.mug.abortAnimation();
        this.szh = false;
        lej();
        float r6 = r10.getX();
        this.fa = r6;
        this.fj = r6;
        float r7 = r10.getY();
        this.il = r7;
        this.ouv = r7;
        this.sn = r10.getPointerId(0);
    L67:
        if (r3 == false) goto L69;
        postInvalidateOnAnimation();
    L69:
        return true;
    L21:
        if (r5 == 1) goto L62;
        if (r5 == 2) goto L41;
        if (r5 == 3) goto L38;
        if (r5 != 5) goto L29;
        int r8 = r10.getActionIndex();
        if (r8 == (-1)) goto L67;
        this.fj = r10.getX(r8);
        this.sn = r10.getPointerId(r8);
        goto L67
    L29:
        if (r5 != 6) goto L67;
        qam(r10);
        int r9 = r10.findPointerIndex(this.sn);
        if (r9 == (-1)) goto L67;
        this.fj = r10.getX(r9);
        goto L67
    L38:
        if (this.hvj == false) goto L67;
        qam(this.sh, true, 0, false);
        r3 = qgq();
        goto L67
    L41:
        if (this.hvj == true) goto L57;
        int r11 = r10.findPointerIndex(this.sn);
        if (r11 != (-1)) goto L45;
        r3 = qgq();
        goto L67
    L45:
        float r12 = r10.getX(r11);
        float r13 = Math.abs(r12 - this.fj);
        float r14 = r10.getY(r11);
        float r15 = Math.abs(r14 - this.ouv);
        if (r13 <= this.kk) goto L57;
        if (r13 <= r15) goto L57;
        this.hvj = true;
        lej(true);
        float r16 = this.fa;
        if ((r12 - r16) <= 0.0f) goto L52;
        float r17 = r16 + this.kk;
    L53:
        this.fj = r17;
        this.ouv = r14;
        setScrollState(1);
        setScrollingCacheEnabled(true);
        ViewParent r18 = getParent();
        if (r18 == null) goto L57;
        r18.requestDisallowInterceptTouchEvent(true);
        goto L57
    L52:
        r17 = r16 - this.kk;
    L57:
        if (this.hvj == false) goto L67;
        int r19 = r10.findPointerIndex(this.sn);
        if (r19 == (-1)) goto L67;
        r3 = nf(r10.getX(r19));
        goto L67
    L62:
        if (this.hvj == false) goto L67;
        VelocityTracker r20 = this.wr;
        r20.computeCurrentVelocity(1000, this.yfq);
        int r21 = (int) r20.getXVelocity(this.sn);
        this.szh = true;
        int r22 = getClientWidth();
        int r23 = getScrollX();
        nf r24 = xi();
        float r25 = r22;
        float r26 = this.rmk / r25;
        int r27 = r24.nf;
        float r28 = ((r23 / r25) - r24.jdl) / (r24.sh + r26);
        int r29 = r10.findPointerIndex(this.sn);
        if (r29 == (-1)) goto L67;
        qam(qam(r27, r28, r21, (int) (r10.getX(r29) - this.fa)), true, true, r21);
        r3 = qgq();
        goto L67
    L8:
        if (r10.getEdgeFlags() == 0) goto L10;
        return false;
    }

    void qam() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context r3 = getContext();
        this.mug = new Scroller(r3, wc);
        ViewConfiguration r4 = ViewConfiguration.get(r3);
        float r5 = r3.getResources().getDisplayMetrics().density;
        this.kk = r4.getScaledPagingTouchSlop();
        this.gml = (int) (400.0f * r5);
        this.yfq = r4.getScaledMaximumFlingVelocity();
        this.fx = new EdgeEffect(r3);
        this.mru = new EdgeEffect(r3);
        this.bko = (int) (25.0f * r5);
        this.ny = (int) (2.0f * r5);
        this.ssv = (int) (r5 * 16.0f);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r3) {
        if (this.sks == false) goto L6;
        removeViewInLayout(r3);
        return;
    L6:
        super.removeView(r3);
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.xi.nf r7) {
        com.bytedance.adsdk.ugeno.xi.nf r3 = this.lej;
        int r4 = 0;
        if (r3 == null) goto L9;
        r3.qam(null);
        int r5 = 0;
    L6:
        if (r5 >= this.no.size()) goto L8;
        nf r6 = this.no.get(r5);
        this.lej.qam(this, r6.nf, r6.qam);
        r5 = r5 + 1;
        goto L6
    L8:
        this.no.clear();
        wc();
        this.sh = 0;
        scrollTo(0, 0);
    L9:
        this.lej = r7;
        this.qam = 0;
        if (r7 != null) goto L12;
    L20:
        List<Object> r8 = this.pg;
        if (r8 != null) goto L23;
        return;
    L23:
        if (r8.isEmpty() == true) goto L30;
        int r9 = this.pg.size();
    L25:
        if (r4 >= r9) goto L31;
        this.pg.get(r4);
        r4 = r4 + 1;
        goto L25
    L31:
        return;
    L30:
        return;
    L12:
        if (this.qi != null) goto L14;
        this.qi = new wc(this);
    L14:
        this.lej.qam(this.qi);
        this.szh = false;
        boolean r10 = this.ge;
        this.ge = true;
        this.qam = this.lej.qam();
        int r11 = this.nih;
        if (r11 < 0) goto L17;
        qam(r11, false, true);
        this.nih = -1;
        this.dvi = null;
        this.oe = null;
        goto L20
    L17:
        if (r10 == true) goto L19;
        lej();
        goto L20
    L19:
        requestLayout();
        goto L20
    }

    public void setCurrentItem(int r3) {
        this.szh = false;
        qam(r3, !this.ge, false);
    }

    public void setOffscreenPageLimit(int r3) {
        if (r3 > 0) goto L5;
        Log.w("ViewPager", "Requested offscreen page limit " + r3 + " too small; defaulting to 1");
        r3 = 1;
    L5:
        if (r3 == this.xb) goto L8;
        this.xb = r3;
        lej();
        return;
    }

    @Deprecated
    public void setOnPageChangeListener(sh r3) {
        this.hg = r3;
    }

    public void setPageMargin(int r3) {
        int r4 = this.rmk;
        this.rmk = r3;
        int r5 = getWidth();
        qam(r5, r5, r3, r4);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable r3) {
        this.xp = r3;
        if (r3 == null) goto L5;
        refreshDrawableState();
    L5:
        if (r3 != null) goto L7;
        boolean r4 = true;
    L8:
        setWillNotDraw(r4);
        invalidate();
        return;
    L7:
        r4 = false;
        goto L8
    }

    void setScrollState(int r3) {
        if (this.qxk != r3) goto L5;
        return;
    L5:
        this.qxk = r3;
        if (this.ln == null) goto L11;
        if (r3 == 0) goto L9;
        boolean r4 = true;
    L10:
        nf(r4);
        goto L11
    L9:
        r4 = false;
    L11:
        wc(r3);
    }

    public void setScroller(Scroller r3) {
        this.mug = r3;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
        return true;
    L5:
        if (r3 == this.xp) goto L11;
        return false;
    L11:
        return true;
    }

    private static boolean lej(View r3) {
        if (r3.getClass().getAnnotation(qam.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new C0048lej(getContext(), r3);
    }

    void nf() {
        int r3 = this.lej.qam();
        this.qam = r3;
        if (this.no.size() < ((this.xb * 2) + 1)) goto L5;
    L7:
        boolean r4 = false;
    L8:
        int r5 = this.sh;
        int r6 = 0;
    L10:
        if (r6 >= this.no.size()) goto L26;
        nf r7 = this.no.get(r6);
        int r8 = this.lej.qam(r7.qam);
        if (r8 == (-1)) goto L25;
        if (r8 != (-2)) goto L19;
        this.no.remove(r6);
        r6 = r6 - 1;
        this.lej.qam(this, r7.nf, r7.qam);
        int r9 = this.sh;
        if (r9 != r7.nf) goto L18;
        r5 = Math.max(0, Math.min(r9, r3 - 1));
    L18:
        r4 = true;
        goto L25
    L19:
        int r10 = r7.nf;
        if (r10 == r8) goto L25;
        if (r10 != this.sh) goto L24;
        r5 = r8;
    L24:
        r7.nf = r8;
    L25:
        r6 = r6 + 1;
        goto L10
    L26:
        Collections.sort(this.no, jdl);
        if (r4 == false) goto L43;
        int r11 = getChildCount();
        int r12 = 0;
    L29:
        if (r12 >= r11) goto L34;
        C0048lej r13 = (C0048lej) getChildAt(r12).getLayoutParams();
        if (r13.qam == true) goto L33;
        r13.lej = 0.0f;
    L33:
        r12 = r12 + 1;
        goto L29
    L34:
        qam(r5, false, true);
        requestLayout();
        return;
    L43:
        return;
    L5:
        if (this.no.size() >= r3) goto L7;
        r4 = true;
        goto L8
    }

    private void lej(boolean r3) {
        ViewParent r4 = getParent();
        if (r4 == null) goto L6;
        r4.requestDisallowInterceptTouchEvent(r3);
        return;
    }

    public void setPageMarginDrawable(int r3) {
        setPageMarginDrawable(getContext().getResources().getDrawable(r3));
    }

    private void wc(int r4) {
        sh r3 = this.hg;
        if (r3 == null) goto L5;
        r3.mug(r4);
    L5:
        List<sh> r5 = this.aqc;
        if (r5 == null) goto L13;
        int r6 = r5.size();
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L13;
        sh r8 = this.aqc.get(r7);
        if (r8 == null) goto L12;
        r8.mug(r4);
    L12:
        r7 = r7 + 1;
    L13:
        sh r9 = this.rr;
        if (r9 == null) goto L20;
        r9.mug(r4);
        return;
    }

    public boolean lej(int r5) {
        View r3 = findFocus();
        if (r3 != this) goto L5;
    L4:
        r3 = null;
    L17:
        View r4 = FocusFinder.getInstance().findNextFocus(this, r3, r5);
        if (r4 == null) goto L31;
        if (r4 == r3) goto L31;
        if (r5 != 17) goto L26;
        int r6 = qam(this.xi, r4).left;
        int r7 = qam(this.xi, r3).left;
        if (r3 == null) goto L25;
        if (r6 < r7) goto L25;
        boolean r8 = sh();
    L42:
        if (r8 == false) goto L44;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r5));
    L44:
        return r8;
    L25:
        r8 = r4.requestFocus();
        goto L42
    L26:
        if (r5 != 66) goto L39;
        int r9 = qam(this.xi, r4).left;
        int r10 = qam(this.xi, r3).left;
        if (r3 == null) goto L30;
        if (r9 > r10) goto L30;
    L40:
        r8 = jdl();
    L30:
        r8 = r4.requestFocus();
    L39:
        r8 = false;
    L31:
        if (r5 != 17) goto L33;
    L41:
        r8 = sh();
        goto L42
    L33:
        if (r5 == 1) goto L41;
        if (r5 == 66) goto L40;
        if (r5 != 2) goto L39;
    L5:
        if (r3 == null) goto L17;
        ViewParent r11 = r3.getParent();
    L8:
        if ((r11 instanceof ViewGroup) == false) goto L12;
        if (r11 == this) goto L17;
        r11 = r11.getParent();
        goto L8
    L12:
        StringBuilder r12 = new StringBuilder();
        r12.append(r3.getClass().getSimpleName());
        ViewParent r13 = r3.getParent();
    L14:
        if ((r13 instanceof ViewGroup) == false) goto L16;
        r12.append(" => ");
        r12.append(r13.getClass().getSimpleName());
        r13 = r13.getParent();
        goto L14
    L16:
        Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + r12.toString());
        goto L4
    }

    boolean jdl() {
        com.bytedance.adsdk.ugeno.xi.nf r3 = this.lej;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this.sh >= (r3.qam() - 1)) goto L10;
        qam(this.sh + 1, true);
        return true;
    L10:
        return false;
    }

    public void qam(int r3, boolean r4) {
        this.szh = false;
        qam(r3, r4, false);
    }

    boolean sh() {
        int r3 = this.sh;
        if (r3 <= 0) goto L6;
        qam(r3 - 1, true);
        return true;
    L6:
        return false;
    }

    void qam(int r3, boolean r4, boolean r5) {
        qam(r3, r4, r5, 0);
    }

    void qam(int r5, boolean r6, boolean r7, int r8) {
        com.bytedance.adsdk.ugeno.xi.nf r3 = this.lej;
        boolean r4 = false;
        if (r3 != null) goto L5;
    L40:
        setScrollingCacheEnabled(false);
        return;
    L5:
        if (r3.qam() <= 0) goto L40;
        if (r7 == true) goto L15;
        if (this.sh != r5) goto L15;
        if (this.no.size() == 0) goto L15;
        setScrollingCacheEnabled(false);
        return;
    L15:
        if (r5 >= 0) goto L18;
        r5 = 0;
    L20:
        int r9 = this.xb;
        int r10 = this.sh;
        if (r5 <= (r10 + r9)) goto L23;
    L24:
        int r11 = 0;
    L26:
        if (r11 >= this.no.size()) goto L29;
        this.no.get(r11).lej = true;
        r11 = r11 + 1;
    L29:
        if (this.sh == r5) goto L32;
        r4 = true;
    L32:
        if (this.ge == false) goto L38;
        this.sh = r5;
        if (r4 == false) goto L36;
        jdl(r5);
    L36:
        requestLayout();
        return;
    L38:
        qam(r5);
        qam(r5, r6, r8, r4);
        return;
    L23:
        if (r5 >= (r10 - r9)) goto L29;
    L18:
        if (r5 < this.lej.qam()) goto L20;
        r5 = this.lej.qam() - 1;
        goto L20
    }

    nf nf(View r3) {
    L2:
        Object r4 = r3.getParent();
        if (r4 == this) goto L12;
        if (r4 == null) goto L9;
        if ((r4 instanceof View) == false) goto L16;
        r3 = (View) r4;
        goto L2
    L16:
        return null;
    L9:
        return null;
    L12:
        return qam(r3);
    }

    nf nf(int r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.no.size()) goto L9;
        nf r5 = this.no.get(r3);
        if (r5.nf == r4) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return null;
    }

    private void nf(int r4, float r5, int r6) {
        sh r3 = this.hg;
        if (r3 == null) goto L5;
        r3.qam(r4, r5, r6);
    L5:
        List<sh> r7 = this.aqc;
        if (r7 == null) goto L13;
        int r8 = r7.size();
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L13;
        sh r10 = this.aqc.get(r9);
        if (r10 == null) goto L12;
        r10.qam(r4, r5, r6);
    L12:
        r9 = r9 + 1;
    L13:
        sh r11 = this.rr;
        if (r11 == null) goto L20;
        r11.qam(r4, r5, r6);
        return;
    }

    private void qam(int r6, boolean r7, int r8, boolean r9) {
        nf r3 = nf(r6);
        if (r3 == null) goto L5;
        int r4 = (int) (getClientWidth() * Math.max(this.vpf, Math.min(r3.jdl, this.jgs)));
    L6:
        if (r7 == false) goto L11;
        qam(r4, 0, r8);
        if (r9 == false) goto L15;
        jdl(r6);
        return;
    L15:
        return;
    L11:
        if (r9 == false) goto L13;
        jdl(r6);
    L13:
        qam(false);
        scrollTo(r4, 0);
        sh(r4);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private void nf(boolean r7) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (r7 == false) goto L6;
        int r5 = this.rmr;
    L7:
        getChildAt(r4).setLayerType(r5, null);
        r4 = r4 + 1;
        goto L3
    L6:
        r5 = 0;
        goto L7
    }

    private boolean nf(float r10) {
        float r3 = this.fj - r10;
        this.fj = r10;
        float r11 = getScrollX() + r3;
        float r4 = getClientWidth();
        float r5 = this.vpf * r4;
        float r6 = this.jgs * r4;
        boolean r7 = false;
        nf r8 = this.no.get(0);
        ArrayList<nf> r9 = this.no;
        nf r12 = r9.get(r9.size() - 1);
        if (r8.nf == 0) goto L5;
        r5 = r8.jdl * r4;
        boolean r13 = false;
    L7:
        if (r12.nf == (this.lej.qam() - 1)) goto L9;
        r6 = r12.jdl * r4;
        boolean r14 = false;
    L11:
        if (r11 >= r5) goto L16;
        if (r13 == false) goto L14;
        this.fx.onPull(Math.abs(r5 - r11) / r4);
        r7 = true;
    L14:
        r11 = r5;
    L20:
        int r15 = (int) r11;
        this.fj += r11 - r15;
        scrollTo(r15, getScrollY());
        sh(r15);
        return r7;
    L16:
        if (r11 <= r6) goto L20;
        if (r14 == false) goto L19;
        this.mru.onPull(Math.abs(r11 - r6) / r4);
        r7 = true;
    L19:
        r11 = r6;
        goto L20
    L9:
        r14 = true;
        goto L11
    L5:
        r13 = true;
        goto L7
    }

    public void qam(sh r3) {
        if (this.aqc != null) goto L5;
        this.aqc = new ArrayList();
    L5:
        this.aqc.add(r3);
    }

    public void qam(boolean r3, jdl r4) {
        qam(r3, r4, 2);
    }

    public void qam(boolean r5, jdl r6, int r7) {
        int r3 = 1;
        if (r6 == null) goto L5;
        boolean r4 = true;
    L7:
        if (this.ln == null) goto L9;
        boolean r8 = true;
    L10:
        if (r4 == r8) goto L12;
        boolean r9 = true;
    L13:
        this.ln = r6;
        setChildrenDrawingOrderEnabled(r4);
        if (r4 == false) goto L18;
        if (r5 == false) goto L17;
        r3 = 2;
    L17:
        this.js = r3;
        this.rmr = r7;
    L19:
        if (r9 == false) goto L22;
        lej();
        return;
    L22:
        return;
    L18:
        this.js = 0;
        goto L19
    L12:
        r9 = false;
        goto L13
    L9:
        r8 = false;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    float qam(float r3) {
        return (float) Math.sin((r3 - 0.5f) * 0.47123894f);
    }

    void qam(int r9, int r10, int r11) {
        if (getChildCount() != 0) goto L6;
        setScrollingCacheEnabled(false);
        return;
    L6:
        Scroller r3 = this.mug;
        if (r3 != null) goto L9;
    L16:
        int r4 = getScrollX();
    L15:
        int r5 = r4;
        int r6 = getScrollY();
        int r7 = r9 - r5;
        int r8 = r10 - r6;
        if (r7 != 0) goto L22;
        if (r8 != 0) goto L22;
        qam(false);
        lej();
        setScrollState(0);
        return;
    L22:
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int r12 = getClientWidth();
        int r13 = r12 / 2;
        float r14 = r12;
        float r15 = r13;
        float r16 = r15 + (qam(Math.min(1.0f, (Math.abs(r7) * 1.0f) / r14)) * r15);
        int r17 = Math.abs(r11);
        if (r17 <= 0) goto L25;
        int r18 = Math.round(Math.abs(r16 / r17) * 1000.0f) * 4;
    L26:
        int r19 = Math.min(r18, 600);
        this.cd = false;
        this.mug.startScroll(r5, r6, r7, r8, r19);
        postInvalidateOnAnimation();
        return;
    L25:
        r18 = (int) (((Math.abs(r7) / ((r14 * this.lej.qam(this.sh)) + this.rmk)) + 1.0f) * 100.0f);
        goto L26
    L9:
        if (r3.isFinished() == true) goto L16;
        if (this.cd == false) goto L13;
        r4 = this.mug.getCurrX();
    L14:
        this.mug.abortAnimation();
        setScrollingCacheEnabled(false);
        goto L15
    L13:
        r4 = this.mug.getStartX();
        goto L14
    }

    nf qam(int r3, int r4) {
        nf r5 = new nf();
        r5.nf = r3;
        r5.qam = this.lej.qam(this, r3);
        r5.sh = this.lej.qam(r3);
        if (r4 >= 0) goto L5;
    L9:
        this.no.add(r5);
        return r5;
    L5:
        if (r4 >= this.no.size()) goto L9;
        this.no.add(r4, r5);
        return r5;
    }

    void qam(int r18) {
        int r3 = this.sh;
        if (r3 == r18) goto L5;
        nf r4 = nf(r3);
        this.sh = r18;
    L7:
        if (this.lej != null) goto L11;
        no();
        return;
    L11:
        if (this.szh == false) goto L15;
        no();
        return;
    L15:
        if (getWindowToken() == null) goto L179;
        int r5 = this.xb;
        int r6 = Math.max(0, this.sh - r5);
        int r7 = this.lej.qam();
        int r8 = Math.min(r7 - 1, this.sh + r5);
        if (r7 != this.qam) goto L136;
        int r9 = 0;
    L21:
        if (r9 >= this.no.size()) goto L27;
        nf r10 = this.no.get(r9);
        int r11 = r10.nf;
        int r12 = this.sh;
        if (r11 >= r12) goto L24;
        r9 = r9 + 1;
        goto L21
    L24:
        if (r11 != r12) goto L27;
    L28:
        if (r10 != null) goto L32;
        if (r7 <= 0) goto L32;
        r10 = qam(this.sh, r9);
    L32:
        if (r10 == null) goto L101;
        int r13 = r9 - 1;
        if (r13 < 0) goto L36;
        nf r14 = this.no.get(r13);
    L37:
        int r15 = getClientWidth();
        if (r15 > 0) goto L40;
        float r16 = 0.0f;
    L41:
        int r17 = this.sh - 1;
        float r19 = 0.0f;
    L42:
        if (r17 < 0) goto L66;
        if (r19 < r16) goto L56;
        if (r17 >= r6) goto L56;
        if (r14 == null) goto L66;
        if (r17 != r14.nf) goto L65;
        if (r14.lej == true) goto L65;
        this.no.remove(r13);
        this.lej.qam(this, r17, r14.qam);
        r13 = r13 - 1;
        r9 = r9 - 1;
        if (r13 < 0) goto L54;
        nf r20 = this.no.get(r13);
    L55:
        r14 = r20;
    L54:
        r20 = null;
    L65:
        r17 = r17 - 1;
    L56:
        if (r14 != null) goto L58;
    L62:
        r19 = r19 + qam(r17, r13 + 1).sh;
        r9 = r9 + 1;
        if (r13 < 0) goto L54;
        r20 = this.no.get(r13);
        goto L55
    L58:
        if (r17 != r14.nf) goto L62;
        r19 = r19 + r14.sh;
        r13 = r13 - 1;
        if (r13 < 0) goto L54;
        r20 = this.no.get(r13);
    L66:
        float r21 = r10.sh;
        int r22 = r9 + 1;
        if (r21 < 2.0f) goto L69;
    L100:
        qam(r10, r9, r4);
        goto L101
    L69:
        if (r22 >= this.no.size()) goto L71;
        nf r23 = this.no.get(r22);
    L72:
        if (r15 > 0) goto L74;
        float r110 = 0.0f;
    L75:
        int r111 = this.sh;
    L76:
        r111 = r111 + 1;
        if (r111 >= r7) goto L100;
        if (r21 < r110) goto L90;
        if (r111 <= r8) goto L90;
        if (r23 == null) goto L100;
        if (r111 != r23.nf) goto L76;
        if (r23.lej == true) goto L76;
        this.no.remove(r22);
        this.lej.qam(this, r111, r23.qam);
        if (r22 < this.no.size()) goto L88;
    L89:
        r23 = null;
        goto L76
    L88:
        r23 = this.no.get(r22);
    L90:
        if (r23 == null) goto L96;
        if (r111 != r23.nf) goto L96;
        r21 = r21 + r23.sh;
        r22 = r22 + 1;
        if (r22 >= this.no.size()) goto L89;
        r23 = this.no.get(r22);
    L96:
        nf r24 = qam(r111, r22);
        r22 = r22 + 1;
        r21 = r21 + r24.sh;
        if (r22 >= this.no.size()) goto L89;
        r23 = this.no.get(r22);
        goto L76
    L74:
        r110 = (getPaddingRight() / r15) + 2.0f;
        goto L75
    L71:
        r23 = null;
        goto L72
    L40:
        r16 = (2.0f - r10.sh) + (getPaddingLeft() / r15);
        goto L41
    L36:
        r14 = null;
    L101:
        int r25 = getChildCount();
        int r26 = 0;
    L102:
        if (r26 >= r25) goto L111;
        View r27 = getChildAt(r26);
        C0048lej r28 = (C0048lej) r27.getLayoutParams();
        r28.wc = r26;
        if (r28.qam == true) goto L110;
        if (r28.lej != 0.0f) goto L110;
        nf r29 = qam(r27);
        if (r29 == null) goto L110;
        r28.lej = r29.sh;
        r28.jdl = r29.nf;
    L110:
        r26 = r26 + 1;
        goto L102
    L111:
        no();
        if (hasFocus() == false) goto L130;
        View r30 = findFocus();
        if (r30 == null) goto L116;
        nf r31 = nf(r30);
    L117:
        if (r31 != null) goto L119;
    L120:
        int r32 = 0;
    L122:
        if (r32 >= getChildCount()) goto L181;
        View r33 = getChildAt(r32);
        nf r34 = qam(r33);
        if (r34 == null) goto L129;
        if (r34.nf != this.sh) goto L129;
        if (r33.requestFocus(2) == false) goto L129;
        return;
    L129:
        r32 = r32 + 1;
        goto L122
    L181:
        return;
    L119:
        if (r31.nf != this.sh) goto L120;
        return;
    L116:
        r31 = null;
        goto L117
    L130:
        return;
    L27:
        r10 = null;
        goto L28
    L136:
        String r35 = getResources().getResourceName(getId());     // Catch: Resources.NotFoundException -> L133
    L135:
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.qam + ", found: " + r7 + " Pager id: " + r35 + " Pager class: " + getClass() + " Problematic adapter: " + this.lej.getClass());
    L133:
        r35 = Integer.toHexString(getId());
        goto L135
    L179:
        return;
    L5:
        r4 = null;
        goto L7
    }

    private void qam(nf r11, int r12, nf r13) {
        int r3 = this.lej.qam();
        int r4 = getClientWidth();
        if (r4 <= 0) goto L5;
        float r5 = this.rmk / r4;
    L7:
        if (r13 == null) goto L39;
        int r6 = r13.nf;
        int r7 = r11.nf;
        if (r6 >= r7) goto L25;
        float r8 = (r13.jdl + r13.sh) + r5;
        int r9 = r6 + 1;
        int r14 = 0;
    L12:
        if (r9 > r11.nf) goto L39;
        if (r14 >= this.no.size()) goto L39;
        nf r10 = this.no.get(r14);
    L16:
        nf r15 = r10;
        if (r9 <= r15.nf) goto L22;
        if (r14 >= (this.no.size() - 1)) goto L22;
        r14 = r14 + 1;
        r10 = this.no.get(r14);
    L22:
        if (r9 >= r15.nf) goto L24;
        r8 = r8 + (this.lej.qam(r9) + r5);
        r9 = r9 + 1;
        goto L22
    L24:
        r15.jdl = r8;
        r8 = r8 + (r15.sh + r5);
        r9 = r9 + 1;
        goto L12
    L25:
        if (r6 <= r7) goto L39;
        int r16 = this.no.size() - 1;
        float r17 = r13.jdl;
    L27:
        r6 = r6 - 1;
        if (r6 < r11.nf) goto L39;
        if (r16 < 0) goto L39;
        nf r18 = this.no.get(r16);
    L31:
        nf r19 = r18;
        if (r6 >= r19.nf) goto L36;
        if (r16 <= 0) goto L36;
        r16 = r16 - 1;
        r18 = this.no.get(r16);
    L36:
        if (r6 <= r19.nf) goto L38;
        r17 = r17 - (this.lej.qam(r6) + r5);
        r6 = r6 - 1;
        goto L36
    L38:
        r17 = r17 - (r19.sh + r5);
        r19.jdl = r17;
    L39:
        int r110 = this.no.size();
        float r20 = r11.jdl;
        int r21 = r11.nf;
        int r22 = r21 - 1;
        if (r21 != 0) goto L42;
        float r23 = r20;
    L43:
        this.vpf = r23;
        int r24 = r3 - 1;
        if (r21 != r24) goto L46;
        float r25 = (r11.sh + r20) - 1.0f;
    L47:
        this.jgs = r25;
        int r26 = r12 - 1;
    L48:
        if (r26 < 0) goto L57;
        nf r27 = this.no.get(r26);
    L50:
        int r28 = r27.nf;
        if (r22 <= r28) goto L53;
        r20 = r20 - (this.lej.qam(r22) + r5);
        r22 = r22 - 1;
        goto L50
    L53:
        r20 = r20 - (r27.sh + r5);
        r27.jdl = r20;
        if (r28 != 0) goto L56;
        this.vpf = r20;
    L56:
        r26 = r26 - 1;
        r22 = r22 - 1;
        goto L48
    L57:
        float r29 = (r11.jdl + r11.sh) + r5;
        int r111 = r11.nf + 1;
        int r112 = r12 + 1;
    L58:
        if (r112 >= r110) goto L66;
        nf r30 = this.no.get(r112);
    L60:
        int r31 = r30.nf;
        if (r111 >= r31) goto L63;
        r29 = r29 + (this.lej.qam(r111) + r5);
        r111 = r111 + 1;
        goto L60
    L63:
        if (r31 != r24) goto L65;
        this.jgs = (r30.sh + r29) - 1.0f;
    L65:
        r30.jdl = r29;
        r29 = r29 + (r30.sh + r5);
        r112 = r112 + 1;
        r111 = r111 + 1;
        goto L58
    L66:
        this.sum = false;
        return;
    L46:
        r25 = Float.MAX_VALUE;
        goto L47
    L42:
        r23 = -3.4028235E38f;
        goto L43
    L5:
        r5 = 0.0f;
        goto L7
    }

    nf qam(View r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.no.size()) goto L9;
        nf r4 = this.no.get(r3);
        if (this.lej.qam(r5, r4.qam) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return null;
    }

    private void qam(int r3, int r4, int r5, int r6) {
        if (r4 > 0) goto L4;
    L11:
        nf r7 = nf(this.sh);
        if (r7 == null) goto L14;
        float r8 = Math.min(r7.jdl, this.jgs);
    L15:
        int r9 = (int) (r8 * ((r3 - getPaddingLeft()) - getPaddingRight()));
        if (r9 == getScrollX()) goto L19;
        qam(false);
        scrollTo(r9, getScrollY());
        return;
    L19:
        return;
    L14:
        r8 = 0.0f;
        goto L15
    L4:
        if (this.no.isEmpty() == true) goto L11;
        if (this.mug.isFinished() == true) goto L9;
        this.mug.setFinalX(getCurrentItem() * getClientWidth());
        return;
    L9:
        scrollTo((int) ((getScrollX() / (((r4 - getPaddingLeft()) - getPaddingRight()) + r6)) * (((r3 - getPaddingLeft()) - getPaddingRight()) + r5)), getScrollY());
    }

    protected void qam(int r13, float r14, int r15) {
        int r3 = 0;
        if (this.cnh <= 0) goto L24;
        int r4 = getScrollX();
        int r5 = getPaddingLeft();
        int r6 = getPaddingRight();
        int r7 = getWidth();
        int r8 = getChildCount();
        int r9 = 0;
    L5:
        if (r9 >= r8) goto L24;
        View r10 = getChildAt(r9);
        C0048lej r11 = (C0048lej) r10.getLayoutParams();
        if (r11.qam == false) goto L23;
        int r12 = r11.nf & 7;
        if (r12 != 1) goto L11;
        int r16 = Math.max((r7 - r10.getMeasuredWidth()) / 2, r5);
    L16:
        int r17 = r16;
        int r18 = r5;
        r5 = r17;
    L19:
        int r19 = (r5 + r4) - r10.getLeft();
        if (r19 == 0) goto L22;
        r10.offsetLeftAndRight(r19);
    L22:
        r5 = r18;
        goto L23
    L11:
        if (r12 != 3) goto L13;
        r18 = r10.getWidth() + r5;
        goto L19
    L13:
        if (r12 == 5) goto L15;
        r18 = r5;
        goto L19
    L15:
        r16 = (r7 - r6) - r10.getMeasuredWidth();
        r6 = r6 + r10.getMeasuredWidth();
    L23:
        r9 = r9 + 1;
    L24:
        nf(r13, r14, r15);
        if (this.ln == null) goto L32;
        int r110 = getScrollX();
        int r111 = getChildCount();
    L27:
        if (r3 >= r111) goto L32;
        View r112 = getChildAt(r3);
        if (((C0048lej) r112.getLayoutParams()).qam == true) goto L31;
        this.ln.qam(r112, (r112.getLeft() - r110) / getClientWidth());
    L31:
        r3 = r3 + 1;
    L32:
        this.vkm = true;
    }

    private void qam(boolean r8) {
        if (this.qxk != 2) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L15;
        setScrollingCacheEnabled(false);
        if (this.mug.isFinished() == true) goto L15;
        this.mug.abortAnimation();
        int r4 = getScrollX();
        int r5 = getScrollY();
        int r6 = this.mug.getCurrX();
        int r7 = this.mug.getCurrY();
        if (r4 != r6) goto L12;
        if (r5 == r7) goto L15;
    L12:
        scrollTo(r6, r7);
        if (r6 == r4) goto L15;
        sh(r6);
    L15:
        this.szh = false;
        int r9 = 0;
    L17:
        if (r9 >= this.no.size()) goto L22;
        nf r10 = this.no.get(r9);
        if (r10.lej == false) goto L21;
        r10.lej = false;
        r3 = true;
    L21:
        r9 = r9 + 1;
        goto L17
    L22:
        if (r3 == false) goto L31;
        if (r8 == false) goto L26;
        postOnAnimation(this.kjw);
        return;
    L26:
        this.kjw.run();
        return;
    L31:
        return;
    L5:
        r3 = false;
        goto L6
    }

    private boolean qam(float r4, float r5) {
        if (r4 >= this.fko) goto L7;
        if (r5 <= 0.0f) goto L7;
        return true;
    L7:
        if (r4 > (getWidth() - this.fko)) goto L9;
        return false;
    L9:
        if (r5 >= 0.0f) goto L15;
        return true;
    L15:
        return false;
    }

    private int qam(int r3, float r4, int r5, int r6) {
        if (Math.abs(r6) <= this.bko) goto L10;
        if (Math.abs(r5) <= this.gml) goto L10;
        if (r5 > 0) goto L15;
        r3 = r3 + 1;
    L15:
        if (this.no.size() <= 0) goto L18;
        nf r7 = this.no.get(0);
        ArrayList<nf> r8 = this.no;
        return Math.max(r7.nf, Math.min(r3, r8.get(r8.size() - 1).nf));
    L18:
        return r3;
    L10:
        if (r3 < this.sh) goto L12;
        float r9 = 0.4f;
    L13:
        r3 = r3 + ((int) (r4 + r9));
        goto L15
    L12:
        r9 = 0.6f;
        goto L13
    }

    private void qam(MotionEvent r4) {
        int r3 = r4.getActionIndex();
        if (r4.getPointerId(r3) != this.sn) goto L11;
        if (r3 != 0) goto L6;
        int r5 = 1;
    L7:
        this.fj = r4.getX(r5);
        this.sn = r4.getPointerId(r5);
        VelocityTracker r6 = this.wr;
        if (r6 == null) goto L12;
        r6.clear();
        return;
    L12:
        return;
    L6:
        r5 = 0;
        goto L7
    }

    protected boolean qam(View r12, boolean r13, int r14, int r15, int r16) {
        if ((r12 instanceof ViewGroup) == false) goto L18;
        ViewGroup r3 = (ViewGroup) r12;
        int r4 = r12.getScrollX();
        int r5 = r12.getScrollY();
        int r6 = r3.getChildCount() - 1;
    L5:
        if (r6 < 0) goto L18;
        View r7 = r3.getChildAt(r6);
        int r8 = r15 + r4;
        if (r8 < r7.getLeft()) goto L17;
        if (r8 >= r7.getRight()) goto L17;
        int r9 = r16 + r5;
        if (r9 < r7.getTop()) goto L17;
        if (r9 >= r7.getBottom()) goto L17;
        if (qam(r7, true, r14, r8 - r7.getLeft(), r9 - r7.getTop()) == false) goto L17;
        return true;
    L17:
        r6 = r6 - 1;
    L18:
        if (r13 == true) goto L20;
        return false;
    L20:
        if (r12.canScrollHorizontally(-r14) == false) goto L31;
        return true;
    L31:
        return false;
    }

    public boolean qam(KeyEvent r4) {
        if (r4.getAction() != 0) goto L31;
        int r3 = r4.getKeyCode();
        if (r3 == 21) goto L26;
        if (r3 == 22) goto L20;
        if (r3 == 61) goto L12;
        return false;
    L12:
        if (r4.hasNoModifiers() == false) goto L16;
        return lej(2);
    L16:
        if (r4.hasModifiers(1) == true) goto L18;
        return false;
    L18:
        return lej(1);
    L20:
        if (r4.hasModifiers(2) == false) goto L24;
        return jdl();
    L24:
        return lej(66);
    L26:
        if (r4.hasModifiers(2) == false) goto L30;
        return sh();
    L30:
        return lej(17);
    L31:
        return false;
    }

    private Rect qam(Rect r3, View r4) {
        if (r3 != null) goto L4;
        r3 = new Rect();
    L4:
        if (r4 != null) goto L7;
        r3.set(0, 0, 0, 0);
        return r3;
    L7:
        r3.left = r4.getLeft();
        r3.right = r4.getRight();
        r3.top = r4.getTop();
        r3.bottom = r4.getBottom();
        ViewParent r5 = r4.getParent();
    L9:
        if ((r5 instanceof ViewGroup) == false) goto L12;
        if (r5 == this) goto L12;
        ViewGroup r6 = (ViewGroup) r5;
        r3.left += r6.getLeft();
        r3.right += r6.getRight();
        r3.top += r6.getTop();
        r3.bottom += r6.getBottom();
        r5 = r6.getParent();
    L12:
        return r3;
    }
}
