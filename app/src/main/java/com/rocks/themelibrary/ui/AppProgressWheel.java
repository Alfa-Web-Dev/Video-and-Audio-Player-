package com.rocks.themelibrary.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public class AppProgressWheel extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f76599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f76602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f76603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f76604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f76605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f76606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f76607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f76608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f76609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f76610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f76611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f76612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f76613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f76614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f76615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f76616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f76617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f76618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f76619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f76620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f76621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ProgressCallback f76622x;

    public interface ProgressCallback {
        void a(float r3);
    }

    static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f76623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f76624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f76625c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f76626d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f76627e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f76628f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f76629g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f76630h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f76631i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f76632j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f76633k;

        static {
            CREATOR = new AnonymousClass1();
        }

        /* synthetic */ WheelSavedState(Parcel r3, a r4) {
            this(r3);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeFloat(this.f76623a);
            r3.writeFloat(this.f76624b);
            r3.writeByte(this.f76625c ? 1 : 0);
            r3.writeFloat(this.f76626d);
            r3.writeInt(this.f76627e);
            r3.writeInt(this.f76628f);
            r3.writeInt(this.f76629g);
            r3.writeInt(this.f76630h);
            r3.writeInt(this.f76631i);
            r3.writeByte(this.f76632j ? 1 : 0);
            r3.writeByte(this.f76633k ? 1 : 0);
        }

        WheelSavedState(Parcelable r3) {
            super(r3);
        }

        private WheelSavedState(Parcel r4) {
            super(r4);
            this.f76623a = r4.readFloat();
            this.f76624b = r4.readFloat();
            boolean r3 = false;
            if (r4.readByte() == 0) goto L5;
            boolean r5 = true;
        L6:
            this.f76625c = r5;
            this.f76626d = r4.readFloat();
            this.f76627e = r4.readInt();
            this.f76628f = r4.readInt();
            this.f76629g = r4.readInt();
            this.f76630h = r4.readInt();
            this.f76631i = r4.readInt();
            if (r4.readByte() == 0) goto L9;
            boolean r6 = true;
        L10:
            this.f76632j = r6;
            if (r4.readByte() == 0) goto L13;
            r3 = true;
        L13:
            this.f76633k = r3;
            return;
        L9:
            r6 = false;
            goto L10
        L5:
            r5 = false;
            goto L6
        }
    }

    static {
    }

    public AppProgressWheel(Context r7, AttributeSet r8) {
        super(r7, r8);
        this.f76599a = 28;
        this.f76600b = 4;
        this.f76601c = 4;
        this.f76602d = 16;
        this.f76603e = 270;
        this.f76604f = false;
        this.f76605g = 0.0d;
        this.f76606h = 460.0d;
        this.f76607i = 0.0f;
        this.f76608j = true;
        this.f76609k = 0;
        this.f76610l = 200;
        this.f76611m = -1442840576;
        this.f76612n = ViewCompat.MEASURED_SIZE_MASK;
        this.f76613o = new Paint();
        this.f76614p = new Paint();
        this.f76615q = new RectF();
        this.f76616r = 230.0f;
        this.f76617s = 0;
        this.f76619u = 0.0f;
        this.f76620v = 0.0f;
        this.f76621w = false;
        a(r7.obtainStyledAttributes(r8, R.styleable.NNAcresProgressWheel));
    }

    private void a(TypedArray r5) {
        DisplayMetrics r3 = getContext().getResources().getDisplayMetrics();
        this.f76600b = (int) TypedValue.applyDimension(1, this.f76600b, r3);
        this.f76601c = (int) TypedValue.applyDimension(1, this.f76601c, r3);
        int r4 = (int) TypedValue.applyDimension(1, this.f76599a, r3);
        this.f76599a = r4;
        this.f76599a = (int) r5.getDimension(R.styleable.NNAcresProgressWheel_matProg_circleRadius, r4);
        this.f76604f = r5.getBoolean(R.styleable.NNAcresProgressWheel_matProg_fillRadius, false);
        this.f76600b = (int) r5.getDimension(R.styleable.NNAcresProgressWheel_matProg_barWidth, this.f76600b);
        this.f76601c = (int) r5.getDimension(R.styleable.NNAcresProgressWheel_matProg_rimWidth, this.f76601c);
        this.f76616r = r5.getFloat(R.styleable.NNAcresProgressWheel_matProg_spinSpeed, this.f76616r / 360.0f) * 360.0f;
        this.f76606h = r5.getInt(R.styleable.NNAcresProgressWheel_matProg_barSpinCycleTime, (int) this.f76606h);
        this.f76611m = r5.getColor(R.styleable.NNAcresProgressWheel_matProg_barColor, this.f76611m);
        this.f76612n = r5.getColor(R.styleable.NNAcresProgressWheel_matProg_rimColor, this.f76612n);
        this.f76618t = r5.getBoolean(R.styleable.NNAcresProgressWheel_matProg_linearProgress, false);
        if (r5.getBoolean(R.styleable.NNAcresProgressWheel_matProg_progressIndeterminate, false) == false) goto L5;
        f();
    L5:
        r5.recycle();
    }

    private void b() {
        if (this.f76622x == null) goto L6;
        this.f76622x.a(Math.round((this.f76619u * 100.0f) / 360.0f) / 100.0f);
        return;
    }

    private void c(float r3) {
        ProgressCallback r4 = this.f76622x;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    private void d(int r7, int r8) {
        int r3 = getPaddingTop();
        int r4 = getPaddingBottom();
        int r5 = getPaddingLeft();
        int r6 = getPaddingRight();
        if (this.f76604f == true) goto L6;
        int r9 = (r7 - r5) - r6;
        int r10 = Math.min(Math.min(r9, (r8 - r4) - r3), (this.f76599a * 2) - (this.f76600b * 2));
        int r11 = ((r9 - r10) / 2) + r5;
        int r12 = ((((r8 - r3) - r4) - r10) / 2) + r3;
        int r13 = this.f76600b;
        this.f76615q = new RectF(r11 + r13, r12 + r13, (r11 + r10) - r13, (r12 + r10) - r13);
        return;
    L6:
        int r14 = this.f76600b;
        this.f76615q = new RectF(r5 + r14, r3 + r14, (r7 - r6) - r14, (r8 - r4) - r14);
    }

    private void e() {
        this.f76613o.setColor(this.f76611m);
        this.f76613o.setAntiAlias(true);
        Paint r3 = this.f76613o;
        Paint.Style r4 = Paint.Style.STROKE;
        r3.setStyle(r4);
        this.f76613o.setStrokeWidth(this.f76600b);
        this.f76614p.setColor(this.f76612n);
        this.f76614p.setAntiAlias(true);
        this.f76614p.setStyle(r4);
        this.f76614p.setStrokeWidth(this.f76601c);
    }

    private void h(long r5) {
        long r3 = this.f76609k;
        if (r3 < 200) goto L13;
        double r4 = this.f76605g + r5;
        this.f76605g = r4;
        double r6 = this.f76606h;
        if (r4 <= r6) goto L7;
        this.f76605g = r4 - r6;
        this.f76609k = 0;
        this.f76608j = !this.f76608j;
    L7:
        float r7 = (((float) Math.cos(((this.f76605g / r6) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        if (this.f76608j == false) goto L11;
        this.f76607i = r7 * 254.0f;
        return;
    L11:
        float r8 = (1.0f - r7) * 254.0f;
        this.f76619u += this.f76607i - r8;
        this.f76607i = r8;
        return;
    L13:
        this.f76609k = r3 + r5;
    }

    public void f() {
        this.f76617s = SystemClock.uptimeMillis();
        this.f76621w = true;
        invalidate();
    }

    public void g() {
        this.f76621w = false;
        this.f76619u = 0.0f;
        this.f76620v = 0.0f;
        invalidate();
    }

    public int getBarColor() {
        return this.f76611m;
    }

    public int getBarWidth() {
        return this.f76600b;
    }

    public int getCircleRadius() {
        return this.f76599a;
    }

    public float getProgress() {
        if (this.f76621w == false) goto L7;
        return -1.0f;
    L7:
        return this.f76619u / 360.0f;
    }

    public int getRimColor() {
        return this.f76612n;
    }

    public int getRimWidth() {
        return this.f76601c;
    }

    public float getSpinSpeed() {
        return this.f76616r / 360.0f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r15) {
        super.onDraw(r15);
        r15.drawArc(this.f76615q, 360.0f, 360.0f, false, this.f76614p);
        float r3 = 0.0f;
        boolean r4 = true;
        if (this.f76621w == false) goto L13;
        long r7 = SystemClock.uptimeMillis() - this.f76617s;
        float r16 = (r7 * this.f76616r) / 1000.0f;
        h(r7);
        float r5 = this.f76619u + r16;
        this.f76619u = r5;
        if (r5 <= 360.0f) goto L7;
        this.f76619u = r5 - 360.0f;
        c(-1.0f);
    L7:
        this.f76617s = SystemClock.uptimeMillis();
        float r17 = this.f76619u - 90.0f;
        float r6 = this.f76607i + 16.0f;
        if (isInEditMode() == false) goto L11;
        r6 = 135.0f;
        float r8 = 0.0f;
    L12:
        r15.drawArc(this.f76615q, r8, r6, false, this.f76613o);
    L28:
        if (r4 == false) goto L31;
        invalidate();
        return;
    L31:
        return;
    L11:
        r8 = r17;
        goto L12
    L13:
        float r18 = this.f76619u;
        if (r18 == this.f76620v) goto L16;
        this.f76619u = Math.min(this.f76619u + (((SystemClock.uptimeMillis() - this.f76617s) / 1000.0f) * this.f76616r), this.f76620v);
        this.f76617s = SystemClock.uptimeMillis();
    L18:
        if (r18 == this.f76619u) goto L20;
        b();
    L20:
        float r19 = this.f76619u;
        if (this.f76618t == true) goto L24;
        float r110 = ((float) (1.0d - Math.pow(1.0f - (r19 / 360.0f), 4.0f))) * 360.0f;
        r3 = r110;
        r19 = ((float) (1.0d - Math.pow(1.0f - (this.f76619u / 360.0f), 2.0f))) * 360.0f;
    L24:
        if (isInEditMode() == false) goto L26;
        float r9 = 360.0f;
    L27:
        r15.drawArc(this.f76615q, r3 - 90.0f, r9, false, this.f76613o);
        goto L28
    L26:
        r9 = r19;
        goto L27
    L16:
        r4 = false;
        goto L18
    }

    @Override // android.view.View
    protected void onMeasure(int r7, int r8) {
        super.onMeasure(r7, r8);
        int r3 = (this.f76599a + getPaddingLeft()) + getPaddingRight();
        int r4 = (this.f76599a + getPaddingTop()) + getPaddingBottom();
        int r5 = View.MeasureSpec.getMode(r7);
        int r9 = View.MeasureSpec.getSize(r7);
        int r6 = View.MeasureSpec.getMode(r8);
        int r10 = View.MeasureSpec.getSize(r8);
        if (r5 != 1073741824) goto L5;
        r3 = r9;
    L7:
        if (r6 == 1073741824) goto L12;
        if (r5 == 1073741824) goto L12;
        if (r6 != Integer.MIN_VALUE) goto L13;
        r4 = Math.min(r4, r10);
    L13:
        setMeasuredDimension(r3, r4);
        return;
    L12:
        r4 = r10;
        goto L13
    L5:
        if (r5 != Integer.MIN_VALUE) goto L7;
        r3 = Math.min(r3, r9);
        goto L7
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof WheelSavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        WheelSavedState r4 = (WheelSavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.f76619u = r4.f76623a;
        this.f76620v = r4.f76624b;
        this.f76621w = r4.f76625c;
        this.f76616r = r4.f76626d;
        this.f76600b = r4.f76627e;
        this.f76611m = r4.f76628f;
        this.f76601c = r4.f76629g;
        this.f76612n = r4.f76630h;
        this.f76599a = r4.f76631i;
        this.f76618t = r4.f76632j;
        this.f76604f = r4.f76633k;
        this.f76617s = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState r3 = new WheelSavedState(super.onSaveInstanceState());
        r3.f76623a = this.f76619u;
        r3.f76624b = this.f76620v;
        r3.f76625c = this.f76621w;
        r3.f76626d = this.f76616r;
        r3.f76627e = this.f76600b;
        r3.f76628f = this.f76611m;
        r3.f76629g = this.f76601c;
        r3.f76630h = this.f76612n;
        r3.f76631i = this.f76599a;
        r3.f76632j = this.f76618t;
        r3.f76633k = this.f76604f;
        return r3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        d(r3, r4);
        e();
        invalidate();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        if (r4 != 0) goto L6;
        this.f76617s = SystemClock.uptimeMillis();
        return;
    }

    public void setBarColor(int r3) {
        this.f76611m = r3;
        e();
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setBarWidth(int r3) {
        this.f76600b = r3;
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setCallback(ProgressCallback r3) {
        this.f76622x = r3;
        if (this.f76621w == true) goto L6;
        b();
        return;
    }

    public void setCircleRadius(int r3) {
        this.f76599a = r3;
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setInstantProgress(float r4) {
        if (this.f76621w == false) goto L6;
        this.f76619u = 0.0f;
        this.f76621w = false;
    L6:
        if (r4 <= 1.0f) goto L9;
        r4 = r4 - 1.0f;
    L12:
        if (r4 != this.f76620v) goto L14;
        return;
    L14:
        float r5 = Math.min(r4 * 360.0f, 360.0f);
        this.f76620v = r5;
        this.f76619u = r5;
        this.f76617s = SystemClock.uptimeMillis();
        invalidate();
        return;
    L9:
        if (r4 >= 0.0f) goto L12;
        r4 = 0.0f;
        goto L12
    }

    public void setLinearProgress(boolean r3) {
        this.f76618t = r3;
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setProgress(float r4) {
        if (this.f76621w == false) goto L6;
        this.f76619u = 0.0f;
        this.f76621w = false;
        b();
    L6:
        if (r4 <= 1.0f) goto L9;
        r4 = r4 - 1.0f;
    L11:
        float r3 = this.f76620v;
        if (r4 != r3) goto L15;
        return;
    L15:
        if (this.f76619u != r3) goto L17;
        this.f76617s = SystemClock.uptimeMillis();
    L17:
        this.f76620v = Math.min(r4 * 360.0f, 360.0f);
        invalidate();
        return;
    L9:
        if (r4 >= 0.0f) goto L11;
        r4 = 0.0f;
        goto L11
    }

    public void setRimColor(int r3) {
        this.f76612n = r3;
        e();
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setRimWidth(int r3) {
        this.f76601c = r3;
        if (this.f76621w == true) goto L6;
        invalidate();
        return;
    }

    public void setSpinSpeed(float r3) {
        this.f76616r = r3 * 360.0f;
    }
}
