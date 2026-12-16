package com.sdsmdg.harjot.crollerTest;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.sdsmdg.harjot.croller.R;
import com.sdsmdg.harjot.crollerTest.utilities.Utils;

/* JADX INFO: loaded from: classes6.dex */
public class Croller extends View {
    private float A;
    private int B;
    private int C;
    private float D;
    private String E;
    private String F;
    private int G;
    private float H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private boolean N;
    private boolean O;
    private boolean P;
    RectF Q;
    private onProgressChangedListener R;
    private OnCrollerChangeListener S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f78518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f78519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f78520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f78521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f78522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f78523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f78524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f78525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f78526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f78527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f78528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f78529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f78530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f78532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f78533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f78534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f78535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f78536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f78537t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f78538u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f78539v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f78540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f78541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f78542y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f78543z;

    public interface onProgressChangedListener {
        void a(int r3);
    }

    public Croller(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.f78524g = 0.0f;
        this.f78525h = 3.0f;
        this.f78526i = 0.0f;
        this.f78527j = false;
        this.f78528k = Color.parseColor("#222222");
        this.f78529l = Color.parseColor("#000000");
        this.f78530m = Color.parseColor("#FFA036");
        this.f78531n = Color.parseColor("#FFA036");
        this.f78532o = Color.parseColor("#111111");
        this.f78533p = Color.parseColor("#82222222");
        this.f78534q = Color.parseColor("#82000000");
        this.f78535r = Color.parseColor("#82FFA036");
        this.f78536s = Color.parseColor("#82FFA036");
        this.f78537t = Color.parseColor("#82111111");
        this.f78538u = -1.0f;
        this.f78539v = -1.0f;
        this.f78540w = 25.0f;
        this.f78541x = 10.0f;
        this.f78542y = -1.0f;
        this.f78543z = -1.0f;
        this.A = -1.0f;
        this.B = 25;
        this.C = 1;
        this.D = 7.0f;
        this.E = "Label";
        this.G = 0;
        this.H = 14.0f;
        this.I = -1;
        this.J = ViewCompat.MEASURED_STATE_MASK;
        this.K = 30;
        this.L = 0;
        this.M = -1;
        this.N = true;
        this.O = false;
        this.P = false;
        d(r5, r6);
        c();
    }

    static /* bridge */ /* synthetic */ Paint a(Croller r3) {
        return r3.f78520c;
    }

    private void b() {
        new AnonymousClass1(this).execute();
    }

    private void c() {
        Paint r3 = new Paint();
        this.f78520c = r3;
        r3.setAntiAlias(true);
        Paint r4 = this.f78520c;
        Paint.Style r5 = Paint.Style.FILL;
        r4.setStyle(r5);
        this.f78520c.setFakeBoldText(true);
        this.f78520c.setTextAlign(Paint.Align.CENTER);
        this.f78520c.setTextSize(this.H);
        b();
        Paint r6 = new Paint();
        this.f78521d = r6;
        r6.setAntiAlias(true);
        this.f78521d.setStrokeWidth(this.f78541x);
        this.f78521d.setStyle(r5);
        Paint r7 = new Paint();
        this.f78522e = r7;
        r7.setAntiAlias(true);
        this.f78522e.setStrokeWidth(this.f78540w);
        this.f78522e.setStyle(r5);
        Paint r8 = new Paint();
        this.f78523f = r8;
        r8.setAntiAlias(true);
        this.f78523f.setStrokeWidth(this.D);
        if (this.N == false) goto L5;
        this.f78522e.setColor(this.f78531n);
        this.f78521d.setColor(this.f78532o);
        this.f78523f.setColor(this.f78530m);
        this.f78520c.setColor(this.I);
    L6:
        this.Q = new RectF();
        return;
    L5:
        this.f78522e.setColor(this.f78536s);
        this.f78521d.setColor(this.f78537t);
        this.f78523f.setColor(this.f78535r);
        this.f78520c.setColor(this.J);
        goto L6
    }

