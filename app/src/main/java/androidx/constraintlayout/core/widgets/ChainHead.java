package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ChainHead {
    private boolean mDefined;
    protected ConstraintWidget mFirst;
    protected ConstraintWidget mFirstMatchConstraintWidget;
    protected ConstraintWidget mFirstVisibleWidget;
    protected boolean mHasComplexMatchWeights;
    protected boolean mHasDefinedWeights;
    protected boolean mHasRatio;
    protected boolean mHasUndefinedWeights;
    protected ConstraintWidget mHead;
    private boolean mIsRtl;
    protected ConstraintWidget mLast;
    protected ConstraintWidget mLastMatchConstraintWidget;
    protected ConstraintWidget mLastVisibleWidget;
    boolean mOptimizable;
    private int mOrientation;
    int mTotalMargins;
    int mTotalSize;
    protected float mTotalWeight;
    int mVisibleWidgets;
    protected ArrayList<ConstraintWidget> mWeightedMatchConstraintsWidgets;
    protected int mWidgetsCount;
    protected int mWidgetsMatchCount;

    public ChainHead(ConstraintWidget r3, int r4, boolean r5) {
        this.mTotalWeight = 0.0f;
        this.mFirst = r3;
        this.mOrientation = r4;
        this.mIsRtl = r5;
    }

    private void defineChainProperties() {
        int r3 = this.mOrientation * 2;
        ConstraintWidget r4 = this.mFirst;
        boolean r5 = true;
        this.mOptimizable = true;
        ConstraintWidget r6 = r4;
        boolean r7 = false;
    L3:
        if (r7 == true) goto L74;
        this.mWidgetsCount++;
        ConstraintWidget[] r8 = r4.mNextChainWidget;
        int r9 = this.mOrientation;
        ConstraintWidget r10 = null;
        r8[r9] = null;
        r4.mListNextMatchConstraintsWidget[r9] = null;
        if (r4.getVisibility() == 8) goto L60;
        this.mVisibleWidgets++;
        ConstraintWidget.DimensionBehaviour r11 = r4.getDimensionBehaviour(this.mOrientation);
        ConstraintWidget.DimensionBehaviour r12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r11 == r12) goto L9;
        this.mTotalSize += r4.getLength(this.mOrientation);
    L9:
        int r13 = this.mTotalSize + r4.mListAnchors[r3].getMargin();
        this.mTotalSize = r13;
        int r14 = r3 + 1;
        this.mTotalSize = r13 + r4.mListAnchors[r14].getMargin();
        int r15 = this.mTotalMargins + r4.mListAnchors[r3].getMargin();
        this.mTotalMargins = r15;
        this.mTotalMargins = r15 + r4.mListAnchors[r14].getMargin();
        if (this.mFirstVisibleWidget != null) goto L12;
        this.mFirstVisibleWidget = r4;
    L12:
        this.mLastVisibleWidget = r4;
        ConstraintWidget.DimensionBehaviour[] r16 = r4.mListDimensionBehaviors;
        int r17 = this.mOrientation;
        if (r16[r17] != r12) goto L60;
        int r18 = r4.mResolvedMatchConstraintDefault[r17];
        if (r18 != 0) goto L17;
    L19:
        this.mWidgetsMatchCount++;
        float r19 = r4.mWeight[r17];
        if (r19 <= 0.0f) goto L23;
        this.mTotalWeight += r19;
    L23:
        if (isMatchConstraintEqualityCandidate(r4, r17) == false) goto L33;
        if (r19 >= 0.0f) goto L27;
        this.mHasUndefinedWeights = true;
    L29:
        if (this.mWeightedMatchConstraintsWidgets != null) goto L31;
        this.mWeightedMatchConstraintsWidgets = new ArrayList();
    L31:
        this.mWeightedMatchConstraintsWidgets.add(r4);
        goto L33
    L27:
        this.mHasDefinedWeights = true;
    L33:
        if (this.mFirstMatchConstraintWidget != null) goto L35;
        this.mFirstMatchConstraintWidget = r4;
    L35:
        ConstraintWidget r20 = this.mLastMatchConstraintWidget;
        if (r20 == null) goto L38;
        r20.mListNextMatchConstraintsWidget[this.mOrientation] = r4;
    L38:
        this.mLastMatchConstraintWidget = r4;
    L40:
        if (this.mOrientation != 0) goto L50;
        if (r4.mMatchConstraintDefaultWidth == 0) goto L45;
        this.mOptimizable = false;
    L58:
        if (r4.mDimensionRatio == 0.0f) goto L60;
        this.mOptimizable = false;
        this.mHasRatio = true;
        goto L60
    L45:
        if (r4.mMatchConstraintMinWidth == 0) goto L47;
    L48:
        this.mOptimizable = false;
        goto L58
    L47:
        if (r4.mMatchConstraintMaxWidth == 0) goto L58;
    L50:
        if (r4.mMatchConstraintDefaultHeight == 0) goto L53;
        this.mOptimizable = false;
        goto L58
    L53:
        if (r4.mMatchConstraintMinHeight == 0) goto L55;
    L56:
        this.mOptimizable = false;
        goto L58
    L55:
        if (r4.mMatchConstraintMaxHeight == 0) goto L58;
    L17:
        if (r18 == 3) goto L19;
        if (r18 != 2) goto L40;
    L60:
        if (r6 == r4) goto L62;
        r6.mNextChainWidget[this.mOrientation] = r4;
    L62:
        ConstraintAnchor r21 = r4.mListAnchors[r3 + 1].mTarget;
        if (r21 == null) goto L70;
        ConstraintWidget r22 = r21.mOwner;
        ConstraintAnchor r23 = r22.mListAnchors[r3].mTarget;
        if (r23 == null) goto L70;
        if (r23.mOwner != r4) goto L70;
        r10 = r22;
    L70:
        if (r10 != null) goto L73;
        r10 = r4;
        r7 = true;
    L73:
        r6 = r4;
        r4 = r10;
        goto L3
    L74:
        ConstraintWidget r24 = this.mFirstVisibleWidget;
        if (r24 == null) goto L77;
        this.mTotalSize -= r24.mListAnchors[r3].getMargin();
    L77:
        ConstraintWidget r25 = this.mLastVisibleWidget;
        if (r25 == null) goto L80;
        this.mTotalSize -= r25.mListAnchors[r3 + 1].getMargin();
    L80:
        this.mLast = r4;
        if (this.mOrientation == 0) goto L83;
    L85:
        this.mHead = this.mFirst;
    L87:
        if (this.mHasDefinedWeights == true) goto L89;
    L91:
        r5 = false;
    L92:
        this.mHasComplexMatchWeights = r5;
        return;
    L89:
        if (this.mHasUndefinedWeights == false) goto L91;
    L83:
        if (this.mIsRtl == false) goto L85;
        this.mHead = r4;
        goto L87
    }

    private static boolean isMatchConstraintEqualityCandidate(ConstraintWidget r3, int r4) {
        if (r3.getVisibility() != 8) goto L5;
        return false;
    L5:
        if (r3.mListDimensionBehaviors[r4] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L15;
        int r5 = r3.mResolvedMatchConstraintDefault[r4];
        if (r5 != 0) goto L9;
        return true;
    L9:
        if (r5 != 3) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    public void define() {
        if (this.mDefined == true) goto L5;
        defineChainProperties();
    L5:
        this.mDefined = true;
    }

    public ConstraintWidget getFirst() {
        return this.mFirst;
    }

    public ConstraintWidget getFirstMatchConstraintWidget() {
        return this.mFirstMatchConstraintWidget;
    }

    public ConstraintWidget getFirstVisibleWidget() {
        return this.mFirstVisibleWidget;
    }

    public ConstraintWidget getHead() {
        return this.mHead;
    }

    public ConstraintWidget getLast() {
        return this.mLast;
    }

    public ConstraintWidget getLastMatchConstraintWidget() {
        return this.mLastMatchConstraintWidget;
    }

    public ConstraintWidget getLastVisibleWidget() {
        return this.mLastVisibleWidget;
    }

    public float getTotalWeight() {
        return this.mTotalWeight;
    }
}
