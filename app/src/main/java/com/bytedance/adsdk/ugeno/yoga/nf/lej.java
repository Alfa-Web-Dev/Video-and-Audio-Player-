package com.bytedance.adsdk.ugeno.yoga.nf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.jdl;
import com.bytedance.adsdk.ugeno.qam.no;
import com.bytedance.adsdk.ugeno.qam.qgq;
import com.bytedance.adsdk.ugeno.yoga.cd;
import com.bytedance.adsdk.ugeno.yoga.dvi;
import com.bytedance.adsdk.ugeno.yoga.mug;
import com.bytedance.adsdk.ugeno.yoga.nih;
import com.bytedance.adsdk.ugeno.yoga.sh;
import com.bytedance.adsdk.ugeno.yoga.wc;
import com.bytedance.adsdk.ugeno.yoga.xi;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends ViewGroup implements com.bytedance.adsdk.ugeno.nf.nf, no {
    private jdl lej;
    private final nih nf;
    private final Map<View, nih> qam;
    private qgq sh;

    public static class nf implements com.bytedance.adsdk.ugeno.yoga.no {
        public nf() {
        }

        @Override // com.bytedance.adsdk.ugeno.yoga.no
        public long qam(nih r3, float r4, com.bytedance.adsdk.ugeno.yoga.qgq r5, float r6, com.bytedance.adsdk.ugeno.yoga.qgq r7) {
            View r8 = (View) r3.nih();
            if (r8 == null) goto L10;
            if ((r8 instanceof lej) == true) goto L10;
            r8.measure(View.MeasureSpec.makeMeasureSpec((int) r4, qam(r5)), View.MeasureSpec.makeMeasureSpec((int) r6, qam(r7)));
            return xi.qam(r8.getMeasuredWidth(), r8.getMeasuredHeight());
        L10:
            return xi.qam(0, 0);
        }

        private int qam(com.bytedance.adsdk.ugeno.yoga.qgq r3) {
            if (r3 != com.bytedance.adsdk.ugeno.yoga.qgq.lej) goto L7;
            return Integer.MIN_VALUE;
        L7:
            if (r3 != com.bytedance.adsdk.ugeno.yoga.qgq.nf) goto L10;
            return 1073741824;
        L10:
            return 0;
        }
    }

    public static class qam extends ViewGroup.LayoutParams {
        private float bb;
        private float cd;
        private float dvi;
        private float jdl;
        private float lej;
        private float mug;
        SparseArray<String> nf;
        private float nih;
        private float no;
        private float oe;
        SparseArray<Float> qam;
        private float qgq;
        private float qi;
        private float qz;
        private float rmk;
        private float sh;
        private float wc;
        private float xi;
        private float xp;

        public qam(ViewGroup.LayoutParams r4) {
            super(r4);
            if ((r4 instanceof qam) == false) goto L6;
            qam r5 = (qam) r4;
            this.qam = r5.qam.clone();
            this.nf = r5.nf.clone();
            return;
        L6:
            this.qam = new SparseArray();
            this.nf = new SparseArray();
            if (r4.width < 0) goto L10;
            this.qam.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
        L10:
            if (r4.height < 0) goto L13;
            this.qam.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            return;
        }

        public void cd(float r3) {
            this.wc = r3;
            this.qam.put(20, Float.valueOf(r3));
        }

        public void dvi(float r3) {
            this.lej = r3;
            this.qam.put(17, Float.valueOf(r3));
        }

        public void jdl(float r3) {
            this.dvi = r3;
            this.qam.put(9, Float.valueOf(r3));
        }

        public void lej(float r3) {
            this.xi = r3;
            this.qam.put(7, Float.valueOf(r3));
        }

        public void mug(float r3) {
            this.jdl = r3;
            this.qam.put(19, Float.valueOf(r3));
        }

        public void nf(float r3) {
            this.qgq = r3;
            this.qam.put(6, Float.valueOf(r3));
        }

        public void nih(float r3) {
            this.rmk = r3;
            this.qam.put(13, Float.valueOf(r3));
        }

        public void no(float r3) {
            this.mug = r3;
            this.qam.put(10, Float.valueOf(r3));
        }

        public void oe(float r3) {
            this.sh = r3;
            this.qam.put(18, Float.valueOf(r3));
        }

        public void qam(float r3) {
            this.no = r3;
            this.qam.put(5, Float.valueOf(r3));
        }

        public void qgq(float r3) {
            this.cd = r3;
            this.qam.put(11, Float.valueOf(r3));
        }

        public void qi(float r3) {
            this.xp = r3;
            this.qam.put(25, Float.valueOf(r3));
        }

        public void rmk(float r3) {
            this.qz = r3;
            this.qam.put(27, Float.valueOf(r3));
        }

        public void sh(float r3) {
            this.nih = r3;
            this.qam.put(8, Float.valueOf(r3));
        }

        public void wc(float r3) {
            this.oe = r3;
            this.qam.put(14, Float.valueOf(r3));
        }

        public void xi(float r3) {
            this.qi = r3;
            this.qam.put(12, Float.valueOf(r3));
        }

        public void xp(float r3) {
            this.bb = r3;
            this.qam.put(28, Float.valueOf(r3));
        }

        public qam(int r5, int r6) {
            super(r5, r6);
            this.qam = new SparseArray();
            this.nf = new SparseArray();
            if (r5 == (-2)) goto L6;
            if (r5 == (-1)) goto L6;
            if (r5 >= 0) goto L6;
        L7:
            if (r6 == (-2)) goto L12;
            if (r6 == (-1)) goto L12;
            if (r6 >= 0) goto L12;
            return;
        L12:
            this.qam.put(16, Float.valueOf(r6));
            return;
        L6:
            this.qam.put(15, Float.valueOf(r5));
            goto L7
        }
    }

    public lej(Context r3) {
        this(r3, null, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        this.nf.qam(null);
        if ((r3 instanceof com.bytedance.adsdk.ugeno.yoga.nf.nf) == true) goto L21;
        super.addView(r3, r4, r5);
        if (this.qam.containsKey(r3) == false) goto L8;
        return;
    L8:
        if ((r3 instanceof lej) == false) goto L11;
        nih r6 = ((lej) r3).getYogaNode();
    L15:
        qam((qam) r3.getLayoutParams(), r6, r3);
        this.qam.put(r3, r6);
        if (r3.getVisibility() != 8) goto L19;
        r3.setTag(151060224, Integer.valueOf(this.nf.qam()));
        return;
    L19:
        nih r7 = this.nf;
        r7.qam(r6, r7.qam());
        return;
    L11:
        if (this.qam.containsKey(r3) == false) goto L13;
        r6 = this.qam.get(r3);
    L14:
        r6.qam(r3);
        r6.qam(new nf());
        goto L15
    L13:
        r6 = dvi.qam();
        goto L14
    L21:
        throw null;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        return r3 instanceof qam;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r3) {
        super.dispatchDraw(r3);
        jdl r4 = this.lej;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new qam(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return new qam(r3);
    }

    public float getBorderRadius() {
        return this.sh.qam();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRipple() {
        return this.sh.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRubIn() {
        return this.sh.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getShine() {
        return this.sh.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getStretch() {
        return this.sh.getStretch();
    }

    public nih getYogaNode() {
        return this.nf;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.nf
    public void lej(View r3, int r4) {
        sh(r3, r4);
    }

    @Override // com.bytedance.adsdk.ugeno.nf.nf
    public void nf(int r3) {
        nih r4 = this.nf;
        if (r4 == null) goto L6;
        nf(r4, r3);
        requestLayout();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.lej;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.lej;
        if (r3 == null) goto L6;
        r3.qgq();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        jdl r4 = this.lej;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        jdl r8 = this.lej;
        if (r8 == null) goto L6;
        r8.wc();
    L6:
        if ((getParent() instanceof lej) == true) goto L8;
        qam(View.MeasureSpec.makeMeasureSpec(r6 - r4, 1073741824), View.MeasureSpec.makeMeasureSpec(r7 - r5, 1073741824));
    L8:
        qam(this.nf, 0.0f, 0.0f);
        jdl r9 = this.lej;
        if (r9 == null) goto L12;
        r9.qam(r4, r5, r6, r7);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        if ((getParent() instanceof lej) == true) goto L5;
        qam(r3, r4);
    L5:
        jdl r5 = this.lej;
        if (r5 == null) goto L8;
        int[] r6 = r5.qam(r3, r4);
        setMeasuredDimension(r6[0], r6[1]);
    L9:
        jdl r7 = this.lej;
        if (r7 == null) goto L13;
        r7.jdl();
        return;
    L13:
        return;
    L8:
        setMeasuredDimension(Math.round(this.nf.qgq()), Math.round(this.nf.xi()));
        goto L9
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        jdl r7 = this.lej;
        if (r7 == null) goto L6;
        r7.nf(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        jdl r4 = this.lej;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public nih qam(View r3) {
        return this.qam.get(r3);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        qam(getChildAt(r4), false);
        r4 = r4 + 1;
        goto L3
    L5:
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        qam(getChildAt(r4), true);
        r4 = r4 + 1;
        goto L3
    L5:
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r3) {
        qam(r3, false);
        super.removeView(r3);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int r3) {
        qam(getChildAt(r3), false);
        super.removeViewAt(r3);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View r3) {
        qam(r3, true);
        super.removeViewInLayout(r3);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int r4, int r5) {
        int r3 = r4;
    L4:
        if (r3 >= (r4 + r5)) goto L6;
        qam(getChildAt(r3), false);
        r3 = r3 + 1;
        goto L4
    L6:
        super.removeViews(r4, r5);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int r4, int r5) {
        int r3 = r4;
    L4:
        if (r3 >= (r4 + r5)) goto L6;
        qam(getChildAt(r3), true);
        r3 = r3 + 1;
        goto L4
    L6:
        super.removeViewsInLayout(r4, r5);
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
        this.sh.qam(r3);
    }

    public void setBorderRadius(float r3) {
        this.sh.qam(r3);
    }

    public void setRipple(float r3) {
        qgq r4 = this.sh;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    public void setRubIn(float r3) {
        qgq r4 = this.sh;
        if (r4 == null) goto L6;
        r4.jdl(r3);
        return;
    }

    public void setShine(float r3) {
        qgq r4 = this.sh;
        if (r4 == null) goto L6;
        r4.lej(r3);
        return;
    }

    public void setStretch(float r3) {
        qgq r4 = this.sh;
        if (r4 == null) goto L6;
        r4.sh(r3);
        return;
    }

    public void sh(View r5, int r6) {
        r5.setVisibility(r6);
        nih r3 = this.qam.get(r5);     // Catch: Throwable -> L20
        Object r4 = r5.getTag(151060224);     // Catch: Throwable -> L20
        if (r6 != 0) goto L15;
        if (r4 != null) goto L7;
        return;
    L7:
        if (this.nf.qam(r3) != (-1)) goto L23;
        int r7 = ((Integer) r4).intValue();     // Catch: Throwable -> L20
        if (r7 >= this.nf.qam()) goto L11;
        this.nf.qam(this.qam.get(r5), r7);     // Catch: Throwable -> L20
    L12:
        qam(this.nf);     // Catch: Throwable -> L20
        return;
    L11:
        this.nf.qam(this.qam.get(r5), this.nf.qam());     // Catch: Throwable -> L20
        goto L12
    L23:
        return;
    L15:
        if (r6 != 8) goto L24;
        int r8 = this.nf.qam(r3);     // Catch: Throwable -> L20
        if (r8 == (-1)) goto L25;
        this.nf.nf(r8);     // Catch: Throwable -> L20
        r5.setTag(151060224, Integer.valueOf(r8));     // Catch: Throwable -> L20
        qam(this.nf);     // Catch: Throwable -> L20
        return;
    L25:
        return;
    L24:
        return;
    }

    public lej(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.sh = new qgq(this);
        nih r6 = dvi.qam();
        this.nf = r6;
        this.qam = new HashMap();
        r6.qam(this);
        r6.qam(new nf());
        qam((qam) generateDefaultLayoutParams(), r6, this);
    }

    @Override // com.bytedance.adsdk.ugeno.nf.nf
    public void qam(int r3) {
        nih r4 = this.nf;
        if (r4 == null) goto L6;
        qam(r4, r3);
        requestLayout();
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.nf
    public void nf(View r3, int r4) {
        if (r3 == null) goto L9;
        nih r5 = qam(r3);
        if (r5 != null) goto L7;
        return;
    L7:
        nf(r5, r4);
        r3.requestLayout();
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.nf
    public void qam(View r3, int r4) {
        if (r3 == null) goto L9;
        nih r5 = qam(r3);
        if (r5 != null) goto L7;
        return;
    L7:
        qam(r5, r4);
        r3.requestLayout();
        return;
    }

    private void nf(nih r3, int r4) {
        if (r4 != (-1)) goto L7;
        r3.no(100.0f);
        return;
    L7:
        if (r4 != (-2)) goto L10;
        r3.jdl();
        return;
    L10:
        r3.wc(r4);
    }

    private void qam(nih r3, int r4) {
        if (r4 != (-1)) goto L7;
        r3.jdl(100.0f);
        return;
    L7:
        if (r4 != (-2)) goto L10;
        r3.sh();
        return;
    L10:
        r3.sh(r4);
    }

    private void qam(nih r3) {
        if (r3.nf() == null) goto L6;
        qam(r3.nf());
        return;
    L6:
        r3.qam(Float.NaN, Float.NaN);
    }

    private void qam(View r5, boolean r6) {
        nih r3 = this.qam.get(r5);     // Catch: Throwable -> L16
        if (r3 == null) goto L21;
        nih r4 = r3.nf();     // Catch: Throwable -> L16
        int r7 = 0;
    L7:
        if (r7 >= r4.qam()) goto L12;
        if (r4.qam(r7).equals(r3) == true) goto L10;
        r7 = r7 + 1;     // Catch: Throwable -> L16
        goto L7
    L10:
        r4.nf(r7);     // Catch: Throwable -> L16
    L12:
        r3.qam(null);     // Catch: Throwable -> L16
        this.qam.remove(r5);     // Catch: Throwable -> L16
        if (r6 == false) goto L22;
        this.nf.qam(Float.NaN, Float.NaN);     // Catch: Throwable -> L16
        return;
    L22:
        return;
    L21:
        return;
    }

    private void qam(nih r7, float r8, float r9) {
        View r3 = (View) r7.nih();
        if (r3 == null) goto L9;
        if (r3 == this) goto L9;
        if (r3.getVisibility() == 8) goto L18;
        int r4 = Math.round(r7.wc() + r8);
        int r5 = Math.round(r7.no() + r9);
        r3.measure(View.MeasureSpec.makeMeasureSpec(Math.round(r7.qgq()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(r7.xi()), 1073741824));
        r3.layout(r4, r5, r3.getMeasuredWidth() + r4, r3.getMeasuredHeight() + r5);
        goto L9
    L18:
        return;
    L9:
        int r6 = r7.qam();
        int r10 = 0;
    L10:
        if (r10 >= r6) goto L23;
        if (equals(r3) == false) goto L15;
        qam(r7.qam(r10), r8, r9);
    L17:
        r10 = r10 + 1;
        goto L10
    L15:
        if ((r3 instanceof lej) == true) goto L17;
        qam(r7.qam(r10), r7.wc() + r8, r7.no() + r9);
        goto L17
    }

    private void qam(int r6, int r7) {
        int r3 = View.MeasureSpec.getSize(r6);
        int r4 = View.MeasureSpec.getSize(r7);
        int r8 = View.MeasureSpec.getMode(r6);
        int r9 = View.MeasureSpec.getMode(r7);
        if (r9 != 1073741824) goto L5;
        this.nf.wc(r4);
    L5:
        if (r8 != 1073741824) goto L8;
        this.nf.sh(r3);
    L8:
        if (r9 != Integer.MIN_VALUE) goto L10;
        this.nf.dvi(r4);
    L10:
        if (r8 != Integer.MIN_VALUE) goto L12;
        this.nf.nih(r3);
    L12:
        this.nf.qam(Float.NaN, Float.NaN);
    }

    protected static void qam(qam r7, nih r8, View r9) {
        if (r9.getResources().getConfiguration().getLayoutDirection() != 1) goto L5;
        r8.qam(com.bytedance.adsdk.ugeno.yoga.lej.nf);
    L5:
        Drawable r10 = r9.getBackground();
        if (r10 == null) goto L10;
        Rect r3 = new Rect();
        if (r10.getPadding(r3) == false) goto L10;
        r8.nf(sh.qam, r3.left);
        r8.nf(sh.nf, r3.top);
        r8.nf(sh.lej, r3.right);
        r8.nf(sh.sh, r3.bottom);
    L10:
        int r11 = 0;
    L12:
        if (r11 >= r7.qam.size()) goto L108;
        int r4 = r7.qam.keyAt(r11);
        float r5 = r7.qam.valueAt(r11).floatValue();
        if (r4 != 4) goto L16;
        r8.lej(com.bytedance.adsdk.ugeno.yoga.qam.qam(Math.round(r5)));
    L107:
        r11 = r11 + 1;
        goto L12
    L16:
        if (r4 != 0) goto L19;
        r8.qam(com.bytedance.adsdk.ugeno.yoga.qam.qam(Math.round(r5)));
        goto L107
    L19:
        if (r4 != 9) goto L22;
        r8.nf(com.bytedance.adsdk.ugeno.yoga.qam.qam(Math.round(r5)));
        goto L107
    L22:
        if (r4 != 25) goto L25;
        r8.oe(r5);
        goto L107
    L25:
        if (r4 == 8) goto L27;
        if (r4 != 1) goto L33;
        r8.qam(com.bytedance.adsdk.ugeno.yoga.jdl.qam(Math.round(r5)));
        goto L107
    L33:
        if (r4 != 6) goto L36;
        r8.qam(r5);
        goto L107
    L36:
        if (r4 != 7) goto L39;
        r8.nf(r5);
        goto L107
    L39:
        if (r4 != 16) goto L48;
        if (r5 != (-1.0f)) goto L44;
        r8.no(100.0f);
        goto L107
    L44:
        if (r5 != (-2.0f)) goto L46;
        r8.jdl();
        goto L107
    L46:
        r8.wc(r5);
        goto L107
    L48:
        if (r4 != 18) goto L51;
        r8.qam(sh.qam, r5);
        goto L107
    L51:
        if (r4 != 3) goto L54;
        r8.qam(wc.qam(Math.round(r5)));
        goto L107
    L54:
        if (r4 != 17) goto L57;
        r8.qam(sh.nf, r5);
        goto L107
    L57:
        if (r4 != 20) goto L60;
        r8.qam(sh.lej, r5);
        goto L107
    L60:
        if (r4 != 19) goto L63;
        r8.qam(sh.sh, r5);
        goto L107
    L63:
        if (r4 != 28) goto L66;
        r8.xi(r5);
        goto L107
    L66:
        if (r4 != 27) goto L69;
        r8.qgq(r5);
        goto L107
    L69:
        if (r4 != 22) goto L72;
        r8.nf(sh.qam, r5);
        goto L107
    L72:
        if (r4 != 21) goto L75;
        r8.nf(sh.nf, r5);
        goto L107
    L75:
        if (r4 != 24) goto L78;
        r8.nf(sh.lej, r5);
        goto L107
    L78:
        if (r4 != 23) goto L81;
        r8.nf(sh.sh, r5);
        goto L107
    L81:
        if (r4 != 11) goto L84;
        r8.lej(sh.qam, r5);
        goto L107
    L84:
        if (r4 != 10) goto L87;
        r8.lej(sh.nf, r5);
        goto L107
    L87:
        if (r4 != 13) goto L90;
        r8.lej(sh.lej, r5);
        goto L107
    L90:
        if (r4 != 12) goto L93;
        r8.lej(sh.sh, r5);
        goto L107
    L93:
        if (r4 != 14) goto L96;
        r8.qam(mug.qam(Math.round(r5)));
        goto L107
    L96:
        if (r4 != 15) goto L105;
        if (r5 != (-1.0f)) goto L101;
        r8.jdl(100.0f);
        goto L107
    L101:
        if (r5 != (-2.0f)) goto L103;
        r8.sh();
        goto L107
    L103:
        r8.sh(r5);
        goto L107
    L105:
        if (r4 != 2) goto L107;
        r8.qam(cd.qam(Math.round(r5)));
        goto L107
    L27:
        if (r5 >= 0.0f) goto L29;
        r8.lej();
        goto L107
    L29:
        r8.lej(r5);
        goto L107
    }

    public void qam(com.bytedance.adsdk.ugeno.nf.lej r3) {
        this.lej = r3;
    }
}