    private void d(Context r5, AttributeSet r6) {
        TypedArray r7 = r5.obtainStyledAttributes(r6, R.styleable.Croller);
        setEnabled(r7.getBoolean(R.styleable.Croller_enabled, true));
        setProgress(r7.getInt(R.styleable.Croller_start_progress, 1));
        setLabel(r7.getString(R.styleable.Croller_label));
        setBackCircleColor(r7.getColor(R.styleable.Croller_back_circle_color, this.f78528k));
        setMainCircleColor(r7.getColor(R.styleable.Croller_main_circle_color, this.f78529l));
        setIndicatorColor(r7.getColor(R.styleable.Croller_indicator_color, this.f78530m));
        setProgressPrimaryColor(r7.getColor(R.styleable.Croller_progress_primary_color, this.f78531n));
        setProgressSecondaryColor(r7.getColor(R.styleable.Croller_progress_secondary_color, this.f78532o));
        setBackCircleDisabledColor(r7.getColor(R.styleable.Croller_back_circle_disable_color, this.f78533p));
        setMainCircleDisabledColor(r7.getColor(R.styleable.Croller_main_circle_disable_color, this.f78534q));
        setIndicatorDisabledColor(r7.getColor(R.styleable.Croller_indicator_disable_color, this.f78535r));
        setProgressPrimaryDisabledColor(r7.getColor(R.styleable.Croller_progress_primary_disable_color, this.f78536s));
        setProgressSecondaryDisabledColor(r7.getColor(R.styleable.Croller_progress_secondary_disable_color, this.f78537t));
        setLabelSize(r7.getDimension(R.styleable.Croller_label_size, (int) TypedValue.applyDimension(1, this.H, getResources().getDisplayMetrics())));
        setLabelColor(r7.getColor(R.styleable.Croller_label_color, this.I));
        setlabelDisabledColor(r7.getColor(R.styleable.Croller_label_disabled_color, this.J));
        setLabelFont(r7.getString(R.styleable.Croller_label_font));
        setLabelStyle(r7.getInt(R.styleable.Croller_label_style, 0));
        setIndicatorWidth(r7.getFloat(R.styleable.Croller_indicator_width, 7.0f));
        setIsContinuous(r7.getBoolean(R.styleable.Croller_is_continuous, false));
        setProgressPrimaryCircleSize(r7.getFloat(R.styleable.Croller_progress_primary_circle_size, -1.0f));
        setProgressSecondaryCircleSize(r7.getFloat(R.styleable.Croller_progress_secondary_circle_size, -1.0f));
        setProgressPrimaryStrokeWidth(r7.getFloat(R.styleable.Croller_progress_primary_stroke_width, 25.0f));
        setProgressSecondaryStrokeWidth(r7.getFloat(R.styleable.Croller_progress_secondary_stroke_width, 10.0f));
        setSweepAngle(r7.getInt(R.styleable.Croller_sweep_angle, -1));
        setStartOffset(r7.getInt(R.styleable.Croller_start_offset, 30));
        setMax(r7.getInt(R.styleable.Croller_max, 25));
        setMin(r7.getInt(R.styleable.Croller_min, 1));
        this.f78525h = this.C + 2;
        setBackCircleRadius(r7.getFloat(R.styleable.Croller_back_circle_radius, -1.0f));
        setProgressRadius(r7.getFloat(R.styleable.Croller_progress_radius, -1.0f));
        setAntiClockwise(r7.getBoolean(R.styleable.Croller_anticlockwise, false));
        r7.recycle();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent r3) {
        if (getParent() == null) goto L8;
        if (r3.getAction() != 0) goto L8;
        getParent().requestDisallowInterceptTouchEvent(true);
    L8:
        return super.dispatchTouchEvent(r3);
    }

