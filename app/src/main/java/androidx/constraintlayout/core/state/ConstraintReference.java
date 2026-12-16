package androidx.constraintlayout.core.state;

import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintReference implements Reference {
    float mAlpha;
    Object mBaselineToBaseline;
    Object mBaselineToBottom;
    Object mBaselineToTop;

    @Nullable
    Object mBottomToBaseline;
    protected Object mBottomToBottom;
    protected Object mBottomToTop;
    private float mCircularAngle;
    Object mCircularConstraint;
    private float mCircularDistance;
    private ConstraintWidget mConstraintWidget;
    private HashMap<String, Integer> mCustomColors;
    private HashMap<String, Float> mCustomFloats;
    protected Object mEndToEnd;
    protected Object mEndToStart;
    Facade mFacade;
    protected float mHorizontalBias;
    int mHorizontalChainStyle;
    float mHorizontalChainWeight;
    Dimension mHorizontalDimension;
    private Object mKey;
    State.Constraint mLast;
    protected Object mLeftToLeft;
    protected Object mLeftToRight;
    int mMarginBaseline;
    int mMarginBaselineGone;
    protected int mMarginBottom;
    protected int mMarginBottomGone;
    protected int mMarginEnd;
    protected int mMarginEndGone;
    protected int mMarginLeft;
    protected int mMarginLeftGone;
    protected int mMarginRight;
    protected int mMarginRightGone;
    protected int mMarginStart;
    protected int mMarginStartGone;
    protected int mMarginTop;
    protected int mMarginTopGone;
    TypedBundle mMotionProperties;
    float mPivotX;
    float mPivotY;
    protected Object mRightToLeft;
    protected Object mRightToRight;
    float mRotationX;
    float mRotationY;
    float mRotationZ;
    float mScaleX;
    float mScaleY;
    protected Object mStartToEnd;
    protected Object mStartToStart;
    final State mState;
    String mTag;

    @Nullable
    Object mTopToBaseline;
    protected Object mTopToBottom;
    protected Object mTopToTop;
    float mTranslationX;
    float mTranslationY;
    float mTranslationZ;
    protected float mVerticalBias;
    int mVerticalChainStyle;
    float mVerticalChainWeight;
    Dimension mVerticalDimension;
    private Object mView;
    int mVisibility;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.ConstraintReference$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$state$State$Constraint = null;

        static {
            int[] r3 = new int[State.Constraint.values().length];
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint = r3;
            r3[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L24
        L68:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L25
        L50:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L26
        L64:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L27
        L70:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.START_TO_START.ordinal()] = 5;     // Catch: NoSuchFieldError -> L28
        L52:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.START_TO_END.ordinal()] = 6;     // Catch: NoSuchFieldError -> L29
        L56:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.END_TO_START.ordinal()] = 7;     // Catch: NoSuchFieldError -> L30
        L82:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.END_TO_END.ordinal()] = 8;     // Catch: NoSuchFieldError -> L31
        L46:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.TOP_TO_TOP.ordinal()] = 9;     // Catch: NoSuchFieldError -> L32
        L74:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;     // Catch: NoSuchFieldError -> L33
        L78:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.TOP_TO_BASELINE.ordinal()] = 11;     // Catch: NoSuchFieldError -> L34
        L60:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 12;     // Catch: NoSuchFieldError -> L35
        L66:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 13;     // Catch: NoSuchFieldError -> L36
        L48:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BOTTOM_TO_BASELINE.ordinal()] = 14;     // Catch: NoSuchFieldError -> L37
        L54:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BASELINE_TO_BOTTOM.ordinal()] = 15;     // Catch: NoSuchFieldError -> L38
        L80:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BASELINE_TO_TOP.ordinal()] = 16;     // Catch: NoSuchFieldError -> L39
        L44:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 17;     // Catch: NoSuchFieldError -> L40
        L72:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.CIRCULAR_CONSTRAINT.ordinal()] = 18;     // Catch: NoSuchFieldError -> L41
        L76:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 19;     // Catch: NoSuchFieldError -> L42
        L58:
            $SwitchMap$androidx$constraintlayout$core$state$State$Constraint[State.Constraint.CENTER_VERTICALLY.ordinal()] = 20;     // Catch: NoSuchFieldError -> L43
            return;
        }
    }

    public interface ConstraintReferenceFactory {
        ConstraintReference create(State r3);
    }

    static class IncorrectConstraintException extends Exception {
        private final ArrayList<String> mErrors;

        IncorrectConstraintException(ArrayList<String> r3) {
            this.mErrors = r3;
        }

        public ArrayList<String> getErrors() {
            return this.mErrors;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }

    public ConstraintReference(State r4) {
        this.mTag = null;
        this.mFacade = null;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainWeight = -1.0f;
        this.mVerticalChainWeight = -1.0f;
        this.mHorizontalBias = 0.5f;
        this.mVerticalBias = 0.5f;
        this.mMarginLeft = 0;
        this.mMarginRight = 0;
        this.mMarginStart = 0;
        this.mMarginEnd = 0;
        this.mMarginTop = 0;
        this.mMarginBottom = 0;
        this.mMarginLeftGone = 0;
        this.mMarginRightGone = 0;
        this.mMarginStartGone = 0;
        this.mMarginEndGone = 0;
        this.mMarginTopGone = 0;
        this.mMarginBottomGone = 0;
        this.mMarginBaseline = 0;
        this.mMarginBaselineGone = 0;
        this.mPivotX = Float.NaN;
        this.mPivotY = Float.NaN;
        this.mRotationX = Float.NaN;
        this.mRotationY = Float.NaN;
        this.mRotationZ = Float.NaN;
        this.mTranslationX = Float.NaN;
        this.mTranslationY = Float.NaN;
        this.mTranslationZ = Float.NaN;
        this.mAlpha = Float.NaN;
        this.mScaleX = Float.NaN;
        this.mScaleY = Float.NaN;
        this.mVisibility = 0;
        this.mLeftToLeft = null;
        this.mLeftToRight = null;
        this.mRightToLeft = null;
        this.mRightToRight = null;
        this.mStartToStart = null;
        this.mStartToEnd = null;
        this.mEndToStart = null;
        this.mEndToEnd = null;
        this.mTopToTop = null;
        this.mTopToBottom = null;
        this.mTopToBaseline = null;
        this.mBottomToTop = null;
        this.mBottomToBottom = null;
        this.mBottomToBaseline = null;
        this.mBaselineToBaseline = null;
        this.mBaselineToTop = null;
        this.mBaselineToBottom = null;
        this.mCircularConstraint = null;
        this.mLast = null;
        Object r3 = Dimension.WRAP_DIMENSION;
        this.mHorizontalDimension = Dimension.createFixed(r3);
        this.mVerticalDimension = Dimension.createFixed(r3);
        this.mCustomColors = new HashMap();
        this.mCustomFloats = new HashMap();
        this.mMotionProperties = null;
        this.mState = r4;
    }

    private void applyConnection(ConstraintWidget r7, Object r8, State.Constraint r9) {
        ConstraintWidget r3 = getTarget(r8);
        if (r3 == null) goto L44;
        int[] r10 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
        int r4 = r10[r9.ordinal()];
        switch(r10[r9.ordinal()]) {
            case 1: goto L42;
            case 2: goto L40;
            case 3: goto L38;
            case 4: goto L36;
            case 5: goto L34;
            case 6: goto L32;
            case 7: goto L30;
            case 8: goto L28;
            case 9: goto L26;
            case 10: goto L24;
            case 11: goto L22;
            case 12: goto L20;
            case 13: goto L18;
            case 14: goto L16;
            case 15: goto L14;
            case 16: goto L12;
            case 17: goto L10;
            case 18: goto L8;
            default: goto L7;
        };
    L7:
        return;
    L8:
        r7.connectCircularConstraint(r3, this.mCircularAngle, (int) this.mCircularDistance);
        return;
    L10:
        ConstraintAnchor.Type r5 = ConstraintAnchor.Type.BASELINE;
        r7.immediateConnect(r5, r3, r5, this.mMarginBaseline, this.mMarginBaselineGone);
        return;
    L12:
        r7.immediateConnect(ConstraintAnchor.Type.BASELINE, r3, ConstraintAnchor.Type.TOP, this.mMarginBaseline, this.mMarginBaselineGone);
        return;
    L14:
        r7.immediateConnect(ConstraintAnchor.Type.BASELINE, r3, ConstraintAnchor.Type.BOTTOM, this.mMarginBaseline, this.mMarginBaselineGone);
        return;
    L16:
        r7.immediateConnect(ConstraintAnchor.Type.BOTTOM, r3, ConstraintAnchor.Type.BASELINE, this.mMarginBottom, this.mMarginBottomGone);
        return;
    L18:
        ConstraintAnchor.Type r11 = ConstraintAnchor.Type.BOTTOM;
        r7.getAnchor(r11).connect(r3.getAnchor(r11), this.mMarginBottom, this.mMarginBottomGone, false);
        return;
    L20:
        r7.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(r3.getAnchor(ConstraintAnchor.Type.TOP), this.mMarginBottom, this.mMarginBottomGone, false);
        return;
    L22:
        r7.immediateConnect(ConstraintAnchor.Type.TOP, r3, ConstraintAnchor.Type.BASELINE, this.mMarginTop, this.mMarginTopGone);
        return;
    L24:
        r7.getAnchor(ConstraintAnchor.Type.TOP).connect(r3.getAnchor(ConstraintAnchor.Type.BOTTOM), this.mMarginTop, this.mMarginTopGone, false);
        return;
    L26:
        ConstraintAnchor.Type r12 = ConstraintAnchor.Type.TOP;
        r7.getAnchor(r12).connect(r3.getAnchor(r12), this.mMarginTop, this.mMarginTopGone, false);
        return;
    L28:
        ConstraintAnchor.Type r13 = ConstraintAnchor.Type.RIGHT;
        r7.getAnchor(r13).connect(r3.getAnchor(r13), this.mMarginEnd, this.mMarginEndGone, false);
        return;
    L30:
        r7.getAnchor(ConstraintAnchor.Type.RIGHT).connect(r3.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginEnd, this.mMarginEndGone, false);
        return;
    L32:
        r7.getAnchor(ConstraintAnchor.Type.LEFT).connect(r3.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginStart, this.mMarginStartGone, false);
        return;
    L34:
        ConstraintAnchor.Type r14 = ConstraintAnchor.Type.LEFT;
        r7.getAnchor(r14).connect(r3.getAnchor(r14), this.mMarginStart, this.mMarginStartGone, false);
        return;
    L36:
        ConstraintAnchor.Type r15 = ConstraintAnchor.Type.RIGHT;
        r7.getAnchor(r15).connect(r3.getAnchor(r15), this.mMarginRight, this.mMarginRightGone, false);
        return;
    L38:
        r7.getAnchor(ConstraintAnchor.Type.RIGHT).connect(r3.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginRight, this.mMarginRightGone, false);
        return;
    L40:
        r7.getAnchor(ConstraintAnchor.Type.LEFT).connect(r3.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginLeft, this.mMarginLeftGone, false);
        return;
    L42:
        ConstraintAnchor.Type r16 = ConstraintAnchor.Type.LEFT;
        r7.getAnchor(r16).connect(r3.getAnchor(r16), this.mMarginLeft, this.mMarginLeftGone, false);
        return;
    }

    private void dereference() {
        this.mLeftToLeft = get(this.mLeftToLeft);
        this.mLeftToRight = get(this.mLeftToRight);
        this.mRightToLeft = get(this.mRightToLeft);
        this.mRightToRight = get(this.mRightToRight);
        this.mStartToStart = get(this.mStartToStart);
        this.mStartToEnd = get(this.mStartToEnd);
        this.mEndToStart = get(this.mEndToStart);
        this.mEndToEnd = get(this.mEndToEnd);
        this.mTopToTop = get(this.mTopToTop);
        this.mTopToBottom = get(this.mTopToBottom);
        this.mBottomToTop = get(this.mBottomToTop);
        this.mBottomToBottom = get(this.mBottomToBottom);
        this.mBaselineToBaseline = get(this.mBaselineToBaseline);
        this.mBaselineToTop = get(this.mBaselineToTop);
        this.mBaselineToBottom = get(this.mBaselineToBottom);
    }

    private Object get(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof ConstraintReference) == false) goto L8;
        return r3;
    L8:
        return this.mState.reference(r3);
    }

    private ConstraintWidget getTarget(Object r3) {
        if ((r3 instanceof Reference) == true) goto L5;
        return null;
    L5:
        return ((Reference) r3).getConstraintWidget();
    }

    public void addCustomColor(String r3, int r4) {
        this.mCustomColors.put(r3, Integer.valueOf(r4));
    }

    public void addCustomFloat(String r3, float r4) {
        if (this.mCustomFloats != null) goto L5;
        this.mCustomFloats = new HashMap();
    L5:
        this.mCustomFloats.put(r3, Float.valueOf(r4));
    }

    public ConstraintReference alpha(float r3) {
        this.mAlpha = r3;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void apply() {
        if (this.mConstraintWidget == null) goto L35;
        Facade r3 = this.mFacade;
        if (r3 == null) goto L8;
        r3.apply();
    L8:
        this.mHorizontalDimension.apply(this.mState, this.mConstraintWidget, 0);
        this.mVerticalDimension.apply(this.mState, this.mConstraintWidget, 1);
        dereference();
        applyWidgetConstraints();
        int r4 = this.mHorizontalChainStyle;
        if (r4 == 0) goto L11;
        this.mConstraintWidget.setHorizontalChainStyle(r4);
    L11:
        int r5 = this.mVerticalChainStyle;
        if (r5 == 0) goto L14;
        this.mConstraintWidget.setVerticalChainStyle(r5);
    L14:
        float r6 = this.mHorizontalChainWeight;
        if (r6 == (-1.0f)) goto L17;
        this.mConstraintWidget.setHorizontalWeight(r6);
    L17:
        float r7 = this.mVerticalChainWeight;
        if (r7 == (-1.0f)) goto L20;
        this.mConstraintWidget.setVerticalWeight(r7);
    L20:
        this.mConstraintWidget.setHorizontalBiasPercent(this.mHorizontalBias);
        this.mConstraintWidget.setVerticalBiasPercent(this.mVerticalBias);
        ConstraintWidget r8 = this.mConstraintWidget;
        WidgetFrame r9 = r8.frame;
        r9.pivotX = this.mPivotX;
        r9.pivotY = this.mPivotY;
        r9.rotationX = this.mRotationX;
        r9.rotationY = this.mRotationY;
        r9.rotationZ = this.mRotationZ;
        r9.translationX = this.mTranslationX;
        r9.translationY = this.mTranslationY;
        r9.translationZ = this.mTranslationZ;
        r9.scaleX = this.mScaleX;
        r9.scaleY = this.mScaleY;
        r9.alpha = this.mAlpha;
        int r10 = this.mVisibility;
        r9.visibility = r10;
        r8.setVisibility(r10);
        this.mConstraintWidget.frame.setMotionAttributes(this.mMotionProperties);
        HashMap<String, Integer> r11 = this.mCustomColors;
        if (r11 == null) goto L26;
        Iterator<String> r12 = r11.keySet().iterator();
    L24:
        if (r12.hasNext() == false) goto L26;
        String r13 = r12.next();
        Integer r14 = this.mCustomColors.get(r13);
        this.mConstraintWidget.frame.setCustomAttribute(r13, 902, r14.intValue());
    L26:
        HashMap<String, Float> r15 = this.mCustomFloats;
        if (r15 == null) goto L32;
        Iterator<String> r16 = r15.keySet().iterator();
    L30:
        if (r16.hasNext() == false) goto L36;
        String r17 = r16.next();
        float r18 = this.mCustomFloats.get(r17).floatValue();
        this.mConstraintWidget.frame.setCustomAttribute(r17, 901, r18);
        goto L30
    L36:
        return;
    L32:
        return;
    }

    public void applyWidgetConstraints() {
        applyConnection(this.mConstraintWidget, this.mLeftToLeft, State.Constraint.LEFT_TO_LEFT);
        applyConnection(this.mConstraintWidget, this.mLeftToRight, State.Constraint.LEFT_TO_RIGHT);
        applyConnection(this.mConstraintWidget, this.mRightToLeft, State.Constraint.RIGHT_TO_LEFT);
        applyConnection(this.mConstraintWidget, this.mRightToRight, State.Constraint.RIGHT_TO_RIGHT);
        applyConnection(this.mConstraintWidget, this.mStartToStart, State.Constraint.START_TO_START);
        applyConnection(this.mConstraintWidget, this.mStartToEnd, State.Constraint.START_TO_END);
        applyConnection(this.mConstraintWidget, this.mEndToStart, State.Constraint.END_TO_START);
        applyConnection(this.mConstraintWidget, this.mEndToEnd, State.Constraint.END_TO_END);
        applyConnection(this.mConstraintWidget, this.mTopToTop, State.Constraint.TOP_TO_TOP);
        applyConnection(this.mConstraintWidget, this.mTopToBottom, State.Constraint.TOP_TO_BOTTOM);
        applyConnection(this.mConstraintWidget, this.mTopToBaseline, State.Constraint.TOP_TO_BASELINE);
        applyConnection(this.mConstraintWidget, this.mBottomToTop, State.Constraint.BOTTOM_TO_TOP);
        applyConnection(this.mConstraintWidget, this.mBottomToBottom, State.Constraint.BOTTOM_TO_BOTTOM);
        applyConnection(this.mConstraintWidget, this.mBottomToBaseline, State.Constraint.BOTTOM_TO_BASELINE);
        applyConnection(this.mConstraintWidget, this.mBaselineToBaseline, State.Constraint.BASELINE_TO_BASELINE);
        applyConnection(this.mConstraintWidget, this.mBaselineToTop, State.Constraint.BASELINE_TO_TOP);
        applyConnection(this.mConstraintWidget, this.mBaselineToBottom, State.Constraint.BASELINE_TO_BOTTOM);
        applyConnection(this.mConstraintWidget, this.mCircularConstraint, State.Constraint.CIRCULAR_CONSTRAINT);
    }

    public ConstraintReference baseline() {
        this.mLast = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    public ConstraintReference baselineToBaseline(Object r3) {
        this.mLast = State.Constraint.BASELINE_TO_BASELINE;
        this.mBaselineToBaseline = r3;
        return this;
    }

    public ConstraintReference baselineToBottom(Object r3) {
        this.mLast = State.Constraint.BASELINE_TO_BOTTOM;
        this.mBaselineToBottom = r3;
        return this;
    }

    public ConstraintReference baselineToTop(Object r3) {
        this.mLast = State.Constraint.BASELINE_TO_TOP;
        this.mBaselineToTop = r3;
        return this;
    }

    public ConstraintReference bias(float r3) {
        State.Constraint r4 = this.mLast;
        if (r4 == null) goto L10;
        int r5 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[r4.ordinal()];
        if (r5 != 19) goto L8;
    L13:
        this.mHorizontalBias = r3;
        return this;
    L8:
        if (r5 == 20) goto L11;
        switch(r5) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L13;
            case 5: goto L13;
            case 6: goto L13;
            case 7: goto L13;
            case 8: goto L13;
            case 9: goto L11;
            case 10: goto L11;
            case 11: goto L11;
            case 12: goto L11;
            case 13: goto L11;
            case 14: goto L11;
            default: goto L10;
        };
    L11:
        this.mVerticalBias = r3;
        return this;
    L10:
        return this;
    }

    public ConstraintReference bottom() {
        if (this.mBottomToTop == null) goto L6;
        this.mLast = State.Constraint.BOTTOM_TO_TOP;
        return this;
    L6:
        this.mLast = State.Constraint.BOTTOM_TO_BOTTOM;
        return this;
    }

    ConstraintReference bottomToBaseline(Object r3) {
        this.mLast = State.Constraint.BOTTOM_TO_BASELINE;
        this.mBottomToBaseline = r3;
        return this;
    }

    public ConstraintReference bottomToBottom(Object r3) {
        this.mLast = State.Constraint.BOTTOM_TO_BOTTOM;
        this.mBottomToBottom = r3;
        return this;
    }

    public ConstraintReference bottomToTop(Object r3) {
        this.mLast = State.Constraint.BOTTOM_TO_TOP;
        this.mBottomToTop = r3;
        return this;
    }

    public ConstraintReference centerHorizontally(Object r3) {
        Object r4 = get(r3);
        this.mStartToStart = r4;
        this.mEndToEnd = r4;
        this.mLast = State.Constraint.CENTER_HORIZONTALLY;
        this.mHorizontalBias = 0.5f;
        return this;
    }

    public ConstraintReference centerVertically(Object r3) {
        Object r4 = get(r3);
        this.mTopToTop = r4;
        this.mBottomToBottom = r4;
        this.mLast = State.Constraint.CENTER_VERTICALLY;
        this.mVerticalBias = 0.5f;
        return this;
    }

    public ConstraintReference circularConstraint(Object r3, float r4, float r5) {
        this.mCircularConstraint = get(r3);
        this.mCircularAngle = r4;
        this.mCircularDistance = r5;
        this.mLast = State.Constraint.CIRCULAR_CONSTRAINT;
        return this;
    }

    public ConstraintReference clear() {
        State.Constraint r3 = this.mLast;
        if (r3 != null) goto L5;
        clearAll();
        return this;
    L5:
        switch(AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[r3.ordinal()]) {
            case 1: goto L21;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L17;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L13;
            case 10: goto L13;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L11;
            case 14: goto L11;
            case 15: goto L6;
            case 16: goto L6;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L6;
        };
    L6:
        return this;
    L7:
        this.mCircularConstraint = null;
        return this;
    L9:
        this.mBaselineToBaseline = null;
        return this;
    L11:
        this.mBottomToTop = null;
        this.mBottomToBottom = null;
        this.mBottomToBaseline = null;
        this.mMarginBottom = 0;
        this.mMarginBottomGone = 0;
        return this;
    L13:
        this.mTopToTop = null;
        this.mTopToBottom = null;
        this.mTopToBaseline = null;
        this.mMarginTop = 0;
        this.mMarginTopGone = 0;
        return this;
    L15:
        this.mEndToStart = null;
        this.mEndToEnd = null;
        this.mMarginEnd = 0;
        this.mMarginEndGone = 0;
        return this;
    L17:
        this.mStartToStart = null;
        this.mStartToEnd = null;
        this.mMarginStart = 0;
        this.mMarginStartGone = 0;
        return this;
    L19:
        this.mRightToLeft = null;
        this.mRightToRight = null;
        this.mMarginRight = 0;
        this.mMarginRightGone = 0;
        return this;
    L21:
        this.mLeftToLeft = null;
        this.mLeftToRight = null;
        this.mMarginLeft = 0;
        this.mMarginLeftGone = 0;
        return this;
    }

    public ConstraintReference clearAll() {
        this.mLeftToLeft = null;
        this.mLeftToRight = null;
        this.mMarginLeft = 0;
        this.mRightToLeft = null;
        this.mRightToRight = null;
        this.mMarginRight = 0;
        this.mStartToStart = null;
        this.mStartToEnd = null;
        this.mMarginStart = 0;
        this.mEndToStart = null;
        this.mEndToEnd = null;
        this.mMarginEnd = 0;
        this.mTopToTop = null;
        this.mTopToBottom = null;
        this.mMarginTop = 0;
        this.mBottomToTop = null;
        this.mBottomToBottom = null;
        this.mMarginBottom = 0;
        this.mBaselineToBaseline = null;
        this.mCircularConstraint = null;
        this.mHorizontalBias = 0.5f;
        this.mVerticalBias = 0.5f;
        this.mMarginLeftGone = 0;
        this.mMarginRightGone = 0;
        this.mMarginStartGone = 0;
        this.mMarginEndGone = 0;
        this.mMarginTopGone = 0;
        this.mMarginBottomGone = 0;
        return this;
    }

    public ConstraintReference clearHorizontal() {
        start().clear();
        end().clear();
        left().clear();
        right().clear();
        return this;
    }

    public ConstraintReference clearVertical() {
        top().clear();
        baseline().clear();
        bottom().clear();
        return this;
    }

    public ConstraintWidget createConstraintWidget() {
        return new ConstraintWidget(getWidth().getValue(), getHeight().getValue());
    }

    public ConstraintReference end() {
        if (this.mEndToStart == null) goto L6;
        this.mLast = State.Constraint.END_TO_START;
        return this;
    L6:
        this.mLast = State.Constraint.END_TO_END;
        return this;
    }

    public ConstraintReference endToEnd(Object r3) {
        this.mLast = State.Constraint.END_TO_END;
        this.mEndToEnd = r3;
        return this;
    }

    public ConstraintReference endToStart(Object r3) {
        this.mLast = State.Constraint.END_TO_START;
        this.mEndToStart = r3;
        return this;
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public ConstraintWidget getConstraintWidget() {
        if (this.mConstraintWidget != null) goto L6;
        ConstraintWidget r3 = createConstraintWidget();
        this.mConstraintWidget = r3;
        r3.setCompanionWidget(this.mView);
    L6:
        return this.mConstraintWidget;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Facade getFacade() {
        return this.mFacade;
    }

    public Dimension getHeight() {
        return this.mVerticalDimension;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public float getHorizontalChainWeight() {
        return this.mHorizontalChainWeight;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Object getKey() {
        return this.mKey;
    }

    public float getPivotX() {
        return this.mPivotX;
    }

    public float getPivotY() {
        return this.mPivotY;
    }

    public float getRotationX() {
        return this.mRotationX;
    }

    public float getRotationY() {
        return this.mRotationY;
    }

    public float getRotationZ() {
        return this.mRotationZ;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    public String getTag() {
        return this.mTag;
    }

    public float getTranslationX() {
        return this.mTranslationX;
    }

    public float getTranslationY() {
        return this.mTranslationY;
    }

    public float getTranslationZ() {
        return this.mTranslationZ;
    }

    public int getVerticalChainStyle(int r3) {
        return this.mVerticalChainStyle;
    }

    public float getVerticalChainWeight() {
        return this.mVerticalChainWeight;
    }

    public Object getView() {
        return this.mView;
    }

    public Dimension getWidth() {
        return this.mHorizontalDimension;
    }

    public ConstraintReference height(Dimension r3) {
        return setHeight(r3);
    }

    public ConstraintReference horizontalBias(float r3) {
        this.mHorizontalBias = r3;
        return this;
    }

    public ConstraintReference left() {
        if (this.mLeftToLeft == null) goto L6;
        this.mLast = State.Constraint.LEFT_TO_LEFT;
        return this;
    L6:
        this.mLast = State.Constraint.LEFT_TO_RIGHT;
        return this;
    }

    public ConstraintReference leftToLeft(Object r3) {
        this.mLast = State.Constraint.LEFT_TO_LEFT;
        this.mLeftToLeft = r3;
        return this;
    }

    public ConstraintReference leftToRight(Object r3) {
        this.mLast = State.Constraint.LEFT_TO_RIGHT;
        this.mLeftToRight = r3;
        return this;
    }

    public ConstraintReference margin(Object r3) {
        return margin(this.mState.convertDimension(r3));
    }

    public ConstraintReference marginGone(Object r3) {
        return marginGone(this.mState.convertDimension(r3));
    }

    public ConstraintReference pivotX(float r3) {
        this.mPivotX = r3;
        return this;
    }

    public ConstraintReference pivotY(float r3) {
        this.mPivotY = r3;
        return this;
    }

    public ConstraintReference right() {
        if (this.mRightToLeft == null) goto L6;
        this.mLast = State.Constraint.RIGHT_TO_LEFT;
        return this;
    L6:
        this.mLast = State.Constraint.RIGHT_TO_RIGHT;
        return this;
    }

    public ConstraintReference rightToLeft(Object r3) {
        this.mLast = State.Constraint.RIGHT_TO_LEFT;
        this.mRightToLeft = r3;
        return this;
    }

    public ConstraintReference rightToRight(Object r3) {
        this.mLast = State.Constraint.RIGHT_TO_RIGHT;
        this.mRightToRight = r3;
        return this;
    }

    public ConstraintReference rotationX(float r3) {
        this.mRotationX = r3;
        return this;
    }

    public ConstraintReference rotationY(float r3) {
        this.mRotationY = r3;
        return this;
    }

    public ConstraintReference rotationZ(float r3) {
        this.mRotationZ = r3;
        return this;
    }

    public ConstraintReference scaleX(float r3) {
        this.mScaleX = r3;
        return this;
    }

    public ConstraintReference scaleY(float r3) {
        this.mScaleY = r3;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void setConstraintWidget(ConstraintWidget r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mConstraintWidget = r3;
        r3.setCompanionWidget(this.mView);
    }

    public void setFacade(Facade r3) {
        this.mFacade = r3;
        if (r3 == null) goto L6;
        setConstraintWidget(r3.getConstraintWidget());
        return;
    }

    public ConstraintReference setHeight(Dimension r3) {
        this.mVerticalDimension = r3;
        return this;
    }

    public void setHorizontalChainStyle(int r3) {
        this.mHorizontalChainStyle = r3;
    }

    public void setHorizontalChainWeight(float r3) {
        this.mHorizontalChainWeight = r3;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void setKey(Object r3) {
        this.mKey = r3;
    }

    public void setTag(String r3) {
        this.mTag = r3;
    }

    public void setVerticalChainStyle(int r3) {
        this.mVerticalChainStyle = r3;
    }

    public void setVerticalChainWeight(float r3) {
        this.mVerticalChainWeight = r3;
    }

    public void setView(Object r3) {
        this.mView = r3;
        ConstraintWidget r4 = this.mConstraintWidget;
        if (r4 == null) goto L6;
        r4.setCompanionWidget(r3);
        return;
    }

    public ConstraintReference setWidth(Dimension r3) {
        this.mHorizontalDimension = r3;
        return this;
    }

    public ConstraintReference start() {
        if (this.mStartToStart == null) goto L6;
        this.mLast = State.Constraint.START_TO_START;
        return this;
    L6:
        this.mLast = State.Constraint.START_TO_END;
        return this;
    }

    public ConstraintReference startToEnd(Object r3) {
        this.mLast = State.Constraint.START_TO_END;
        this.mStartToEnd = r3;
        return this;
    }

    public ConstraintReference startToStart(Object r3) {
        this.mLast = State.Constraint.START_TO_START;
        this.mStartToStart = r3;
        return this;
    }

    public ConstraintReference top() {
        if (this.mTopToTop == null) goto L6;
        this.mLast = State.Constraint.TOP_TO_TOP;
        return this;
    L6:
        this.mLast = State.Constraint.TOP_TO_BOTTOM;
        return this;
    }

    ConstraintReference topToBaseline(Object r3) {
        this.mLast = State.Constraint.TOP_TO_BASELINE;
        this.mTopToBaseline = r3;
        return this;
    }

    public ConstraintReference topToBottom(Object r3) {
        this.mLast = State.Constraint.TOP_TO_BOTTOM;
        this.mTopToBottom = r3;
        return this;
    }

    public ConstraintReference topToTop(Object r3) {
        this.mLast = State.Constraint.TOP_TO_TOP;
        this.mTopToTop = r3;
        return this;
    }

    public ConstraintReference translationX(float r3) {
        this.mTranslationX = r3;
        return this;
    }

    public ConstraintReference translationY(float r3) {
        this.mTranslationY = r3;
        return this;
    }

    public ConstraintReference translationZ(float r3) {
        this.mTranslationZ = r3;
        return this;
    }

    public void validate() throws IncorrectConstraintException {
        ArrayList r3 = new ArrayList();
        if (this.mLeftToLeft == null) goto L8;
        if (this.mLeftToRight == null) goto L8;
        r3.add("LeftToLeft and LeftToRight both defined");
    L8:
        if (this.mRightToLeft == null) goto L13;
        if (this.mRightToRight == null) goto L13;
        r3.add("RightToLeft and RightToRight both defined");
    L13:
        if (this.mStartToStart == null) goto L18;
        if (this.mStartToEnd == null) goto L18;
        r3.add("StartToStart and StartToEnd both defined");
    L18:
        if (this.mEndToStart == null) goto L23;
        if (this.mEndToEnd == null) goto L23;
        r3.add("EndToStart and EndToEnd both defined");
    L23:
        if (this.mLeftToLeft != null) goto L31;
        if (this.mLeftToRight != null) goto L31;
        if (this.mRightToLeft != null) goto L31;
        if (this.mRightToRight != null) goto L31;
    L40:
        if (r3.size() > 0) goto L43;
        return;
    L43:
        throw new IncorrectConstraintException(r3);
    L31:
        if (this.mStartToStart == null) goto L33;
    L38:
        r3.add("Both left/right and start/end constraints defined");
        goto L40
    L33:
        if (this.mStartToEnd != null) goto L38;
        if (this.mEndToStart != null) goto L38;
        if (this.mEndToEnd == null) goto L40;
        goto L38
    }

    public ConstraintReference verticalBias(float r3) {
        this.mVerticalBias = r3;
        return this;
    }

    public ConstraintReference visibility(int r3) {
        this.mVisibility = r3;
        return this;
    }

    public ConstraintReference width(Dimension r3) {
        return setWidth(r3);
    }

    public ConstraintReference margin(int r3) {
        State.Constraint r4 = this.mLast;
        if (r4 != null) goto L5;
        this.mMarginLeft = r3;
        this.mMarginRight = r3;
        this.mMarginStart = r3;
        this.mMarginEnd = r3;
        this.mMarginTop = r3;
        this.mMarginBottom = r3;
        return this;
    L5:
        switch(AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[r4.ordinal()]) {
            case 1: goto L21;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L17;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L13;
            case 10: goto L13;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L11;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L9;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L6;
        };
    L6:
        return this;
    L7:
        this.mCircularDistance = r3;
        return this;
    L9:
        this.mMarginBaseline = r3;
        return this;
    L11:
        this.mMarginBottom = r3;
        return this;
    L13:
        this.mMarginTop = r3;
        return this;
    L15:
        this.mMarginEnd = r3;
        return this;
    L17:
        this.mMarginStart = r3;
        return this;
    L19:
        this.mMarginRight = r3;
        return this;
    L21:
        this.mMarginLeft = r3;
        return this;
    }

    public ConstraintReference marginGone(int r3) {
        State.Constraint r4 = this.mLast;
        if (r4 != null) goto L5;
        this.mMarginLeftGone = r3;
        this.mMarginRightGone = r3;
        this.mMarginStartGone = r3;
        this.mMarginEndGone = r3;
        this.mMarginTopGone = r3;
        this.mMarginBottomGone = r3;
        return this;
    L5:
        switch(AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[r4.ordinal()]) {
            case 1: goto L19;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L13;
            case 9: goto L11;
            case 10: goto L11;
            case 11: goto L11;
            case 12: goto L9;
            case 13: goto L9;
            case 14: goto L9;
            case 15: goto L7;
            case 16: goto L7;
            case 17: goto L7;
            default: goto L6;
        };
    L6:
        return this;
    L7:
        this.mMarginBaselineGone = r3;
        return this;
    L9:
        this.mMarginBottomGone = r3;
        return this;
    L11:
        this.mMarginTopGone = r3;
        return this;
    L13:
        this.mMarginEndGone = r3;
        return this;
    L15:
        this.mMarginStartGone = r3;
        return this;
    L17:
        this.mMarginRightGone = r3;
        return this;
    L19:
        this.mMarginLeftGone = r3;
        return this;
    }
}
