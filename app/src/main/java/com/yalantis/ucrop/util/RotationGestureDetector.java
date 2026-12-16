package com.yalantis.ucrop.util;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class RotationGestureDetector {
    private static final int INVALID_POINTER_INDEX = -1;
    private float fX;
    private float fY;
    private float mAngle;
    private boolean mIsFirstTouch;
    private OnRotationGestureListener mListener;
    private int mPointerIndex1;
    private int mPointerIndex2;
    private float sX;
    private float sY;

    public interface OnRotationGestureListener {
        boolean onRotation(RotationGestureDetector r3);
    }

    public static class SimpleOnRotationGestureListener implements OnRotationGestureListener {
        public SimpleOnRotationGestureListener() {
        }

        @Override // com.yalantis.ucrop.util.RotationGestureDetector.OnRotationGestureListener
        public boolean onRotation(RotationGestureDetector r3) {
            return false;
        }
    }

    public RotationGestureDetector(OnRotationGestureListener r3) {
        this.mListener = r3;
        this.mPointerIndex1 = -1;
        this.mPointerIndex2 = -1;
    }

    private float calculateAngleBetweenLines(float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
        return calculateAngleDelta((float) Math.toDegrees((float) Math.atan2(r4 - r6, r3 - r5)), (float) Math.toDegrees((float) Math.atan2(r8 - r10, r7 - r9)));
    }

    private float calculateAngleDelta(float r3, float r4) {
        float r5 = (r4 % 360.0f) - (r3 % 360.0f);
        this.mAngle = r5;
        if (r5 >= (-180.0f)) goto L6;
        this.mAngle = r5 + 360.0f;
    L9:
        return this.mAngle;
    L6:
        if (r5 <= 180.0f) goto L9;
        this.mAngle = r5 - 360.0f;
        goto L9
    }

    public float getAngle() {
        return this.mAngle;
    }

    public boolean onTouchEvent(@NonNull MotionEvent r14) {
        int r3 = r14.getActionMasked();
        if (r3 != 0) goto L5;
        this.sX = r14.getX();
        this.sY = r14.getY();
        this.mPointerIndex1 = r14.findPointerIndex(r14.getPointerId(0));
        this.mAngle = 0.0f;
        this.mIsFirstTouch = true;
    L31:
        return true;
    L5:
        if (r3 != 1) goto L7;
        this.mPointerIndex1 = -1;
        goto L31
    L7:
        if (r3 == 2) goto L16;
        if (r3 != 5) goto L11;
        this.fX = r14.getX();
        this.fY = r14.getY();
        this.mPointerIndex2 = r14.findPointerIndex(r14.getPointerId(r14.getActionIndex()));
        this.mAngle = 0.0f;
        this.mIsFirstTouch = true;
        goto L31
    L11:
        if (r3 != 6) goto L31;
        this.mPointerIndex2 = -1;
        goto L31
    L16:
        if (this.mPointerIndex1 == (-1)) goto L31;
        if (this.mPointerIndex2 == (-1)) goto L31;
        if (r14.getPointerCount() <= this.mPointerIndex2) goto L31;
        float r11 = r14.getX(this.mPointerIndex1);
        float r12 = r14.getY(this.mPointerIndex1);
        float r9 = r14.getX(this.mPointerIndex2);
        float r10 = r14.getY(this.mPointerIndex2);
        if (this.mIsFirstTouch == false) goto L24;
        this.mAngle = 0.0f;
        this.mIsFirstTouch = false;
        RotationGestureDetector r4 = this;
    L25:
        OnRotationGestureListener r15 = r4.mListener;
        if (r15 == null) goto L28;
        r15.onRotation(this);
    L28:
        r4.fX = r9;
        r4.fY = r10;
        r4.sX = r11;
        r4.sY = r12;
        goto L31
    L24:
        calculateAngleBetweenLines(this.fX, this.fY, this.sX, this.sY, r9, r10, r11, r12);
        r4 = this;
        goto L25
    }
}