    public int getBackCircleColor() {
        return this.f78528k;
    }

    public int getBackCircleDisabledColor() {
        return this.f78533p;
    }

    public float getBackCircleRadius() {
        return this.f78543z;
    }

    public int getIndicatorColor() {
        return this.f78530m;
    }

    public int getIndicatorDisabledColor() {
        return this.f78535r;
    }

    public float getIndicatorWidth() {
        return this.D;
    }

    public String getLabel() {
        return this.E;
    }

    public int getLabelColor() {
        return this.I;
    }

    public String getLabelFont() {
        return this.F;
    }

    public float getLabelSize() {
        return this.H;
    }

    public int getLabelStyle() {
        return this.G;
    }

    public int getMainCircleColor() {
        return this.f78529l;
    }

    public int getMainCircleDisabledColor() {
        return this.f78534q;
    }

    public float getMainCircleRadius() {
        return this.f78542y;
    }

    public int getMax() {
        return this.B;
    }

    public int getMin() {
        return this.C;
    }

    public int getProgress() {
        return (int) (this.f78525h - 2.0f);
    }

    public float getProgressPrimaryCircleSize() {
        return this.f78538u;
    }

    public int getProgressPrimaryColor() {
        return this.f78531n;
    }

    public int getProgressPrimaryDisabledColor() {
        return this.f78536s;
    }

    public float getProgressPrimaryStrokeWidth() {
        return this.f78540w;
    }

    public float getProgressRadius() {
        return this.A;
    }

    public float getProgressSecondaryCircleSize() {
        return this.f78539v;
    }

    public int getProgressSecondaryColor() {
        return this.f78532o;
    }

    public int getProgressSecondaryDisabledColor() {
        return this.f78537t;
    }

    public float getProgressSecondaryStrokeWidth() {
        return this.f78541x;
    }

    public int getStartOffset() {
        return this.K;
    }

    public int getSweepAngle() {
        return this.M;
    }

