package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoViewAttacher implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static float E = 3.0f;
    private static float F = 1.75f;
    private static float G = 1.0f;
    private static int H = 200;
    private static int I = 1;
    private float A;
    private boolean B;
    private ImageView.ScaleType C;
    private OnGestureListener D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Interpolator f32111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f32113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f32118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GestureDetector f32119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CustomGestureDetector f32120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Matrix f32121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Matrix f32122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f32123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f32124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float[] f32125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private OnMatrixChangedListener f32126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OnPhotoTapListener f32127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OnOutsidePhotoTapListener f32128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OnViewTapListener f32129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View.OnClickListener f32130t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View.OnLongClickListener f32131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private OnScaleChangedListener f32132v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private OnSingleFlingListener f32133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private OnViewDragListener f32134x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private FlingRunnable f32135y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32136z;

    /* JADX INFO: renamed from: com.github.chrisbanes.photoview.PhotoViewAttacher$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32140a = null;

        static {
            int[] r3 = new int[ImageView.ScaleType.values().length];
            f32140a = r3;
            r3[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f32140a[ImageView.ScaleType.FIT_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f32140a[ImageView.ScaleType.FIT_END.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f32140a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private class AnimatedZoomRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f32141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f32142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f32143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f32144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f32145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ PhotoViewAttacher f32146f;

        public AnimatedZoomRunnable(PhotoViewAttacher r3, float r4, float r5, float r6, float r7) {
            this.f32146f = r3;
            this.f32141a = r6;
            this.f32142b = r7;
            this.f32143c = System.currentTimeMillis();
            this.f32144d = r4;
            this.f32145e = r5;
        }

        private float a() {
            return PhotoViewAttacher.e(this.f32146f).getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f32143c) * 1.0f) / PhotoViewAttacher.s(this.f32146f)));
        }

        @Override // java.lang.Runnable
        public void run() {
            float r3 = a();
            float r4 = this.f32144d;
            float r5 = (r4 + ((this.f32145e - r4) * r3)) / this.f32146f.M();
            PhotoViewAttacher.t(this.f32146f).c(r5, this.f32141a, this.f32142b);
            if (r3 >= 1.0f) goto L6;
            Compat.a(PhotoViewAttacher.d(this.f32146f), this);
            return;
        }
    }

    private class FlingRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OverScroller f32147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f32148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f32149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PhotoViewAttacher f32150d;

        public FlingRunnable(PhotoViewAttacher r3, Context r4) {
            this.f32150d = r3;
            this.f32147a = new OverScroller(r4);
        }

        public void a() {
            this.f32147a.forceFinished(true);
        }

        public void b(int r14, int r15, int r16, int r17) {
            RectF r3 = this.f32150d.D();
            if (r3 == null) goto L20;
            int r4 = Math.round(-r3.left);
            float r18 = r14;
            if (r18 >= r3.width()) goto L8;
            int r8 = Math.round(r3.width() - r18);
            int r7 = 0;
        L9:
            int r5 = Math.round(-r3.top);
            float r19 = r15;
            if (r19 >= r3.height()) goto L12;
            int r10 = Math.round(r3.height() - r19);
            int r9 = 0;
        L13:
            this.f32148b = r4;
            this.f32149c = r5;
            if (r4 != r8) goto L18;
            if (r5 != r10) goto L18;
            return;
        L18:
            this.f32147a.fling(r4, r5, r16, r17, r7, r8, r9, r10, 0, 0);
            return;
        L12:
            r9 = r5;
            r10 = r9;
            goto L13
        L8:
            r7 = r4;
            r8 = r7;
            goto L9
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f32147a.isFinished() == false) goto L6;
            return;
        L6:
            if (this.f32147a.computeScrollOffset() == false) goto L9;
            int r3 = this.f32147a.getCurrX();
            int r4 = this.f32147a.getCurrY();
            PhotoViewAttacher.q(this.f32150d).postTranslate(this.f32148b - r3, this.f32149c - r4);
            PhotoViewAttacher.v(this.f32150d);
            this.f32148b = r3;
            this.f32149c = r4;
            Compat.a(PhotoViewAttacher.d(this.f32150d), this);
            return;
        }
    }

    static {
    }

    public PhotoViewAttacher(ImageView r4) {
        this.f32111a = new AccelerateDecelerateInterpolator();
        this.f32112b = H;
        this.f32113c = G;
        this.f32114d = F;
        this.f32115e = E;
        this.f32116f = true;
        this.f32117g = false;
        this.f32121k = new Matrix();
        this.f32122l = new Matrix();
        this.f32123m = new Matrix();
        this.f32124n = new RectF();
        this.f32125o = new float[9];
        this.f32136z = 2;
        this.B = true;
        this.C = ImageView.ScaleType.FIT_CENTER;
        this.D = new AnonymousClass1(this);
        this.f32118h = r4;
        r4.setOnTouchListener(this);
        r4.addOnLayoutChangeListener(this);
        if (r4.isInEditMode() == false) goto L5;
        return;
    L5:
        this.A = 0.0f;
        this.f32120j = new CustomGestureDetector(r4.getContext(), this.D);
        GestureDetector r3 = new GestureDetector(r4.getContext(), new AnonymousClass2(this));
        this.f32119i = r3;
        r3.setOnDoubleTapListener(new AnonymousClass3(this));
    }

    private void A() {
        FlingRunnable r3 = this.f32135y;
        if (r3 == null) goto L6;
        r3.a();
        this.f32135y = null;
        return;
    }

    private void B() {
        if (C() == false) goto L6;
        R(F());
        return;
    }

    private boolean C() {
        RectF r3 = E(F());
        if (r3 != null) goto L5;
        return false;
    L5:
        float r4 = r3.height();
        float r5 = r3.width();
        float r6 = H(this.f32118h);
        float r9 = 0.0f;
        if (r4 > r6) goto L15;
        int r7 = AnonymousClass4.f32140a[this.C.ordinal()];
        if (r7 == 2) goto L13;
        if (r7 == 3) goto L12;
        r6 = (r6 - r4) / 2.0f;
        float r8 = r3.top;
    L11:
        float r10 = r6 - r8;
    L22:
        float r11 = I(this.f32118h);
        if (r5 > r11) goto L32;
        int r12 = AnonymousClass4.f32140a[this.C.ordinal()];
        if (r12 == 2) goto L30;
        if (r12 == 3) goto L29;
        float r13 = (r11 - r5) / 2.0f;
        float r14 = r3.left;
    L28:
        r9 = r13 - r14;
    L31:
        this.f32136z = 2;
    L39:
        this.f32123m.postTranslate(r9, r10);
        return true;
    L29:
        r13 = r11 - r5;
        r14 = r3.left;
        goto L28
    L30:
        r9 = -r3.left;
        goto L31
    L32:
        float r15 = r3.left;
        if (r15 <= 0.0f) goto L35;
        this.f32136z = 0;
        r9 = -r15;
        goto L39
    L35:
        float r16 = r3.right;
        if (r16 >= r11) goto L38;
        r9 = r11 - r16;
        this.f32136z = 1;
        goto L39
    L38:
        this.f32136z = -1;
        goto L39
    L12:
        r6 = r6 - r4;
        r8 = r3.top;
        goto L11
    L13:
        float r17 = r3.top;
    L14:
        r10 = -r17;
        goto L22
    L15:
        r17 = r3.top;
        if (r17 > 0.0f) goto L14;
        r8 = r3.bottom;
        if (r8 < r6) goto L11;
        r10 = 0.0f;
        goto L22
    }

    private RectF E(Matrix r5) {
        Drawable r3 = this.f32118h.getDrawable();
        if (r3 == null) goto L6;
        this.f32124n.set(0.0f, 0.0f, r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
        r5.mapRect(this.f32124n);
        return this.f32124n;
    L6:
        return null;
    }

    private Matrix F() {
        this.f32122l.set(this.f32121k);
        this.f32122l.postConcat(this.f32123m);
        return this.f32122l;
    }

    private int H(ImageView r3) {
        return (r3.getHeight() - r3.getPaddingTop()) - r3.getPaddingBottom();
    }

    private int I(ImageView r3) {
        return (r3.getWidth() - r3.getPaddingLeft()) - r3.getPaddingRight();
    }

    private float O(Matrix r3, int r4) {
        r3.getValues(this.f32125o);
        return this.f32125o[r4];
    }

    private void P() {
        this.f32123m.reset();
        f0(this.A);
        R(F());
        C();
    }

    private void R(Matrix r3) {
        this.f32118h.setImageMatrix(r3);
        if (this.f32126p == null) goto L8;
        RectF r4 = E(r3);
        if (r4 == null) goto L9;
        this.f32126p.a(r4);
        return;
    L9:
        return;
    }

    static /* bridge */ /* synthetic */ boolean a(PhotoViewAttacher r3) {
        return r3.f32116f;
    }

    static /* bridge */ /* synthetic */ boolean b(PhotoViewAttacher r3) {
        return r3.f32117g;
    }

    static /* bridge */ /* synthetic */ FlingRunnable c(PhotoViewAttacher r3) {
        return r3.f32135y;
    }

    static /* bridge */ /* synthetic */ ImageView d(PhotoViewAttacher r3) {
        return r3.f32118h;
    }

    static /* bridge */ /* synthetic */ Interpolator e(PhotoViewAttacher r3) {
        return r3.f32111a;
    }

    static /* bridge */ /* synthetic */ View.OnLongClickListener f(PhotoViewAttacher r3) {
        return r3.f32131u;
    }

    static /* bridge */ /* synthetic */ float g(PhotoViewAttacher r3) {
        return r3.f32115e;
    }

    static /* bridge */ /* synthetic */ float h(PhotoViewAttacher r3) {
        return r3.f32113c;
    }

    static /* bridge */ /* synthetic */ View.OnClickListener i(PhotoViewAttacher r3) {
        return r3.f32130t;
    }

    static /* bridge */ /* synthetic */ OnViewDragListener j(PhotoViewAttacher r3) {
        return r3.f32134x;
    }

    static /* bridge */ /* synthetic */ OnOutsidePhotoTapListener k(PhotoViewAttacher r3) {
        return r3.f32128r;
    }

    static /* bridge */ /* synthetic */ OnPhotoTapListener l(PhotoViewAttacher r3) {
        return r3.f32127q;
    }

    static /* bridge */ /* synthetic */ OnScaleChangedListener m(PhotoViewAttacher r3) {
        return r3.f32132v;
    }

    static /* bridge */ /* synthetic */ CustomGestureDetector n(PhotoViewAttacher r3) {
        return r3.f32120j;
    }

    static /* bridge */ /* synthetic */ int o(PhotoViewAttacher r3) {
        return r3.f32136z;
    }

    private void o0(Drawable r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        float r3 = I(this.f32118h);
        float r4 = H(this.f32118h);
        int r5 = r9.getIntrinsicWidth();
        int r10 = r9.getIntrinsicHeight();
        this.f32121k.reset();
        float r6 = r5;
        float r7 = r3 / r6;
        float r11 = r10;
        float r8 = r4 / r11;
        ImageView.ScaleType r12 = this.C;
        if (r12 != ImageView.ScaleType.CENTER) goto L8;
        this.f32121k.postTranslate((r3 - r6) / 2.0f, (r4 - r11) / 2.0f);
    L29:
        P();
        return;
    L8:
        if (r12 != ImageView.ScaleType.CENTER_CROP) goto L11;
        float r13 = Math.max(r7, r8);
        this.f32121k.postScale(r13, r13);
        this.f32121k.postTranslate((r3 - (r6 * r13)) / 2.0f, (r4 - (r11 * r13)) / 2.0f);
        goto L29
    L11:
        if (r12 != ImageView.ScaleType.CENTER_INSIDE) goto L13;
        float r14 = Math.min(1.0f, Math.min(r7, r8));
        this.f32121k.postScale(r14, r14);
        this.f32121k.postTranslate((r3 - (r6 * r14)) / 2.0f, (r4 - (r11 * r14)) / 2.0f);
        goto L29
    L13:
        RectF r15 = new RectF(0.0f, 0.0f, r6, r11);
        RectF r16 = new RectF(0.0f, 0.0f, r3, r4);
        if ((((int) this.A) % 180) == 0) goto L16;
        r15 = new RectF(0.0f, 0.0f, r11, r6);
    L16:
        int r17 = AnonymousClass4.f32140a[this.C.ordinal()];
        if (r17 != 1) goto L19;
        this.f32121k.setRectToRect(r15, r16, Matrix.ScaleToFit.CENTER);
        goto L29
    L19:
        if (r17 != 2) goto L21;
        this.f32121k.setRectToRect(r15, r16, Matrix.ScaleToFit.START);
        goto L29
    L21:
        if (r17 != 3) goto L23;
        this.f32121k.setRectToRect(r15, r16, Matrix.ScaleToFit.END);
        goto L29
    L23:
        if (r17 != 4) goto L29;
        this.f32121k.setRectToRect(r15, r16, Matrix.ScaleToFit.FILL);
        goto L29
    }

    static /* bridge */ /* synthetic */ OnSingleFlingListener p(PhotoViewAttacher r3) {
        return r3.f32133w;
    }

    static /* bridge */ /* synthetic */ Matrix q(PhotoViewAttacher r3) {
        return r3.f32123m;
    }

    static /* bridge */ /* synthetic */ OnViewTapListener r(PhotoViewAttacher r3) {
        return r3.f32129s;
    }

    static /* bridge */ /* synthetic */ int s(PhotoViewAttacher r3) {
        return r3.f32112b;
    }

    static /* bridge */ /* synthetic */ OnGestureListener t(PhotoViewAttacher r3) {
        return r3.D;
    }

    static /* bridge */ /* synthetic */ void u(PhotoViewAttacher r3, FlingRunnable r4) {
        r3.f32135y = r4;
    }

    static /* bridge */ /* synthetic */ void v(PhotoViewAttacher r3) {
        r3.B();
    }

    static /* bridge */ /* synthetic */ int w(PhotoViewAttacher r3, ImageView r4) {
        return r3.H(r4);
    }

    static /* bridge */ /* synthetic */ int x(PhotoViewAttacher r3, ImageView r4) {
        return r3.I(r4);
    }

    static /* bridge */ /* synthetic */ float y() {
        return G;
    }

    static /* bridge */ /* synthetic */ int z() {
        return I;
    }

    public RectF D() {
        C();
        return E(F());
    }

    public Matrix G() {
        return this.f32122l;
    }

    public float J() {
        return this.f32115e;
    }

    public float K() {
        return this.f32114d;
    }

    public float L() {
        return this.f32113c;
    }

    public float M() {
        return (float) Math.sqrt(((float) Math.pow(O(this.f32123m, 0), 2.0d)) + ((float) Math.pow(O(this.f32123m, 3), 2.0d)));
    }

    public ImageView.ScaleType N() {
        return this.C;
    }

    public void Q(boolean r3) {
        this.f32116f = r3;
    }

    public void S(float r3) {
        Util.a(this.f32113c, this.f32114d, r3);
        this.f32115e = r3;
    }

    public void T(float r3) {
        Util.a(this.f32113c, r3, this.f32115e);
        this.f32114d = r3;
    }

    public void U(float r3) {
        Util.a(r3, this.f32114d, this.f32115e);
        this.f32113c = r3;
    }

    public void V(View.OnClickListener r3) {
        this.f32130t = r3;
    }

    public void W(GestureDetector.OnDoubleTapListener r3) {
        this.f32119i.setOnDoubleTapListener(r3);
    }

    public void X(View.OnLongClickListener r3) {
        this.f32131u = r3;
    }

    public void Y(OnMatrixChangedListener r3) {
        this.f32126p = r3;
    }

    public void Z(OnOutsidePhotoTapListener r3) {
        this.f32128r = r3;
    }

    public void a0(OnPhotoTapListener r3) {
        this.f32127q = r3;
    }

    public void b0(OnScaleChangedListener r3) {
        this.f32132v = r3;
    }

    public void c0(OnSingleFlingListener r3) {
        this.f32133w = r3;
    }

    public void d0(OnViewDragListener r3) {
        this.f32134x = r3;
    }

    public void e0(OnViewTapListener r3) {
        this.f32129s = r3;
    }

    public void f0(float r3) {
        this.f32123m.postRotate(r3 % 360.0f);
        B();
    }

    public void g0(float r3) {
        this.f32123m.setRotate(r3 % 360.0f);
        B();
    }

    public void h0(float r3) {
        j0(r3, false);
    }

    public void i0(float r7, float r8, float r9, boolean r10) {
        if (r7 < this.f32113c) goto L12;
        if (r7 > this.f32115e) goto L12;
        if (r10 == false) goto L9;
        this.f32118h.post(new AnimatedZoomRunnable(this, M(), r7, r8, r9));
        return;
    L9:
        this.f32123m.setScale(r7, r7, r8, r9);
        B();
        return;
    L12:
        throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
    }

    public void j0(float r3, boolean r4) {
        i0(r3, this.f32118h.getRight() / 2, this.f32118h.getBottom() / 2, r4);
    }

    public void k0(ImageView.ScaleType r3) {
        if (Util.d(r3) == true) goto L5;
        return;
    L5:
        if (r3 == this.C) goto L9;
        this.C = r3;
        n0();
        return;
    }

    public void l0(int r3) {
        this.f32112b = r3;
    }

    public void m0(boolean r3) {
        this.B = r3;
        n0();
    }

    public void n0() {
        if (this.B == false) goto L6;
        o0(this.f32118h.getDrawable());
        return;
    L6:
        P();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        if (r4 != r8) goto L8;
        if (r5 != r9) goto L8;
        if (r6 != r10) goto L8;
        if (r7 != r11) goto L8;
        return;
    L8:
        o0(this.f32118h.getDrawable());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r9, MotionEvent r10) {
        boolean r6 = false;
        if (this.B == true) goto L5;
    L51:
        return false;
    L5:
        if (Util.c((ImageView) r9) == false) goto L51;
        int r3 = r10.getAction();
        if (r3 == 0) goto L23;
        if (r3 == 1) goto L13;
        if (r3 == 3) goto L13;
    L27:
        boolean r4 = false;
    L28:
        CustomGestureDetector r5 = this.f32120j;
        if (r5 == null) goto L45;
        boolean r7 = r5.e();
        boolean r8 = this.f32120j.d();
        boolean r11 = this.f32120j.f(r10);
        if (r7 == false) goto L33;
    L35:
        boolean r12 = false;
    L36:
        if (r8 == false) goto L38;
    L40:
        boolean r13 = false;
    L41:
        if (r12 == false) goto L44;
        if (r13 == false) goto L44;
        r6 = true;
    L44:
        this.f32117g = r6;
        r4 = r11;
        goto L45
    L38:
        if (this.f32120j.d() == true) goto L40;
        r13 = true;
        goto L41
    L33:
        if (this.f32120j.e() == true) goto L35;
        r12 = true;
    L45:
        GestureDetector r14 = this.f32119i;
        if (r14 != null) goto L48;
    L50:
        return r4;
    L48:
        if (r14.onTouchEvent(r10) == false) goto L50;
        return true;
    L13:
        if (M() >= this.f32113c) goto L18;
        RectF r15 = D();
        if (r15 == null) goto L27;
        r9.post(new AnimatedZoomRunnable(this, M(), this.f32113c, r15.centerX(), r15.centerY()));
    L22:
        r4 = true;
        goto L28
    L18:
        if (M() <= this.f32115e) goto L27;
        RectF r16 = D();
        if (r16 == null) goto L27;
        r9.post(new AnimatedZoomRunnable(this, M(), this.f32115e, r16.centerX(), r16.centerY()));
        goto L22
    L23:
        ViewParent r17 = r9.getParent();
        if (r17 == null) goto L26;
        r17.requestDisallowInterceptTouchEvent(true);
    L26:
        A();
        goto L27
    }
}
