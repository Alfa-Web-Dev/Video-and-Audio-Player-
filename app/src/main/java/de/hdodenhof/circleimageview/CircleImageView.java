package de.hdodenhof.circleimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ImageView.ScaleType f81621u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Bitmap.Config f81622v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f81623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f81624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f81625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f81626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f81627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f81628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f81630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f81631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Bitmap f81632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BitmapShader f81633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f81634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f81636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f81637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorFilter f81638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f81639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f81640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f81641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f81642t;

    /* JADX INFO: renamed from: de.hdodenhof.circleimageview.CircleImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RequiresApi(api = 21)
    private class OutlineProvider extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CircleImageView f81643a;

        private OutlineProvider(CircleImageView r3) {
            this.f81643a = r3;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r3, Outline r4) {
            if (CircleImageView.a(this.f81643a) == false) goto L6;
            ViewOutlineProvider.BACKGROUND.getOutline(r3, r4);
            return;
        L6:
            Rect r5 = new Rect();
            CircleImageView.b(this.f81643a).roundOut(r5);
            r4.setRoundRect(r5, r5.width() / 2.0f);
        }

        /* synthetic */ OutlineProvider(CircleImageView r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static {
        f81621u = ImageView.ScaleType.CENTER_CROP;
        f81622v = Bitmap.Config.ARGB_8888;
    }

    public CircleImageView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    static /* synthetic */ boolean a(CircleImageView r3) {
        return r3.f81642t;
    }

    static /* synthetic */ RectF b(CircleImageView r3) {
        return r3.f81624b;
    }

    private void c() {
        Paint r3 = this.f81626d;
        if (r3 == null) goto L6;
        r3.setColorFilter(this.f81638p);
        return;
    }

    private RectF d() {
        int r3 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r5 = Math.min(r3, r4);
        float r6 = getPaddingLeft() + ((r3 - r5) / 2.0f);
        float r7 = getPaddingTop() + ((r4 - r5) / 2.0f);
        float r8 = r5;
        return new RectF(r6, r7, r6 + r8, r8 + r7);
    }

    private Bitmap e(Drawable r7) {
        if (r7 != null) goto L6;
        return null;
    L6:
        if ((r7 instanceof BitmapDrawable) == true) goto L8;
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    L10:
        if ((r7 instanceof ColorDrawable) == false) goto L14;
        Bitmap r3 = Bitmap.createBitmap(2, 2, f81622v);     // Catch: Exception -> L12
    L15:
        Canvas r4 = new Canvas(r3);     // Catch: Exception -> L12
        r7.setBounds(0, 0, r4.getWidth(), r4.getHeight());     // Catch: Exception -> L12
        r7.draw(r4);     // Catch: Exception -> L12
        return r3;
    L14:
        r3 = Bitmap.createBitmap(r7.getIntrinsicWidth(), r7.getIntrinsicHeight(), f81622v);     // Catch: Exception -> L12
        goto L15
    L8:
        return ((BitmapDrawable) r7).getBitmap();
    }

    private boolean f(float r7, float r8) {
        if (this.f81624b.isEmpty() == false) goto L6;
        return true;
    L6:
        if ((Math.pow(r7 - this.f81624b.centerX(), 2.0d) + Math.pow(r8 - this.f81624b.centerY(), 2.0d)) > Math.pow(this.f81637o, 2.0d)) goto L8;
        return true;
    L8:
        return false;
    }

    private void g() {
        super.setScaleType(f81621u);
        this.f81639q = true;
        setOutlineProvider(new OutlineProvider(this, null));
        if (this.f81640r == false) goto L6;
        i();
        this.f81640r = false;
        return;
    }

    private void h() {
        if (this.f81642t == false) goto L5;
        this.f81632j = null;
    L6:
        i();
        return;
    L5:
        this.f81632j = e(getDrawable());
        goto L6
    }

    private void i() {
        if (this.f81639q == true) goto L7;
        this.f81640r = true;
        return;
    L7:
        if (getWidth() != 0) goto L12;
        if (getHeight() != 0) goto L12;
        return;
    L12:
        if (this.f81632j != null) goto L15;
        invalidate();
        return;
    L15:
        Bitmap r3 = this.f81632j;
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        this.f81633k = new BitmapShader(r3, r4, r4);
        this.f81626d.setAntiAlias(true);
        this.f81626d.setDither(true);
        this.f81626d.setFilterBitmap(true);
        this.f81626d.setShader(this.f81633k);
        this.f81627e.setStyle(Paint.Style.STROKE);
        this.f81627e.setAntiAlias(true);
        this.f81627e.setColor(this.f81629g);
        this.f81627e.setStrokeWidth(this.f81630h);
        this.f81628f.setStyle(Paint.Style.FILL);
        this.f81628f.setAntiAlias(true);
        this.f81628f.setColor(this.f81631i);
        this.f81635m = this.f81632j.getHeight();
        this.f81634l = this.f81632j.getWidth();
        this.f81624b.set(d());
        this.f81637o = Math.min((this.f81624b.height() - this.f81630h) / 2.0f, (this.f81624b.width() - this.f81630h) / 2.0f);
        this.f81623a.set(this.f81624b);
        if (this.f81641s == true) goto L20;
        int r5 = this.f81630h;
        if (r5 <= 0) goto L20;
        this.f81623a.inset(r5 - 1.0f, r5 - 1.0f);
    L20:
        this.f81636n = Math.min(this.f81623a.height() / 2.0f, this.f81623a.width() / 2.0f);
        c();
        j();
        invalidate();
    }

    private void j() {
        this.f81625c.set(null);
        float r3 = 0.0f;
        if ((this.f81634l * this.f81623a.height()) <= (this.f81623a.width() * this.f81635m)) goto L5;
        float r4 = this.f81623a.height() / this.f81635m;
        float r5 = 0.0f;
        r3 = (this.f81623a.width() - (this.f81634l * r4)) * 0.5f;
    L6:
        this.f81625c.setScale(r4, r4);
        Matrix r6 = this.f81625c;
        RectF r7 = this.f81623a;
        r6.postTranslate(((int) (r3 + 0.5f)) + r7.left, ((int) (r5 + 0.5f)) + r7.top);
        this.f81633k.setLocalMatrix(this.f81625c);
        return;
    L5:
        r4 = this.f81623a.width() / this.f81634l;
        r5 = (this.f81623a.height() - (this.f81635m * r4)) * 0.5f;
        goto L6
    }

    public int getBorderColor() {
        return this.f81629g;
    }

    public int getBorderWidth() {
        return this.f81630h;
    }

    public int getCircleBackgroundColor() {
        return this.f81631i;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f81638p;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f81621u;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        if (this.f81642t == false) goto L7;
        super.onDraw(r5);
        return;
    L7:
        if (this.f81632j != null) goto L10;
        return;
    L10:
        if (this.f81631i == 0) goto L12;
        r5.drawCircle(this.f81623a.centerX(), this.f81623a.centerY(), this.f81636n, this.f81628f);
    L12:
        r5.drawCircle(this.f81623a.centerX(), this.f81623a.centerY(), this.f81636n, this.f81626d);
        if (this.f81630h <= 0) goto L16;
        r5.drawCircle(this.f81624b.centerX(), this.f81624b.centerY(), this.f81637o, this.f81627e);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (this.f81642t == false) goto L7;
        return super.onTouchEvent(r3);
    L7:
        if (f(r3.getX(), r3.getY()) == true) goto L9;
        return false;
    L9:
        if (super.onTouchEvent(r3) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean r3) {
        if (r3 == true) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("adjustViewBounds not supported.");
    }

    public void setBorderColor(@ColorInt int r3) {
        if (r3 != this.f81629g) goto L5;
        return;
    L5:
        this.f81629g = r3;
        this.f81627e.setColor(r3);
        invalidate();
    }

    public void setBorderOverlay(boolean r3) {
        if (r3 != this.f81641s) goto L5;
        return;
    L5:
        this.f81641s = r3;
        i();
    }

    public void setBorderWidth(int r3) {
        if (r3 != this.f81630h) goto L5;
        return;
    L5:
        this.f81630h = r3;
        i();
    }

    public void setCircleBackgroundColor(@ColorInt int r3) {
        if (r3 != this.f81631i) goto L5;
        return;
    L5:
        this.f81631i = r3;
        this.f81628f.setColor(r3);
        invalidate();
    }

    public void setCircleBackgroundColorResource(@ColorRes int r3) {
        setCircleBackgroundColor(getContext().getResources().getColor(r3));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter r3) {
        if (r3 != this.f81638p) goto L5;
        return;
    L5:
        this.f81638p = r3;
        c();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean r3) {
        if (this.f81642t != r3) goto L5;
        return;
    L5:
        this.f81642t = r3;
        h();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        super.setImageBitmap(r3);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        super.setImageDrawable(r3);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int r3) {
        super.setImageResource(r3);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r3) {
        super.setImageURI(r3);
        h();
    }

    @Override // android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
        super.setPadding(r3, r4, r5, r6);
        i();
    }

    @Override // android.view.View
    public void setPaddingRelative(int r3, int r4, int r5, int r6) {
        super.setPaddingRelative(r3, r4, r5, r6);
        i();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        if (r3 != f81621u) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("ScaleType %s not supported.", new Object[]{r3}));
    }

    public CircleImageView(Context r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.f81623a = new RectF();
        this.f81624b = new RectF();
        this.f81625c = new Matrix();
        this.f81626d = new Paint();
        this.f81627e = new Paint();
        this.f81628f = new Paint();
        this.f81629g = ViewCompat.MEASURED_STATE_MASK;
        this.f81630h = 0;
        this.f81631i = 0;
        TypedArray r7 = r4.obtainStyledAttributes(r5, R.styleable.CircleImageView, r6, 0);
        this.f81630h = r7.getDimensionPixelSize(R.styleable.CircleImageView_civ_border_width, 0);
        this.f81629g = r7.getColor(R.styleable.CircleImageView_civ_border_color, ViewCompat.MEASURED_STATE_MASK);
        this.f81641s = r7.getBoolean(R.styleable.CircleImageView_civ_border_overlay, false);
        this.f81631i = r7.getColor(R.styleable.CircleImageView_civ_circle_background_color, 0);
        r7.recycle();
        g();
    }
}
