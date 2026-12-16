package com.rareprob.core_pulgin.plugins.referral.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.rareprob.core_pulgin.R;

/* JADX INFO: loaded from: classes5.dex */
public class SelectableRoundedImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ImageView.ScaleType[] f59323l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f59324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView.ScaleType f59325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f59326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f59327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f59328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f59329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f59330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f59331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f59333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f59334k;

    static class SelectableRoundedCornerDrawable extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RectF f59335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RectF f59336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final RectF f59337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f59339e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Paint f59340f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Paint f59341g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private BitmapShader f59342h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float[] f59343i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float[] f59344j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f59345k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f59346l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ColorStateList f59347m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ImageView.ScaleType f59348n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Path f59349o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Bitmap f59350p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f59351q;

        public SelectableRoundedCornerDrawable(Bitmap r6, Resources r7) {
            this.f59335a = new RectF();
            this.f59336b = new RectF();
            RectF r3 = new RectF();
            this.f59337c = r3;
            this.f59343i = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f59344j = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f59345k = false;
            this.f59346l = 0.0f;
            this.f59347m = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
            this.f59348n = ImageView.ScaleType.FIT_CENTER;
            this.f59349o = new Path();
            this.f59351q = false;
            this.f59350p = r6;
            Shader.TileMode r4 = Shader.TileMode.CLAMP;
            this.f59342h = new BitmapShader(r6, r4, r4);
            if (r6 == null) goto L5;
            this.f59338d = r6.getScaledWidth(r7.getDisplayMetrics());
            this.f59339e = r6.getScaledHeight(r7.getDisplayMetrics());
        L6:
            r3.set(0.0f, 0.0f, this.f59338d, this.f59339e);
            Paint r8 = new Paint(1);
            this.f59340f = r8;
            r8.setStyle(Paint.Style.FILL);
            r8.setShader(this.f59342h);
            Paint r9 = new Paint(1);
            this.f59341g = r9;
            r9.setStyle(Paint.Style.STROKE);
            r9.setColor(this.f59347m.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
            r9.setStrokeWidth(this.f59346l);
            return;
        L5:
            this.f59339e = -1;
            this.f59338d = -1;
            goto L6
        }

        private void a(Canvas r4) {
            float[] r3 = new float[9];
            r4.getMatrix().getValues(r3);
            float r5 = r3[0];
            float r6 = this.f59335a.width() * r5;
            float r7 = (this.f59346l * this.f59335a.width()) / (r6 - (this.f59346l * 2.0f));
            this.f59346l = r7;
            this.f59341g.setStrokeWidth(r7);
            this.f59336b.set(this.f59335a);
            RectF r8 = this.f59336b;
            float r9 = this.f59346l;
            r8.inset((-r9) / 2.0f, (-r9) / 2.0f);
        }

        private void b(Canvas r9) {
            float[] r3 = new float[9];
            r9.getMatrix().getValues(r3);
            float r4 = r3[0];
            float r5 = r3[4];
            float r6 = r3[2];
            float r7 = r3[5];
            float r8 = this.f59335a.width();
            float r10 = this.f59335a.width();
            float r11 = this.f59346l;
            float r12 = r8 / ((r10 + r11) + r11);
            float r13 = this.f59335a.height();
            float r14 = this.f59335a.height();
            float r15 = this.f59346l;
            float r16 = r13 / ((r14 + r15) + r15);
            r9.scale(r12, r16);
            ImageView.ScaleType r17 = ImageView.ScaleType.FIT_START;
            ImageView.ScaleType r18 = this.f59348n;
            if (r17 != r18) goto L5;
        L23:
            float r19 = this.f59346l;
            r9.translate(r19, r19);
            return;
        L5:
            if (ImageView.ScaleType.FIT_END == r18) goto L23;
            if (ImageView.ScaleType.FIT_XY == r18) goto L23;
            if (ImageView.ScaleType.FIT_CENTER == r18) goto L23;
            if (ImageView.ScaleType.CENTER_INSIDE == r18) goto L23;
            if (ImageView.ScaleType.MATRIX == r18) goto L23;
            if (ImageView.ScaleType.CENTER != r18) goto L18;
        L21:
            r9.translate((-r6) / (r12 * r4), (-r7) / (r16 * r5));
            RectF r20 = this.f59335a;
            float r21 = r20.left;
            float r22 = this.f59346l;
            r9.translate(-(r21 - r22), -(r20.top - r22));
            return;
        L18:
            if (ImageView.ScaleType.CENTER_CROP == r18) goto L21;
        }

        private void c(Matrix r6) {
            float[] r3 = new float[9];
            r6.getValues(r3);
            int r4 = 0;
        L3:
            float[] r5 = this.f59343i;
            if (r4 >= r5.length) goto L6;
            r5[r4] = r5[r4] / r3[0];
            r4 = r4 + 1;
            goto L3
        }

        private void d(Canvas r5) {
            Rect r3 = r5.getClipBounds();
            Matrix r6 = r5.getMatrix();
            ImageView.ScaleType r4 = ImageView.ScaleType.CENTER;
            ImageView.ScaleType r7 = this.f59348n;
            if (r4 != r7) goto L7;
            this.f59335a.set(r3);
            return;
        L7:
            if (ImageView.ScaleType.CENTER_CROP != r7) goto L11;
            c(r6);
            this.f59335a.set(r3);
            return;
        L11:
            if (ImageView.ScaleType.FIT_XY != r7) goto L15;
            Matrix r8 = new Matrix();
            r8.setRectToRect(this.f59337c, new RectF(r3), Matrix.ScaleToFit.FILL);
            this.f59342h.setLocalMatrix(r8);
            this.f59335a.set(r3);
            return;
        L15:
            if (ImageView.ScaleType.FIT_START != r7) goto L17;
        L27:
            c(r6);
            this.f59335a.set(this.f59337c);
            return;
        L17:
            if (ImageView.ScaleType.FIT_END == r7) goto L27;
            if (ImageView.ScaleType.FIT_CENTER == r7) goto L27;
            if (ImageView.ScaleType.CENTER_INSIDE == r7) goto L27;
            if (ImageView.ScaleType.MATRIX != r7) goto L29;
            c(r6);
            this.f59335a.set(this.f59337c);
            return;
        }

        public static Bitmap e(Drawable r6) {
            if (r6 != null) goto L6;
            return null;
        L6:
            if ((r6 instanceof BitmapDrawable) == true) goto L8;
            int r3 = Math.max(r6.getIntrinsicWidth(), 2);
            int r4 = Math.max(r6.getIntrinsicHeight(), 2);
            Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);     // Catch: IllegalArgumentException -> L12
            Canvas r7 = new Canvas(r5);     // Catch: IllegalArgumentException -> L12
            r6.setBounds(0, 0, r7.getWidth(), r7.getHeight());     // Catch: IllegalArgumentException -> L12
            r6.draw(r7);     // Catch: IllegalArgumentException -> L12
            return r5;
        L12:
            e = move-exception;
            e.printStackTrace();
            return null;
        L8:
            return ((BitmapDrawable) r6).getBitmap();
        }

        public static SelectableRoundedCornerDrawable f(Bitmap r3, Resources r4) {
            if (r3 != null) goto L4;
            return null;
        L4:
            return new SelectableRoundedCornerDrawable(r3, r4);
        }

        public static Drawable g(Drawable r4, Resources r5) {
            if (r4 != null) goto L4;
            return r4;
        L4:
            if ((r4 instanceof SelectableRoundedCornerDrawable) == false) goto L7;
            return r4;
        L7:
            if ((r4 instanceof LayerDrawable) == false) goto L12;
            LayerDrawable r6 = (LayerDrawable) r4;
            int r3 = r6.getNumberOfLayers();
            int r7 = 0;
        L9:
            if (r7 >= r3) goto L11;
            Drawable r8 = r6.getDrawable(r7);
            r6.setDrawableByLayerId(r6.getId(r7), g(r8, r5));
            r7 = r7 + 1;
            goto L9
        L11:
            return r6;
        L12:
            Bitmap r9 = e(r4);
            if (r9 != null) goto L15;
            return r4;
        L15:
            return new SelectableRoundedCornerDrawable(r9, r5);
        }

        private void i() {
            int r3 = 0;
        L3:
            float[] r4 = this.f59343i;
            if (r3 >= r4.length) goto L9;
            float r5 = r4[r3];
            if (r5 <= 0.0f) goto L8;
            this.f59344j[r3] = r5;
            r4[r3] = r4[r3] - this.f59346l;
        L8:
            r3 = r3 + 1;
            goto L3
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas r5) {
            r5.save();
            if (this.f59351q == true) goto L9;
            d(r5);
            if (this.f59346l <= 0.0f) goto L7;
            a(r5);
            i();
        L7:
            this.f59351q = true;
        L9:
            if (this.f59345k == false) goto L15;
            if (this.f59346l <= 0.0f) goto L13;
            b(r5);
            Path r3 = this.f59349o;
            RectF r4 = this.f59335a;
            Path.Direction r6 = Path.Direction.CW;
            r3.addOval(r4, r6);
            r5.drawPath(this.f59349o, this.f59340f);
            this.f59349o.reset();
            this.f59349o.addOval(this.f59336b, r6);
            r5.drawPath(this.f59349o, this.f59341g);
        L18:
            r5.restore();
            return;
        L13:
            this.f59349o.addOval(this.f59335a, Path.Direction.CW);
            r5.drawPath(this.f59349o, this.f59340f);
            goto L18
        L15:
            if (this.f59346l <= 0.0f) goto L17;
            b(r5);
            Path r7 = this.f59349o;
            RectF r8 = this.f59335a;
            float[] r9 = this.f59343i;
            Path.Direction r10 = Path.Direction.CW;
            r7.addRoundRect(r8, r9, r10);
            r5.drawPath(this.f59349o, this.f59340f);
            this.f59349o.reset();
            this.f59349o.addRoundRect(this.f59336b, this.f59344j, r10);
            r5.drawPath(this.f59349o, this.f59341g);
            goto L18
        L17:
            this.f59349o.addRoundRect(this.f59335a, this.f59343i, Path.Direction.CW);
            r5.drawPath(this.f59349o, this.f59340f);
            goto L18
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.f59339e;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.f59338d;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            Bitmap r3 = this.f59350p;
            if (r3 != null) goto L5;
            return -3;
        L5:
            if (r3.hasAlpha() == false) goto L7;
            return -3;
        L7:
            if (this.f59340f.getAlpha() < 255) goto L14;
            return -1;
        L14:
            return -3;
        }

        public void h(ColorStateList r4) {
            if (r4 != null) goto L5;
            this.f59346l = 0.0f;
            this.f59347m = ColorStateList.valueOf(0);
            this.f59341g.setColor(0);
            return;
        L5:
            this.f59347m = r4;
            this.f59341g.setColor(r4.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return this.f59347m.isStateful();
        }

        public void j(float r3) {
            this.f59346l = r3;
            this.f59341g.setStrokeWidth(r3);
        }

        public void k(float[] r4) {
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.length != 8) goto L12;
            int r3 = 0;
        L8:
            if (r3 >= r4.length) goto L14;
            this.f59343i[r3] = r4[r3];
            r3 = r3 + 1;
            goto L8
        L14:
            return;
        L12:
            throw new ArrayIndexOutOfBoundsException("radii[] needs 8 values");
        }

        public void l(boolean r3) {
            this.f59345k = r3;
        }

        public void m(ImageView.ScaleType r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            this.f59348n = r3;
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onStateChange(int[] r3) {
            int r4 = this.f59347m.getColorForState(r3, 0);
            if (this.f59341g.getColor() == r4) goto L7;
            this.f59341g.setColor(r4);
            return true;
        L7:
            return super.onStateChange(r3);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int r3) {
            this.f59340f.setAlpha(r3);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter r3) {
            this.f59340f.setColorFilter(r3);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean r3) {
            this.f59340f.setDither(r3);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean r3) {
            this.f59340f.setFilterBitmap(r3);
            invalidateSelf();
        }
    }

    static {
        f59323l = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public SelectableRoundedImageView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    private Drawable a() {
        Resources r3 = getResources();
        Drawable r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        int r5 = this.f59324a;
        if (r5 == 0) goto L11;
        r4 = r3.getDrawable(r5);     // Catch: Resources.NotFoundException -> L9
    L9:
        this.f59324a = 0;
    L11:
        return SelectableRoundedCornerDrawable.g(r4, getResources());
    }

    private void b() {
        Drawable r3 = this.f59333j;
        if (r3 != null) goto L5;
        return;
    L5:
        ((SelectableRoundedCornerDrawable) r3).m(this.f59325b);
        ((SelectableRoundedCornerDrawable) this.f59333j).k(this.f59334k);
        ((SelectableRoundedCornerDrawable) this.f59333j).j(this.f59330g);
        ((SelectableRoundedCornerDrawable) this.f59333j).h(this.f59331h);
        ((SelectableRoundedCornerDrawable) this.f59333j).l(this.f59332i);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.f59331h.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f59331h;
    }

    public float getBorderWidth() {
        return this.f59330g;
    }

    public float getCornerRadius() {
        return this.f59326c;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f59325b;
    }

    public void setBorderColor(int r3) {
        setBorderColor(ColorStateList.valueOf(r3));
    }

    public void setBorderWidthDP(float r3) {
        float r4 = getResources().getDisplayMetrics().density * r3;
        if (this.f59330g != r4) goto L5;
        return;
    L5:
        this.f59330g = r4;
        b();
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        this.f59324a = 0;
        SelectableRoundedCornerDrawable r4 = SelectableRoundedCornerDrawable.f(r3, getResources());
        this.f59333j = r4;
        super.setImageDrawable(r4);
        b();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        this.f59324a = 0;
        Drawable r4 = SelectableRoundedCornerDrawable.g(r3, getResources());
        this.f59333j = r4;
        super.setImageDrawable(r4);
        b();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int r3) {
        if (this.f59324a == r3) goto L6;
        this.f59324a = r3;
        Drawable r4 = a();
        this.f59333j = r4;
        super.setImageDrawable(r4);
        b();
        return;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri r3) {
        super.setImageURI(r3);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean r3) {
        this.f59332i = r3;
        b();
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        super.setScaleType(r3);
        this.f59325b = r3;
        b();
    }

    public SelectableRoundedImageView(Context r8, AttributeSet r9, int r10) {
        super(r8, r9, r10);
        this.f59324a = 0;
        this.f59325b = ImageView.ScaleType.FIT_CENTER;
        this.f59326c = 0.0f;
        this.f59327d = 0.0f;
        this.f59328e = 0.0f;
        this.f59329f = 0.0f;
        this.f59330g = 0.0f;
        this.f59331h = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.f59332i = false;
        this.f59334k = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        TypedArray r11 = r8.obtainStyledAttributes(r9, R.styleable.SelectableRoundedImageView, r10, 0);
        int r12 = r11.getInt(R.styleable.SelectableRoundedImageView_android_scaleType, -1);
        if (r12 < 0) goto L5;
        setScaleType(f59323l[r12]);
    L5:
        this.f59326c = r11.getDimensionPixelSize(R.styleable.SelectableRoundedImageView_sriv_left_top_corner_radius, 0);
        this.f59327d = r11.getDimensionPixelSize(R.styleable.SelectableRoundedImageView_sriv_right_top_corner_radius, 0);
        this.f59328e = r11.getDimensionPixelSize(R.styleable.SelectableRoundedImageView_sriv_left_bottom_corner_radius, 0);
        float r13 = r11.getDimensionPixelSize(R.styleable.SelectableRoundedImageView_sriv_right_bottom_corner_radius, 0);
        this.f59329f = r13;
        float r14 = this.f59326c;
        if (r14 < 0.0f) goto L23;
        float r4 = this.f59327d;
        if (r4 < 0.0f) goto L23;
        float r5 = this.f59328e;
        if (r5 < 0.0f) goto L23;
        if (r13 < 0.0f) goto L23;
        this.f59334k = new float[]{r14, r14, r4, r4, r13, r13, r5, r5};
        float r15 = r11.getDimensionPixelSize(R.styleable.SelectableRoundedImageView_sriv_border_width, 0);
        this.f59330g = r15;
        if (r15 < 0.0f) goto L21;
        ColorStateList r16 = r11.getColorStateList(R.styleable.SelectableRoundedImageView_sriv_border_color);
        this.f59331h = r16;
        if (r16 != null) goto L18;
        this.f59331h = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
    L18:
        this.f59332i = r11.getBoolean(R.styleable.SelectableRoundedImageView_sriv_oval, false);
        r11.recycle();
        b();
        return;
    L21:
        throw new IllegalArgumentException("border width cannot be negative.");
    L23:
        throw new IllegalArgumentException("radius values cannot be negative.");
    }

    public void setBorderColor(ColorStateList r3) {
        if (this.f59331h.equals(r3) == true) goto L13;
        if (r3 != null) goto L8;
        r3 = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
    L8:
        this.f59331h = r3;
        b();
        if (this.f59330g <= 0.0f) goto L12;
        invalidate();
        return;
    L12:
        return;
    }
}
