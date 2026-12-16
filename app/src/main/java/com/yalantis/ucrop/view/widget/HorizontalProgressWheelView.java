package com.yalantis.ucrop.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R;

/* JADX INFO: loaded from: classes6.dex */
public class HorizontalProgressWheelView extends View {
    private final Rect mCanvasClipBounds;
    private float mLastTouchedPosition;
    private int mMiddleLineColor;
    private int mProgressLineHeight;
    private int mProgressLineMargin;
    private Paint mProgressLinePaint;
    private int mProgressLineWidth;
    private Paint mProgressMiddleLinePaint;
    private boolean mScrollStarted;
    private ScrollingListener mScrollingListener;
    private float mTotalScrollDistance;

    public interface ScrollingListener {
        void onScroll(float r3, float r4);

        void onScrollEnd();

        void onScrollStart();
    }

    public HorizontalProgressWheelView(Context r3) {
        this(r3, null);
    }

    private void init() {
        this.mMiddleLineColor = ContextCompat.getColor(getContext(), R.color.ucrop_color_widget_rotate_mid_line);
        this.mProgressLineWidth = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.mProgressLineHeight = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.mProgressLineMargin = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint r3 = new Paint(1);
        this.mProgressLinePaint = r3;
        r3.setStyle(Paint.Style.STROKE);
        this.mProgressLinePaint.setStrokeWidth(this.mProgressLineWidth);
        this.mProgressLinePaint.setColor(getResources().getColor(R.color.ucrop_color_progress_wheel_line));
        Paint r4 = new Paint(this.mProgressLinePaint);
        this.mProgressMiddleLinePaint = r4;
        r4.setColor(this.mMiddleLineColor);
        this.mProgressMiddleLinePaint.setStrokeCap(Paint.Cap.ROUND);
        this.mProgressMiddleLinePaint.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_middle_wheel_progress_line));
    }

    private void onScrollEvent(MotionEvent r3, float r4) {
        this.mTotalScrollDistance -= r4;
        postInvalidate();
        this.mLastTouchedPosition = r3.getX();
        ScrollingListener r5 = this.mScrollingListener;
        if (r5 == null) goto L6;
        r5.onScroll(-r4, this.mTotalScrollDistance);
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        r12.getClipBounds(this.mCanvasClipBounds);
        int r3 = this.mCanvasClipBounds.width();
        int r4 = this.mProgressLineWidth;
        int r5 = this.mProgressLineMargin;
        int r6 = r3 / (r4 + r5);
        float r7 = this.mTotalScrollDistance % (r5 + r4);
        int r8 = 0;
    L3:
        if (r8 >= r6) goto L12;
        int r9 = r6 / 4;
        if (r8 >= r9) goto L8;
        this.mProgressLinePaint.setAlpha((int) ((r8 / r9) * 255.0f));
    L11:
        float r10 = -r7;
        Rect r11 = this.mCanvasClipBounds;
        float r13 = (r11.left + r10) + ((this.mProgressLineWidth + this.mProgressLineMargin) * r8);
        float r14 = r11.centerY() - (this.mProgressLineHeight / 4.0f);
        Rect r15 = this.mCanvasClipBounds;
        r12.drawLine(r13, r14, (r10 + r15.left) + ((this.mProgressLineWidth + this.mProgressLineMargin) * r8), r15.centerY() + (this.mProgressLineHeight / 4.0f), this.mProgressLinePaint);
        r8 = r8 + 1;
        goto L3
    L8:
        if (r8 <= ((r6 * 3) / 4)) goto L10;
        this.mProgressLinePaint.setAlpha((int) (((r6 - r8) / r9) * 255.0f));
        goto L11
    L10:
        this.mProgressLinePaint.setAlpha(255);
        goto L11
    L12:
        r12.drawLine(this.mCanvasClipBounds.centerX(), this.mCanvasClipBounds.centerY() - (this.mProgressLineHeight / 2.0f), this.mCanvasClipBounds.centerX(), (this.mProgressLineHeight / 2.0f) + this.mCanvasClipBounds.centerY(), this.mProgressMiddleLinePaint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        int r3 = r4.getAction();
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L6;
        ScrollingListener r5 = this.mScrollingListener;
        if (r5 == null) goto L20;
        this.mScrollStarted = false;
        r5.onScrollEnd();
    L20:
        return true;
    L6:
        if (r3 != 2) goto L20;
        float r6 = r4.getX() - this.mLastTouchedPosition;
        if (r6 == 0.0f) goto L20;
        if (this.mScrollStarted == true) goto L15;
        this.mScrollStarted = true;
        ScrollingListener r7 = this.mScrollingListener;
        if (r7 == null) goto L15;
        r7.onScrollStart();
    L15:
        onScrollEvent(r4, r6);
        goto L20
    L19:
        this.mLastTouchedPosition = r4.getX();
        goto L20
    }

    public void setMiddleLineColor(@ColorInt int r3) {
        this.mMiddleLineColor = r3;
        invalidate();
    }

    public void setScrollingListener(ScrollingListener r3) {
        this.mScrollingListener = r3;
    }

    public HorizontalProgressWheelView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public HorizontalProgressWheelView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mCanvasClipBounds = new Rect();
        init();
    }

    @TargetApi(21)
    public HorizontalProgressWheelView(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mCanvasClipBounds = new Rect();
    }
}