    public int getlabelDisabledColor() {
        return this.J;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.N;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r27) {
        super.onDraw(r27);
        onProgressChangedListener r3 = this.R;
        if (r3 == null) goto L5;
        r3.a((int) (this.f78525h - 2.0f));
    L5:
        OnCrollerChangeListener r4 = this.S;
        if (r4 == null) goto L9;
        r4.c(this, (int) (this.f78525h - 2.0f));
    L9:
        if (this.N == false) goto L11;
        this.f78522e.setColor(this.f78531n);
        this.f78521d.setColor(this.f78532o);
        this.f78523f.setColor(this.f78530m);
        this.f78520c.setColor(this.I);
    L13:
        if (this.f78527j == true) goto L61;
        this.L = this.K - 15;
        this.f78523f.setStrokeWidth(this.D);
        this.f78520c.setTextSize(this.H);
        int r5 = (int) (Math.min(this.f78518a, this.f78519b) * 0.90625f);
        if (this.M != (-1)) goto L18;
        this.M = 360 - (this.L * 2);
    L18:
        if (this.f78542y != (-1.0f)) goto L21;
        this.f78542y = r5 * 0.73333335f;
    L21:
        if (this.f78543z != (-1.0f)) goto L24;
        this.f78543z = r5 * 0.8666667f;
    L24:
        if (this.A != (-1.0f)) goto L26;
        this.A = r5;
    L26:
        float r6 = Math.max(3.0f, this.f78525h);
        float r7 = Math.min(this.f78525h, this.B + 2);
        int r8 = (int) r6;
    L27:
        int r9 = this.B;
        if (r8 >= (r9 + 3)) goto L37;
        float r10 = (this.L / 360.0f) + (((this.M / 360.0f) * r8) / (r9 + 5));
        if (this.O == false) goto L32;
        r10 = 1.0f - r10;
    L32:
        double r11 = (1.0d - ((double) r10)) * 6.283185307179586d;
        float r12 = this.f78518a + ((float) (((double) this.A) * Math.sin(r11)));
        float r13 = this.f78519b + ((float) (((double) this.A) * Math.cos(r11)));
        float r14 = this.f78539v;
        if (r14 != (-1.0f)) goto L35;
        r27.drawCircle(r12, r13, ((r5 / 30.0f) * (20.0f / this.B)) * (this.M / 270.0f), this.f78521d);
    L36:
        r8 = r8 + 1;
        goto L27
    L35:
        r27.drawCircle(r12, r13, r14, this.f78521d);
        goto L36
    L37:
        int r15 = 3;
    L38:
        float r16 = r15;
        if (r16 > r7) goto L48;
        float r17 = (this.L / 360.0f) + (((this.M / 360.0f) * r16) / (this.B + 5));
        if (this.O == false) goto L43;
        r17 = 1.0f - r17;
    L43:
        double r18 = (1.0d - ((double) r17)) * 6.283185307179586d;
        float r19 = this.f78518a + ((float) (((double) this.A) * Math.sin(r18)));
        float r20 = this.f78519b + ((float) (((double) this.A) * Math.cos(r18)));
        float r21 = this.f78538u;
        if (r21 != (-1.0f)) goto L46;
        r27.drawCircle(r19, r20, ((this.A / 15.0f) * (20.0f / this.B)) * (this.M / 270.0f), this.f78522e);
    L47:
        r15 = r15 + 1;
        goto L38
    L46:
        r27.drawCircle(r19, r20, r21, this.f78522e);
        goto L47
    L48:
        float r22 = (this.L / 360.0f) + (((this.M / 360.0f) * this.f78525h) / (this.B + 5));
        if (this.O == false) goto L51;
        r22 = 1.0f - r22;
    L51:
        float r23 = r5;
        double r24 = r23 * 0.4f;
        double r110 = (1.0d - ((double) r22)) * 6.283185307179586d;
        float r25 = this.f78518a + ((float) (Math.sin(r110) * r24));
        float r26 = this.f78519b + ((float) (r24 * Math.cos(r110)));
        double r28 = r23 * 0.6f;
        float r29 = this.f78518a + ((float) (Math.sin(r110) * r28));
        float r30 = this.f78519b + ((float) (r28 * Math.cos(r110)));
        if (this.N == false) goto L54;
        this.f78521d.setColor(this.f78528k);
    L55:
        r27.drawCircle(this.f78518a, this.f78519b, this.f78543z, this.f78521d);
        if (this.N == false) goto L58;
        this.f78521d.setColor(this.f78529l);
    L59:
        r27.drawCircle(this.f78518a, this.f78519b, this.f78542y, this.f78521d);
        r27.drawText(this.E, this.f78518a, (this.f78519b + ((float) (((double) r5) * 1.1d))) - this.f78520c.getFontMetrics().descent, this.f78520c);
        r27.drawLine(r25, r26, r29, r30, this.f78523f);
        return;
    L58:
        this.f78521d.setColor(this.f78534q);
        goto L59
    L54:
        this.f78521d.setColor(this.f78533p);
        goto L55
    L61:
        int r31 = (int) (Math.min(this.f78518a, this.f78519b) * 0.90625f);
        if (this.M != (-1)) goto L65;
        this.M = 360 - (this.K * 2);
    L65:
        if (this.f78542y != (-1.0f)) goto L68;
        this.f78542y = r31 * 0.73333335f;
    L68:
        if (this.f78543z != (-1.0f)) goto L71;
        this.f78543z = r31 * 0.8666667f;
    L71:
        if (this.A != (-1.0f)) goto L73;
        this.A = r31;
    L73:
        this.f78521d.setStrokeWidth(this.f78541x);
        Paint r32 = this.f78521d;
        Paint.Style r33 = Paint.Style.STROKE;
        r32.setStyle(r33);
        this.f78522e.setStrokeWidth(this.f78540w);
        this.f78522e.setStyle(r33);
        this.f78523f.setStrokeWidth(this.D);
        this.f78520c.setTextSize(this.H);
        float r111 = Math.min(this.f78525h, this.B + 2);
        RectF r34 = this.Q;
        float r35 = this.f78518a;
        float r36 = this.A;
        float r37 = this.f78519b;
        r34.set(r35 - r36, r37 - r36, r35 + r36, r37 + r36);
        r27.drawArc(this.Q, this.K + 90.0f, this.M, false, this.f78521d);
        if (this.O == false) goto L76;
        Canvas r38 = r27;
        r38.drawArc(this.Q, 90.0f - this.K, ((r111 - 2.0f) * (this.M / this.B)) * (-1.0f), false, this.f78522e);
    L77:
        float r39 = (this.K / 360.0f) + ((this.M / 360.0f) * ((this.f78525h - 2.0f) / this.B));
        if (this.O == false) goto L80;
        r39 = 1.0f - r39;
    L80:
        float r40 = r31;
        double r41 = r40 * 0.4f;
        double r112 = (1.0d - ((double) r39)) * 6.283185307179586d;
        float r42 = ((float) (Math.sin(r112) * r41)) + this.f78518a;
        float r43 = this.f78519b + ((float) (r41 * Math.cos(r112)));
        double r44 = r40 * 0.6f;
        float r45 = ((float) (Math.sin(r112) * r44)) + this.f78518a;
        float r46 = this.f78519b + ((float) (r44 * Math.cos(r112)));
        this.f78521d.setStyle(Paint.Style.FILL);
        if (this.N == false) goto L83;
        this.f78521d.setColor(this.f78528k);
    L84:
        r38.drawCircle(this.f78518a, this.f78519b, this.f78543z, this.f78521d);
        if (this.N == false) goto L87;
        this.f78521d.setColor(this.f78529l);
    L88:
        r38.drawCircle(this.f78518a, this.f78519b, this.f78542y, this.f78521d);
        r38.drawText(this.E, this.f78518a, (this.f78519b + ((float) (((double) r31) * 1.1d))) - this.f78520c.getFontMetrics().descent, this.f78520c);
        r38.drawLine(r42, r43, r45, r46, this.f78523f);
        return;
    L87:
        this.f78521d.setColor(this.f78534q);
        goto L88
    L83:
        this.f78521d.setColor(this.f78533p);
        goto L84
    L76:
        r38 = r27;
        r38.drawArc(this.Q, this.K + 90.0f, (r111 - 2.0f) * (this.M / this.B), false, this.f78522e);
        goto L77
    L11:
        this.f78522e.setColor(this.f78536s);
        this.f78521d.setColor(this.f78537t);
        this.f78523f.setColor(this.f78535r);
        this.f78520c.setColor(this.J);
        goto L13
    }

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        this.f78518a = getWidth() / 2;
        this.f78519b = getHeight() / 2;
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
        super.onMeasure(r8, r9);
        int r3 = (int) Utils.a(160.0f, getContext());
        int r4 = (int) Utils.a(160.0f, getContext());
        int r5 = View.MeasureSpec.getMode(r8);
        int r10 = View.MeasureSpec.getSize(r8);
        int r6 = View.MeasureSpec.getMode(r9);
        int r11 = View.MeasureSpec.getSize(r9);
        if (r5 != 1073741824) goto L5;
        int r7 = r10;
    L8:
        if (r6 != 1073741824) goto L10;
        r10 = r11;
    L12:
        if (r5 != 0) goto L15;
        if (r6 != 0) goto L15;
    L16:
        setMeasuredDimension(r3, r4);
        return;
    L15:
        r4 = r10;
        r3 = r7;
        goto L16
    L10:
        if (r6 != Integer.MIN_VALUE) goto L12;
        r10 = Math.min(r4, r11);
        goto L12
    L5:
        if (r5 != Integer.MIN_VALUE) goto L7;
        r7 = Math.min(r3, r10);
        goto L8
    L7:
        r7 = r11;
        goto L8
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r14) {
        if (this.N == true) goto L6;
        return false;
    L6:
        if (Utils.b(r14.getX(), r14.getY(), this.f78518a, this.f78519b) <= Math.max(this.f78542y, Math.max(this.f78543z, this.A))) goto L15;
        if (this.P == false) goto L13;
        OnCrollerChangeListener r3 = this.S;
        if (r3 == null) goto L13;
        r3.a(this);
        this.P = false;
    L13:
        return super.onTouchEvent(r14);
    L15:
        if (r14.getAction() != 0) goto L24;
        float r15 = ((float) ((Math.atan2(r14.getY() - this.f78519b, r14.getX() - this.f78518a) * 180.0d) / 3.141592653589793d)) - 90.0f;
        this.f78526i = r15;
        if (r15 >= 0.0f) goto L19;
        this.f78526i = r15 + 360.0f;
    L19:
        this.f78526i = (float) Math.floor((this.f78526i / 360.0f) * (this.B + 5));
        OnCrollerChangeListener r16 = this.S;
        if (r16 == null) goto L22;
        r16.b(this);
        this.P = true;
    L22:
        return true;
    L24:
        if (r14.getAction() != 2) goto L65;
        float r17 = ((float) ((Math.atan2(r14.getY() - this.f78519b, r14.getX() - this.f78518a) * 180.0d) / 3.141592653589793d)) - 90.0f;
        this.f78524g = r17;
        if (r17 >= 0.0f) goto L28;
        this.f78524g = r17 + 360.0f;
    L28:
        float r18 = (float) Math.floor((this.f78524g / 360.0f) * (this.B + 5));
        this.f78524g = r18;
        int r4 = this.B;
        if ((r18 / (r4 + 4)) > 0.75f) goto L31;
    L40:
        float r5 = this.f78526i;
        if ((r5 / (r4 + 4)) <= 0.75f) goto L53;
        if (((r18 - 0.0f) / (r4 + 4)) >= 0.25f) goto L53;
        if (this.O == false) goto L49;
        float r6 = this.f78525h - 1.0f;
        this.f78525h = r6;
        int r7 = this.C;
        if (r6 >= (r7 + 2)) goto L62;
        this.f78525h = r7 + 2;
    L62:
        this.f78526i = r18;
        invalidate();
        return true;
    L49:
        float r8 = this.f78525h + 1.0f;
        this.f78525h = r8;
        if (r8 <= (r4 + 2)) goto L62;
        this.f78525h = r4 + 2;
    L53:
        if (this.O == false) goto L55;
        this.f78525h -= r18 - r5;
    L57:
        if (this.f78525h <= (r4 + 2)) goto L59;
        this.f78525h = r4 + 2;
    L59:
        float r9 = this.f78525h;
        int r10 = this.C;
        if (r9 >= (r10 + 2)) goto L62;
        this.f78525h = r10 + 2;
        goto L62
    L55:
        this.f78525h += r18 - r5;
        goto L57
    L31:
        if (((this.f78526i - 0.0f) / (r4 + 4)) >= 0.25f) goto L40;
        if (this.O == false) goto L37;
        float r11 = this.f78525h + 1.0f;
        this.f78525h = r11;
        if (r11 <= (r4 + 2)) goto L62;
        this.f78525h = r4 + 2;
        goto L62
    L37:
        float r12 = this.f78525h - 1.0f;
        this.f78525h = r12;
        int r13 = this.C;
        if (r12 >= (r13 + 2)) goto L62;
        this.f78525h = r13 + 2;
        goto L62
    L65:
        if (r14.getAction() != 1) goto L71;
        OnCrollerChangeListener r19 = this.S;
        if (r19 == null) goto L69;
        r19.a(this);
        this.P = false;
    L69:
        return true;
    L71:
        return super.onTouchEvent(r14);
    }

    public void setAntiClockwise(boolean r3) {
        this.O = r3;
        invalidate();
    }

    public void setBackCircleColor(int r3) {
        this.f78528k = r3;
        invalidate();
    }

    public void setBackCircleDisabledColor(int r3) {
        this.f78533p = r3;
        invalidate();
    }

    public void setBackCircleRadius(float r3) {
        this.f78543z = r3;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
        this.N = r3;
        invalidate();
    }

    public void setIndicatorColor(int r3) {
        this.f78530m = r3;
        invalidate();
    }

    public void setIndicatorDisabledColor(int r3) {
        this.f78535r = r3;
        invalidate();
    }

    public void setIndicatorWidth(float r3) {
        this.D = r3;
        invalidate();
    }

    public void setIsContinuous(boolean r3) {
        this.f78527j = r3;
        invalidate();
    }

    public void setLabel(String r3) {
        this.E = r3;
        invalidate();
    }

    public void setLabelColor(int r3) {
        this.I = r3;
        invalidate();
    }

    public void setLabelFont(String r3) {
        this.F = r3;
        if (this.f78520c == null) goto L5;
        b();
    L5:
        invalidate();
    }

    public void setLabelSize(float r3) {
        this.H = r3;
        invalidate();
    }

    public void setLabelStyle(int r3) {
        this.G = r3;
        invalidate();
    }

    public void setMainCircleColor(int r3) {
        this.f78529l = r3;
        invalidate();
    }

    public void setMainCircleDisabledColor(int r3) {
        this.f78534q = r3;
        invalidate();
    }

    public void setMainCircleRadius(float r3) {
        this.f78542y = r3;
        invalidate();
    }

    public void setMax(int r3) {
        int r4 = this.C;
        if (r3 >= r4) goto L5;
        this.B = r4;
    L6:
        invalidate();
        return;
    L5:
        this.B = r3;
        goto L6
    }

    public void setMin(int r3) {
        if (r3 >= 0) goto L4;
        this.C = 0;
    L8:
        invalidate();
        return;
    L4:
        int r4 = this.B;
        if (r3 <= r4) goto L7;
        this.C = r4;
        goto L8
    L7:
        this.C = r3;
        goto L8
    }

    public void setOnCrollerChangeListener(OnCrollerChangeListener r3) {
        this.S = r3;
    }

    public void setProgress(int r3) {
        this.f78525h = r3 + 2;
        invalidate();
    }

    public void setProgressPrimaryCircleSize(float r3) {
        this.f78538u = r3;
        invalidate();
    }

    public void setProgressPrimaryColor(int r3) {
        this.f78531n = r3;
        invalidate();
    }

    public void setProgressPrimaryDisabledColor(int r3) {
        this.f78536s = r3;
        invalidate();
    }

    public void setProgressPrimaryStrokeWidth(float r3) {
        this.f78540w = r3;
        invalidate();
    }

    public void setProgressRadius(float r3) {
        this.A = r3;
        invalidate();
    }

    public void setProgressSecondaryCircleSize(float r3) {
        this.f78539v = r3;
        invalidate();
    }

    public void setProgressSecondaryColor(int r3) {
        this.f78532o = r3;
        invalidate();
    }

    public void setProgressSecondaryDisabledColor(int r3) {
        this.f78537t = r3;
        invalidate();
    }

    public void setProgressSecondaryStrokeWidth(float r3) {
        this.f78541x = r3;
        invalidate();
    }

    public void setStartOffset(int r3) {
        this.K = r3;
        invalidate();
    }

    public void setSweepAngle(int r3) {
        this.M = r3;
        invalidate();
    }

    public void setlabelDisabledColor(int r3) {
        this.J = r3;
        invalidate();
    }
}
