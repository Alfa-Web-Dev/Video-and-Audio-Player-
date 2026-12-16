package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ViewCompat;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    private static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    private static final float EPSILON = 1.0E-5f;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_NEVER_TO_END = 7;
    public static final int TOUCH_UP_NEVER_TO_START = 6;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    private long mAnimationStartTime;
    private int mBeginState;
    private RectF mBoundsCheck;
    int mCurrentState;
    int mDebugPath;
    private DecelerateInterpolator mDecelerateLogic;
    private ArrayList<MotionHelper> mDecoratorsHelpers;
    private boolean mDelayedApply;
    private DesignTool mDesignTool;
    DevModeDraw mDevModeDraw;
    private int mEndState;
    int mEndWrapHeight;
    int mEndWrapWidth;
    boolean mFirstDown;
    HashMap<View, MotionController> mFrameArrayList;
    private int mFrames;
    int mHeightMeasureMode;
    private boolean mInLayout;
    private boolean mInRotation;
    boolean mInTransition;
    boolean mIndirectTransition;
    private boolean mInteractionEnabled;
    Interpolator mInterpolator;
    private Matrix mInverseMatrix;
    boolean mIsAnimating;
    private boolean mKeepAnimating;
    private KeyCache mKeyCache;
    private long mLastDrawTime;
    private float mLastFps;
    private int mLastHeightMeasureSpec;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    private float mLastPos;
    float mLastVelocity;
    private int mLastWidthMeasureSpec;
    private float mLastY;
    private float mListenerPosition;
    private int mListenerState;
    protected boolean mMeasureDuringTransition;
    Model mModel;
    private boolean mNeedsFireTransitionCompleted;
    int mOldHeight;
    int mOldWidth;
    private Runnable mOnComplete;
    private ArrayList<MotionHelper> mOnHideHelpers;
    private ArrayList<MotionHelper> mOnShowHelpers;
    float mPostInterpolationPosition;
    HashMap<View, ViewState> mPreRotate;
    private int mPreRotateHeight;
    private int mPreRotateWidth;
    private int mPreviouseRotation;
    Interpolator mProgressInterpolator;
    private View mRegionView;
    int mRotatMode;
    MotionScene mScene;
    private int[] mScheduledTransitionTo;
    int mScheduledTransitions;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    private StateCache mStateCache;
    private StopLogic mStopLogic;
    Rect mTempRect;
    private boolean mTemporalInterpolator;
    ArrayList<Integer> mTransitionCompleted;
    private float mTransitionDuration;
    float mTransitionGoalPosition;
    private boolean mTransitionInstantly;
    float mTransitionLastPosition;
    private long mTransitionLastTime;
    private TransitionListener mTransitionListener;
    private CopyOnWriteArrayList<TransitionListener> mTransitionListeners;
    float mTransitionPosition;
    TransitionState mTransitionState;
    boolean mUndergoingMotion;
    int mWidthMeasureMode;

    class DecelerateInterpolator extends MotionInterpolator {
        float mCurrentP;
        float mInitialV;
        float mMaxA;
        final /* synthetic */ MotionLayout this$0;

        DecelerateInterpolator(MotionLayout r3) {
            this.this$0 = r3;
            this.mInitialV = 0.0f;
            this.mCurrentP = 0.0f;
        }

        public void config(float r3, float r4, float r5) {
            this.mInitialV = r3;
            this.mCurrentP = r4;
            this.mMaxA = r5;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float r6) {
            float r3 = this.mInitialV;
            if (r3 <= 0.0f) goto L10;
            float r4 = this.mMaxA;
            if ((r3 / r4) >= r6) goto L7;
            r6 = r3 / r4;
        L7:
            float r5 = r3 - (r4 * r6);
            this.this$0.mLastVelocity = r5;
            float r7 = (r3 * r6) - (((r4 * r6) * r6) / 2.0f);
            float r8 = this.mCurrentP;
        L9:
            return r7 + r8;
        L10:
            float r9 = this.mMaxA;
            if (((-r3) / r9) >= r6) goto L13;
            r6 = (-r3) / r9;
        L13:
            float r10 = (r9 * r6) + r3;
            this.this$0.mLastVelocity = r10;
            r7 = (r3 * r6) + (((r9 * r6) * r6) / 2.0f);
            r8 = this.mCurrentP;
            goto L9
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        public float getVelocity() {
            return this.this$0.mLastVelocity;
        }
    }

    private class DevModeDraw {
        private static final int DEBUG_PATH_TICKS_PER_MS = 16;
        Rect mBounds;
        DashPathEffect mDashPathEffect;
        final int mDiamondSize;
        Paint mFillPaint;
        final int mGraphColor;
        int mKeyFrameCount;
        float[] mKeyFramePoints;
        final int mKeyframeColor;
        Paint mPaint;
        Paint mPaintGraph;
        Paint mPaintKeyframes;
        Path mPath;
        int[] mPathMode;
        float[] mPoints;
        boolean mPresentationMode;
        private float[] mRectangle;
        final int mRedColor;
        final int mShadowColor;
        int mShadowTranslate;
        Paint mTextPaint;
        final /* synthetic */ MotionLayout this$0;

        DevModeDraw(MotionLayout r7) {
            this.this$0 = r7;
            this.mRedColor = -21965;
            this.mKeyframeColor = -2067046;
            this.mGraphColor = -13391360;
            this.mShadowColor = 1996488704;
            this.mDiamondSize = 10;
            this.mBounds = new Rect();
            this.mPresentationMode = false;
            this.mShadowTranslate = 1;
            Paint r4 = new Paint();
            this.mPaint = r4;
            r4.setAntiAlias(true);
            this.mPaint.setColor(-21965);
            this.mPaint.setStrokeWidth(2.0f);
            Paint r3 = this.mPaint;
            Paint.Style r5 = Paint.Style.STROKE;
            r3.setStyle(r5);
            Paint r6 = new Paint();
            this.mPaintKeyframes = r6;
            r6.setAntiAlias(true);
            this.mPaintKeyframes.setColor(-2067046);
            this.mPaintKeyframes.setStrokeWidth(2.0f);
            this.mPaintKeyframes.setStyle(r5);
            Paint r8 = new Paint();
            this.mPaintGraph = r8;
            r8.setAntiAlias(true);
            this.mPaintGraph.setColor(-13391360);
            this.mPaintGraph.setStrokeWidth(2.0f);
            this.mPaintGraph.setStyle(r5);
            Paint r9 = new Paint();
            this.mTextPaint = r9;
            r9.setAntiAlias(true);
            this.mTextPaint.setColor(-13391360);
            this.mTextPaint.setTextSize(r7.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.mRectangle = new float[8];
            Paint r10 = new Paint();
            this.mFillPaint = r10;
            r10.setAntiAlias(true);
            DashPathEffect r11 = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.mDashPathEffect = r11;
            this.mPaintGraph.setPathEffect(r11);
            this.mKeyFramePoints = new float[100];
            this.mPathMode = new int[50];
            if (this.mPresentationMode == false) goto L6;
            this.mPaint.setStrokeWidth(8.0f);
            this.mFillPaint.setStrokeWidth(8.0f);
            this.mPaintKeyframes.setStrokeWidth(8.0f);
            this.mShadowTranslate = 4;
            return;
        }

        private void drawBasicPath(Canvas r3) {
            r3.drawLines(this.mPoints, this.mPaint);
        }

        private void drawPathAsConfigured(Canvas r6) {
            int r3 = 0;
            boolean r4 = false;
            boolean r5 = false;
        L4:
            if (r3 >= this.mKeyFrameCount) goto L11;
            int r7 = this.mPathMode[r3];
            if (r7 != 1) goto L8;
            r4 = true;
        L8:
            if (r7 != 0) goto L10;
            r5 = true;
        L10:
            r3 = r3 + 1;
            goto L4
        L11:
            if (r4 == false) goto L13;
            drawPathRelative(r6);
        L13:
            if (r5 == false) goto L19;
            drawPathCartesian(r6);
            return;
        }

        private void drawPathCartesian(Canvas r19) {
            float[] r3 = this.mPoints;
            float r4 = r3[0];
            float r5 = r3[1];
            float r6 = r3[r3.length - 2];
            float r7 = r3[r3.length - 1];
            r19.drawLine(Math.min(r4, r6), Math.max(r5, r7), Math.max(r4, r6), Math.max(r5, r7), this.mPaintGraph);
            r19.drawLine(Math.min(r4, r6), Math.min(r5, r7), Math.min(r4, r6), Math.max(r5, r7), this.mPaintGraph);
        }

        private void drawPathCartesianTicks(Canvas r18, float r19, float r20) {
            float[] r3 = this.mPoints;
            float r4 = r3[0];
            float r7 = r3[1];
            float r5 = r3[r3.length - 2];
            float r8 = r3[r3.length - 1];
            float r6 = Math.min(r4, r5);
            float r9 = Math.max(r7, r8);
            float r10 = r19 - Math.min(r4, r5);
            float r11 = Math.max(r7, r8) - r20;
            String r12 = "" + (((int) (((double) ((r10 * 100.0f) / Math.abs(r5 - r4))) + 0.5d)) / 100.0f);
            getTextBounds(r12, this.mTextPaint);
            r18.drawText(r12, ((r10 / 2.0f) - (this.mBounds.width() / 2)) + r6, r20 - 20.0f, this.mTextPaint);
            r18.drawLine(r19, r20, Math.min(r4, r5), r20, this.mPaintGraph);
            String r13 = "" + (((int) (((double) ((r11 * 100.0f) / Math.abs(r8 - r7))) + 0.5d)) / 100.0f);
            getTextBounds(r13, this.mTextPaint);
            r18.drawText(r13, r19 + 5.0f, r9 - ((r11 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            r18.drawLine(r19, r20, r19, Math.max(r7, r8), this.mPaintGraph);
        }

        private void drawPathRelative(Canvas r9) {
            float[] r3 = this.mPoints;
            r9.drawLine(r3[0], r3[1], r3[r3.length - 2], r3[r3.length - 1], this.mPaintGraph);
        }

        private void drawPathRelativeTicks(Canvas r13, float r14, float r15) {
            float[] r3 = this.mPoints;
            float r4 = r3[0];
            float r5 = r3[1];
            float r6 = r3[r3.length - 2];
            float r7 = r3[r3.length - 1];
            float r8 = (float) Math.hypot(r4 - r6, r5 - r7);
            float r9 = r6 - r4;
            float r10 = r7 - r5;
            float r11 = (((r14 - r4) * r9) + ((r15 - r5) * r10)) / (r8 * r8);
            float r12 = r4 + (r9 * r11);
            float r16 = r5 + (r11 * r10);
            Path r17 = new Path();
            r17.moveTo(r14, r15);
            r17.lineTo(r12, r16);
            float r18 = (float) Math.hypot(r12 - r14, r16 - r15);
            String r19 = "" + (((int) ((r18 * 100.0f) / r8)) / 100.0f);
            getTextBounds(r19, this.mTextPaint);
            r13.drawTextOnPath(r19, r17, (r18 / 2.0f) - (this.mBounds.width() / 2), -20.0f, this.mTextPaint);
            r13.drawLine(r14, r15, r12, r16, this.mPaintGraph);
        }

        private void drawPathScreenTicks(Canvas r14, float r15, float r16, int r17, int r18) {
            String r3 = "" + (((int) (((double) (((r15 - (r17 / 2)) * 100.0f) / (this.this$0.getWidth() - r17))) + 0.5d)) / 100.0f);
            getTextBounds(r3, this.mTextPaint);
            r14.drawText(r3, ((r15 / 2.0f) - (this.mBounds.width() / 2)) + 0.0f, r16 - 20.0f, this.mTextPaint);
            r14.drawLine(r15, r16, Math.min(0.0f, 1.0f), r16, this.mPaintGraph);
            String r4 = "" + (((int) (((double) (((r16 - (r18 / 2)) * 100.0f) / (this.this$0.getHeight() - r18))) + 0.5d)) / 100.0f);
            getTextBounds(r4, this.mTextPaint);
            r14.drawText(r4, 5.0f + r15, 0.0f - ((r16 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            r14.drawLine(r15, r16, r15, Math.max(0.0f, 1.0f), this.mPaintGraph);
        }

        private void drawRectangle(Canvas r7, MotionController r8) {
            this.mPath.reset();
            int r3 = 0;
        L4:
            if (r3 > 50) goto L6;
            r8.buildRect(r3 / 50, this.mRectangle, 0);
            Path r4 = this.mPath;
            float[] r5 = this.mRectangle;
            r4.moveTo(r5[0], r5[1]);
            Path r6 = this.mPath;
            float[] r9 = this.mRectangle;
            r6.lineTo(r9[2], r9[3]);
            Path r10 = this.mPath;
            float[] r11 = this.mRectangle;
            r10.lineTo(r11[4], r11[5]);
            Path r12 = this.mPath;
            float[] r13 = this.mRectangle;
            r12.lineTo(r13[6], r13[7]);
            this.mPath.close();
            r3 = r3 + 1;
            goto L4
        L6:
            this.mPaint.setColor(1140850688);
            r7.translate(2.0f, 2.0f);
            r7.drawPath(this.mPath, this.mPaint);
            r7.translate(-2.0f, -2.0f);
            this.mPaint.setColor(SupportMenu.CATEGORY_MASK);
            r7.drawPath(this.mPath, this.mPaint);
        }

        private void drawTicks(Canvas r17, int r18, int r19, MotionController r20) {
            View r3 = r20.mView;
            if (r3 == null) goto L5;
            int r4 = r3.getWidth();
            int r5 = r20.mView.getHeight();
        L6:
            int r10 = 1;
        L8:
            if (r10 >= (r19 - 1)) goto L34;
            if (r18 == 4) goto L12;
        L14:
            float[] r6 = this.mKeyFramePoints;
            int r12 = r10 * 2;
            float r13 = r6[r12];
            float r14 = r6[r12 + 1];
            this.mPath.reset();
            this.mPath.moveTo(r13, r14 + 10.0f);
            this.mPath.lineTo(r13 + 10.0f, r14);
            this.mPath.lineTo(r13, r14 - 10.0f);
            this.mPath.lineTo(r13 - 10.0f, r14);
            this.mPath.close();
            int r7 = r10 - 1;
            r20.getKeyFrame(r7);
            if (r18 != 4) goto L24;
            int r8 = this.mPathMode[r7];
            if (r8 != 1) goto L19;
            drawPathRelativeTicks(r17, r13 - 0.0f, r14 - 0.0f);
        L23:
            r17.drawPath(this.mPath, this.mFillPaint);
            goto L24
        L19:
            if (r8 != 0) goto L21;
            drawPathCartesianTicks(r17, r13 - 0.0f, r14 - 0.0f);
            goto L23
        L21:
            if (r8 != 2) goto L23;
            drawPathScreenTicks(r17, r13 - 0.0f, r14 - 0.0f, r4, r5);
        L24:
            if (r18 != 2) goto L27;
            drawPathRelativeTicks(r17, r13 - 0.0f, r14 - 0.0f);
        L27:
            if (r18 != 3) goto L30;
            drawPathCartesianTicks(r17, r13 - 0.0f, r14 - 0.0f);
        L30:
            if (r18 != 6) goto L32;
            drawPathScreenTicks(r17, r13 - 0.0f, r14 - 0.0f, r4, r5);
        L32:
            r17.drawPath(this.mPath, this.mFillPaint);
        L33:
            r10 = r10 + 1;
            goto L8
        L12:
            if (this.mPathMode[r10 - 1] != 0) goto L14;
        L34:
            float[] r9 = this.mPoints;
            if (r9.length <= 1) goto L41;
            r17.drawCircle(r9[0], r9[1], 8.0f, this.mPaintKeyframes);
            float[] r11 = this.mPoints;
            r17.drawCircle(r11[r11.length - 2], r11[r11.length - 1], 8.0f, this.mPaintKeyframes);
            return;
        L41:
            return;
        L5:
            r4 = 0;
            r5 = 0;
            goto L6
        }

        private void drawTranslation(Canvas r13, float r14, float r15, float r16, float r17) {
            r13.drawRect(r14, r15, r16, r17, this.mPaintGraph);
            r13.drawLine(r14, r15, r16, r17, this.mPaintGraph);
        }

        public void draw(Canvas r6, HashMap<View, MotionController> r7, int r8, int r9) {
            if (r7 != null) goto L4;
            return;
        L4:
            if (r7.size() == 0) goto L42;
            r6.save();
            if (this.this$0.isInEditMode() == false) goto L9;
        L11:
            Iterator<MotionController> r10 = r7.values().iterator();
        L13:
            if (r10.hasNext() == false) goto L30;
            MotionController r3 = r10.next();
            int r4 = r3.getDrawPath();
            if (r9 <= 0) goto L18;
            if (r4 != 0) goto L18;
            r4 = 1;
        L18:
            if (r4 == 0) goto L13;
            this.mKeyFrameCount = r3.buildKeyFrames(this.mKeyFramePoints, this.mPathMode);
            if (r4 < 1) goto L13;
            int r5 = r8 / 16;
            float[] r11 = this.mPoints;
            if (r11 != null) goto L25;
        L26:
            this.mPoints = new float[r5 * 2];
            this.mPath = new Path();
        L27:
            int r12 = this.mShadowTranslate;
            r6.translate(r12, r12);
            this.mPaint.setColor(1996488704);
            this.mFillPaint.setColor(1996488704);
            this.mPaintKeyframes.setColor(1996488704);
            this.mPaintGraph.setColor(1996488704);
            r3.buildPath(this.mPoints, r5);
            drawAll(r6, r4, this.mKeyFrameCount, r3);
            this.mPaint.setColor(-21965);
            this.mPaintKeyframes.setColor(-2067046);
            this.mFillPaint.setColor(-2067046);
            this.mPaintGraph.setColor(-13391360);
            int r13 = this.mShadowTranslate;
            r6.translate(-r13, -r13);
            drawAll(r6, r4, this.mKeyFrameCount, r3);
            if (r4 != 5) goto L13;
            drawRectangle(r6, r3);
            goto L13
        L25:
            if (r11.length == (r5 * 2)) goto L27;
        L30:
            r6.restore();
            return;
        L9:
            if ((r9 & 1) != 2) goto L11;
            String r14 = this.this$0.getContext().getResources().getResourceName(MotionLayout.access$100(this.this$0)) + ":" + this.this$0.getProgress();
            r6.drawText(r14, 10.0f, this.this$0.getHeight() - 30, this.mTextPaint);
            r6.drawText(r14, 11.0f, this.this$0.getHeight() - 29, this.mPaint);
            goto L11
        }

        public void drawAll(Canvas r3, int r4, int r5, MotionController r6) {
            if (r4 != 4) goto L6;
            drawPathAsConfigured(r3);
        L6:
            if (r4 != 2) goto L9;
            drawPathRelative(r3);
        L9:
            if (r4 != 3) goto L11;
            drawPathCartesian(r3);
        L11:
            drawBasicPath(r3);
            drawTicks(r3, r4, r5, r6);
        }

        void getTextBounds(String r4, Paint r5) {
            r5.getTextBounds(r4, 0, r4.length(), this.mBounds);
        }
    }

    class Model {
        ConstraintSet mEnd;
        int mEndId;
        ConstraintWidgetContainer mLayoutEnd;
        ConstraintWidgetContainer mLayoutStart;
        ConstraintSet mStart;
        int mStartId;
        final /* synthetic */ MotionLayout this$0;

        Model(MotionLayout r3) {
            this.this$0 = r3;
            this.mLayoutStart = new ConstraintWidgetContainer();
            this.mLayoutEnd = new ConstraintWidgetContainer();
            this.mStart = null;
            this.mEnd = null;
        }

        private void computeStartEndSize(int r6, int r7) {
            int r3 = this.this$0.getOptimizationLevel();
            MotionLayout r4 = this.this$0;
            if (r4.mCurrentState != r4.getStartState()) goto L27;
            MotionLayout r5 = this.this$0;
            ConstraintWidgetContainer r8 = this.mLayoutEnd;
            ConstraintSet r9 = this.mEnd;
            if (r9 != null) goto L7;
        L10:
            int r10 = r6;
        L11:
            if (r9 != null) goto L13;
        L16:
            int r11 = r7;
        L17:
            MotionLayout.access$1600(r5, r8, r3, r10, r11);
            ConstraintSet r12 = this.mStart;
            if (r12 == null) goto L50;
            MotionLayout r13 = this.this$0;
            ConstraintWidgetContainer r14 = this.mLayoutStart;
            int r15 = r12.mRotate;
            if (r15 != 0) goto L22;
            int r16 = r6;
        L23:
            if (r15 != 0) goto L25;
            r6 = r7;
        L25:
            MotionLayout.access$1700(r13, r14, r3, r16, r6);
            return;
        L22:
            r16 = r7;
            goto L23
        L50:
            return;
        L13:
            if (r9.mRotate == 0) goto L16;
            r11 = r6;
            goto L17
        L7:
            if (r9.mRotate == 0) goto L10;
            r10 = r7;
            goto L11
        L27:
            ConstraintSet r17 = this.mStart;
            if (r17 == null) goto L37;
            MotionLayout r18 = this.this$0;
            ConstraintWidgetContainer r19 = this.mLayoutStart;
            int r20 = r17.mRotate;
            if (r20 != 0) goto L32;
            int r21 = r6;
        L33:
            if (r20 != 0) goto L35;
            int r22 = r7;
        L36:
            MotionLayout.access$1800(r18, r19, r3, r21, r22);
            goto L37
        L35:
            r22 = r6;
            goto L36
        L32:
            r21 = r7;
        L37:
            MotionLayout r23 = this.this$0;
            ConstraintWidgetContainer r24 = this.mLayoutEnd;
            ConstraintSet r25 = this.mEnd;
            if (r25 != null) goto L40;
        L43:
            int r26 = r6;
        L44:
            if (r25 != null) goto L46;
        L47:
            r6 = r7;
        L48:
            MotionLayout.access$1900(r23, r24, r3, r26, r6);
            return;
        L46:
            if (r25.mRotate != 0) goto L48;
        L40:
            if (r25.mRotate == 0) goto L43;
            r26 = r7;
            goto L44
        }

        @SuppressLint({"LogConditional"})
        private void debugLayout(String r11, ConstraintWidgetContainer r12) {
            String r3 = r11 + " " + Debug.getName((View) r12.getCompanionWidget());
            Log.v(MotionLayout.TAG, r3 + "  ========= " + r12);
            int r4 = r12.getChildren().size();
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L23;
            String r6 = r3 + "[" + r5 + "] ";
            ConstraintWidget r7 = r12.getChildren().get(r5);
            StringBuilder r8 = new StringBuilder();
            r8.append("");
            String r9 = "_";
            if (r7.mTop.mTarget == null) goto L7;
            String r10 = "T";
        L8:
            r8.append(r10);
            String r13 = r8.toString();
            StringBuilder r14 = new StringBuilder();
            r14.append(r13);
            if (r7.mBottom.mTarget == null) goto L11;
            String r15 = "B";
        L12:
            r14.append(r15);
            String r16 = r14.toString();
            StringBuilder r17 = new StringBuilder();
            r17.append(r16);
            if (r7.mLeft.mTarget == null) goto L15;
            String r18 = "L";
        L16:
            r17.append(r18);
            String r19 = r17.toString();
            StringBuilder r20 = new StringBuilder();
            r20.append(r19);
            if (r7.mRight.mTarget == null) goto L19;
            r9 = "R";
        L19:
            r20.append(r9);
            String r21 = r20.toString();
            View r22 = (View) r7.getCompanionWidget();
            String r23 = Debug.getName(r22);
            if ((r22 instanceof TextView) == false) goto L22;
            r23 = r23 + "(" + ((TextView) r22).getText() + ")";
        L22:
            Log.v(MotionLayout.TAG, r6 + "  " + r23 + " " + r7 + " " + r21);
            r5 = r5 + 1;
            goto L3
        L15:
            r18 = "_";
            goto L16
        L11:
            r15 = "_";
            goto L12
        L7:
            r10 = "_";
            goto L8
        L23:
            Log.v(MotionLayout.TAG, r3 + " done. ");
        }

        @SuppressLint({"LogConditional"})
        private void debugLayoutParam(String r5, ConstraintLayout.LayoutParams r6) {
            StringBuilder r3 = new StringBuilder();
            r3.append(" ");
            if (r6.startToStart == (-1)) goto L5;
            String r4 = "SS";
        L6:
            r3.append(r4);
            String r7 = r3.toString();
            StringBuilder r8 = new StringBuilder();
            r8.append(r7);
            String r9 = "|__";
            if (r6.startToEnd == (-1)) goto L9;
            String r10 = "|SE";
        L10:
            r8.append(r10);
            String r11 = r8.toString();
            StringBuilder r12 = new StringBuilder();
            r12.append(r11);
            if (r6.endToStart == (-1)) goto L13;
            String r13 = "|ES";
        L14:
            r12.append(r13);
            String r14 = r12.toString();
            StringBuilder r15 = new StringBuilder();
            r15.append(r14);
            if (r6.endToEnd == (-1)) goto L17;
            String r16 = "|EE";
        L18:
            r15.append(r16);
            String r17 = r15.toString();
            StringBuilder r18 = new StringBuilder();
            r18.append(r17);
            if (r6.leftToLeft == (-1)) goto L21;
            String r19 = "|LL";
        L22:
            r18.append(r19);
            String r20 = r18.toString();
            StringBuilder r21 = new StringBuilder();
            r21.append(r20);
            if (r6.leftToRight == (-1)) goto L25;
            String r22 = "|LR";
        L26:
            r21.append(r22);
            String r23 = r21.toString();
            StringBuilder r24 = new StringBuilder();
            r24.append(r23);
            if (r6.rightToLeft == (-1)) goto L29;
            String r25 = "|RL";
        L30:
            r24.append(r25);
            String r26 = r24.toString();
            StringBuilder r27 = new StringBuilder();
            r27.append(r26);
            if (r6.rightToRight == (-1)) goto L33;
            String r28 = "|RR";
        L34:
            r27.append(r28);
            String r29 = r27.toString();
            StringBuilder r30 = new StringBuilder();
            r30.append(r29);
            if (r6.topToTop == (-1)) goto L37;
            String r31 = "|TT";
        L38:
            r30.append(r31);
            String r32 = r30.toString();
            StringBuilder r33 = new StringBuilder();
            r33.append(r32);
            if (r6.topToBottom == (-1)) goto L41;
            String r34 = "|TB";
        L42:
            r33.append(r34);
            String r35 = r33.toString();
            StringBuilder r36 = new StringBuilder();
            r36.append(r35);
            if (r6.bottomToTop == (-1)) goto L45;
            String r37 = "|BT";
        L46:
            r36.append(r37);
            String r38 = r36.toString();
            StringBuilder r39 = new StringBuilder();
            r39.append(r38);
            if (r6.bottomToBottom == (-1)) goto L49;
            r9 = "|BB";
        L49:
            r39.append(r9);
            Log.v(MotionLayout.TAG, r5 + r39.toString());
            return;
        L45:
            r37 = "|__";
            goto L46
        L41:
            r34 = "|__";
            goto L42
        L37:
            r31 = "|__";
            goto L38
        L33:
            r28 = "|__";
            goto L34
        L29:
            r25 = "|__";
            goto L30
        L25:
            r22 = "|__";
            goto L26
        L21:
            r19 = "|__";
            goto L22
        L17:
            r16 = "|__";
            goto L18
        L13:
            r13 = "|__";
            goto L14
        L9:
            r10 = "|__";
            goto L10
        L5:
            r4 = "__";
            goto L6
        }

        @SuppressLint({"LogConditional"})
        private void debugWidget(String r8, ConstraintWidget r9) {
            StringBuilder r3 = new StringBuilder();
            r3.append(" ");
            String r4 = "B";
            String r5 = "__";
            if (r9.mTop.mTarget == null) goto L9;
            StringBuilder r6 = new StringBuilder();
            r6.append("T");
            if (r9.mTop.mTarget.mType != ConstraintAnchor.Type.TOP) goto L7;
            String r7 = "T";
        L8:
            r6.append(r7);
            String r10 = r6.toString();
        L10:
            r3.append(r10);
            String r11 = r3.toString();
            StringBuilder r12 = new StringBuilder();
            r12.append(r11);
            if (r9.mBottom.mTarget == null) goto L16;
            StringBuilder r13 = new StringBuilder();
            r13.append("B");
            if (r9.mBottom.mTarget.mType != ConstraintAnchor.Type.TOP) goto L15;
            r4 = "T";
        L15:
            r13.append(r4);
            String r14 = r13.toString();
        L17:
            r12.append(r14);
            String r15 = r12.toString();
            StringBuilder r16 = new StringBuilder();
            r16.append(r15);
            String r17 = "R";
            if (r9.mLeft.mTarget == null) goto L24;
            StringBuilder r18 = new StringBuilder();
            r18.append("L");
            if (r9.mLeft.mTarget.mType != ConstraintAnchor.Type.LEFT) goto L22;
            String r19 = "L";
        L23:
            r18.append(r19);
            String r20 = r18.toString();
        L25:
            r16.append(r20);
            String r21 = r16.toString();
            StringBuilder r22 = new StringBuilder();
            r22.append(r21);
            if (r9.mRight.mTarget == null) goto L31;
            StringBuilder r23 = new StringBuilder();
            r23.append("R");
            if (r9.mRight.mTarget.mType != ConstraintAnchor.Type.LEFT) goto L30;
            r17 = "L";
        L30:
            r23.append(r17);
            r5 = r23.toString();
        L31:
            r22.append(r5);
            Log.v(MotionLayout.TAG, r8 + r22.toString() + " ---  " + r9);
            return;
        L22:
            r19 = "R";
            goto L23
        L24:
            r20 = "__";
            goto L25
        L16:
            r14 = "__";
            goto L17
        L7:
            r7 = "B";
            goto L8
        L9:
            r10 = "__";
            goto L10
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void setupConstraintWidget(ConstraintWidgetContainer r9, ConstraintSet r10) {
            SparseArray<ConstraintWidget> r5 = new SparseArray();
            Constraints.LayoutParams r4 = new Constraints.LayoutParams(-2, -2);
            r5.clear();
            r5.put(0, r9);
            r5.put(this.this$0.getId(), r9);
            if (r10 != null) goto L5;
        L7:
            Iterator<ConstraintWidget> r3 = r9.getChildren().iterator();
        L9:
            if (r3.hasNext() == false) goto L11;
            ConstraintWidget r6 = r3.next();
            r6.setAnimated(true);
            r5.put(((View) r6.getCompanionWidget()).getId(), r6);
            goto L9
        L11:
            Iterator<ConstraintWidget> r7 = r9.getChildren().iterator();
        L13:
            if (r7.hasNext() == false) goto L23;
            ConstraintWidget r8 = r7.next();
            View r11 = (View) r8.getCompanionWidget();
            r10.applyToLayoutParams(r11.getId(), r4);
            r8.setWidth(r10.getWidth(r11.getId()));
            r8.setHeight(r10.getHeight(r11.getId()));
            if ((r11 instanceof ConstraintHelper) == false) goto L19;
            r10.applyToHelper((ConstraintHelper) r11, r8, r4, r5);
            if ((r11 instanceof Barrier) == false) goto L19;
            ((Barrier) r11).validateParams();
        L19:
            r4.resolveLayoutDirection(this.this$0.getLayoutDirection());
            MotionLayout.access$1100(this.this$0, false, r11, r8, r4, r5);
            if (r10.getVisibilityMode(r11.getId()) == 1) goto L21;
            r8.setVisibility(r10.getVisibility(r11.getId()));
            goto L13
        L21:
            r8.setVisibility(r11.getVisibility());
            goto L13
        L23:
            Iterator<ConstraintWidget> r12 = r9.getChildren().iterator();
        L25:
            if (r12.hasNext() == false) goto L29;
            ConstraintWidget r13 = r12.next();
            if ((r13 instanceof VirtualLayout) == false) goto L25;
            ConstraintHelper r14 = (ConstraintHelper) r13.getCompanionWidget();
            Helper r15 = (Helper) r13;
            r14.updatePreLayout(r9, r15, r5);
            ((VirtualLayout) r15).captureWidgets();
            goto L25
        L29:
            return;
        L5:
            if (r10.mRotate == 0) goto L7;
            MotionLayout r16 = this.this$0;
            MotionLayout.access$1000(r16, this.mLayoutEnd, r16.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(this.this$0.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.this$0.getWidth(), 1073741824));
            goto L7
        }

        public void build() {
            int r3 = this.this$0.getChildCount();
            this.this$0.mFrameArrayList.clear();
            SparseArray r4 = new SparseArray();
            int[] r5 = new int[r3];
            int r6 = 0;
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L5;
            View r8 = this.this$0.getChildAt(r7);
            MotionController r9 = new MotionController(r8);
            int r10 = r8.getId();
            r5[r7] = r10;
            r4.put(r10, r9);
            this.this$0.mFrameArrayList.put(r8, r9);
            r7 = r7 + 1;
            goto L3
        L5:
            int r11 = 0;
        L6:
            if (r11 >= r3) goto L31;
            View r12 = this.this$0.getChildAt(r11);
            MotionController r13 = this.this$0.mFrameArrayList.get(r12);
            if (r13 == null) goto L30;
            if (this.mStart == null) goto L20;
            ConstraintWidget r14 = getWidget(this.mLayoutStart, r12);
            if (r14 == null) goto L16;
            r13.setStartState(MotionLayout.access$2000(this.this$0, r14), this.mStart, this.this$0.getWidth(), this.this$0.getHeight());
        L18:
            String r15 = MotionLayout.TAG;
        L23:
            if (this.mEnd == null) goto L30;
            ConstraintWidget r16 = getWidget(this.mLayoutEnd, r12);
            if (r16 == null) goto L28;
            r13.setEndState(MotionLayout.access$2000(this.this$0, r16), this.mEnd, this.this$0.getWidth(), this.this$0.getHeight());
            goto L30
        L28:
            if (this.this$0.mDebugPath == 0) goto L30;
            Log.e(r15, Debug.getLocation() + "no widget for  " + Debug.getName(r12) + " (" + r12.getClass().getName() + ")");
            goto L30
        L16:
            if (this.this$0.mDebugPath == 0) goto L18;
            Log.e(MotionLayout.TAG, Debug.getLocation() + "no widget for  " + Debug.getName(r12) + " (" + r12.getClass().getName() + ")");
            goto L18
        L20:
            if (MotionLayout.access$300(this.this$0) == false) goto L18;
            ViewState r17 = this.this$0.mPreRotate.get(r12);
            MotionLayout r18 = this.this$0;
            int r19 = r18.mRotatMode;
            int r110 = MotionLayout.access$2100(r18);
            int r111 = MotionLayout.access$2200(this.this$0);
            r15 = MotionLayout.TAG;
            r13.setStartState(r17, r12, r19, r110, r111);
        L30:
            r11 = r11 + 1;
        L31:
            if (r6 >= r3) goto L36;
            MotionController r20 = (MotionController) r4.get(r5[r6]);
            int r21 = r20.getAnimateRelativeTo();
            if (r21 == (-1)) goto L35;
            r20.setupRelative((MotionController) r4.get(r21));
        L35:
            r6 = r6 + 1;
            goto L31
        }

        void copy(ConstraintWidgetContainer r5, ConstraintWidgetContainer r6) {
            ArrayList<ConstraintWidget> r3 = r5.getChildren();
            HashMap<ConstraintWidget, ConstraintWidget> r4 = new HashMap();
            r4.put(r5, r6);
            r6.getChildren().clear();
            r6.copy(r5, r4);
            Iterator<ConstraintWidget> r7 = r3.iterator();
        L4:
            if (r7.hasNext() == false) goto L22;
            ConstraintWidget r8 = r7.next();
            if ((r8 instanceof androidx.constraintlayout.core.widgets.Barrier) == false) goto L9;
            ConstraintWidget r9 = new androidx.constraintlayout.core.widgets.Barrier();
        L21:
            r6.add(r9);
            r4.put(r8, r9);
            goto L4
        L9:
            if ((r8 instanceof Guideline) == false) goto L12;
            r9 = new Guideline();
            goto L21
        L12:
            if ((r8 instanceof Flow) == false) goto L15;
            r9 = new Flow();
            goto L21
        L15:
            if ((r8 instanceof Placeholder) == false) goto L18;
            r9 = new Placeholder();
            goto L21
        L18:
            if ((r8 instanceof Helper) == false) goto L20;
            r9 = new HelperWidget();
            goto L21
        L20:
            r9 = new ConstraintWidget();
            goto L21
        L22:
            Iterator<ConstraintWidget> r10 = r3.iterator();
        L24:
            if (r10.hasNext() == false) goto L26;
            ConstraintWidget r11 = r10.next();
            r4.get(r11).copy(r11, r4);
            goto L24
        }

        ConstraintWidget getWidget(ConstraintWidgetContainer r5, View r6) {
            if (r5.getCompanionWidget() != r6) goto L5;
            return r5;
        L5:
            ArrayList<ConstraintWidget> r7 = r5.getChildren();
            int r3 = r7.size();
            int r4 = 0;
        L6:
            if (r4 >= r3) goto L11;
            ConstraintWidget r8 = r7.get(r4);
            if (r8.getCompanionWidget() == r6) goto L9;
            r4 = r4 + 1;
            goto L6
        L9:
            return r8;
        L11:
            return null;
        }

        void initFrom(ConstraintWidgetContainer r5, ConstraintSet r6, ConstraintSet r7) {
            this.mStart = r6;
            this.mEnd = r7;
            this.mLayoutStart = new ConstraintWidgetContainer();
            this.mLayoutEnd = new ConstraintWidgetContainer();
            this.mLayoutStart.setMeasurer(MotionLayout.access$400(this.this$0).getMeasurer());
            this.mLayoutEnd.setMeasurer(MotionLayout.access$500(this.this$0).getMeasurer());
            this.mLayoutStart.removeAllChildren();
            this.mLayoutEnd.removeAllChildren();
            copy(MotionLayout.access$600(this.this$0), this.mLayoutStart);
            copy(MotionLayout.access$700(this.this$0), this.mLayoutEnd);
            if (this.this$0.mTransitionLastPosition <= 0.5d) goto L7;
            if (r6 == null) goto L6;
            setupConstraintWidget(this.mLayoutStart, r6);
        L6:
            setupConstraintWidget(this.mLayoutEnd, r7);
        L10:
            this.mLayoutStart.setRtl(MotionLayout.access$800(this.this$0));
            this.mLayoutStart.updateHierarchy();
            this.mLayoutEnd.setRtl(MotionLayout.access$900(this.this$0));
            this.mLayoutEnd.updateHierarchy();
            ViewGroup.LayoutParams r8 = this.this$0.getLayoutParams();
            if (r8 != null) goto L13;
            return;
        L13:
            if (r8.width != (-2)) goto L16;
            ConstraintWidgetContainer r9 = this.mLayoutStart;
            ConstraintWidget.DimensionBehaviour r3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            r9.setHorizontalDimensionBehaviour(r3);
            this.mLayoutEnd.setHorizontalDimensionBehaviour(r3);
        L16:
            if (r8.height != (-2)) goto L20;
            ConstraintWidgetContainer r10 = this.mLayoutStart;
            ConstraintWidget.DimensionBehaviour r11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            r10.setVerticalDimensionBehaviour(r11);
            this.mLayoutEnd.setVerticalDimensionBehaviour(r11);
            return;
        L20:
            return;
        L7:
            setupConstraintWidget(this.mLayoutEnd, r7);
            if (r6 == null) goto L10;
            setupConstraintWidget(this.mLayoutStart, r6);
            goto L10
        }

        public boolean isNotConfiguredWith(int r3, int r4) {
            if (r3 == this.mStartId) goto L5;
            return true;
        L5:
            if (r4 != this.mEndId) goto L11;
            return false;
        L11:
            return true;
        }

        public void measure(int r15, int r16) {
            int r3 = View.MeasureSpec.getMode(r15);
            int r4 = View.MeasureSpec.getMode(r16);
            MotionLayout r5 = this.this$0;
            r5.mWidthMeasureMode = r3;
            r5.mHeightMeasureMode = r4;
            computeStartEndSize(r15, r16);
            if ((this.this$0.getParent() instanceof MotionLayout) == true) goto L5;
        L8:
            computeStartEndSize(r15, r16);
            this.this$0.mStartWrapWidth = this.mLayoutStart.getWidth();
            this.this$0.mStartWrapHeight = this.mLayoutStart.getHeight();
            this.this$0.mEndWrapWidth = this.mLayoutEnd.getWidth();
            this.this$0.mEndWrapHeight = this.mLayoutEnd.getHeight();
            MotionLayout r6 = this.this$0;
            if (r6.mStartWrapWidth == r6.mEndWrapWidth) goto L11;
        L14:
            boolean r7 = true;
        L15:
            r6.mMeasureDuringTransition = r7;
        L16:
            MotionLayout r8 = this.this$0;
            int r9 = r8.mStartWrapWidth;
            int r10 = r8.mStartWrapHeight;
            int r11 = r8.mWidthMeasureMode;
            if (r11 == Integer.MIN_VALUE) goto L21;
            if (r11 == 0) goto L21;
        L20:
            int r12 = r9;
            int r13 = r8.mHeightMeasureMode;
            if (r13 == Integer.MIN_VALUE) goto L27;
            if (r13 == 0) goto L27;
        L26:
            int r14 = r10;
            if (this.mLayoutStart.isWidthMeasuredTooSmall() == false) goto L31;
        L34:
            boolean r17 = true;
        L36:
            if (this.mLayoutStart.isHeightMeasuredTooSmall() == false) goto L38;
        L41:
            boolean r18 = true;
        L42:
            MotionLayout.access$1500(this.this$0, r15, r16, r12, r14, r17, r18);
            return;
        L38:
            if (this.mLayoutEnd.isHeightMeasuredTooSmall() == true) goto L41;
            r18 = false;
            goto L42
        L31:
            if (this.mLayoutEnd.isWidthMeasuredTooSmall() == true) goto L34;
            r17 = false;
        L27:
            r10 = (int) (r10 + (r8.mPostInterpolationPosition * (r8.mEndWrapHeight - r10)));
        L21:
            r9 = (int) (r9 + (r8.mPostInterpolationPosition * (r8.mEndWrapWidth - r9)));
            goto L20
        L11:
            if (r6.mStartWrapHeight != r6.mEndWrapHeight) goto L14;
            r7 = false;
            goto L15
        L5:
            if (r3 != 1073741824) goto L8;
            if (r4 != 1073741824) goto L8;
            goto L8
        }

        public void reEvaluateState() {
            measure(MotionLayout.access$1200(this.this$0), MotionLayout.access$1300(this.this$0));
            MotionLayout.access$1400(this.this$0);
        }

        public void setMeasuredId(int r3, int r4) {
            this.mStartId = r3;
            this.mEndId = r4;
        }
    }

    protected interface MotionTracker {
        void addMovement(MotionEvent r3);

        void clear();

        void computeCurrentVelocity(int r3);

        void computeCurrentVelocity(int r3, float r4);

        float getXVelocity();

        float getXVelocity(int r3);

        float getYVelocity();

        float getYVelocity(int r3);

        void recycle();
    }

    private static class MyTracker implements MotionTracker {
        private static MyTracker sMe;
        VelocityTracker mTracker;

        static {
            sMe = new MyTracker();
        }

        private MyTracker() {
        }

        public static MyTracker obtain() {
            MyTracker r3 = sMe;
            r3.mTracker = VelocityTracker.obtain();
            return sMe;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public void addMovement(MotionEvent r3) {
            VelocityTracker r4 = this.mTracker;
            if (r4 == null) goto L6;
            r4.addMovement(r3);
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public void clear() {
            VelocityTracker r3 = this.mTracker;
            if (r3 == null) goto L6;
            r3.clear();
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public void computeCurrentVelocity(int r3) {
            VelocityTracker r4 = this.mTracker;
            if (r4 == null) goto L6;
            r4.computeCurrentVelocity(r3);
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getXVelocity() {
            VelocityTracker r3 = this.mTracker;
            if (r3 != null) goto L5;
            return 0.0f;
        L5:
            return r3.getXVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getYVelocity() {
            VelocityTracker r3 = this.mTracker;
            if (r3 != null) goto L5;
            return 0.0f;
        L5:
            return r3.getYVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public void recycle() {
            VelocityTracker r3 = this.mTracker;
            if (r3 == null) goto L6;
            r3.recycle();
            this.mTracker = null;
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public void computeCurrentVelocity(int r3, float r4) {
            VelocityTracker r5 = this.mTracker;
            if (r5 == null) goto L6;
            r5.computeCurrentVelocity(r3, r4);
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getXVelocity(int r3) {
            VelocityTracker r4 = this.mTracker;
            if (r4 != null) goto L5;
            return 0.0f;
        L5:
            return r4.getXVelocity(r3);
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getYVelocity(int r3) {
            if (this.mTracker != null) goto L5;
            return 0.0f;
        L5:
            return getYVelocity(r3);
        }
    }

    class StateCache {
        int mEndState;
        final String mKeyEndState;
        final String mKeyProgress;
        final String mKeyStartState;
        final String mKeyVelocity;
        float mProgress;
        int mStartState;
        float mVelocity;
        final /* synthetic */ MotionLayout this$0;

        StateCache(MotionLayout r3) {
            this.this$0 = r3;
            this.mProgress = Float.NaN;
            this.mVelocity = Float.NaN;
            this.mStartState = -1;
            this.mEndState = -1;
            this.mKeyProgress = "motion.progress";
            this.mKeyVelocity = "motion.velocity";
            this.mKeyStartState = "motion.StartState";
            this.mKeyEndState = "motion.EndState";
        }

        void apply() {
            int r3 = this.mStartState;
            if (r3 == (-1)) goto L5;
        L6:
            if (r3 != (-1)) goto L8;
            this.this$0.transitionToState(this.mEndState);
        L12:
            this.this$0.setState(TransitionState.SETUP);
        L14:
            if (Float.isNaN(this.mVelocity) == true) goto L16;
            this.this$0.setProgress(this.mProgress, this.mVelocity);
            this.mProgress = Float.NaN;
            this.mVelocity = Float.NaN;
            this.mStartState = -1;
            this.mEndState = -1;
            return;
        L16:
            if (Float.isNaN(this.mProgress) == false) goto L18;
            return;
        L18:
            this.this$0.setProgress(this.mProgress);
            return;
        L8:
            int r4 = this.mEndState;
            if (r4 != (-1)) goto L11;
            this.this$0.setState(r3, -1, -1);
            goto L12
        L11:
            this.this$0.setTransition(r3, r4);
            goto L12
        L5:
            if (this.mEndState == (-1)) goto L14;
            goto L6
        }

        public Bundle getTransitionState() {
            Bundle r3 = new Bundle();
            r3.putFloat("motion.progress", this.mProgress);
            r3.putFloat("motion.velocity", this.mVelocity);
            r3.putInt("motion.StartState", this.mStartState);
            r3.putInt("motion.EndState", this.mEndState);
            return r3;
        }

        public void recordState() {
            this.mEndState = MotionLayout.access$100(this.this$0);
            this.mStartState = MotionLayout.access$200(this.this$0);
            this.mVelocity = this.this$0.getVelocity();
            this.mProgress = this.this$0.getProgress();
        }

        public void setEndState(int r3) {
            this.mEndState = r3;
        }

        public void setProgress(float r3) {
            this.mProgress = r3;
        }

        public void setStartState(int r3) {
            this.mStartState = r3;
        }

        public void setTransitionState(Bundle r3) {
            this.mProgress = r3.getFloat("motion.progress");
            this.mVelocity = r3.getFloat("motion.velocity");
            this.mStartState = r3.getInt("motion.StartState");
            this.mEndState = r3.getInt("motion.EndState");
        }

        public void setVelocity(float r3) {
            this.mVelocity = r3;
        }
    }

    public interface TransitionListener {
        void onTransitionChange(MotionLayout r3, int r4, int r5, float r6);

        void onTransitionCompleted(MotionLayout r3, int r4);

        void onTransitionStarted(MotionLayout r3, int r4, int r5);

        void onTransitionTrigger(MotionLayout r3, int r4, boolean r5, float r6);
    }

    static final enum TransitionState extends Enum<TransitionState> {
        private static final /* synthetic */ TransitionState[] $VALUES = null;
        public static final TransitionState FINISHED = null;
        public static final TransitionState MOVING = null;
        public static final TransitionState SETUP = null;
        public static final TransitionState UNDEFINED = null;

        private static /* synthetic */ TransitionState[] $values() {
            return new TransitionState[]{UNDEFINED, SETUP, MOVING, FINISHED};
        }

        static {
            UNDEFINED = new TransitionState("UNDEFINED", 0);
            SETUP = new TransitionState("SETUP", 1);
            MOVING = new TransitionState("MOVING", 2);
            FINISHED = new TransitionState("FINISHED", 3);
            $VALUES = $values();
        }

        private TransitionState(String r3, int r4) {
            super(r3, r4);
        }

        public static TransitionState valueOf(String r3) {
            return (TransitionState) Enum.valueOf(TransitionState.class, r3);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) $VALUES.clone();
        }
    }

    public MotionLayout(@NonNull Context r6) {
        super(r6);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(null);
    }

    static /* synthetic */ StateCache access$000(MotionLayout r3) {
        return r3.mStateCache;
    }

    static /* synthetic */ int access$100(MotionLayout r3) {
        return r3.mEndState;
    }

    static /* synthetic */ void access$1000(MotionLayout r3, ConstraintWidgetContainer r4, int r5, int r6, int r7) {
        r3.resolveSystem(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$1100(MotionLayout r3, boolean r4, View r5, ConstraintWidget r6, ConstraintLayout.LayoutParams r7, SparseArray r8) {
        r3.applyConstraintsFromLayoutParams(r4, r5, r6, r7, r8);
    }

    static /* synthetic */ int access$1200(MotionLayout r3) {
        return r3.mLastWidthMeasureSpec;
    }

    static /* synthetic */ int access$1300(MotionLayout r3) {
        return r3.mLastHeightMeasureSpec;
    }

    static /* synthetic */ void access$1400(MotionLayout r3) {
        r3.setupMotionViews();
    }

    static /* synthetic */ void access$1500(MotionLayout r3, int r4, int r5, int r6, int r7, boolean r8, boolean r9) {
        r3.resolveMeasuredDimension(r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void access$1600(MotionLayout r3, ConstraintWidgetContainer r4, int r5, int r6, int r7) {
        r3.resolveSystem(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$1700(MotionLayout r3, ConstraintWidgetContainer r4, int r5, int r6, int r7) {
        r3.resolveSystem(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$1800(MotionLayout r3, ConstraintWidgetContainer r4, int r5, int r6, int r7) {
        r3.resolveSystem(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$1900(MotionLayout r3, ConstraintWidgetContainer r4, int r5, int r6, int r7) {
        r3.resolveSystem(r4, r5, r6, r7);
    }

    static /* synthetic */ int access$200(MotionLayout r3) {
        return r3.mBeginState;
    }

    static /* synthetic */ Rect access$2000(MotionLayout r3, ConstraintWidget r4) {
        return r3.toRect(r4);
    }

    static /* synthetic */ int access$2100(MotionLayout r3) {
        return r3.mPreRotateWidth;
    }

    static /* synthetic */ int access$2200(MotionLayout r3) {
        return r3.mPreRotateHeight;
    }

    static /* synthetic */ boolean access$300(MotionLayout r3) {
        return r3.mInRotation;
    }

    static /* synthetic */ boolean access$302(MotionLayout r3, boolean r4) {
        r3.mInRotation = r4;
        return r4;
    }

    static /* synthetic */ ConstraintWidgetContainer access$400(MotionLayout r3) {
        return r3.mLayoutWidget;
    }

    static /* synthetic */ ConstraintWidgetContainer access$500(MotionLayout r3) {
        return r3.mLayoutWidget;
    }

    static /* synthetic */ ConstraintWidgetContainer access$600(MotionLayout r3) {
        return r3.mLayoutWidget;
    }

    static /* synthetic */ ConstraintWidgetContainer access$700(MotionLayout r3) {
        return r3.mLayoutWidget;
    }

    static /* synthetic */ boolean access$800(MotionLayout r3) {
        return r3.isRtl();
    }

    static /* synthetic */ boolean access$900(MotionLayout r3) {
        return r3.isRtl();
    }

    private boolean callTransformedTouchEvent(View r3, MotionEvent r4, float r5, float r6) {
        Matrix r7 = r3.getMatrix();
        if (r7.isIdentity() == false) goto L6;
        r4.offsetLocation(r5, r6);
        boolean r8 = r3.onTouchEvent(r4);
        r4.offsetLocation(-r5, -r6);
        return r8;
    L6:
        MotionEvent r9 = MotionEvent.obtain(r4);
        r9.offsetLocation(r5, r6);
        if (this.mInverseMatrix != null) goto L9;
        this.mInverseMatrix = new Matrix();
    L9:
        r7.invert(this.mInverseMatrix);
        r9.transform(this.mInverseMatrix);
        boolean r10 = r3.onTouchEvent(r9);
        r9.recycle();
        return r10;
    }

    private void checkStructure() {
        MotionScene r3 = this.mScene;
        if (r3 != null) goto L6;
        Log.e(TAG, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
        return;
    L6:
        int r4 = r3.getStartId();
        MotionScene r5 = this.mScene;
        checkStructure(r4, r5.getConstraintSet(r5.getStartId()));
        SparseIntArray r6 = new SparseIntArray();
        SparseIntArray r7 = new SparseIntArray();
        Iterator<MotionScene.Transition> r8 = this.mScene.getDefinedTransitions().iterator();
    L8:
        if (r8.hasNext() == false) goto L24;
        MotionScene.Transition r9 = r8.next();
        if (r9 != this.mScene.mCurrentTransition) goto L12;
        Log.v(TAG, "CHECK: CURRENT");
    L12:
        checkStructure(r9);
        int r10 = r9.getStartConstraintSetId();
        int r11 = r9.getEndConstraintSetId();
        String r12 = Debug.getName(getContext(), r10);
        String r13 = Debug.getName(getContext(), r11);
        if (r6.get(r10) != r11) goto L16;
        Log.e(TAG, "CHECK: two transitions with the same start and end " + r12 + "->" + r13);
    L16:
        if (r7.get(r11) != r10) goto L18;
        Log.e(TAG, "CHECK: you can't have reverse transitions" + r12 + "->" + r13);
    L18:
        r6.put(r10, r11);
        r7.put(r11, r10);
        if (this.mScene.getConstraintSet(r10) != null) goto L22;
        Log.e(TAG, " no such constraintSetStart " + r12);
    L22:
        if (this.mScene.getConstraintSet(r11) != null) goto L8;
        Log.e(TAG, " no such constraintSetEnd " + r12);
        goto L8
    }

    private void computeCurrentPositions() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        View r5 = getChildAt(r4);
        MotionController r6 = this.mFrameArrayList.get(r5);
        if (r6 == null) goto L8;
        r6.setStartCurrentState(r5);
    L8:
        r4 = r4 + 1;
        goto L3
    }

    @SuppressLint({"LogConditional"})
    private void debugPos() {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L6;
        View r4 = getChildAt(r3);
        Log.v(TAG, " " + Debug.getLocation() + " " + Debug.getName(this) + " " + Debug.getName(getContext(), this.mCurrentState) + " " + Debug.getName(r4) + r4.getLeft() + " " + r4.getTop());
        r3 = r3 + 1;
        goto L4
    }

    private void evaluateLayout() {
        float r3 = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
        long r4 = getNanoTime();
        Interpolator r5 = this.mInterpolator;
        if ((r5 instanceof StopLogic) == true) goto L5;
        float r6 = (((r4 - this.mTransitionLastTime) * r3) * 1.0E-9f) / this.mTransitionDuration;
    L6:
        float r7 = this.mTransitionLastPosition + r6;
        if (this.mTransitionInstantly == false) goto L9;
        r7 = this.mTransitionGoalPosition;
    L9:
        int r8 = 0;
        if (r3 <= 0.0f) goto L14;
        if (r7 < this.mTransitionGoalPosition) goto L14;
    L17:
        r7 = this.mTransitionGoalPosition;
        boolean r9 = true;
    L19:
        if (r5 == null) goto L25;
        if (r9 == true) goto L25;
        if (this.mTemporalInterpolator == false) goto L24;
        r7 = r5.getInterpolation((r4 - this.mAnimationStartTime) * 1.0E-9f);
        goto L25
    L24:
        r7 = r5.getInterpolation(r7);
    L25:
        if (r3 <= 0.0f) goto L29;
        if (r7 < this.mTransitionGoalPosition) goto L29;
    L32:
        r7 = this.mTransitionGoalPosition;
    L33:
        this.mPostInterpolationPosition = r7;
        int r10 = getChildCount();
        long r11 = getNanoTime();
        Interpolator r12 = this.mProgressInterpolator;
        if (r12 != null) goto L36;
    L35:
        float r13 = r7;
    L37:
        if (r8 >= r10) goto L43;
        View r14 = getChildAt(r8);
        MotionController r15 = this.mFrameArrayList.get(r14);
        if (r15 == null) goto L41;
        r15.interpolate(r14, r13, r11, this.mKeyCache);
    L41:
        r8 = r8 + 1;
        goto L37
    L43:
        if (this.mMeasureDuringTransition == false) goto L49;
        requestLayout();
        return;
    L49:
        return;
    L36:
        r7 = r12.getInterpolation(r7);
    L29:
        if (r3 > 0.0f) goto L33;
        if (r7 > this.mTransitionGoalPosition) goto L33;
    L14:
        if (r3 <= 0.0f) goto L16;
    L18:
        r9 = false;
        goto L19
    L16:
        if (r7 > this.mTransitionGoalPosition) goto L18;
    L5:
        r6 = 0.0f;
        goto L6
    }

    private void fireTransitionChange() {
        if (this.mTransitionListener != null) goto L9;
        CopyOnWriteArrayList<TransitionListener> r3 = this.mTransitionListeners;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == false) goto L9;
        return;
    L9:
        if (this.mListenerPosition != this.mTransitionPosition) goto L11;
        return;
    L11:
        if (this.mListenerState == (-1)) goto L13;
        fireTransitionStarted();
        this.mIsAnimating = true;
    L13:
        this.mListenerState = -1;
        float r4 = this.mTransitionPosition;
        this.mListenerPosition = r4;
        TransitionListener r5 = this.mTransitionListener;
        if (r5 == null) goto L16;
        r5.onTransitionChange(this, this.mBeginState, this.mEndState, r4);
    L16:
        CopyOnWriteArrayList<TransitionListener> r6 = this.mTransitionListeners;
        if (r6 == null) goto L22;
        Iterator<TransitionListener> r7 = r6.iterator();
    L20:
        if (r7.hasNext() == false) goto L22;
        r7.next().onTransitionChange(this, this.mBeginState, this.mEndState, this.mTransitionPosition);
    L22:
        this.mIsAnimating = true;
    }

    private void fireTransitionStarted() {
        TransitionListener r3 = this.mTransitionListener;
        if (r3 == null) goto L5;
        r3.onTransitionStarted(this, this.mBeginState, this.mEndState);
    L5:
        CopyOnWriteArrayList<TransitionListener> r4 = this.mTransitionListeners;
        if (r4 == null) goto L11;
        Iterator<TransitionListener> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        r5.next().onTransitionStarted(this, this.mBeginState, this.mEndState);
        goto L9
    L13:
        return;
    }

    private boolean handlesTouchEvent(float r8, float r9, View r10, MotionEvent r11) {
        if ((r10 instanceof ViewGroup) == false) goto L10;
        ViewGroup r3 = (ViewGroup) r10;
        int r4 = r3.getChildCount() - 1;
    L5:
        if (r4 < 0) goto L10;
        View r5 = r3.getChildAt(r4);
        if (handlesTouchEvent((r5.getLeft() + r8) - r10.getScrollX(), (r5.getTop() + r9) - r10.getScrollY(), r5, r11) == true) goto L8;
        r4 = r4 - 1;
        goto L5
    L8:
        boolean r6 = true;
    L11:
        if (r6 == true) goto L19;
        this.mBoundsCheck.set(r8, r9, (r10.getRight() + r8) - r10.getLeft(), (r10.getBottom() + r9) - r10.getTop());
        if (r11.getAction() != 0) goto L17;
        if (this.mBoundsCheck.contains(r11.getX(), r11.getY()) == false) goto L19;
    L17:
        if (callTransformedTouchEvent(r10, r11, -r8, -r9) == false) goto L19;
        return true;
    L19:
        return r6;
    L10:
        r6 = false;
        goto L11
    }

    private void init(AttributeSet r10) {
        IS_IN_EDIT_MODE = isInEditMode();
        if (r10 == null) goto L37;
        TypedArray r11 = getContext().obtainStyledAttributes(r10, R.styleable.MotionLayout);
        int r3 = r11.getIndexCount();
        boolean r5 = true;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L31;
        int r6 = r11.getIndex(r4);
        if (r6 != R.styleable.MotionLayout_layoutDescription) goto L10;
        this.mScene = new MotionScene(getContext(), this, r11.getResourceId(r6, -1));
    L30:
        r4 = r4 + 1;
        goto L5
    L10:
        if (r6 != R.styleable.MotionLayout_currentState) goto L13;
        this.mCurrentState = r11.getResourceId(r6, -1);
        goto L30
    L13:
        if (r6 != R.styleable.MotionLayout_motionProgress) goto L16;
        this.mTransitionGoalPosition = r11.getFloat(r6, 0.0f);
        this.mInTransition = true;
        goto L30
    L16:
        if (r6 != R.styleable.MotionLayout_applyMotionScene) goto L19;
        r5 = r11.getBoolean(r6, r5);
        goto L30
    L19:
        if (r6 != R.styleable.MotionLayout_showPaths) goto L28;
        if (this.mDebugPath != 0) goto L30;
        if (r11.getBoolean(r6, false) == false) goto L25;
        int r7 = 2;
    L26:
        this.mDebugPath = r7;
        goto L30
    L25:
        r7 = 0;
        goto L26
    L28:
        if (r6 != R.styleable.MotionLayout_motionDebug) goto L30;
        this.mDebugPath = r11.getInt(r6, 0);
        goto L30
    L31:
        r11.recycle();
        if (this.mScene != null) goto L34;
        Log.e(TAG, "WARNING NO app:layoutDescription tag");
    L34:
        if (r5 == true) goto L37;
        this.mScene = null;
    L37:
        if (this.mDebugPath == 0) goto L40;
        checkStructure();
    L40:
        if (this.mCurrentState != (-1)) goto L54;
        MotionScene r12 = this.mScene;
        if (r12 == null) goto L55;
        this.mCurrentState = r12.getStartId();
        this.mBeginState = this.mScene.getStartId();
        this.mEndState = this.mScene.getEndId();
        return;
    L55:
        return;
    }

    private void processTransitionCompleted() {
        if (this.mTransitionListener != null) goto L9;
        CopyOnWriteArrayList<TransitionListener> r3 = this.mTransitionListeners;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == false) goto L9;
        return;
    L9:
        this.mIsAnimating = false;
        Iterator<Integer> r4 = this.mTransitionCompleted.iterator();
    L11:
        if (r4.hasNext() == false) goto L21;
        Integer r5 = r4.next();
        TransitionListener r6 = this.mTransitionListener;
        if (r6 == null) goto L15;
        r6.onTransitionCompleted(this, r5.intValue());
    L15:
        CopyOnWriteArrayList<TransitionListener> r7 = this.mTransitionListeners;
        if (r7 == null) goto L11;
        Iterator<TransitionListener> r8 = r7.iterator();
    L19:
        if (r8.hasNext() == false) goto L11;
        r8.next().onTransitionCompleted(this, r5.intValue());
        goto L19
    L21:
        this.mTransitionCompleted.clear();
    }

    private void setupMotionViews() {
        int r3 = getChildCount();
        this.mModel.build();
        boolean r4 = true;
        this.mInTransition = true;
        SparseArray r5 = new SparseArray();
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        View r8 = getChildAt(r7);
        r5.put(r8.getId(), this.mFrameArrayList.get(r8));
        r7 = r7 + 1;
        goto L3
    L5:
        int r9 = getWidth();
        int r10 = getHeight();
        int r11 = this.mScene.gatPathMotionArc();
        if (r11 == (-1)) goto L13;
        int r12 = 0;
    L8:
        if (r12 >= r3) goto L13;
        MotionController r13 = this.mFrameArrayList.get(getChildAt(r12));
        if (r13 == null) goto L12;
        r13.setPathMotionArc(r11);
    L12:
        r12 = r12 + 1;
    L13:
        SparseBooleanArray r14 = new SparseBooleanArray();
        int[] r15 = new int[this.mFrameArrayList.size()];
        int r16 = 0;
        int r17 = 0;
    L14:
        if (r16 >= r3) goto L20;
        MotionController r18 = this.mFrameArrayList.get(getChildAt(r16));
        if (r18.getAnimateRelativeTo() == (-1)) goto L18;
        r14.put(r18.getAnimateRelativeTo(), true);
        r15[r17] = r18.getAnimateRelativeTo();
        r17 = r17 + 1;
    L18:
        r16 = r16 + 1;
        goto L14
    L20:
        if (this.mDecoratorsHelpers == null) goto L39;
        int r19 = 0;
    L22:
        if (r19 >= r17) goto L28;
        MotionController r20 = this.mFrameArrayList.get(findViewById(r15[r19]));
        if (r20 == null) goto L27;
        this.mScene.getKeyFrames(r20);
    L27:
        r19 = r19 + 1;
        goto L22
    L28:
        Iterator<MotionHelper> r21 = this.mDecoratorsHelpers.iterator();
    L30:
        if (r21.hasNext() == false) goto L32;
        r21.next().onPreSetup(this, this.mFrameArrayList);
        goto L30
    L32:
        int r22 = 0;
    L33:
        if (r22 >= r17) goto L46;
        MotionController r23 = this.mFrameArrayList.get(findViewById(r15[r22]));
        if (r23 == null) goto L38;
        r23.setup(r9, r10, this.mTransitionDuration, getNanoTime());
    L38:
        r22 = r22 + 1;
    L46:
        int r24 = 0;
    L47:
        if (r24 >= r3) goto L54;
        View r25 = getChildAt(r24);
        MotionController r26 = this.mFrameArrayList.get(r25);
        if (r14.get(r25.getId()) == true) goto L53;
        if (r26 == null) goto L53;
        this.mScene.getKeyFrames(r26);
        r26.setup(r9, r10, this.mTransitionDuration, getNanoTime());
    L53:
        r24 = r24 + 1;
        goto L47
    L54:
        float r27 = this.mScene.getStaggered();
        if (r27 != 0.0f) goto L57;
        return;
    L57:
        if (r27 < 0.0d) goto L60;
        r4 = false;
    L60:
        float r28 = Math.abs(r27);
        float r29 = -3.4028235E38f;
        float r30 = Float.MAX_VALUE;
        int r31 = 0;
        float r32 = -3.4028235E38f;
        float r33 = Float.MAX_VALUE;
    L62:
        if (r31 >= r3) goto L84;
        MotionController r110 = this.mFrameArrayList.get(getChildAt(r31));
        if (Float.isNaN(r110.mMotionStagger) == false) goto L65;
        float r34 = r110.getFinalX();
        float r111 = r110.getFinalY();
        if (r4 == false) goto L82;
        float r112 = r111 - r34;
    L83:
        r33 = Math.min(r33, r112);
        r32 = Math.max(r32, r112);
        r31 = r31 + 1;
        goto L62
    L82:
        r112 = r111 + r34;
        goto L83
    L65:
        int r35 = 0;
    L66:
        if (r35 >= r3) goto L71;
        MotionController r36 = this.mFrameArrayList.get(getChildAt(r35));
        if (Float.isNaN(r36.mMotionStagger) == true) goto L70;
        r30 = Math.min(r30, r36.mMotionStagger);
        r29 = Math.max(r29, r36.mMotionStagger);
    L70:
        r35 = r35 + 1;
    L71:
        if (r6 >= r3) goto L126;
        MotionController r37 = this.mFrameArrayList.get(getChildAt(r6));
        if (Float.isNaN(r37.mMotionStagger) == true) goto L78;
        r37.mStaggerScale = 1.0f / (1.0f - r28);
        if (r4 == false) goto L77;
        r37.mStaggerOffset = r28 - (((r29 - r37.mMotionStagger) / (r29 - r30)) * r28);
        goto L78
    L77:
        r37.mStaggerOffset = r28 - (((r37.mMotionStagger - r30) * r28) / (r29 - r30));
    L78:
        r6 = r6 + 1;
        goto L71
    L126:
        return;
    L84:
        if (r6 >= r3) goto L127;
        MotionController r38 = this.mFrameArrayList.get(getChildAt(r6));
        float r39 = r38.getFinalX();
        float r40 = r38.getFinalY();
        if (r4 == false) goto L88;
        float r41 = r40 - r39;
    L89:
        r38.mStaggerScale = 1.0f / (1.0f - r28);
        r38.mStaggerOffset = r28 - (((r41 - r33) * r28) / (r32 - r33));
        r6 = r6 + 1;
        goto L84
    L88:
        r41 = r40 + r39;
        goto L89
    L127:
        return;
    L39:
        int r42 = 0;
    L40:
        if (r42 >= r17) goto L46;
        MotionController r43 = this.mFrameArrayList.get(findViewById(r15[r42]));
        if (r43 == null) goto L45;
        this.mScene.getKeyFrames(r43);
        r43.setup(r9, r10, this.mTransitionDuration, getNanoTime());
    L45:
        r42 = r42 + 1;
        goto L40
    }

    private Rect toRect(ConstraintWidget r5) {
        Rect r3 = this.mTempRect;
        r3.top = r5.getY();
        Rect r4 = this.mTempRect;
        r4.left = r5.getX();
        Rect r6 = this.mTempRect;
        int r7 = r5.getWidth();
        Rect r8 = this.mTempRect;
        r6.right = r7 + r8.left;
        int r9 = r5.getHeight();
        Rect r10 = this.mTempRect;
        r8.bottom = r9 + r10.top;
        return r10;
    }

    private static boolean willJump(float r5, float r6, float r7) {
        if (r5 <= 0.0f) goto L8;
        float r3 = r5 / r7;
        if ((r6 + ((r5 * r3) - (((r7 * r3) * r3) / 2.0f))) <= 1.0f) goto L7;
        return true;
    L7:
        return false;
    L8:
        float r4 = (-r5) / r7;
        if ((r6 + ((r5 * r4) + (((r7 * r4) * r4) / 2.0f))) >= 0.0f) goto L11;
        return true;
    L11:
        return false;
    }

    public void addTransitionListener(TransitionListener r3) {
        if (this.mTransitionListeners != null) goto L5;
        this.mTransitionListeners = new CopyOnWriteArrayList();
    L5:
        this.mTransitionListeners.add(r3);
    }

    void animateTo(float r5) {
        MotionScene r3 = this.mScene;
        if (r3 == null) goto L15;
        float r4 = this.mTransitionLastPosition;
        float r6 = this.mTransitionPosition;
        if (r4 != r6) goto L8;
    L10:
        float r7 = this.mTransitionLastPosition;
        if (r7 != r5) goto L13;
        return;
    L13:
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = r5;
        this.mTransitionDuration = r3.getDuration() / 1000.0f;
        setProgress(this.mTransitionGoalPosition);
        this.mInterpolator = null;
        this.mProgressInterpolator = this.mScene.getInterpolator();
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        this.mInTransition = true;
        this.mTransitionPosition = r7;
        this.mTransitionLastPosition = r7;
        invalidate();
        return;
    L8:
        if (this.mTransitionInstantly == false) goto L10;
        this.mTransitionLastPosition = r6;
        goto L10
    }

    public boolean applyViewTransition(int r3, MotionController r4) {
        MotionScene r5 = this.mScene;
        if (r5 != null) goto L5;
        return false;
    L5:
        return r5.applyViewTransition(r3, r4);
    }

    public ConstraintSet cloneConstraintSet(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L6;
        return null;
    L6:
        ConstraintSet r5 = r4.getConstraintSet(r3);
        ConstraintSet r6 = new ConstraintSet();
        r6.clone(r5);
        return r6;
    }

    void disableAutoTransition(boolean r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.disableAutoTransition(r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r10) {
        ArrayList<MotionHelper> r3 = this.mDecoratorsHelpers;
        if (r3 == null) goto L8;
        Iterator<MotionHelper> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r4.next().onPreDraw(r10);
    L8:
        evaluate(false);
        MotionScene r5 = this.mScene;
        if (r5 == null) goto L13;
        ViewTransitionController r6 = r5.mViewTransitionController;
        if (r6 == null) goto L13;
        r6.animate();
    L13:
        super.dispatchDraw(r10);
        if (this.mScene != null) goto L17;
        return;
    L17:
        if ((this.mDebugPath & 1) != 1) goto L32;
        if (isInEditMode() == true) goto L32;
        this.mFrames++;
        long r7 = getNanoTime();
        long r8 = this.mLastDrawTime;
        if (r8 == (-1)) goto L25;
        long r9 = r7 - r8;
        if (r9 <= 200000000) goto L26;
        this.mLastFps = ((int) ((this.mFrames / (r9 * 1.0E-9f)) * 100.0f)) / 100.0f;
        this.mFrames = 0;
        this.mLastDrawTime = r7;
    L26:
        Paint r11 = new Paint();
        r11.setTextSize(42.0f);
        float r12 = ((int) (getProgress() * 1000.0f)) / 10.0f;
        String r13 = this.mLastFps + " fps " + Debug.getState(this, this.mBeginState) + " -> ";
        StringBuilder r14 = new StringBuilder();
        r14.append(r13);
        r14.append(Debug.getState(this, this.mEndState));
        r14.append(" (progress: ");
        r14.append(r12);
        r14.append(" ) state=");
        int r15 = this.mCurrentState;
        if (r15 != (-1)) goto L29;
        String r16 = AdError.UNDEFINED_DOMAIN;
    L30:
        r14.append(r16);
        String r17 = r14.toString();
        r11.setColor(ViewCompat.MEASURED_STATE_MASK);
        r10.drawText(r17, 11.0f, getHeight() - 29, r11);
        r11.setColor(-7864184);
        r10.drawText(r17, 10.0f, getHeight() - 30, r11);
        goto L32
    L29:
        r16 = Debug.getState(this, r15);
        goto L30
    L25:
        this.mLastDrawTime = r7;
    L32:
        if (this.mDebugPath > 1) goto L34;
    L37:
        ArrayList<MotionHelper> r18 = this.mDecoratorsHelpers;
        if (r18 == null) goto L43;
        Iterator<MotionHelper> r19 = r18.iterator();
    L41:
        if (r19.hasNext() == false) goto L47;
        r19.next().onPostDraw(r10);
        goto L41
    L47:
        return;
    L43:
        return;
    L34:
        if (this.mDevModeDraw != null) goto L36;
        this.mDevModeDraw = new DevModeDraw(this);
    L36:
        this.mDevModeDraw.draw(r10, this.mFrameArrayList, this.mScene.getDuration(), this.mDebugPath);
        goto L37
    }

    public void enableTransition(int r3, boolean r4) {
        MotionScene.Transition r5 = getTransition(r3);
        if (r4 == false) goto L6;
        r5.setEnabled(true);
        return;
    L6:
        MotionScene r6 = this.mScene;
        if (r5 != r6.mCurrentTransition) goto L14;
        Iterator<MotionScene.Transition> r7 = r6.getTransitionsWithState(this.mCurrentState).iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        MotionScene.Transition r8 = r7.next();
        if (r8.isEnabled() == false) goto L10;
        this.mScene.mCurrentTransition = r8;
    L14:
        r5.setEnabled(false);
    }

    public void enableViewTransition(int r3, boolean r4) {
        MotionScene r5 = this.mScene;
        if (r5 == null) goto L6;
        r5.enableViewTransition(r3, r4);
        return;
    }

    void endTrigger(boolean r5) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        View r6 = getChildAt(r4);
        MotionController r7 = this.mFrameArrayList.get(r6);
        if (r7 == null) goto L7;
        r7.endTrigger(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    }

    void evaluate(boolean r21) {
        if (this.mTransitionLastTime != (-1)) goto L5;
        this.mTransitionLastTime = getNanoTime();
    L5:
        float r3 = this.mTransitionLastPosition;
        if (r3 > 0.0f) goto L8;
    L10:
        boolean r6 = true;
        boolean r7 = false;
        if (this.mKeepAnimating == false) goto L13;
    L17:
        float r4 = Math.signum(this.mTransitionGoalPosition - r3);
        long r8 = getNanoTime();
        Interpolator r5 = this.mInterpolator;
        if ((r5 instanceof MotionInterpolator) == true) goto L20;
        float r10 = (((r8 - this.mTransitionLastTime) * r4) * 1.0E-9f) / this.mTransitionDuration;
    L21:
        float r12 = this.mTransitionLastPosition + r10;
        if (this.mTransitionInstantly == false) goto L25;
        r12 = this.mTransitionGoalPosition;
    L25:
        if (r4 <= 0.0f) goto L29;
        if (r12 < this.mTransitionGoalPosition) goto L29;
    L32:
        r12 = this.mTransitionGoalPosition;
        this.mInTransition = false;
        boolean r14 = true;
    L34:
        this.mTransitionLastPosition = r12;
        this.mTransitionPosition = r12;
        this.mTransitionLastTime = r8;
        if (r5 == null) goto L69;
        if (r14 == true) goto L69;
        if (this.mTemporalInterpolator == false) goto L63;
        float r9 = r5.getInterpolation((r8 - this.mAnimationStartTime) * 1.0E-9f);
        Interpolator r11 = this.mInterpolator;
        StopLogic r13 = this.mStopLogic;
        if (r11 == r13) goto L42;
        char r15 = 0;
    L46:
        this.mTransitionLastPosition = r9;
        this.mTransitionLastTime = r8;
        Interpolator r16 = this.mInterpolator;
        if ((r16 instanceof MotionInterpolator) == false) goto L62;
        float r17 = ((MotionInterpolator) r16).getVelocity();
        this.mLastVelocity = r17;
        if ((Math.abs(r17) * this.mTransitionDuration) > EPSILON) goto L53;
        if (r15 != 2) goto L53;
        this.mInTransition = false;
    L53:
        if (r17 <= 0.0f) goto L58;
        if (r9 < 1.0f) goto L58;
        this.mTransitionLastPosition = 1.0f;
        this.mInTransition = false;
        r9 = 1.0f;
    L58:
        if (r17 >= 0.0f) goto L62;
        if (r9 > 0.0f) goto L62;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = false;
        r12 = 0.0f;
    L71:
        if (Math.abs(this.mLastVelocity) <= EPSILON) goto L73;
        setState(TransitionState.MOVING);
    L73:
        if (r15 == 1) goto L87;
        if (r4 <= 0.0f) goto L78;
        if (r12 < this.mTransitionGoalPosition) goto L78;
    L81:
        r12 = this.mTransitionGoalPosition;
        this.mInTransition = false;
    L83:
        if (r12 < 1.0f) goto L85;
    L86:
        this.mInTransition = false;
        setState(TransitionState.FINISHED);
        goto L87
    L85:
        if (r12 > 0.0f) goto L87;
    L78:
        if (r4 > 0.0f) goto L83;
        if (r12 > this.mTransitionGoalPosition) goto L83;
    L87:
        int r18 = getChildCount();
        this.mKeepAnimating = false;
        long r19 = getNanoTime();
        this.mPostInterpolationPosition = r12;
        Interpolator r20 = this.mProgressInterpolator;
        if (r20 != null) goto L90;
        float r110 = r12;
    L91:
        Interpolator r22 = this.mProgressInterpolator;
        if (r22 == null) goto L94;
        float r23 = r22.getInterpolation((r4 / this.mTransitionDuration) + r12);
        this.mLastVelocity = r23;
        this.mLastVelocity = r23 - this.mProgressInterpolator.getInterpolation(r12);
    L94:
        int r24 = 0;
    L95:
        if (r24 >= r18) goto L100;
        View r111 = getChildAt(r24);
        MotionController r112 = this.mFrameArrayList.get(r111);
        if (r112 == null) goto L99;
        this.mKeepAnimating |= r112.interpolate(r111, r110, r19, this.mKeyCache);
    L99:
        r24 = r24 + 1;
        goto L95
    L100:
        if (r4 <= 0.0f) goto L104;
        if (r12 < this.mTransitionGoalPosition) goto L104;
    L107:
        boolean r25 = true;
    L110:
        if (this.mKeepAnimating == true) goto L116;
        if (this.mInTransition == true) goto L116;
        if (r25 == false) goto L116;
        setState(TransitionState.FINISHED);
    L116:
        if (this.mMeasureDuringTransition == false) goto L118;
        requestLayout();
    L118:
        this.mKeepAnimating = (!r25) | this.mKeepAnimating;
        if (r12 > 0.0f) goto L126;
        int r26 = this.mBeginState;
        if (r26 == (-1)) goto L126;
        if (this.mCurrentState == r26) goto L126;
        this.mCurrentState = r26;
        this.mScene.getConstraintSet(r26).applyCustomAttributes(this);
        setState(TransitionState.FINISHED);
        r7 = true;
    L126:
        if (r12 < 1.0d) goto L131;
        int r27 = this.mCurrentState;
        int r28 = this.mEndState;
        if (r27 == r28) goto L131;
        this.mCurrentState = r28;
        this.mScene.getConstraintSet(r28).applyCustomAttributes(this);
        setState(TransitionState.FINISHED);
        r7 = true;
    L131:
        if (this.mKeepAnimating == false) goto L133;
    L143:
        invalidate();
    L145:
        if (this.mKeepAnimating == false) goto L147;
    L156:
        float r29 = this.mTransitionLastPosition;
        if (r29 < 1.0f) goto L165;
        int r30 = this.mCurrentState;
        int r31 = this.mEndState;
        if (r30 != r31) goto L162;
        r6 = r7;
    L162:
        this.mCurrentState = r31;
    L163:
        r7 = r6;
    L171:
        this.mNeedsFireTransitionCompleted |= r7;
        if (r7 == true) goto L174;
    L176:
        this.mTransitionPosition = this.mTransitionLastPosition;
        return;
    L174:
        if (this.mInLayout == true) goto L176;
        requestLayout();
        goto L176
    L165:
        if (r29 > 0.0f) goto L171;
        int r32 = this.mCurrentState;
        int r33 = this.mBeginState;
        if (r32 != r33) goto L170;
        r6 = r7;
    L170:
        this.mCurrentState = r33;
        goto L163
    L147:
        if (this.mInTransition == true) goto L156;
        if (r4 <= 0.0f) goto L152;
        if (r12 != 1.0f) goto L152;
    L155:
        onNewStateAttachHandlers();
    L152:
        if (r4 >= 0.0f) goto L156;
        if (r12 != 0.0f) goto L156;
    L133:
        if (this.mInTransition == true) goto L143;
        if (r4 <= 0.0f) goto L139;
        if (r12 != 1.0f) goto L139;
    L142:
        setState(TransitionState.FINISHED);
    L139:
        if (r4 >= 0.0f) goto L145;
        if (r12 != 0.0f) goto L145;
    L104:
        if (r4 <= 0.0f) goto L106;
    L108:
        r25 = false;
        goto L110
    L106:
        if (r12 > this.mTransitionGoalPosition) goto L108;
    L90:
        r110 = r20.getInterpolation(r12);
    L62:
        r12 = r9;
        goto L71
    L42:
        if (r13.isStopped() == false) goto L44;
        r15 = 2;
        goto L46
    L44:
        r15 = 1;
        goto L46
    L63:
        float r34 = r5.getInterpolation(r12);
        Interpolator r35 = this.mInterpolator;
        if ((r35 instanceof MotionInterpolator) == false) goto L66;
        this.mLastVelocity = ((MotionInterpolator) r35).getVelocity();
    L67:
        r12 = r34;
    L68:
        r15 = 0;
        goto L71
    L66:
        this.mLastVelocity = ((r35.getInterpolation(r12 + r10) - r34) * r4) / r10;
    L69:
        this.mLastVelocity = r10;
    L29:
        if (r4 <= 0.0f) goto L31;
    L33:
        r14 = false;
        goto L34
    L31:
        if (r12 > this.mTransitionGoalPosition) goto L33;
    L20:
        r10 = 0.0f;
        goto L21
    L13:
        if (this.mInTransition == false) goto L156;
        if (r21 == true) goto L17;
        if (this.mTransitionGoalPosition == r3) goto L156;
    L8:
        if (r3 >= 1.0f) goto L10;
        this.mCurrentState = -1;
        goto L10
    }

    protected void fireTransitionCompleted() {
        if (this.mTransitionListener != null) goto L9;
        CopyOnWriteArrayList<TransitionListener> r3 = this.mTransitionListeners;
        if (r3 != null) goto L7;
    L18:
        processTransitionCompleted();
        Runnable r4 = this.mOnComplete;
        if (r4 == null) goto L21;
        r4.run();
        this.mOnComplete = null;
    L21:
        int[] r5 = this.mScheduledTransitionTo;
        if (r5 != null) goto L24;
        return;
    L24:
        if (this.mScheduledTransitions <= 0) goto L28;
        transitionToState(r5[0]);
        int[] r6 = this.mScheduledTransitionTo;
        System.arraycopy(r6, 1, r6, 0, r6.length - 1);
        this.mScheduledTransitions--;
        return;
    L28:
        return;
    L7:
        if (r3.isEmpty() == true) goto L18;
    L9:
        if (this.mListenerState != (-1)) goto L18;
        this.mListenerState = this.mCurrentState;
        if (this.mTransitionCompleted.isEmpty() == true) goto L13;
        ArrayList<Integer> r7 = this.mTransitionCompleted;
        int r8 = r7.get(r7.size() - 1).intValue();
    L14:
        int r9 = this.mCurrentState;
        if (r8 == r9) goto L18;
        if (r9 == (-1)) goto L18;
        this.mTransitionCompleted.add(Integer.valueOf(r9));
        goto L18
    L13:
        r8 = -1;
        goto L14
    }

    public void fireTrigger(int r3, boolean r4, float r5) {
        TransitionListener r6 = this.mTransitionListener;
        if (r6 == null) goto L5;
        r6.onTransitionTrigger(this, r3, r4, r5);
    L5:
        CopyOnWriteArrayList<TransitionListener> r7 = this.mTransitionListeners;
        if (r7 == null) goto L11;
        Iterator<TransitionListener> r8 = r7.iterator();
    L9:
        if (r8.hasNext() == false) goto L13;
        r8.next().onTransitionTrigger(this, r3, r4, r5);
        goto L9
    L13:
        return;
    }

    void getAnchorDpDt(int r3, float r4, float r5, float r6, float[] r7) {
        HashMap<View, MotionController> r8 = this.mFrameArrayList;
        View r9 = getViewById(r3);
        MotionController r10 = r8.get(r9);
        if (r10 == null) goto L6;
        r10.getDpDt(r4, r5, r6, r7);
        float r11 = r9.getY();
        this.mLastPos = r4;
        this.mLastY = r11;
        return;
    L6:
        if (r9 != null) goto L8;
        String r12 = "" + r3;
    L9:
        Log.w(TAG, "WARNING could not find view id " + r12);
        return;
    L8:
        r12 = r9.getContext().getResources().getResourceName(r3);
        goto L9
    }

    public ConstraintSet getConstraintSet(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getConstraintSet(r3);
    }

    @IdRes
    public int[] getConstraintSetIds() {
        MotionScene r3 = this.mScene;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getConstraintSetIds();
    }

    String getConstraintSetNames(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.lookUpConstraintName(r3);
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene r3 = this.mScene;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getDefinedTransitions();
    }

    public DesignTool getDesignTool() {
        if (this.mDesignTool != null) goto L6;
        this.mDesignTool = new DesignTool(this);
    L6:
        return this.mDesignTool;
    }

    public int getEndState() {
        return this.mEndState;
    }

    public int[] getMatchingConstraintSetIds(String... r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getMatchingStateLabels(r3);
    }

    MotionController getMotionController(int r3) {
        return this.mFrameArrayList.get(findViewById(r3));
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    public MotionScene getScene() {
        return this.mScene;
    }

    public int getStartState() {
        return this.mBeginState;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public MotionScene.Transition getTransition(int r3) {
        return this.mScene.getTransitionById(r3);
    }

    public Bundle getTransitionState() {
        if (this.mStateCache != null) goto L5;
        this.mStateCache = new StateCache(this);
    L5:
        this.mStateCache.recordState();
        return this.mStateCache.getTransitionState();
    }

    public long getTransitionTimeMs() {
        MotionScene r3 = this.mScene;
        if (r3 == null) goto L6;
        this.mTransitionDuration = r3.getDuration() / 1000.0f;
    L6:
        return (long) (this.mTransitionDuration * 1000.0f);
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    public void getViewVelocity(View r9, float r10, float r11, float[] r12, int r13) {
        float r3 = this.mLastVelocity;
        float r4 = this.mTransitionLastPosition;
        if (this.mInterpolator == null) goto L5;
        float r5 = Math.signum(this.mTransitionGoalPosition - r4);
        float r6 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + EPSILON);
        float r7 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
        r3 = (r5 * ((r6 - r7) / EPSILON)) / this.mTransitionDuration;
    L6:
        Interpolator r8 = this.mInterpolator;
        if ((r8 instanceof MotionInterpolator) == false) goto L9;
        r3 = ((MotionInterpolator) r8).getVelocity();
    L9:
        MotionController r14 = this.mFrameArrayList.get(r9);
        if ((r13 & 1) != 0) goto L12;
        float[] r15 = r12;
        r14.getPostLayoutDvDp(r7, r9.getWidth(), r9.getHeight(), r10, r11, r15);
    L14:
        if (r13 >= 2) goto L17;
        r15[0] = r15[0] * r3;
        r15[1] = r15[1] * r3;
        return;
    L17:
        return;
    L12:
        r15 = r12;
        r14.getDpDt(r7, r10, r11, r15);
        goto L14
    L5:
        r7 = r4;
        goto L6
    }

    public boolean isDelayedApplicationOfInitialState() {
        return this.mDelayedApply;
    }

    public boolean isInRotation() {
        return this.mInRotation;
    }

    public boolean isInteractionEnabled() {
        return this.mInteractionEnabled;
    }

    public boolean isViewTransitionEnabled(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.isViewTransitionEnabled(r3);
    }

    public void jumpToState(int r3) {
        if (isAttachedToWindow() == true) goto L6;
        this.mCurrentState = r3;
    L6:
        if (this.mBeginState != r3) goto L10;
        setProgress(0.0f);
        return;
    L10:
        if (this.mEndState != r3) goto L13;
        setProgress(1.0f);
        return;
    L13:
        setTransition(r3, r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int r5) {
        if (r5 != 0) goto L52;
        this.mScene = null;
        return;
    L52:
        MotionScene r3 = new MotionScene(getContext(), this, r5);     // Catch: Exception -> L7
        this.mScene = r3;     // Catch: Exception -> L7
        if (this.mCurrentState != (-1)) goto L10;
        this.mCurrentState = r3.getStartId();     // Catch: Exception -> L7
        this.mBeginState = this.mScene.getStartId();     // Catch: Exception -> L7
        this.mEndState = this.mScene.getEndId();     // Catch: Exception -> L7
    L10:
        if (isAttachedToWindow() == true) goto L53;
        this.mScene = null;     // Catch: Exception -> L7
        return;
    L53:
        Display r6 = getDisplay();     // Catch: Exception -> L23
        if (r6 != null) goto L14;
        int r7 = 0;
    L15:
        this.mPreviouseRotation = r7;     // Catch: Exception -> L23
        MotionScene r8 = this.mScene;     // Catch: Exception -> L23
        if (r8 == null) goto L28;
        ConstraintSet r9 = r8.getConstraintSet(this.mCurrentState);     // Catch: Exception -> L23
        this.mScene.readFallback(this);     // Catch: Exception -> L23
        ArrayList<MotionHelper> r4 = this.mDecoratorsHelpers;     // Catch: Exception -> L23
        if (r4 == null) goto L25;
        Iterator<MotionHelper> r10 = r4.iterator();     // Catch: Exception -> L23
    L21:
        if (r10.hasNext() == false) goto L25;
        r10.next().onFinishedMotionScene(this);     // Catch: Exception -> L23
    L25:
        if (r9 == null) goto L27;
        r9.applyTo(this);     // Catch: Exception -> L23
    L27:
        this.mBeginState = this.mCurrentState;     // Catch: Exception -> L23
    L28:
        onNewStateAttachHandlers();     // Catch: Exception -> L23
        StateCache r11 = this.mStateCache;     // Catch: Exception -> L23
        if (r11 != null) goto L31;
        MotionScene r12 = this.mScene;     // Catch: Exception -> L23
        if (r12 == null) goto L55;
        MotionScene.Transition r13 = r12.mCurrentTransition;     // Catch: Exception -> L23
        if (r13 != null) goto L41;
        return;
    L41:
        if (r13.getAutoTransition() != 4) goto L57;
        transitionToEnd();     // Catch: Exception -> L23
        setState(TransitionState.SETUP);     // Catch: Exception -> L23
        setState(TransitionState.MOVING);     // Catch: Exception -> L23
        return;
    L57:
        return;
    L55:
        return;
    L31:
        if (this.mDelayedApply == false) goto L34;
        post(new AnonymousClass1(this));     // Catch: Exception -> L23
        return;
    L34:
        r11.apply();     // Catch: Exception -> L23
        return;
    L14:
        r7 = r6.getRotation();     // Catch: Exception -> L23
    L23:
        e = move-exception;
        throw new IllegalArgumentException("unable to parse MotionScene file", e);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        throw new IllegalArgumentException("unable to parse MotionScene file", e);
    }

    int lookUpConstraintId(String r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.lookUpConstraintId(r3);
    }

    protected MotionTracker obtainVelocityTracker() {
        return MyTracker.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display r3 = getDisplay();
        if (r3 == null) goto L5;
        this.mPreviouseRotation = r3.getRotation();
    L5:
        MotionScene r4 = this.mScene;
        if (r4 == null) goto L18;
        int r5 = this.mCurrentState;
        if (r5 == (-1)) goto L18;
        ConstraintSet r6 = r4.getConstraintSet(r5);
        this.mScene.readFallback(this);
        ArrayList<MotionHelper> r7 = this.mDecoratorsHelpers;
        if (r7 == null) goto L15;
        Iterator<MotionHelper> r8 = r7.iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        r8.next().onFinishedMotionScene(this);
    L15:
        if (r6 == null) goto L17;
        r6.applyTo(this);
    L17:
        this.mBeginState = this.mCurrentState;
    L18:
        onNewStateAttachHandlers();
        StateCache r9 = this.mStateCache;
        if (r9 != null) goto L21;
        MotionScene r10 = this.mScene;
        if (r10 == null) goto L35;
        MotionScene.Transition r11 = r10.mCurrentTransition;
        if (r11 != null) goto L31;
        return;
    L31:
        if (r11.getAutoTransition() != 4) goto L37;
        transitionToEnd();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
        return;
    L37:
        return;
    L35:
        return;
    L21:
        if (this.mDelayedApply == false) goto L24;
        post(new AnonymousClass4(this));
        return;
    L24:
        r9.apply();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r7) {
        MotionScene r3 = this.mScene;
        if (r3 != null) goto L5;
    L38:
        return false;
    L5:
        if (this.mInteractionEnabled == false) goto L38;
        ViewTransitionController r4 = r3.mViewTransitionController;
        if (r4 == null) goto L10;
        r4.touchEvent(r7);
    L10:
        MotionScene.Transition r5 = this.mScene.mCurrentTransition;
        if (r5 == null) goto L38;
        if (r5.isEnabled() == false) goto L38;
        TouchResponse r6 = r5.getTouchResponse();
        if (r6 == null) goto L38;
        if (r7.getAction() != 0) goto L23;
        RectF r8 = r6.getTouchRegion(this, new RectF());
        if (r8 == null) goto L23;
        if (r8.contains(r7.getX(), r7.getY()) == true) goto L23;
        return false;
    L23:
        int r9 = r6.getTouchRegionId();
        if (r9 == (-1)) goto L38;
        View r10 = this.mRegionView;
        if (r10 != null) goto L28;
    L29:
        this.mRegionView = findViewById(r9);
    L30:
        View r11 = this.mRegionView;
        if (r11 == null) goto L38;
        this.mBoundsCheck.set(r11.getLeft(), this.mRegionView.getTop(), this.mRegionView.getRight(), this.mRegionView.getBottom());
        if (this.mBoundsCheck.contains(r7.getX(), r7.getY()) == false) goto L38;
        if (handlesTouchEvent(this.mRegionView.getLeft(), this.mRegionView.getTop(), this.mRegionView, r7) == true) goto L38;
        return onTouchEvent(r7);
    L28:
        if (r10.getId() == r9) goto L30;
        goto L29
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        this.mInLayout = true;
    L8:
        th = th;
        MotionLayout r9 = this;
    L10:
        Throwable r10 = th;
        r9.mInLayout = false;
        throw r10;
    L4:
        if (this.mScene != null) goto L11;
        super.onLayout(r4, r5, r6, r7, r8);     // Catch: Throwable -> L8
        this.mInLayout = false;
        return;
    L11:
        r9 = this;
        int r11 = r7 - r5;
        int r12 = r8 - r6;
    L17:
        th = th;
        goto L10
    L13:
        if (r9.mLastLayoutWidth == r11) goto L15;
    L19:
        rebuildScene();     // Catch: Throwable -> L17
        evaluate(true);     // Catch: Throwable -> L17
    L20:
        r9.mLastLayoutWidth = r11;     // Catch: Throwable -> L17
        r9.mLastLayoutHeight = r12;     // Catch: Throwable -> L17
        r9.mOldWidth = r11;     // Catch: Throwable -> L17
        r9.mOldHeight = r12;     // Catch: Throwable -> L17
        r9.mInLayout = false;
        return;
    L15:
        if (r9.mLastLayoutHeight == r12) goto L20;
        goto L20
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int r8, int r9) {
        if (this.mScene != null) goto L6;
        super.onMeasure(r8, r9);
        return;
    L6:
        boolean r3 = false;
        if (this.mLastWidthMeasureSpec == r8) goto L9;
    L12:
        boolean r4 = true;
    L14:
        if (this.mNeedsFireTransitionCompleted == false) goto L17;
        this.mNeedsFireTransitionCompleted = false;
        onNewStateAttachHandlers();
        processTransitionCompleted();
        r4 = true;
    L17:
        if (this.mDirtyHierarchy == false) goto L19;
        r4 = true;
    L19:
        this.mLastWidthMeasureSpec = r8;
        this.mLastHeightMeasureSpec = r9;
        int r5 = this.mScene.getStartId();
        int r6 = this.mScene.getEndId();
        if (r4 == true) goto L24;
        if (this.mModel.isNotConfiguredWith(r5, r6) == true) goto L24;
    L26:
        if (r4 == false) goto L28;
        super.onMeasure(r8, r9);
    L28:
        r3 = true;
    L30:
        if (this.mMeasureDuringTransition == true) goto L32;
        if (r3 == true) goto L32;
    L41:
        evaluateLayout();
        return;
    L32:
        int r10 = getPaddingTop() + getPaddingBottom();
        int r7 = this.mLayoutWidget.getWidth() + (getPaddingLeft() + getPaddingRight());
        int r11 = this.mLayoutWidget.getHeight() + r10;
        int r12 = this.mWidthMeasureMode;
        if (r12 == Integer.MIN_VALUE) goto L35;
        if (r12 == 0) goto L35;
    L36:
        int r13 = this.mHeightMeasureMode;
        if (r13 == Integer.MIN_VALUE) goto L39;
        if (r13 == 0) goto L39;
    L40:
        setMeasuredDimension(r7, r11);
    L39:
        int r14 = this.mStartWrapHeight;
        r11 = (int) (r14 + (this.mPostInterpolationPosition * (this.mEndWrapHeight - r14)));
        requestLayout();
    L35:
        int r15 = this.mStartWrapWidth;
        r7 = (int) (r15 + (this.mPostInterpolationPosition * (this.mEndWrapWidth - r15)));
        requestLayout();
    L24:
        if (this.mBeginState == (-1)) goto L26;
        super.onMeasure(r8, r9);
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(r5), this.mScene.getConstraintSet(r6));
        this.mModel.reEvaluateState();
        this.mModel.setMeasuredId(r5, r6);
        goto L30
    L9:
        if (this.mLastHeightMeasureSpec != r9) goto L12;
        r4 = false;
        goto L14
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View r3, float r4, float r5, boolean r6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View r3, float r4, float r5) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull final View r11, int r12, int r13, @NonNull int[] r14, int r15) {
        MotionScene r16 = this.mScene;
        if (r16 == null) goto L58;
        MotionScene.Transition r3 = r16.mCurrentTransition;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.isEnabled() == false) goto L59;
        int r4 = -1;
        if (r3.isEnabled() == false) goto L20;
        TouchResponse r5 = r3.getTouchResponse();
        if (r5 == null) goto L20;
        int r6 = r5.getTouchRegionId();
        if (r6 == (-1)) goto L20;
        if (r11.getId() == r6) goto L20;
        return;
    L20:
        if (r16.getMoveWhenScrollAtTop() == false) goto L34;
        TouchResponse r7 = r3.getTouchResponse();
        if (r7 != null) goto L24;
    L26:
        float r8 = this.mTransitionPosition;
        if (r8 == 1.0f) goto L31;
        if (r8 != 0.0f) goto L34;
    L31:
        if (r11.canScrollVertically(r4) == false) goto L34;
        return;
    L24:
        if ((r7.getFlags() & 4) == 0) goto L26;
        r4 = r13;
    L34:
        if (r3.getTouchResponse() != null) goto L36;
    L47:
        float r17 = this.mTransitionPosition;
        long r9 = getNanoTime();
        float r10 = r12;
        this.mScrollTargetDX = r10;
        float r18 = r13;
        this.mScrollTargetDY = r18;
        this.mScrollTargetDT = (float) ((r9 - this.mScrollTargetTime) * 1.0E-9d);
        this.mScrollTargetTime = r9;
        r16.processScrollMove(r10, r18);
        if (r17 == this.mTransitionPosition) goto L50;
        r14[0] = r12;
        r14[1] = r13;
    L50:
        evaluate(false);
        if (r14[0] == 0) goto L53;
    L54:
        this.mUndergoingMotion = true;
        return;
    L53:
        if (r14[1] != 0) goto L54;
        return;
    L36:
        if ((r3.getTouchResponse().getFlags() & 1) == 0) goto L47;
        float r19 = r16.getProgressDirection(r12, r13);
        float r20 = this.mTransitionLastPosition;
        if (r20 > 0.0f) goto L42;
        if (r19 >= 0.0f) goto L42;
    L45:
        r11.setNestedScrollingEnabled(false);
        r11.post(new AnonymousClass3(this, r11));
        return;
    L42:
        if (r20 < 1.0f) goto L47;
        if (r19 <= 0.0f) goto L47;
    L59:
        return;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, int r8) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5, int r6) {
        this.mScrollTargetTime = getNanoTime();
        this.mScrollTargetDT = 0.0f;
        this.mScrollTargetDX = 0.0f;
        this.mScrollTargetDY = 0.0f;
    }

    void onNewStateAttachHandlers() {
        MotionScene r3 = this.mScene;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.autoTransition(this, this.mCurrentState) == false) goto L9;
        requestLayout();
        return;
    L9:
        int r4 = this.mCurrentState;
        if (r4 == (-1)) goto L13;
        this.mScene.addOnClickListeners(this, r4);
    L13:
        if (this.mScene.supportTouch() == false) goto L16;
        this.mScene.setupTouch();
        return;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 == null) goto L6;
        r4.setRtl(isRtl());
        return;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View r3, @NonNull View r4, int r5, int r6) {
        MotionScene r7 = this.mScene;
        if (r7 == null) goto L13;
        MotionScene.Transition r8 = r7.mCurrentTransition;
        if (r8 != null) goto L7;
        return false;
    L7:
        if (r8.getTouchResponse() != null) goto L9;
        return false;
    L9:
        if ((this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 2) != 0) goto L17;
        return true;
    L17:
        return false;
    L13:
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View r3, int r4) {
        MotionScene r5 = this.mScene;
        if (r5 == null) goto L9;
        float r6 = this.mScrollTargetDT;
        if (r6 == 0.0f) goto L10;
        r5.processScrollUp(this.mScrollTargetDX / r6, this.mScrollTargetDY / r6);
        return;
    L10:
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        MotionScene r4 = this.mScene;
        if (r4 == null) goto L21;
        if (this.mInteractionEnabled == false) goto L21;
        if (r4.supportTouch() == false) goto L21;
        MotionScene.Transition r5 = this.mScene.mCurrentTransition;
        if (r5 != null) goto L11;
    L14:
        this.mScene.processTouchEvent(r3, getCurrentState(), this);
        if (this.mScene.mCurrentTransition.isTransitionFlag(4) == true) goto L17;
        return true;
    L17:
        return this.mScene.mCurrentTransition.getTouchResponse().isDragStarted();
    L11:
        if (r5.isEnabled() == true) goto L14;
        return super.onTouchEvent(r3);
    L21:
        return super.onTouchEvent(r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View r3) {
        super.onViewAdded(r3);
        if ((r3 instanceof MotionHelper) == false) goto L26;
        MotionHelper r4 = (MotionHelper) r3;
        if (this.mTransitionListeners != null) goto L7;
        this.mTransitionListeners = new CopyOnWriteArrayList();
    L7:
        this.mTransitionListeners.add(r4);
        if (r4.isUsedOnShow() == false) goto L14;
        if (this.mOnShowHelpers != null) goto L12;
        this.mOnShowHelpers = new ArrayList();
    L12:
        this.mOnShowHelpers.add(r4);
    L14:
        if (r4.isUseOnHide() == false) goto L20;
        if (this.mOnHideHelpers != null) goto L18;
        this.mOnHideHelpers = new ArrayList();
    L18:
        this.mOnHideHelpers.add(r4);
    L20:
        if (r4.isDecorator() == true) goto L22;
        return;
    L22:
        if (this.mDecoratorsHelpers != null) goto L24;
        this.mDecoratorsHelpers = new ArrayList();
    L24:
        this.mDecoratorsHelpers.add(r4);
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View r3) {
        super.onViewRemoved(r3);
        ArrayList<MotionHelper> r4 = this.mOnShowHelpers;
        if (r4 == null) goto L5;
        r4.remove(r3);
    L5:
        ArrayList<MotionHelper> r5 = this.mOnHideHelpers;
        if (r5 == null) goto L9;
        r5.remove(r3);
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int r3) {
        this.mConstraintLayoutSpec = null;
    }

    @Deprecated
    public void rebuildMotion() {
        Log.e(TAG, "This method is deprecated. Please call rebuildScene() instead.");
        rebuildScene();
    }

    public void rebuildScene() {
        this.mModel.reEvaluateState();
        invalidate();
    }

    public boolean removeTransitionListener(TransitionListener r3) {
        CopyOnWriteArrayList<TransitionListener> r4 = this.mTransitionListeners;
        if (r4 != null) goto L7;
        return false;
    L7:
        return r4.remove(r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mMeasureDuringTransition == false) goto L5;
    L19:
        super.requestLayout();
        return;
    L5:
        if (this.mCurrentState != (-1)) goto L19;
        MotionScene r3 = this.mScene;
        if (r3 == null) goto L19;
        MotionScene.Transition r4 = r3.mCurrentTransition;
        if (r4 == null) goto L19;
        int r5 = r4.getLayoutDuringTransition();
        if (r5 != 0) goto L14;
        return;
    L14:
        if (r5 != 2) goto L19;
        int r6 = getChildCount();
        int r7 = 0;
    L16:
        if (r7 >= r6) goto L22;
        View r8 = getChildAt(r7);
        this.mFrameArrayList.get(r8).remeasure();
        r7 = r7 + 1;
        goto L16
    }

    public void rotateTo(int r6, int r7) {
        int r3 = 1;
        this.mInRotation = true;
        this.mPreRotateWidth = getWidth();
        this.mPreRotateHeight = getHeight();
        int r4 = getDisplay().getRotation();
        if (((r4 + 1) % 4) > ((this.mPreviouseRotation + 1) % 4)) goto L6;
        r3 = 2;
    L6:
        this.mRotatMode = r3;
        this.mPreviouseRotation = r4;
        int r5 = getChildCount();
        int r8 = 0;
    L7:
        if (r8 >= r5) goto L12;
        View r9 = getChildAt(r8);
        ViewState r10 = this.mPreRotate.get(r9);
        if (r10 != null) goto L11;
        r10 = new ViewState();
        this.mPreRotate.put(r9, r10);
    L11:
        r10.getState(r9);
        r8 = r8 + 1;
        goto L7
    L12:
        this.mBeginState = -1;
        this.mEndState = r6;
        this.mScene.setTransition(-1, r6);
        this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(this.mEndState));
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        invalidate();
        transitionToEnd(new AnonymousClass2(this));
        if (r7 <= 0) goto L19;
        this.mTransitionDuration = r7 / 1000.0f;
        return;
    }

    public void scheduleTransitionTo(int r4) {
        if (getCurrentState() != (-1)) goto L6;
        transitionToState(r4);
        return;
    L6:
        int[] r3 = this.mScheduledTransitionTo;
        if (r3 != null) goto L10;
        this.mScheduledTransitionTo = new int[4];
    L12:
        int[] r5 = this.mScheduledTransitionTo;
        int r6 = this.mScheduledTransitions;
        this.mScheduledTransitions = r6 + 1;
        r5[r6] = r4;
        return;
    L10:
        if (r3.length > this.mScheduledTransitions) goto L12;
        this.mScheduledTransitionTo = Arrays.copyOf(r3, r3.length * 2);
        goto L12
    }

    public void setDebugMode(int r3) {
        this.mDebugPath = r3;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean r3) {
        this.mDelayedApply = r3;
    }

    public void setInteractionEnabled(boolean r3) {
        this.mInteractionEnabled = r3;
    }

    public void setInterpolatedProgress(float r3) {
        if (this.mScene == null) goto L8;
        setState(TransitionState.MOVING);
        Interpolator r4 = this.mScene.getInterpolator();
        if (r4 == null) goto L8;
        setProgress(r4.getInterpolation(r3));
        return;
    L8:
        setProgress(r3);
    }

    public void setOnHide(float r4) {
        ArrayList<MotionHelper> r3 = this.mOnHideHelpers;
        if (r3 == null) goto L7;
        int r5 = r3.size();
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L9;
        this.mOnHideHelpers.get(r6).setProgress(r4);
        r6 = r6 + 1;
        goto L5
    L9:
        return;
    }

    public void setOnShow(float r4) {
        ArrayList<MotionHelper> r3 = this.mOnShowHelpers;
        if (r3 == null) goto L7;
        int r5 = r3.size();
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L9;
        this.mOnShowHelpers.get(r6).setProgress(r4);
        r6 = r6 + 1;
        goto L5
    L9:
        return;
    }

    public void setProgress(float r3, float r4) {
        if (isAttachedToWindow() == false) goto L5;
        setProgress(r3);
        setState(TransitionState.MOVING);
        this.mLastVelocity = r4;
        float r5 = 0.0f;
        if (r4 == 0.0f) goto L16;
        if (r4 <= 0.0f) goto L13;
        r5 = 1.0f;
    L13:
        animateTo(r5);
        return;
    L16:
        if (r3 != 0.0f) goto L18;
        return;
    L18:
        if (r3 != 1.0f) goto L20;
        return;
    L20:
        if (r3 <= 0.5f) goto L22;
        r5 = 1.0f;
    L22:
        animateTo(r5);
        return;
    L5:
        if (this.mStateCache != null) goto L7;
        this.mStateCache = new StateCache(this);
    L7:
        this.mStateCache.setProgress(r3);
        this.mStateCache.setVelocity(r4);
    }

    public void setScene(MotionScene r3) {
        this.mScene = r3;
        r3.setRtl(isRtl());
        rebuildScene();
    }

    void setStartState(int r3) {
        if (isAttachedToWindow() == false) goto L5;
        this.mCurrentState = r3;
        return;
    L5:
        if (this.mStateCache != null) goto L7;
        this.mStateCache = new StateCache(this);
    L7:
        this.mStateCache.setStartState(r3);
        this.mStateCache.setEndState(r3);
    }

    void setState(TransitionState r5) {
        TransitionState r3 = TransitionState.FINISHED;
        if (r5 == r3) goto L5;
    L7:
        TransitionState r4 = this.mTransitionState;
        this.mTransitionState = r5;
        TransitionState r6 = TransitionState.MOVING;
        if (r4 != r6) goto L11;
        if (r5 != r6) goto L11;
        fireTransitionChange();
    L11:
        int r7 = r4.ordinal();
        if (r7 != 0) goto L14;
    L21:
        if (r5 != r6) goto L23;
        fireTransitionChange();
    L23:
        if (r5 != r3) goto L27;
        fireTransitionCompleted();
        return;
    L27:
        return;
    L14:
        if (r7 == 1) goto L21;
        if (r7 != 2) goto L29;
        if (r5 != r3) goto L26;
        fireTransitionCompleted();
        return;
    L26:
        return;
    L29:
        return;
    L5:
        if (this.mCurrentState != (-1)) goto L7;
    }

    public void setTransition(int r4, int r5) {
        if (isAttachedToWindow() == false) goto L5;
        MotionScene r3 = this.mScene;
        if (r3 == null) goto L13;
        this.mBeginState = r4;
        this.mEndState = r5;
        r3.setTransition(r4, r5);
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(r4), this.mScene.getConstraintSet(r5));
        rebuildScene();
        this.mTransitionLastPosition = 0.0f;
        transitionToStart();
        return;
    L13:
        return;
    L5:
        if (this.mStateCache != null) goto L7;
        this.mStateCache = new StateCache(this);
    L7:
        this.mStateCache.setStartState(r4);
        this.mStateCache.setEndState(r5);
    }

    public void setTransitionDuration(int r3) {
        MotionScene r4 = this.mScene;
        if (r4 != null) goto L6;
        Log.e(TAG, "MotionScene not defined");
        return;
    L6:
        r4.setDuration(r3);
    }

    public void setTransitionListener(TransitionListener r3) {
        this.mTransitionListener = r3;
    }

    public void setTransitionState(Bundle r3) {
        if (this.mStateCache != null) goto L5;
        this.mStateCache = new StateCache(this);
    L5:
        this.mStateCache.setTransitionState(r3);
        if (isAttachedToWindow() == false) goto L9;
        this.mStateCache.apply();
        return;
    }

    @Override // android.view.View
    public String toString() {
        Context r3 = getContext();
        return Debug.getName(r3, this.mBeginState) + "->" + Debug.getName(r3, this.mEndState) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    public void touchAnimateTo(int r10, float r11, float r12) {
        if (this.mScene != null) goto L6;
        return;
    L6:
        if (this.mTransitionLastPosition != r11) goto L8;
        return;
    L8:
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
        this.mTransitionGoalPosition = r11;
        this.mInTransition = true;
        if (r10 == 0) goto L25;
        if (r10 == 1) goto L25;
        if (r10 == 2) goto L25;
        if (r10 != 4) goto L15;
        this.mDecelerateLogic.config(r12, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
        this.mInterpolator = this.mDecelerateLogic;
    L39:
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
        return;
    L15:
        if (r10 == 5) goto L21;
        if (r10 == 6) goto L25;
        if (r10 == 7) goto L25;
    L21:
        if (willJump(r12, this.mTransitionLastPosition, this.mScene.getMaxAcceleration()) == false) goto L23;
        this.mDecelerateLogic.config(r12, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
        this.mInterpolator = this.mDecelerateLogic;
        goto L39
    L23:
        this.mStopLogic.config(this.mTransitionLastPosition, r11, r12, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
        this.mLastVelocity = 0.0f;
        int r13 = this.mCurrentState;
        this.mTransitionGoalPosition = r11;
        this.mCurrentState = r13;
        this.mInterpolator = this.mStopLogic;
    L25:
        if (r10 == 1) goto L33;
        if (r10 == 7) goto L33;
        if (r10 == 2) goto L32;
        if (r10 == 6) goto L32;
    L31:
        float r3 = r11;
    L35:
        if (this.mScene.getAutoCompleteMode() != 0) goto L37;
        this.mStopLogic.config(this.mTransitionLastPosition, r3, r12, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
    L38:
        int r14 = this.mCurrentState;
        this.mTransitionGoalPosition = r3;
        this.mCurrentState = r14;
        this.mInterpolator = this.mStopLogic;
        goto L39
    L37:
        this.mStopLogic.springConfig(this.mTransitionLastPosition, r3, r12, this.mScene.getSpringMass(), this.mScene.getSpringStiffiness(), this.mScene.getSpringDamping(), this.mScene.getSpringStopThreshold(), this.mScene.getSpringBoundary());
    L32:
        r11 = 1.0f;
    L33:
        r3 = 0.0f;
        goto L35
    }

    public void touchSpringTo(float r12, float r13) {
        if (this.mScene != null) goto L6;
        return;
    L6:
        if (this.mTransitionLastPosition != r12) goto L8;
        return;
    L8:
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
        this.mTransitionGoalPosition = r12;
        this.mInTransition = true;
        this.mStopLogic.springConfig(this.mTransitionLastPosition, r12, r13, this.mScene.getSpringMass(), this.mScene.getSpringStiffiness(), this.mScene.getSpringDamping(), this.mScene.getSpringStopThreshold(), this.mScene.getSpringBoundary());
        int r14 = this.mCurrentState;
        this.mTransitionGoalPosition = r12;
        this.mCurrentState = r14;
        this.mInterpolator = this.mStopLogic;
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        animateTo(1.0f);
        this.mOnComplete = null;
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToState(int r3) {
        if (isAttachedToWindow() == false) goto L5;
        transitionToState(r3, -1, -1);
        return;
    L5:
        if (this.mStateCache != null) goto L7;
        this.mStateCache = new StateCache(this);
    L7:
        this.mStateCache.setEndState(r3);
    }

    public void updateState(int r3, ConstraintSet r4) {
        MotionScene r5 = this.mScene;
        if (r5 == null) goto L5;
        r5.setConstraintSet(r3, r4);
    L5:
        updateState();
        if (this.mCurrentState != r3) goto L9;
        r4.applyTo(this);
        return;
    }

    public void updateStateAnimate(int r4, ConstraintSet r5, int r6) {
        if (this.mScene != null) goto L6;
        return;
    L6:
        if (this.mCurrentState != r4) goto L9;
        updateState(R.id.view_transition, getConstraintSet(r4));
        setState(R.id.view_transition, -1, -1);
        updateState(r4, r5);
        MotionScene.Transition r7 = new MotionScene.Transition(-1, this.mScene, R.id.view_transition, r4);
        r7.setDuration(r6);
        setTransition(r7);
        transitionToEnd();
        return;
    }

    public void viewTransition(int r3, View... r4) {
        MotionScene r5 = this.mScene;
        if (r5 == null) goto L6;
        r5.viewTransition(r3, r4);
        return;
    L6:
        Log.e(TAG, " no motionScene");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, int r8, int[] r9) {
        if (this.mUndergoingMotion == true) goto L6;
        if (r4 != 0) goto L6;
        if (r5 != 0) goto L6;
    L7:
        this.mUndergoingMotion = false;
        return;
    L6:
        r9[0] = r9[0] + r6;
        r9[1] = r9[1] + r7;
        goto L7
    }

    public void transitionToStart(Runnable r3) {
        animateTo(0.0f);
        this.mOnComplete = r3;
    }

    public void transitionToEnd(Runnable r3) {
        animateTo(1.0f);
        this.mOnComplete = r3;
    }

    public void transitionToState(int r3, int r4) {
        if (isAttachedToWindow() == false) goto L5;
        transitionToState(r3, -1, -1, r4);
        return;
    L5:
        if (this.mStateCache != null) goto L7;
        this.mStateCache = new StateCache(this);
    L7:
        this.mStateCache.setEndState(r3);
    }

    public void updateState() {
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        rebuildScene();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int r3, int r4, int r5) {
        setState(TransitionState.SETUP);
        this.mCurrentState = r3;
        this.mBeginState = -1;
        this.mEndState = -1;
        ConstraintLayoutStates r6 = this.mConstraintLayoutSpec;
        if (r6 == null) goto L6;
        r6.updateConstraints(r3, r4, r5);
        return;
    L6:
        MotionScene r7 = this.mScene;
        if (r7 == null) goto L10;
        r7.getConstraintSet(r3).applyTo(this);
        return;
    }

    public void setProgress(float r6) {
        if (r6 >= 0.0f) goto L5;
    L6:
        Log.w(TAG, "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
    L8:
        if (isAttachedToWindow() == false) goto L10;
        if (r6 > 0.0f) goto L24;
        if (this.mTransitionLastPosition == 1.0f) goto L18;
    L20:
        this.mCurrentState = this.mBeginState;
        if (this.mTransitionLastPosition != 0.0f) goto L35;
        setState(TransitionState.FINISHED);
    L35:
        if (this.mScene != null) goto L37;
        return;
    L37:
        this.mTransitionInstantly = true;
        this.mTransitionGoalPosition = r6;
        this.mTransitionPosition = r6;
        this.mTransitionLastTime = -1;
        this.mAnimationStartTime = -1;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
        return;
    L18:
        if (this.mCurrentState != this.mEndState) goto L20;
        setState(TransitionState.MOVING);
        goto L20
    L24:
        if (r6 >= 1.0f) goto L26;
        this.mCurrentState = -1;
        setState(TransitionState.MOVING);
        goto L35
    L26:
        if (this.mTransitionLastPosition == 0.0f) goto L28;
    L30:
        this.mCurrentState = this.mEndState;
        if (this.mTransitionLastPosition != 1.0f) goto L35;
        setState(TransitionState.FINISHED);
        goto L35
    L28:
        if (this.mCurrentState != this.mBeginState) goto L30;
        setState(TransitionState.MOVING);
        goto L30
    L10:
        if (this.mStateCache != null) goto L12;
        this.mStateCache = new StateCache(this);
    L12:
        this.mStateCache.setProgress(r6);
        return;
    L5:
        if (r6 <= 1.0f) goto L8;
        goto L6
    }

    public void transitionToState(int r3, int r4, int r5) {
        transitionToState(r3, r4, r5, -1);
    }

    public void transitionToState(int r11, int r12, int r13, int r14) {
        MotionScene r3 = this.mScene;
        if (r3 == null) goto L9;
        StateSet r4 = r3.mStateSet;
        if (r4 == null) goto L9;
        int r15 = r4.convertToConstraintSet(this.mCurrentState, r11, r12, r13);
        if (r15 == (-1)) goto L9;
        r11 = r15;
    L9:
        int r16 = this.mCurrentState;
        if (r16 != r11) goto L13;
        return;
    L13:
        if (this.mBeginState != r11) goto L19;
        animateTo(0.0f);
        if (r14 <= 0) goto L90;
        this.mTransitionDuration = r14 / 1000.0f;
        return;
    L90:
        return;
    L19:
        if (this.mEndState != r11) goto L24;
        animateTo(1.0f);
        if (r14 <= 0) goto L91;
        this.mTransitionDuration = r14 / 1000.0f;
        return;
    L91:
        return;
    L24:
        this.mEndState = r11;
        if (r16 == (-1)) goto L30;
        setTransition(r16, r11);
        animateTo(1.0f);
        this.mTransitionLastPosition = 0.0f;
        transitionToEnd();
        if (r14 <= 0) goto L92;
        this.mTransitionDuration = r14 / 1000.0f;
        return;
    L92:
        return;
    L30:
        int r17 = 0;
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionLastTime = getNanoTime();
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionInstantly = false;
        this.mInterpolator = null;
        if (r14 != (-1)) goto L33;
        this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
    L33:
        this.mBeginState = -1;
        this.mScene.setTransition(-1, this.mEndState);
        SparseArray r5 = new SparseArray();
        if (r14 != 0) goto L36;
        this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
    L38:
        int r18 = getChildCount();
        this.mFrameArrayList.clear();
        int r6 = 0;
    L39:
        if (r6 >= r18) goto L41;
        View r7 = getChildAt(r6);
        this.mFrameArrayList.put(r7, new MotionController(r7));
        r5.put(r7.getId(), this.mFrameArrayList.get(r7));
        r6 = r6 + 1;
        goto L39
    L41:
        this.mInTransition = true;
        this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(r11));
        rebuildScene();
        this.mModel.build();
        computeCurrentPositions();
        int r8 = getWidth();
        int r9 = getHeight();
        if (this.mDecoratorsHelpers == null) goto L61;
        int r19 = 0;
    L44:
        if (r19 >= r18) goto L50;
        MotionController r110 = this.mFrameArrayList.get(getChildAt(r19));
        if (r110 == null) goto L49;
        this.mScene.getKeyFrames(r110);
    L49:
        r19 = r19 + 1;
        goto L44
    L50:
        Iterator<MotionHelper> r111 = this.mDecoratorsHelpers.iterator();
    L52:
        if (r111.hasNext() == false) goto L54;
        r111.next().onPreSetup(this, this.mFrameArrayList);
        goto L52
    L54:
        int r112 = 0;
    L55:
        if (r112 >= r18) goto L68;
        MotionController r10 = this.mFrameArrayList.get(getChildAt(r112));
        if (r10 == null) goto L60;
        r10.setup(r8, r9, this.mTransitionDuration, getNanoTime());
    L60:
        r112 = r112 + 1;
    L68:
        float r113 = this.mScene.getStaggered();
        if (r113 == 0.0f) goto L75;
        float r114 = Float.MAX_VALUE;
        float r20 = -3.4028235E38f;
        int r21 = 0;
    L71:
        if (r21 >= r18) goto L73;
        MotionController r22 = this.mFrameArrayList.get(getChildAt(r21));
        float r23 = r22.getFinalY() + r22.getFinalX();
        r114 = Math.min(r114, r23);
        r20 = Math.max(r20, r23);
        r21 = r21 + 1;
    L73:
        if (r17 >= r18) goto L75;
        MotionController r24 = this.mFrameArrayList.get(getChildAt(r17));
        float r25 = r24.getFinalX();
        float r26 = r24.getFinalY();
        r24.mStaggerScale = 1.0f / (1.0f - r113);
        r24.mStaggerOffset = r113 - ((((r25 + r26) - r114) * r113) / (r20 - r114));
        r17 = r17 + 1;
    L75:
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
        return;
    L61:
        int r115 = 0;
    L62:
        if (r115 >= r18) goto L68;
        MotionController r27 = this.mFrameArrayList.get(getChildAt(r115));
        if (r27 == null) goto L67;
        this.mScene.getKeyFrames(r27);
        r27.setup(r8, r9, this.mTransitionDuration, getNanoTime());
    L67:
        r115 = r115 + 1;
        goto L62
    L36:
        if (r14 <= 0) goto L38;
        this.mTransitionDuration = r14 / 1000.0f;
        goto L38
    }

    public void setTransition(int r8) {
        if (this.mScene == null) goto L36;
        MotionScene.Transition r9 = getTransition(r8);
        this.mBeginState = r9.getStartConstraintSetId();
        this.mEndState = r9.getEndConstraintSetId();
        if (isAttachedToWindow() == false) goto L7;
        int r3 = this.mCurrentState;
        float r4 = 0.0f;
        if (r3 != this.mBeginState) goto L15;
        float r5 = 0.0f;
    L18:
        this.mScene.setTransition(r9);
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        rebuildScene();
        if (this.mTransitionLastPosition == r5) goto L27;
        if (r5 != 0.0f) goto L24;
        endTrigger(true);
        this.mScene.getConstraintSet(this.mBeginState).applyTo(this);
        goto L27
    L24:
        if (r5 != 1.0f) goto L27;
        endTrigger(false);
        this.mScene.getConstraintSet(this.mEndState).applyTo(this);
    L27:
        if (Float.isNaN(r5) == true) goto L30;
        r4 = r5;
    L30:
        this.mTransitionLastPosition = r4;
        if (Float.isNaN(r5) == false) goto L34;
        Log.v(TAG, Debug.getLocation() + " transitionToStart ");
        transitionToStart();
        return;
    L34:
        setProgress(r5);
        return;
    L15:
        if (r3 != this.mEndState) goto L17;
        r5 = 1.0f;
        goto L18
    L17:
        r5 = Float.NaN;
        goto L18
    L7:
        if (this.mStateCache != null) goto L9;
        this.mStateCache = new StateCache(this);
    L9:
        this.mStateCache.setStartState(this.mBeginState);
        this.mStateCache.setEndState(this.mEndState);
        return;
    }

    private void checkStructure(int r11, ConstraintSet r12) {
        String r13 = Debug.getName(getContext(), r11);
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L12;
        View r6 = getChildAt(r5);
        int r7 = r6.getId();
        if (r7 != (-1)) goto L9;
        Log.w(TAG, "CHECK: " + r13 + " ALL VIEWS SHOULD HAVE ID's " + r6.getClass().getName() + " does not!");
    L9:
        if (r12.getConstraint(r7) != null) goto L11;
        Log.w(TAG, "CHECK: " + r13 + " NO CONSTRAINTS for " + Debug.getName(r6));
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        int[] r8 = r12.getKnownIds();
    L14:
        if (r4 >= r8.length) goto L25;
        int r9 = r8[r4];
        String r10 = Debug.getName(getContext(), r9);
        if (findViewById(r8[r4]) != null) goto L19;
        Log.w(TAG, "CHECK: " + r13 + " NO View matches id " + r10);
    L19:
        if (r12.getHeight(r9) != (-1)) goto L22;
        Log.w(TAG, "CHECK: " + r13 + "(" + r10 + ") no LAYOUT_HEIGHT");
    L22:
        if (r12.getWidth(r9) != (-1)) goto L24;
        Log.w(TAG, "CHECK: " + r13 + "(" + r10 + ") no LAYOUT_HEIGHT");
    L24:
        r4 = r4 + 1;
        goto L14
    }

    protected void setTransition(MotionScene.Transition r5) {
        this.mScene.setTransition(r5);
        setState(TransitionState.SETUP);
        if (this.mCurrentState != this.mScene.getEndId()) goto L5;
        this.mTransitionLastPosition = 1.0f;
        this.mTransitionPosition = 1.0f;
        this.mTransitionGoalPosition = 1.0f;
    L7:
        if (r5.isTransitionFlag(1) == false) goto L9;
        long r3 = -1;
    L10:
        this.mTransitionLastTime = r3;
        int r6 = this.mScene.getStartId();
        int r4 = this.mScene.getEndId();
        if (r6 == this.mBeginState) goto L13;
    L15:
        this.mBeginState = r6;
        this.mEndState = r4;
        this.mScene.setTransition(r6, r4);
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        this.mModel.setMeasuredId(this.mBeginState, this.mEndState);
        this.mModel.reEvaluateState();
        rebuildScene();
        return;
    L13:
        if (r4 != this.mEndState) goto L15;
        return;
    L9:
        r3 = getNanoTime();
        goto L10
    L5:
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        goto L7
    }

    private void checkStructure(MotionScene.Transition r3) {
        if (r3.getStartConstraintSetId() != r3.getEndConstraintSetId()) goto L6;
        Log.e(TAG, "CHECK: start and end constraint set should not be the same!");
        return;
    }

    public MotionLayout(@NonNull Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(r7);
    }

    public MotionLayout(@NonNull Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(r6);
    }
}
