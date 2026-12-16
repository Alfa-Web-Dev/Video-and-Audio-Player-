package me.zhanghai.android.materialprogressbar;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class IndeterminateCircularProgressDrawable extends BaseIndeterminateProgressDrawable implements MaterialProgressDrawable {
    private static final int PADDED_INTRINSIC_SIZE_DP = 48;
    private static final int PROGRESS_INTRINSIC_SIZE_DP = 42;
    private static final RectF RECT_BOUND = null;
    private static final RectF RECT_PADDED_BOUND = null;
    private static final RectF RECT_PROGRESS = null;
    private int mPaddedIntrinsicSize;
    private int mProgressIntrinsicSize;
    private RingPathTransform mRingPathTransform;
    private RingRotation mRingRotation;

    /* JADX INFO: renamed from: me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class RingPathTransform {
        public float mTrimPathEnd;
        public float mTrimPathOffset;
        public float mTrimPathStart;

        private RingPathTransform() {
        }

        @Keep
        public void setTrimPathEnd(float r3) {
            this.mTrimPathEnd = r3;
        }

        @Keep
        public void setTrimPathOffset(float r3) {
            this.mTrimPathOffset = r3;
        }

        @Keep
        public void setTrimPathStart(float r3) {
            this.mTrimPathStart = r3;
        }

        /* synthetic */ RingPathTransform(AnonymousClass1 r3) {
            this();
        }
    }

    private static class RingRotation {
        private float mRotation;

        private RingRotation() {
        }

        static /* synthetic */ float access$200(RingRotation r3) {
            return r3.mRotation;
        }

        @Keep
        public void setRotation(float r3) {
            this.mRotation = r3;
        }

        /* synthetic */ RingRotation(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        RECT_BOUND = new RectF(-21.0f, -21.0f, 21.0f, 21.0f);
        RECT_PADDED_BOUND = new RectF(-24.0f, -24.0f, 24.0f, 24.0f);
        RECT_PROGRESS = new RectF(-19.0f, -19.0f, 19.0f, 19.0f);
    }

    public IndeterminateCircularProgressDrawable(Context r3) {
        super(r3);
        AnonymousClass1 r4 = null;
        this.mRingPathTransform = new RingPathTransform(r4);
        this.mRingRotation = new RingRotation(r4);
        float r5 = r3.getResources().getDisplayMetrics().density;
        this.mProgressIntrinsicSize = Math.round(42.0f * r5);
        this.mPaddedIntrinsicSize = Math.round(r5 * 48.0f);
        this.mAnimators = new Animator[]{Animators.createIndeterminate(this.mRingPathTransform), Animators.createIndeterminateRotation(this.mRingRotation)};
    }

    private void drawRing(Canvas r13, Paint r14) {
        int r3 = r13.save();
        r13.rotate(RingRotation.access$200(this.mRingRotation));
        RingPathTransform r4 = this.mRingPathTransform;
        float r5 = r4.mTrimPathOffset;
        float r6 = r4.mTrimPathStart;
        float r9 = (r4.mTrimPathEnd - r6) * 360.0f;
        r13.drawArc(RECT_PROGRESS, ((r5 + r6) * 360.0f) - 90.0f, r9, false, r14);
        r13.restoreToCount(r3);
    }

    private int getIntrinsicSize() {
        if (this.mUseIntrinsicPadding == false) goto L7;
        return this.mPaddedIntrinsicSize;
    L7:
        return this.mProgressIntrinsicSize;
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable, me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas r3) {
        super.draw(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable.ConstantState getConstantState() {
        return super.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return getIntrinsicSize();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return getIntrinsicSize();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseProgressDrawable, me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public /* bridge */ /* synthetic */ boolean getUseIntrinsicPadding() {
        return super.getUseIntrinsicPadding();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isStateful() {
        return super.isStateful();
    }

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas r4, int r5, int r6, Paint r7) {
        if (this.mUseIntrinsicPadding == false) goto L5;
        RectF r3 = RECT_PADDED_BOUND;
        r4.scale(r5 / r3.width(), r6 / r3.height());
        r4.translate(r3.width() / 2.0f, r3.height() / 2.0f);
    L6:
        drawRing(r4, r7);
        return;
    L5:
        RectF r8 = RECT_BOUND;
        r4.scale(r5 / r8.width(), r6 / r8.height());
        r4.translate(r8.width() / 2.0f, r8.height() / 2.0f);
        goto L6
    }

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint r3) {
        r3.setStyle(Paint.Style.STROKE);
        r3.setStrokeWidth(4.0f);
        r3.setStrokeCap(Paint.Cap.SQUARE);
        r3.setStrokeJoin(Paint.Join.MITER);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int r3) {
        super.setAlpha(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter r3) {
        super.setColorFilter(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public /* bridge */ /* synthetic */ void setTint(@ColorInt int r3) {
        super.setTint(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public /* bridge */ /* synthetic */ void setTintList(@Nullable ColorStateList r3) {
        super.setTintList(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public /* bridge */ /* synthetic */ void setTintMode(@NonNull PorterDuff.Mode r3) {
        super.setTintMode(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseProgressDrawable, me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public /* bridge */ /* synthetic */ void setUseIntrinsicPadding(boolean r3) {
        super.setUseIntrinsicPadding(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }
}
