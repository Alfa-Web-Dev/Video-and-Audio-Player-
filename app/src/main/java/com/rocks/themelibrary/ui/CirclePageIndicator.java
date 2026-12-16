package com.rocks.themelibrary.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public class CirclePageIndicator extends View implements PageIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f76645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f76646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f76647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f76648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewPager f76649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f76650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f76651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f76652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f76653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f76654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f76655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f76656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f76657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f76658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f76659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f76660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f76661q;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76662a;

        static {
            CREATOR = new AnonymousClass1();
        }

        /* synthetic */ SavedState(Parcel r3, b r4) {
            this(r3);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.f76662a);
        }

        public SavedState(Parcelable r3) {
            super(r3);
        }

        private SavedState(Parcel r3) {
            super(r3);
            this.f76662a = r3.readInt();
        }
    }

    public CirclePageIndicator(Context r3, AttributeSet r4) {
        this(r3, r4, R.attr.vpiCirclePageIndicatorStyle);
    }

    private int a(int r6) {
        int r3 = View.MeasureSpec.getMode(r6);
        int r7 = View.MeasureSpec.getSize(r6);
        if (r3 == 1073741824) goto L12;
        ViewPager r4 = this.f76649e;
        if (r4 == null) goto L12;
        int r5 = r4.getAdapter().getCount();
        float r8 = getPaddingLeft() + getPaddingRight();
        float r9 = this.f76645a;
        int r10 = (int) (((r8 + ((r5 * 2) * r9)) + ((r5 - 1) * r9)) + 1.0f);
        if (r3 == Integer.MIN_VALUE) goto L10;
        return r10;
    L10:
        return Math.min(r10, r7);
    L12:
        return r7;
    }

    private int b(int r4) {
        int r3 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r3 != 1073741824) goto L5;
        return r5;
    L5:
        int r6 = (int) ((((this.f76645a * 2.0f) + getPaddingTop()) + getPaddingBottom()) + 1.0f);
        if (r3 == Integer.MIN_VALUE) goto L8;
        return r6;
    L8:
        return Math.min(r6, r5);
    }

    public int getFillColor() {
        return this.f76648d.getColor();
    }

    public int getOrientation() {
        return this.f76655k;
    }

    public int getPageColor() {
        return this.f76646b.getColor();
    }

    public float getRadius() {
        return this.f76645a;
    }

    public int getStrokeColor() {
        return this.f76647c.getColor();
    }

    public float getStrokeWidth() {
        return this.f76647c.getStrokeWidth();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        ViewPager r3 = this.f76649e;
        if (r3 == null) goto L51;
        int r4 = r3.getAdapter().getCount();
        if (r4 != 0) goto L9;
        return;
    L9:
        if (this.f76651g < r4) goto L13;
        setCurrentItem(r4 - 1);
        return;
    L13:
        if (this.f76655k != 0) goto L15;
        int r5 = getWidth();
        int r6 = getPaddingLeft();
        int r7 = getPaddingRight();
        int r8 = getPaddingTop();
    L16:
        float r9 = this.f76645a;
        float r10 = 3.0f * r9;
        float r11 = r8 + r9;
        float r13 = r6 + r9;
        if (this.f76656l == false) goto L20;
        r13 = r13 + ((((r5 - r6) - r7) / 2.0f) - ((r4 * r10) / 2.0f));
    L20:
        if (this.f76647c.getStrokeWidth() <= 0.0f) goto L22;
        r9 = r9 - (this.f76647c.getStrokeWidth() / 2.0f);
    L22:
        int r14 = 0;
    L23:
        if (r14 >= r4) goto L35;
        float r15 = (r14 * r10) + r13;
        if (this.f76655k != 0) goto L27;
        float r16 = r11;
    L29:
        if (this.f76646b.getAlpha() <= 0) goto L31;
        r12.drawCircle(r15, r16, r9, this.f76646b);
    L31:
        float r17 = this.f76645a;
        if (r9 == r17) goto L34;
        r12.drawCircle(r15, r16, r17, this.f76647c);
    L34:
        r14 = r14 + 1;
        goto L23
    L27:
        r16 = r15;
        r15 = r11;
        goto L29
    L35:
        boolean r18 = this.f76657m;
        if (r18 == false) goto L38;
        int r19 = this.f76652h;
    L39:
        float r20 = r19 * r10;
        if (r18 == true) goto L43;
        r20 = r20 + (this.f76653i * r10);
    L43:
        if (this.f76655k != 0) goto L45;
        float r21 = r13 + r20;
        float r22 = r11;
        r11 = r21;
    L46:
        r12.drawCircle(r11, r22, this.f76645a, this.f76648d);
        return;
    L45:
        r22 = r13 + r20;
        goto L46
    L38:
        r19 = this.f76651g;
        goto L39
    L15:
        r5 = getHeight();
        r6 = getPaddingTop();
        r7 = getPaddingBottom();
        r8 = getPaddingLeft();
        goto L16
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.f76655k != 0) goto L6;
        setMeasuredDimension(a(r3), b(r4));
        return;
    L6:
        setMeasuredDimension(b(r3), a(r4));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r3) {
        this.f76654j = r3;
        ViewPager.OnPageChangeListener r4 = this.f76650f;
        if (r4 == null) goto L6;
        r4.onPageScrollStateChanged(r3);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r3, float r4, int r5) {
        this.f76651g = r3;
        this.f76653i = r4;
        invalidate();
        ViewPager.OnPageChangeListener r6 = this.f76650f;
        if (r6 == null) goto L6;
        r6.onPageScrolled(r3, r4, r5);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r3) {
        if (this.f76657m == false) goto L5;
    L6:
        this.f76651g = r3;
        this.f76652h = r3;
        invalidate();
    L7:
        ViewPager.OnPageChangeListener r4 = this.f76650f;
        if (r4 == null) goto L11;
        r4.onPageSelected(r3);
        return;
    L11:
        return;
    L5:
        if (this.f76654j != 0) goto L7;
        goto L6
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        int r5 = r4.f76662a;
        this.f76651g = r5;
        this.f76652h = r5;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.f76662a = this.f76651g;
        return r3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r10) {
        if (super.onTouchEvent(r10) == false) goto L5;
        return true;
    L5:
        ViewPager r3 = this.f76649e;
        int r4 = 0;
        if (r3 != null) goto L8;
    L66:
        return false;
    L8:
        if (r3.getAdapter().getCount() == 0) goto L66;
        int r5 = r10.getAction() & 255;
        if (r5 != 0) goto L68;
        this.f76660p = MotionEventCompat.getPointerId(r10, 0);
        this.f76659o = r10.getX();
    L65:
        return true;
    L68:
        if (r5 == 1) goto L45;
        if (r5 == 2) goto L29;
        if (r5 == 3) goto L45;
        if (r5 != 5) goto L20;
        int r6 = MotionEventCompat.getActionIndex(r10);
        this.f76659o = MotionEventCompat.getX(r10, r6);
        this.f76660p = MotionEventCompat.getPointerId(r10, r6);
        goto L65
    L20:
        if (r5 != 6) goto L65;
        int r7 = MotionEventCompat.getActionIndex(r10);
        if (MotionEventCompat.getPointerId(r10, r7) != this.f76660p) goto L27;
        if (r7 != 0) goto L26;
        r4 = 1;
    L26:
        this.f76660p = MotionEventCompat.getPointerId(r10, r4);
    L27:
        this.f76659o = MotionEventCompat.getX(r10, MotionEventCompat.findPointerIndex(r10, this.f76660p));
        goto L65
    L29:
        float r11 = MotionEventCompat.getX(r10, MotionEventCompat.findPointerIndex(r10, this.f76660p));     // Catch: Exception -> L67
        float r8 = r11 - this.f76659o;     // Catch: Exception -> L67
        if (this.f76661q == true) goto L35;
        if (Math.abs(r8) <= this.f76658n) goto L35;
        this.f76661q = true;     // Catch: Exception -> L67
    L35:
        if (this.f76661q == false) goto L65;
        this.f76659o = r11;     // Catch: Exception -> L67
        ViewPager r12 = this.f76649e;     // Catch: Exception -> L67
        if (r12 == null) goto L41;
        if (r12.isFakeDragging() == false) goto L41;
    L42:
        this.f76649e.fakeDragBy(r8);     // Catch: Exception -> L67
    L41:
        if (this.f76649e.beginFakeDrag() == false) goto L65;
    L45:
        if (this.f76661q == true) goto L60;
        int r9 = this.f76649e.getAdapter().getCount();
        float r13 = getWidth();
        float r14 = r13 / 2.0f;
        float r15 = r13 / 6.0f;
        if (this.f76651g <= 0) goto L54;
        if (r10.getX() >= (r14 - r15)) goto L54;
        if (r5 == 3) goto L52;
        this.f76649e.setCurrentItem(this.f76651g - 1);
    L52:
        return true;
    L54:
        if (this.f76651g >= (r9 - 1)) goto L60;
        if (r10.getX() <= (r14 + r15)) goto L60;
        if (r5 == 3) goto L59;
        this.f76649e.setCurrentItem(this.f76651g + 1);
    L59:
        return true;
    L60:
        this.f76661q = false;     // Catch: Exception -> L67
        this.f76660p = -1;     // Catch: Exception -> L67
        if (this.f76649e.isFakeDragging() == false) goto L65;
        this.f76649e.endFakeDrag();     // Catch: Exception -> L67
        goto L65
    }

    public void setCentered(boolean r3) {
        this.f76656l = r3;
        invalidate();
    }

    public void setCurrentItem(int r3) {
        this.f76649e.setCurrentItem(r3);
        this.f76651g = r3;
        invalidate();
    }

    public void setFillColor(int r3) {
        this.f76648d.setColor(r3);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener r3) {
        this.f76650f = r3;
    }

    public void setOrientation(int r3) {
        if (r3 != 0) goto L4;
    L6:
        this.f76655k = r3;
        requestLayout();
        return;
    L4:
        if (r3 == 1) goto L6;
    }

    public void setPageColor(int r3) {
        this.f76646b.setColor(r3);
        invalidate();
    }

    public void setRadius(float r3) {
        this.f76645a = r3;
        invalidate();
    }

    public void setSnap(boolean r3) {
        this.f76657m = r3;
        invalidate();
    }

    public void setStrokeColor(int r3) {
        this.f76647c.setColor(r3);
        invalidate();
    }

    public void setStrokeWidth(float r3) {
        this.f76647c.setStrokeWidth(r3);
        invalidate();
    }

    public void setViewPager(ViewPager r3) {
        ViewPager r4 = this.f76649e;
        if (r4 != r3) goto L5;
        return;
    L5:
        if (r4 == null) goto L7;
        r4.setOnPageChangeListener(null);
    L7:
        r3.getAdapter();
        this.f76649e = r3;
        r3.setOnPageChangeListener(this);
        invalidate();
    }

    public CirclePageIndicator(Context r18, AttributeSet r19, int r20) {
        super(r18, r19, r20);
        Paint r3 = new Paint(1);
        this.f76646b = r3;
        Paint r4 = new Paint(1);
        this.f76647c = r4;
        Paint r5 = new Paint(1);
        this.f76648d = r5;
        this.f76659o = -1.0f;
        this.f76660p = -1;
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        Resources r6 = getResources();
        int r7 = r6.getColor(R.color.default_circle_indicator_page_color);
        int r8 = r6.getColor(R.color.default_circle_indicator_fill_color);
        int r9 = r6.getInteger(R.integer.default_circle_indicator_orientation);
        int r10 = r6.getColor(R.color.default_circle_indicator_stroke_color);
        float r11 = r6.getDimension(R.dimen.default_circle_indicator_stroke_width);
        float r12 = r6.getDimension(R.dimen.default_circle_indicator_radius);
        boolean r13 = r6.getBoolean(R.bool.default_circle_indicator_centered);
        boolean r14 = r6.getBoolean(R.bool.default_circle_indicator_snap);
        TypedArray r15 = r18.obtainStyledAttributes(r19, R.styleable.CirclePageIndicator, r20, 0);
        this.f76656l = r15.getBoolean(R.styleable.CirclePageIndicator_centered, r13);
        this.f76655k = r15.getInt(R.styleable.CirclePageIndicator_android_orientation, r9);
        Paint.Style r16 = Paint.Style.FILL;
        r3.setStyle(r16);
        r3.setColor(r15.getColor(R.styleable.CirclePageIndicator_pageColor, r7));
        r4.setStyle(Paint.Style.STROKE);
        r4.setColor(r15.getColor(R.styleable.CirclePageIndicator_strokeColor, r10));
        r4.setStrokeWidth(r15.getDimension(R.styleable.CirclePageIndicator_strokeWidth, r11));
        r5.setStyle(r16);
        r5.setColor(r15.getColor(R.styleable.CirclePageIndicator_fillColor, r8));
        this.f76645a = r15.getDimension(R.styleable.CirclePageIndicator_radius, r12);
        this.f76657m = r15.getBoolean(R.styleable.CirclePageIndicator_snap, r14);
        Drawable r17 = r15.getDrawable(R.styleable.CirclePageIndicator_android_background);
        if (r17 == null) goto L8;
        setBackgroundDrawable(r17);
    L8:
        r15.recycle();
        this.f76658n = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(r18));
    }
}
