package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static SharedValues sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected ConstraintLayoutStates mConstraintLayoutSpec;
    private ConstraintSet mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected ConstraintWidgetContainer mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    Measurer mMeasurer;
    private Metrics mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<ValueModifier> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour = null;

        static {
            int[] r3 = new int[ConstraintWidget.DimensionBehaviour.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour = r3;
            r3[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int BASELINE = 5;
        public static final int BOTTOM = 4;
        public static final int CHAIN_PACKED = 2;
        public static final int CHAIN_SPREAD = 0;
        public static final int CHAIN_SPREAD_INSIDE = 1;
        public static final int CIRCLE = 8;
        public static final int END = 7;
        public static final int GONE_UNSET = Integer.MIN_VALUE;
        public static final int HORIZONTAL = 0;
        public static final int LEFT = 1;
        public static final int MATCH_CONSTRAINT = 0;
        public static final int MATCH_CONSTRAINT_PERCENT = 2;
        public static final int MATCH_CONSTRAINT_SPREAD = 0;
        public static final int MATCH_CONSTRAINT_WRAP = 1;
        public static final int PARENT_ID = 0;
        public static final int RIGHT = 2;
        public static final int START = 6;
        public static final int TOP = 3;
        public static final int UNSET = -1;
        public static final int VERTICAL = 1;
        public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
        public static final int WRAP_BEHAVIOR_INCLUDED = 0;
        public static final int WRAP_BEHAVIOR_SKIPPED = 3;
        public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
        public int baselineMargin;
        public int baselineToBaseline;
        public int baselineToBottom;
        public int baselineToTop;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String constraintTag;
        public String dimensionRatio;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBaselineMargin;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean guidelineUseRtl;
        public boolean helped;
        public float horizontalBias;
        public int horizontalChainStyle;
        public float horizontalWeight;
        public int leftToLeft;
        public int leftToRight;
        int mDimensionRatioSide;
        float mDimensionRatioValue;
        boolean mHeightSet;
        boolean mHorizontalDimensionFixed;
        boolean mIsGuideline;
        boolean mIsHelper;
        boolean mIsInPlaceholder;
        boolean mIsVirtualGroup;
        boolean mNeedsBaseline;
        int mResolveGoneLeftMargin;
        int mResolveGoneRightMargin;
        int mResolvedGuideBegin;
        int mResolvedGuideEnd;
        float mResolvedGuidePercent;
        float mResolvedHorizontalBias;
        int mResolvedLeftToLeft;
        int mResolvedLeftToRight;
        int mResolvedRightToLeft;
        int mResolvedRightToRight;
        boolean mVerticalDimensionFixed;
        ConstraintWidget mWidget;
        boolean mWidthSet;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        public int orientation;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        public float verticalWeight;
        public int wrapBehaviorInParent;

        private static class Table {
            public static final int ANDROID_ORIENTATION = 1;
            public static final int GUIDELINE_USE_RTL = 67;
            public static final int LAYOUT_CONSTRAINED_HEIGHT = 28;
            public static final int LAYOUT_CONSTRAINED_WIDTH = 27;
            public static final int LAYOUT_CONSTRAINT_BASELINE_CREATOR = 43;
            public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BASELINE_OF = 16;
            public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF = 53;
            public static final int LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF = 52;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_CREATOR = 42;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_BOTTOM_OF = 15;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_TOP_OF = 14;
            public static final int LAYOUT_CONSTRAINT_CIRCLE = 2;
            public static final int LAYOUT_CONSTRAINT_CIRCLE_ANGLE = 4;
            public static final int LAYOUT_CONSTRAINT_CIRCLE_RADIUS = 3;
            public static final int LAYOUT_CONSTRAINT_DIMENSION_RATIO = 44;
            public static final int LAYOUT_CONSTRAINT_END_TO_END_OF = 20;
            public static final int LAYOUT_CONSTRAINT_END_TO_START_OF = 19;
            public static final int LAYOUT_CONSTRAINT_GUIDE_BEGIN = 5;
            public static final int LAYOUT_CONSTRAINT_GUIDE_END = 6;
            public static final int LAYOUT_CONSTRAINT_GUIDE_PERCENT = 7;
            public static final int LAYOUT_CONSTRAINT_HEIGHT = 65;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_DEFAULT = 32;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_MAX = 37;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_MIN = 36;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_PERCENT = 38;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_BIAS = 29;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_CHAINSTYLE = 47;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_WEIGHT = 45;
            public static final int LAYOUT_CONSTRAINT_LEFT_CREATOR = 39;
            public static final int LAYOUT_CONSTRAINT_LEFT_TO_LEFT_OF = 8;
            public static final int LAYOUT_CONSTRAINT_LEFT_TO_RIGHT_OF = 9;
            public static final int LAYOUT_CONSTRAINT_RIGHT_CREATOR = 41;
            public static final int LAYOUT_CONSTRAINT_RIGHT_TO_LEFT_OF = 10;
            public static final int LAYOUT_CONSTRAINT_RIGHT_TO_RIGHT_OF = 11;
            public static final int LAYOUT_CONSTRAINT_START_TO_END_OF = 17;
            public static final int LAYOUT_CONSTRAINT_START_TO_START_OF = 18;
            public static final int LAYOUT_CONSTRAINT_TAG = 51;
            public static final int LAYOUT_CONSTRAINT_TOP_CREATOR = 40;
            public static final int LAYOUT_CONSTRAINT_TOP_TO_BOTTOM_OF = 13;
            public static final int LAYOUT_CONSTRAINT_TOP_TO_TOP_OF = 12;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_BIAS = 30;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE = 48;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_WEIGHT = 46;
            public static final int LAYOUT_CONSTRAINT_WIDTH = 64;
            public static final int LAYOUT_CONSTRAINT_WIDTH_DEFAULT = 31;
            public static final int LAYOUT_CONSTRAINT_WIDTH_MAX = 34;
            public static final int LAYOUT_CONSTRAINT_WIDTH_MIN = 33;
            public static final int LAYOUT_CONSTRAINT_WIDTH_PERCENT = 35;
            public static final int LAYOUT_EDITOR_ABSOLUTEX = 49;
            public static final int LAYOUT_EDITOR_ABSOLUTEY = 50;
            public static final int LAYOUT_GONE_MARGIN_BASELINE = 55;
            public static final int LAYOUT_GONE_MARGIN_BOTTOM = 24;
            public static final int LAYOUT_GONE_MARGIN_END = 26;
            public static final int LAYOUT_GONE_MARGIN_LEFT = 21;
            public static final int LAYOUT_GONE_MARGIN_RIGHT = 23;
            public static final int LAYOUT_GONE_MARGIN_START = 25;
            public static final int LAYOUT_GONE_MARGIN_TOP = 22;
            public static final int LAYOUT_MARGIN_BASELINE = 54;
            public static final int LAYOUT_WRAP_BEHAVIOR_IN_PARENT = 66;
            public static final int UNUSED = 0;
            public static final SparseIntArray sMap = null;

            static {
                SparseIntArray r3 = new SparseIntArray();
                sMap = r3;
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                r3.append(R.styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                r3.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                r3.append(R.styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }

            private Table() {
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public LayoutParams(ViewGroup.LayoutParams r9) {
            super(r9);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.guidelineUseRtl = true;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.baselineToTop = -1;
            this.baselineToBottom = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = Integer.MIN_VALUE;
            this.goneTopMargin = Integer.MIN_VALUE;
            this.goneRightMargin = Integer.MIN_VALUE;
            this.goneBottomMargin = Integer.MIN_VALUE;
            this.goneStartMargin = Integer.MIN_VALUE;
            this.goneEndMargin = Integer.MIN_VALUE;
            this.goneBaselineMargin = Integer.MIN_VALUE;
            this.baselineMargin = 0;
            this.mWidthSet = true;
            this.mHeightSet = true;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.mDimensionRatioValue = 0.0f;
            this.mDimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.wrapBehaviorInParent = 0;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            this.mNeedsBaseline = false;
            this.mIsGuideline = false;
            this.mIsHelper = false;
            this.mIsInPlaceholder = false;
            this.mIsVirtualGroup = false;
            this.mResolvedLeftToLeft = -1;
            this.mResolvedLeftToRight = -1;
            this.mResolvedRightToLeft = -1;
            this.mResolvedRightToRight = -1;
            this.mResolveGoneLeftMargin = Integer.MIN_VALUE;
            this.mResolveGoneRightMargin = Integer.MIN_VALUE;
            this.mResolvedHorizontalBias = 0.5f;
            this.mWidget = new ConstraintWidget();
            this.helped = false;
            if ((r9 instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
            ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r9;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r3.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r3.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = r3.topMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = r3.bottomMargin;
            setMarginStart(r3.getMarginStart());
            setMarginEnd(r3.getMarginEnd());
        L6:
            if ((r9 instanceof LayoutParams) == true) goto L8;
            return;
        L8:
            LayoutParams r10 = (LayoutParams) r9;
            this.guideBegin = r10.guideBegin;
            this.guideEnd = r10.guideEnd;
            this.guidePercent = r10.guidePercent;
            this.guidelineUseRtl = r10.guidelineUseRtl;
            this.leftToLeft = r10.leftToLeft;
            this.leftToRight = r10.leftToRight;
            this.rightToLeft = r10.rightToLeft;
            this.rightToRight = r10.rightToRight;
            this.topToTop = r10.topToTop;
            this.topToBottom = r10.topToBottom;
            this.bottomToTop = r10.bottomToTop;
            this.bottomToBottom = r10.bottomToBottom;
            this.baselineToBaseline = r10.baselineToBaseline;
            this.baselineToTop = r10.baselineToTop;
            this.baselineToBottom = r10.baselineToBottom;
            this.circleConstraint = r10.circleConstraint;
            this.circleRadius = r10.circleRadius;
            this.circleAngle = r10.circleAngle;
            this.startToEnd = r10.startToEnd;
            this.startToStart = r10.startToStart;
            this.endToStart = r10.endToStart;
            this.endToEnd = r10.endToEnd;
            this.goneLeftMargin = r10.goneLeftMargin;
            this.goneTopMargin = r10.goneTopMargin;
            this.goneRightMargin = r10.goneRightMargin;
            this.goneBottomMargin = r10.goneBottomMargin;
            this.goneStartMargin = r10.goneStartMargin;
            this.goneEndMargin = r10.goneEndMargin;
            this.goneBaselineMargin = r10.goneBaselineMargin;
            this.baselineMargin = r10.baselineMargin;
            this.horizontalBias = r10.horizontalBias;
            this.verticalBias = r10.verticalBias;
            this.dimensionRatio = r10.dimensionRatio;
            this.mDimensionRatioValue = r10.mDimensionRatioValue;
            this.mDimensionRatioSide = r10.mDimensionRatioSide;
            this.horizontalWeight = r10.horizontalWeight;
            this.verticalWeight = r10.verticalWeight;
            this.horizontalChainStyle = r10.horizontalChainStyle;
            this.verticalChainStyle = r10.verticalChainStyle;
            this.constrainedWidth = r10.constrainedWidth;
            this.constrainedHeight = r10.constrainedHeight;
            this.matchConstraintDefaultWidth = r10.matchConstraintDefaultWidth;
            this.matchConstraintDefaultHeight = r10.matchConstraintDefaultHeight;
            this.matchConstraintMinWidth = r10.matchConstraintMinWidth;
            this.matchConstraintMaxWidth = r10.matchConstraintMaxWidth;
            this.matchConstraintMinHeight = r10.matchConstraintMinHeight;
            this.matchConstraintMaxHeight = r10.matchConstraintMaxHeight;
            this.matchConstraintPercentWidth = r10.matchConstraintPercentWidth;
            this.matchConstraintPercentHeight = r10.matchConstraintPercentHeight;
            this.editorAbsoluteX = r10.editorAbsoluteX;
            this.editorAbsoluteY = r10.editorAbsoluteY;
            this.orientation = r10.orientation;
            this.mHorizontalDimensionFixed = r10.mHorizontalDimensionFixed;
            this.mVerticalDimensionFixed = r10.mVerticalDimensionFixed;
            this.mNeedsBaseline = r10.mNeedsBaseline;
            this.mIsGuideline = r10.mIsGuideline;
            this.mResolvedLeftToLeft = r10.mResolvedLeftToLeft;
            this.mResolvedLeftToRight = r10.mResolvedLeftToRight;
            this.mResolvedRightToLeft = r10.mResolvedRightToLeft;
            this.mResolvedRightToRight = r10.mResolvedRightToRight;
            this.mResolveGoneLeftMargin = r10.mResolveGoneLeftMargin;
            this.mResolveGoneRightMargin = r10.mResolveGoneRightMargin;
            this.mResolvedHorizontalBias = r10.mResolvedHorizontalBias;
            this.constraintTag = r10.constraintTag;
            this.wrapBehaviorInParent = r10.wrapBehaviorInParent;
            this.mWidget = r10.mWidget;
            this.mWidthSet = r10.mWidthSet;
            this.mHeightSet = r10.mHeightSet;
        }

        public String getConstraintTag() {
            return this.constraintTag;
        }

        public ConstraintWidget getConstraintWidget() {
            return this.mWidget;
        }

        public void reset() {
            ConstraintWidget r3 = this.mWidget;
            if (r3 == null) goto L6;
            r3.reset();
            return;
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int r11) {
            int r3 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int r4 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(r11);
            boolean r5 = false;
            if (1 != getLayoutDirection()) goto L5;
            boolean r12 = true;
        L6:
            this.mResolvedRightToLeft = -1;
            this.mResolvedRightToRight = -1;
            this.mResolvedLeftToLeft = -1;
            this.mResolvedLeftToRight = -1;
            this.mResolveGoneLeftMargin = this.goneLeftMargin;
            this.mResolveGoneRightMargin = this.goneRightMargin;
            float r6 = this.horizontalBias;
            this.mResolvedHorizontalBias = r6;
            int r7 = this.guideBegin;
            this.mResolvedGuideBegin = r7;
            int r8 = this.guideEnd;
            this.mResolvedGuideEnd = r8;
            float r9 = this.guidePercent;
            this.mResolvedGuidePercent = r9;
            if (r12 == false) goto L43;
            int r13 = this.startToEnd;
            if (r13 == (-1)) goto L12;
            this.mResolvedRightToLeft = r13;
        L11:
            r5 = true;
        L15:
            int r14 = this.endToStart;
            if (r14 == (-1)) goto L18;
            this.mResolvedLeftToRight = r14;
            r5 = true;
        L18:
            int r15 = this.endToEnd;
            if (r15 == (-1)) goto L21;
            this.mResolvedLeftToLeft = r15;
            r5 = true;
        L21:
            int r16 = this.goneStartMargin;
            if (r16 == Integer.MIN_VALUE) goto L24;
            this.mResolveGoneRightMargin = r16;
        L24:
            int r17 = this.goneEndMargin;
            if (r17 == Integer.MIN_VALUE) goto L28;
            this.mResolveGoneLeftMargin = r17;
        L28:
            if (r5 == false) goto L31;
            this.mResolvedHorizontalBias = 1.0f - r6;
        L31:
            if (this.mIsGuideline == false) goto L62;
            if (this.orientation != 1) goto L62;
            if (this.guidelineUseRtl == false) goto L62;
            if (r9 == (-1.0f)) goto L39;
            this.mResolvedGuidePercent = 1.0f - r9;
            this.mResolvedGuideBegin = -1;
            this.mResolvedGuideEnd = -1;
            goto L62
        L39:
            if (r7 == (-1)) goto L41;
            this.mResolvedGuideEnd = r7;
            this.mResolvedGuideBegin = -1;
            this.mResolvedGuidePercent = -1.0f;
            goto L62
        L41:
            if (r8 == (-1)) goto L62;
            this.mResolvedGuideBegin = r8;
            this.mResolvedGuideEnd = -1;
            this.mResolvedGuidePercent = -1.0f;
        L62:
            if (this.endToStart == (-1)) goto L64;
            return;
        L64:
            if (this.endToEnd == (-1)) goto L66;
            return;
        L66:
            if (this.startToStart == (-1)) goto L68;
            return;
        L68:
            if (this.startToEnd != (-1)) goto L98;
            int r18 = this.rightToLeft;
            if (r18 == (-1)) goto L75;
            this.mResolvedRightToLeft = r18;
            if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) goto L81;
            if (r4 <= 0) goto L81;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r4;
        L81:
            int r19 = this.leftToLeft;
            if (r19 == (-1)) goto L88;
            this.mResolvedLeftToLeft = r19;
            if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0) goto L99;
            if (r3 <= 0) goto L100;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r3;
            return;
        L100:
            return;
        L99:
            return;
        L88:
            int r110 = this.leftToRight;
            if (r110 == (-1)) goto L101;
            this.mResolvedLeftToRight = r110;
            if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0) goto L102;
            if (r3 <= 0) goto L103;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r3;
            return;
        L103:
            return;
        L102:
            return;
        L101:
            return;
        L75:
            int r111 = this.rightToRight;
            if (r111 == (-1)) goto L81;
            this.mResolvedRightToRight = r111;
            if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) goto L81;
            if (r4 <= 0) goto L81;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r4;
            goto L81
        L98:
            return;
        L12:
            int r112 = this.startToStart;
            if (r112 == (-1)) goto L15;
            this.mResolvedRightToRight = r112;
            goto L11
        L43:
            int r113 = this.startToEnd;
            if (r113 == (-1)) goto L46;
            this.mResolvedLeftToRight = r113;
        L46:
            int r114 = this.startToStart;
            if (r114 == (-1)) goto L49;
            this.mResolvedLeftToLeft = r114;
        L49:
            int r115 = this.endToStart;
            if (r115 == (-1)) goto L52;
            this.mResolvedRightToLeft = r115;
        L52:
            int r116 = this.endToEnd;
            if (r116 == (-1)) goto L55;
            this.mResolvedRightToRight = r116;
        L55:
            int r117 = this.goneStartMargin;
            if (r117 == Integer.MIN_VALUE) goto L58;
            this.mResolveGoneLeftMargin = r117;
        L58:
            int r118 = this.goneEndMargin;
            if (r118 == Integer.MIN_VALUE) goto L62;
            this.mResolveGoneRightMargin = r118;
            goto L62
        L5:
            r12 = false;
            goto L6
        }

        public void setWidgetDebugName(String r3) {
            this.mWidget.setDebugName(r3);
        }

        public void validate() {
            this.mIsGuideline = false;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            int r3 = ((ViewGroup.MarginLayoutParams) this).width;
            if (r3 == (-2)) goto L5;
        L9:
            int r4 = ((ViewGroup.MarginLayoutParams) this).height;
            if (r4 != (-2)) goto L17;
            if (this.constrainedHeight == false) goto L17;
            this.mVerticalDimensionFixed = false;
            if (this.matchConstraintDefaultHeight != 0) goto L17;
            this.matchConstraintDefaultHeight = 1;
        L17:
            if (r3 == 0) goto L19;
            if (r3 == (-1)) goto L19;
        L24:
            if (r4 == 0) goto L26;
            if (r4 == (-1)) goto L26;
        L32:
            if (this.guidePercent == (-1.0f)) goto L34;
        L39:
            this.mIsGuideline = true;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            if ((this.mWidget instanceof androidx.constraintlayout.core.widgets.Guideline) == true) goto L42;
            this.mWidget = new androidx.constraintlayout.core.widgets.Guideline();
        L42:
            ((androidx.constraintlayout.core.widgets.Guideline) this.mWidget).setOrientation(this.orientation);
            return;
        L34:
            if (this.guideBegin != (-1)) goto L39;
            if (this.guideEnd != (-1)) goto L39;
            return;
        L26:
            this.mVerticalDimensionFixed = false;
            if (r4 != 0) goto L32;
            if (this.matchConstraintDefaultHeight != 1) goto L32;
            ((ViewGroup.MarginLayoutParams) this).height = -2;
            this.constrainedHeight = true;
        L19:
            this.mHorizontalDimensionFixed = false;
            if (r3 != 0) goto L24;
            if (this.matchConstraintDefaultWidth != 1) goto L24;
            ((ViewGroup.MarginLayoutParams) this).width = -2;
            this.constrainedWidth = true;
            goto L24
        L5:
            if (this.constrainedWidth == false) goto L9;
            this.mHorizontalDimensionFixed = false;
            if (this.matchConstraintDefaultWidth != 0) goto L9;
            this.matchConstraintDefaultWidth = 1;
            goto L9
        }

        public LayoutParams(Context r11, AttributeSet r12) {
            super(r11, r12);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.guidelineUseRtl = true;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.baselineToTop = -1;
            this.baselineToBottom = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = Integer.MIN_VALUE;
            this.goneTopMargin = Integer.MIN_VALUE;
            this.goneRightMargin = Integer.MIN_VALUE;
            this.goneBottomMargin = Integer.MIN_VALUE;
            this.goneStartMargin = Integer.MIN_VALUE;
            this.goneEndMargin = Integer.MIN_VALUE;
            this.goneBaselineMargin = Integer.MIN_VALUE;
            this.baselineMargin = 0;
            this.mWidthSet = true;
            this.mHeightSet = true;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.mDimensionRatioValue = 0.0f;
            this.mDimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.wrapBehaviorInParent = 0;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            this.mNeedsBaseline = false;
            this.mIsGuideline = false;
            this.mIsHelper = false;
            this.mIsInPlaceholder = false;
            this.mIsVirtualGroup = false;
            this.mResolvedLeftToLeft = -1;
            this.mResolvedLeftToRight = -1;
            this.mResolvedRightToLeft = -1;
            this.mResolvedRightToRight = -1;
            this.mResolveGoneLeftMargin = Integer.MIN_VALUE;
            this.mResolveGoneRightMargin = Integer.MIN_VALUE;
            this.mResolvedHorizontalBias = 0.5f;
            this.mWidget = new ConstraintWidget();
            this.helped = false;
            TypedArray r13 = r11.obtainStyledAttributes(r12, R.styleable.ConstraintLayout_Layout);
            int r14 = r13.getIndexCount();
            int r3 = 0;
        L3:
            if (r3 >= r14) goto L118;
            int r5 = r13.getIndex(r3);
            int r6 = Table.sMap.get(r5);
            switch(r6) {
                case 1: goto L116;
                case 2: goto L113;
                case 3: goto L112;
                case 4: goto L109;
                case 5: goto L108;
                case 6: goto L107;
                case 7: goto L106;
                case 8: goto L103;
                case 9: goto L100;
                case 10: goto L97;
                case 11: goto L94;
                case 12: goto L91;
                case 13: goto L88;
                case 14: goto L85;
                case 15: goto L82;
                case 16: goto L79;
                case 17: goto L76;
                case 18: goto L73;
                case 19: goto L70;
                case 20: goto L67;
                case 21: goto L66;
                case 22: goto L65;
                case 23: goto L64;
                case 24: goto L63;
                case 25: goto L62;
                case 26: goto L61;
                case 27: goto L60;
                case 28: goto L59;
                case 29: goto L58;
                case 30: goto L57;
                case 31: goto L54;
                case 32: goto L51;
                case 33: goto L122;
                case 34: goto L126;
                case 35: goto L40;
                case 36: goto L120;
                case 37: goto L124;
                case 38: goto L29;
                default: goto L6;
            };
        L6:
            switch(r6) {
                case 44: goto L28;
                case 45: goto L27;
                case 46: goto L26;
                case 47: goto L25;
                case 48: goto L24;
                case 49: goto L23;
                case 50: goto L22;
                case 51: goto L21;
                case 52: goto L18;
                case 53: goto L15;
                case 54: goto L14;
                case 55: goto L13;
                default: goto L7;
            };
        L7:
            switch(r6) {
                case 64: goto L12;
                case 65: goto L11;
                case 66: goto L10;
                case 67: goto L9;
                default: goto L117;
            };
        L9:
            this.guidelineUseRtl = r13.getBoolean(r5, this.guidelineUseRtl);
            goto L117
        L10:
            this.wrapBehaviorInParent = r13.getInt(r5, this.wrapBehaviorInParent);
            goto L117
        L11:
            ConstraintSet.parseDimensionConstraints(this, r13, r5, 1);
            this.mHeightSet = true;
            goto L117
        L12:
            ConstraintSet.parseDimensionConstraints(this, r13, r5, 0);
            this.mWidthSet = true;
        L117:
            r3 = r3 + 1;
            goto L3
        L13:
            this.goneBaselineMargin = r13.getDimensionPixelSize(r5, this.goneBaselineMargin);
            goto L117
        L14:
            this.baselineMargin = r13.getDimensionPixelSize(r5, this.baselineMargin);
            goto L117
        L15:
            int r7 = r13.getResourceId(r5, this.baselineToBottom);
            this.baselineToBottom = r7;
            if (r7 != (-1)) goto L117;
            this.baselineToBottom = r13.getInt(r5, -1);
            goto L117
        L18:
            int r8 = r13.getResourceId(r5, this.baselineToTop);
            this.baselineToTop = r8;
            if (r8 != (-1)) goto L117;
            this.baselineToTop = r13.getInt(r5, -1);
            goto L117
        L21:
            this.constraintTag = r13.getString(r5);
            goto L117
        L22:
            this.editorAbsoluteY = r13.getDimensionPixelOffset(r5, this.editorAbsoluteY);
            goto L117
        L23:
            this.editorAbsoluteX = r13.getDimensionPixelOffset(r5, this.editorAbsoluteX);
            goto L117
        L24:
            this.verticalChainStyle = r13.getInt(r5, 0);
            goto L117
        L25:
            this.horizontalChainStyle = r13.getInt(r5, 0);
            goto L117
        L26:
            this.verticalWeight = r13.getFloat(r5, this.verticalWeight);
            goto L117
        L27:
            this.horizontalWeight = r13.getFloat(r5, this.horizontalWeight);
            goto L117
        L28:
            ConstraintSet.parseDimensionRatioString(this, r13.getString(r5));
            goto L117
        L29:
            this.matchConstraintPercentHeight = Math.max(0.0f, r13.getFloat(r5, this.matchConstraintPercentHeight));
            this.matchConstraintDefaultHeight = 2;
            goto L117
        L40:
            this.matchConstraintPercentWidth = Math.max(0.0f, r13.getFloat(r5, this.matchConstraintPercentWidth));
            this.matchConstraintDefaultWidth = 2;
            goto L117
        L51:
            int r9 = r13.getInt(r5, 0);
            this.matchConstraintDefaultHeight = r9;
            if (r9 != 1) goto L117;
            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
            goto L117
        L54:
            int r10 = r13.getInt(r5, 0);
            this.matchConstraintDefaultWidth = r10;
            if (r10 != 1) goto L117;
            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
            goto L117
        L57:
            this.verticalBias = r13.getFloat(r5, this.verticalBias);
            goto L117
        L58:
            this.horizontalBias = r13.getFloat(r5, this.horizontalBias);
            goto L117
        L59:
            this.constrainedHeight = r13.getBoolean(r5, this.constrainedHeight);
            goto L117
        L60:
            this.constrainedWidth = r13.getBoolean(r5, this.constrainedWidth);
            goto L117
        L61:
            this.goneEndMargin = r13.getDimensionPixelSize(r5, this.goneEndMargin);
            goto L117
        L62:
            this.goneStartMargin = r13.getDimensionPixelSize(r5, this.goneStartMargin);
            goto L117
        L63:
            this.goneBottomMargin = r13.getDimensionPixelSize(r5, this.goneBottomMargin);
            goto L117
        L64:
            this.goneRightMargin = r13.getDimensionPixelSize(r5, this.goneRightMargin);
            goto L117
        L65:
            this.goneTopMargin = r13.getDimensionPixelSize(r5, this.goneTopMargin);
            goto L117
        L66:
            this.goneLeftMargin = r13.getDimensionPixelSize(r5, this.goneLeftMargin);
            goto L117
        L67:
            int r15 = r13.getResourceId(r5, this.endToEnd);
            this.endToEnd = r15;
            if (r15 != (-1)) goto L117;
            this.endToEnd = r13.getInt(r5, -1);
            goto L117
        L70:
            int r16 = r13.getResourceId(r5, this.endToStart);
            this.endToStart = r16;
            if (r16 != (-1)) goto L117;
            this.endToStart = r13.getInt(r5, -1);
            goto L117
        L73:
            int r17 = r13.getResourceId(r5, this.startToStart);
            this.startToStart = r17;
            if (r17 != (-1)) goto L117;
            this.startToStart = r13.getInt(r5, -1);
            goto L117
        L76:
            int r18 = r13.getResourceId(r5, this.startToEnd);
            this.startToEnd = r18;
            if (r18 != (-1)) goto L117;
            this.startToEnd = r13.getInt(r5, -1);
            goto L117
        L79:
            int r19 = r13.getResourceId(r5, this.baselineToBaseline);
            this.baselineToBaseline = r19;
            if (r19 != (-1)) goto L117;
            this.baselineToBaseline = r13.getInt(r5, -1);
            goto L117
        L82:
            int r20 = r13.getResourceId(r5, this.bottomToBottom);
            this.bottomToBottom = r20;
            if (r20 != (-1)) goto L117;
            this.bottomToBottom = r13.getInt(r5, -1);
            goto L117
        L85:
            int r21 = r13.getResourceId(r5, this.bottomToTop);
            this.bottomToTop = r21;
            if (r21 != (-1)) goto L117;
            this.bottomToTop = r13.getInt(r5, -1);
            goto L117
        L88:
            int r22 = r13.getResourceId(r5, this.topToBottom);
            this.topToBottom = r22;
            if (r22 != (-1)) goto L117;
            this.topToBottom = r13.getInt(r5, -1);
            goto L117
        L91:
            int r23 = r13.getResourceId(r5, this.topToTop);
            this.topToTop = r23;
            if (r23 != (-1)) goto L117;
            this.topToTop = r13.getInt(r5, -1);
            goto L117
        L94:
            int r24 = r13.getResourceId(r5, this.rightToRight);
            this.rightToRight = r24;
            if (r24 != (-1)) goto L117;
            this.rightToRight = r13.getInt(r5, -1);
            goto L117
        L97:
            int r25 = r13.getResourceId(r5, this.rightToLeft);
            this.rightToLeft = r25;
            if (r25 != (-1)) goto L117;
            this.rightToLeft = r13.getInt(r5, -1);
            goto L117
        L100:
            int r26 = r13.getResourceId(r5, this.leftToRight);
            this.leftToRight = r26;
            if (r26 != (-1)) goto L117;
            this.leftToRight = r13.getInt(r5, -1);
            goto L117
        L103:
            int r27 = r13.getResourceId(r5, this.leftToLeft);
            this.leftToLeft = r27;
            if (r27 != (-1)) goto L117;
            this.leftToLeft = r13.getInt(r5, -1);
            goto L117
        L106:
            this.guidePercent = r13.getFloat(r5, this.guidePercent);
            goto L117
        L107:
            this.guideEnd = r13.getDimensionPixelOffset(r5, this.guideEnd);
            goto L117
        L108:
            this.guideBegin = r13.getDimensionPixelOffset(r5, this.guideBegin);
            goto L117
        L109:
            float r28 = r13.getFloat(r5, this.circleAngle) % 360.0f;
            this.circleAngle = r28;
            if (r28 >= 0.0f) goto L117;
            this.circleAngle = (360.0f - r28) % 360.0f;
            goto L117
        L112:
            this.circleRadius = r13.getDimensionPixelSize(r5, this.circleRadius);
            goto L117
        L113:
            int r29 = r13.getResourceId(r5, this.circleConstraint);
            this.circleConstraint = r29;
            if (r29 != (-1)) goto L117;
            this.circleConstraint = r13.getInt(r5, -1);
            goto L117
        L116:
            this.orientation = r13.getInt(r5, this.orientation);
            goto L117
        L120:
            this.matchConstraintMinHeight = r13.getDimensionPixelSize(r5, this.matchConstraintMinHeight);     // Catch: Exception -> L37
        L38:
            if (r13.getInt(r5, this.matchConstraintMinHeight) != (-2)) goto L117;
            this.matchConstraintMinHeight = -2;
            goto L117
        L122:
            this.matchConstraintMinWidth = r13.getDimensionPixelSize(r5, this.matchConstraintMinWidth);     // Catch: Exception -> L48
        L49:
            if (r13.getInt(r5, this.matchConstraintMinWidth) != (-2)) goto L117;
            this.matchConstraintMinWidth = -2;
            goto L117
        L124:
            this.matchConstraintMaxHeight = r13.getDimensionPixelSize(r5, this.matchConstraintMaxHeight);     // Catch: Exception -> L32
        L33:
            if (r13.getInt(r5, this.matchConstraintMaxHeight) != (-2)) goto L117;
            this.matchConstraintMaxHeight = -2;
            goto L117
        L126:
            this.matchConstraintMaxWidth = r13.getDimensionPixelSize(r5, this.matchConstraintMaxWidth);     // Catch: Exception -> L43
        L44:
            if (r13.getInt(r5, this.matchConstraintMaxWidth) != (-2)) goto L117;
            this.matchConstraintMaxWidth = -2;
            goto L117
        L118:
            r13.recycle();
            validate();
        }

        public LayoutParams(int r7, int r8) {
            super(r7, r8);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.guidelineUseRtl = true;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.baselineToTop = -1;
            this.baselineToBottom = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = Integer.MIN_VALUE;
            this.goneTopMargin = Integer.MIN_VALUE;
            this.goneRightMargin = Integer.MIN_VALUE;
            this.goneBottomMargin = Integer.MIN_VALUE;
            this.goneStartMargin = Integer.MIN_VALUE;
            this.goneEndMargin = Integer.MIN_VALUE;
            this.goneBaselineMargin = Integer.MIN_VALUE;
            this.baselineMargin = 0;
            this.mWidthSet = true;
            this.mHeightSet = true;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.mDimensionRatioValue = 0.0f;
            this.mDimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.wrapBehaviorInParent = 0;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            this.mNeedsBaseline = false;
            this.mIsGuideline = false;
            this.mIsHelper = false;
            this.mIsInPlaceholder = false;
            this.mIsVirtualGroup = false;
            this.mResolvedLeftToLeft = -1;
            this.mResolvedLeftToRight = -1;
            this.mResolvedRightToLeft = -1;
            this.mResolvedRightToRight = -1;
            this.mResolveGoneLeftMargin = Integer.MIN_VALUE;
            this.mResolveGoneRightMargin = Integer.MIN_VALUE;
            this.mResolvedHorizontalBias = 0.5f;
            this.mWidget = new ConstraintWidget();
            this.helped = false;
        }
    }

    class Measurer implements BasicMeasure.Measurer {
        ConstraintLayout mLayout;
        int mLayoutHeightSpec;
        int mLayoutWidthSpec;
        int mPaddingBottom;
        int mPaddingHeight;
        int mPaddingTop;
        int mPaddingWidth;
        final /* synthetic */ ConstraintLayout this$0;

        Measurer(ConstraintLayout r3, ConstraintLayout r4) {
            this.this$0 = r3;
            this.mLayout = r4;
        }

        private boolean isSimilarSpec(int r4, int r5, int r6) {
            if (r4 != r5) goto L5;
            return true;
        L5:
            int r7 = View.MeasureSpec.getMode(r4);
            int r3 = View.MeasureSpec.getMode(r5);
            int r8 = View.MeasureSpec.getSize(r5);
            if (r3 == 1073741824) goto L8;
            return false;
        L8:
            if (r7 == Integer.MIN_VALUE) goto L10;
            if (r7 == 0) goto L10;
            return false;
        L10:
            if (r6 != r8) goto L15;
            return true;
        L15:
            return false;
        }

        public void captureLayoutInfo(int r3, int r4, int r5, int r6, int r7, int r8) {
            this.mPaddingTop = r5;
            this.mPaddingBottom = r6;
            this.mPaddingWidth = r7;
            this.mPaddingHeight = r8;
            this.mLayoutWidthSpec = r3;
            this.mLayoutHeightSpec = r4;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        public final void didMeasures() {
            int r3 = this.mLayout.getChildCount();
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            View r6 = this.mLayout.getChildAt(r5);
            if ((r6 instanceof Placeholder) == false) goto L7;
            ((Placeholder) r6).updatePostMeasure(this.mLayout);
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            int r7 = ConstraintLayout.access$200(this.mLayout).size();
            if (r7 <= 0) goto L12;
        L10:
            if (r4 >= r7) goto L17;
            ((ConstraintHelper) ConstraintLayout.access$200(this.mLayout).get(r4)).updatePostMeasure(this.mLayout);
            r4 = r4 + 1;
            goto L10
        L17:
            return;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        @SuppressLint({"WrongCall"})
        public final void measure(ConstraintWidget r22, BasicMeasure.Measure r23) {
            if (r22 != null) goto L6;
            return;
        L6:
            if (r22.getVisibility() != 8) goto L12;
            if (r22.isInPlaceholder() == true) goto L12;
            r23.measuredWidth = 0;
            r23.measuredHeight = 0;
            r23.measuredBaseline = 0;
            return;
        L12:
            if (r22.getParent() != null) goto L15;
            return;
        L15:
            if (ConstraintLayout.access$000(this.this$0) == null) goto L17;
            ConstraintLayout.access$000(this.this$0).mNumberOfMeasures++;
            long r6 = System.nanoTime();
        L18:
            ConstraintWidget.DimensionBehaviour r3 = r23.horizontalBehavior;
            ConstraintWidget.DimensionBehaviour r8 = r23.verticalBehavior;
            int r9 = r23.horizontalDimension;
            int r10 = r23.verticalDimension;
            int r11 = this.mPaddingTop + this.mPaddingBottom;
            int r12 = this.mPaddingWidth;
            View r13 = (View) r22.getCompanionWidget();
            int[] r14 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
            int r15 = r14[r3.ordinal()];
            if (r15 != 1) goto L21;
            int r4 = View.MeasureSpec.makeMeasureSpec(r9, 1073741824);
        L49:
            int r5 = r4;
        L53:
            int r7 = r14[r8.ordinal()];
            if (r7 != 1) goto L56;
            int r16 = View.MeasureSpec.makeMeasureSpec(r10, 1073741824);
        L87:
            ConstraintWidgetContainer r17 = (ConstraintWidgetContainer) r22.getParent();
            if (r17 != null) goto L90;
        L109:
            ConstraintWidget.DimensionBehaviour r18 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (r3 != r18) goto L112;
            boolean r19 = true;
        L113:
            if (r8 != r18) goto L115;
            boolean r20 = true;
        L116:
            ConstraintWidget.DimensionBehaviour r110 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (r8 != r110) goto L119;
        L122:
            boolean r21 = true;
        L123:
            if (r3 != r110) goto L125;
        L128:
            boolean r24 = true;
        L130:
            if (r19 == true) goto L132;
        L134:
            boolean r111 = false;
        L135:
            if (r20 == true) goto L137;
        L139:
            boolean r112 = false;
        L140:
            if (r13 == null) goto L223;
            LayoutParams r113 = (LayoutParams) r13.getLayoutParams();
            int r114 = r23.measureStrategy;
            boolean r115 = r24;
            if (r114 == BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) goto L155;
            if (r114 == BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) goto L155;
            if (r19 == false) goto L155;
            if (r22.mMatchConstraintDefaultWidth != 0) goto L155;
            if (r20 == false) goto L155;
            if (r22.mMatchConstraintDefaultHeight != 0) goto L155;
            int r25 = 0;
            int r26 = -1;
            int r116 = 0;
            int r117 = 0;
        L197:
            if (r116 == r26) goto L199;
            boolean r27 = true;
        L201:
            if (r117 == r23.horizontalDimension) goto L203;
        L206:
            boolean r28 = true;
        L207:
            r23.measuredNeedsSolverPass = r28;
            if (r113.mNeedsBaseline == false) goto L210;
            r27 = true;
        L210:
            if (r27 == true) goto L212;
        L216:
            r23.measuredWidth = r117;
            r23.measuredHeight = r25;
            r23.measuredHasBaseline = r27;
            r23.measuredBaseline = r116;
            if (ConstraintLayout.access$000(this.this$0) == null) goto L220;
            long r29 = System.nanoTime();
            ConstraintLayout.access$000(this.this$0).measuresWidgetsDuration += r29 - r6;
            return;
        L220:
            return;
        L212:
            if (r116 == (-1)) goto L216;
            if (r22.getBaselineDistance() == r116) goto L216;
            r23.measuredNeedsSolverPass = true;
            goto L216
        L203:
            if (r25 != r23.verticalDimension) goto L206;
            r28 = false;
            goto L207
        L199:
            r27 = false;
        L155:
            if ((r13 instanceof VirtualLayout) == true) goto L157;
        L159:
            r13.measure(r5, r16);
        L160:
            r22.setLastMeasureSpec(r5, r16);
            int r30 = r13.getMeasuredWidth();
            int r31 = r13.getMeasuredHeight();
            r116 = r13.getBaseline();
            int r118 = r22.mMatchConstraintMinWidth;
            if (r118 <= 0) goto L164;
            r117 = Math.max(r118, r30);
        L163:
            int r119 = r16;
            int r32 = r22.mMatchConstraintMaxWidth;
            if (r32 <= 0) goto L168;
            r117 = Math.min(r32, r117);
        L168:
            int r33 = r22.mMatchConstraintMinHeight;
            if (r33 <= 0) goto L172;
            r25 = Math.max(r33, r31);
        L171:
            int r120 = r5;
            int r34 = r22.mMatchConstraintMaxHeight;
            if (r34 <= 0) goto L177;
            r25 = Math.min(r34, r25);
        L177:
            if (Optimizer.enabled(ConstraintLayout.access$100(this.this$0), 1) == false) goto L179;
        L185:
            if (r30 != r117) goto L190;
            if (r31 != r25) goto L190;
        L188:
            r26 = -1;
        L190:
            if (r30 == r117) goto L192;
            int r35 = View.MeasureSpec.makeMeasureSpec(r117, 1073741824);
        L193:
            if (r31 == r25) goto L195;
            int r36 = View.MeasureSpec.makeMeasureSpec(r25, 1073741824);
        L196:
            r13.measure(r35, r36);
            r22.setLastMeasureSpec(r35, r36);
            r117 = r13.getMeasuredWidth();
            r25 = r13.getMeasuredHeight();
            r116 = r13.getBaseline();
            goto L188
        L195:
            r36 = r119;
            goto L196
        L192:
            r35 = r120;
            goto L193
        L179:
            if (r111 == false) goto L182;
            if (r21 == false) goto L182;
            r117 = (int) ((r25 * r22.mDimensionRatio) + 0.5f);
        L182:
            if (r112 == false) goto L185;
            if (r115 == false) goto L185;
            r25 = (int) ((r117 / r22.mDimensionRatio) + 0.5f);
            goto L185
        L172:
            r25 = r31;
            goto L171
        L164:
            r117 = r30;
            goto L163
        L157:
            if ((r22 instanceof androidx.constraintlayout.core.widgets.VirtualLayout) == false) goto L159;
            ((VirtualLayout) r13).onMeasure((androidx.constraintlayout.core.widgets.VirtualLayout) r22, r5, r16);
            goto L160
        L223:
            return;
        L137:
            if (r22.mDimensionRatio <= 0.0f) goto L139;
            r112 = true;
            goto L140
        L132:
            if (r22.mDimensionRatio <= 0.0f) goto L134;
            r111 = true;
            goto L135
        L125:
            if (r3 == ConstraintWidget.DimensionBehaviour.FIXED) goto L128;
            r24 = false;
            goto L130
        L119:
            if (r8 == ConstraintWidget.DimensionBehaviour.FIXED) goto L122;
            r21 = false;
            goto L123
        L115:
            r20 = false;
            goto L116
        L112:
            r19 = false;
            goto L113
        L90:
            if (Optimizer.enabled(ConstraintLayout.access$100(this.this$0), 256) == false) goto L109;
            if (r13.getMeasuredWidth() != r22.getWidth()) goto L109;
            if (r13.getMeasuredWidth() >= r17.getWidth()) goto L109;
            if (r13.getMeasuredHeight() != r22.getHeight()) goto L109;
            if (r13.getMeasuredHeight() >= r17.getHeight()) goto L109;
            if (r13.getBaseline() != r22.getBaselineDistance()) goto L109;
            if (r22.isMeasureRequested() == true) goto L109;
            if (isSimilarSpec(r22.getLastHorizontalMeasureSpec(), r5, r22.getWidth()) == false) goto L109;
            if (isSimilarSpec(r22.getLastVerticalMeasureSpec(), r16, r22.getHeight()) == false) goto L109;
            r23.measuredWidth = r22.getWidth();
            r23.measuredHeight = r22.getHeight();
            r23.measuredBaseline = r22.getBaselineDistance();
            return;
        L56:
            if (r7 != 2) goto L58;
            r16 = ViewGroup.getChildMeasureSpec(this.mLayoutHeightSpec, r11, -2);
            goto L87
        L58:
            if (r7 != 3) goto L60;
            r16 = ViewGroup.getChildMeasureSpec(this.mLayoutHeightSpec, r11 + r22.getVerticalMargin(), -1);
            goto L87
        L60:
            if (r7 == 4) goto L62;
            r16 = 0;
            goto L87
        L62:
            r16 = ViewGroup.getChildMeasureSpec(this.mLayoutHeightSpec, r11, -2);
            if (r22.mMatchConstraintDefaultHeight != 1) goto L65;
            boolean r37 = true;
        L66:
            int r121 = r23.measureStrategy;
            if (r121 == BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) goto L71;
            if (r121 != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) goto L87;
        L71:
            if (r13.getMeasuredWidth() != r22.getWidth()) goto L73;
            boolean r122 = true;
        L75:
            if (r23.measureStrategy == BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) goto L83;
            if (r37 == false) goto L83;
            if (r37 == false) goto L80;
            if (r122 == true) goto L83;
        L80:
            if ((r13 instanceof Placeholder) == true) goto L83;
            if (r22.isResolvedVertically() == false) goto L87;
        L83:
            r16 = View.MeasureSpec.makeMeasureSpec(r22.getHeight(), 1073741824);
            goto L87
        L73:
            r122 = false;
            goto L75
        L65:
            r37 = false;
            goto L66
        L21:
            if (r15 != 2) goto L23;
            r4 = ViewGroup.getChildMeasureSpec(this.mLayoutWidthSpec, r12, -2);
            goto L49
        L23:
            if (r15 != 3) goto L25;
            r4 = ViewGroup.getChildMeasureSpec(this.mLayoutWidthSpec, r12 + r22.getHorizontalMargin(), -1);
            goto L49
        L25:
            if (r15 == 4) goto L27;
            r5 = 0;
            goto L53
        L27:
            r5 = ViewGroup.getChildMeasureSpec(this.mLayoutWidthSpec, r12, -2);
            if (r22.mMatchConstraintDefaultWidth != 1) goto L30;
            boolean r38 = true;
        L31:
            int r123 = r23.measureStrategy;
            if (r123 == BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) goto L36;
            if (r123 != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) goto L53;
        L36:
            if (r13.getMeasuredHeight() != r22.getHeight()) goto L38;
            boolean r124 = true;
        L40:
            if (r23.measureStrategy == BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) goto L48;
            if (r38 == false) goto L48;
            if (r38 == false) goto L45;
            if (r124 == true) goto L48;
        L45:
            if ((r13 instanceof Placeholder) == true) goto L48;
            if (r22.isResolvedHorizontally() == false) goto L53;
        L48:
            r4 = View.MeasureSpec.makeMeasureSpec(r22.getWidth(), 1073741824);
            goto L49
        L38:
            r124 = false;
            goto L40
        L30:
            r38 = false;
            goto L31
        L17:
            r6 = 0;
            goto L18
        }
    }

    public interface ValueModifier {
        boolean update(int r3, int r4, int r5, View r6, LayoutParams r7);
    }

    static {
    }

    public ConstraintLayout(@NonNull Context r4) {
        super(r4);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    static /* synthetic */ Metrics access$000(ConstraintLayout r3) {
        return r3.mMetrics;
    }

    static /* synthetic */ int access$100(ConstraintLayout r3) {
        return r3.mOptimizationLevel;
    }

    static /* synthetic */ ArrayList access$200(ConstraintLayout r3) {
        return r3.mConstraintHelpers;
    }

    private int getPaddingWidth() {
        int r3 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int r4 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (r4 <= 0) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static SharedValues getSharedValues() {
        if (sSharedValues != null) goto L6;
        sSharedValues = new SharedValues();
    L6:
        return sSharedValues;
    }

    private ConstraintWidget getTargetWidget(int r3) {
        if (r3 == 0) goto L4;
        View r4 = this.mChildrenByIds.get(r3);
        if (r4 != null) goto L13;
        r4 = findViewById(r3);
        if (r4 == null) goto L13;
        if (r4 == this) goto L13;
        if (r4.getParent() != this) goto L13;
        onViewAdded(r4);
    L13:
        if (r4 == this) goto L15;
        if (r4 != null) goto L20;
        return null;
    L20:
        return ((LayoutParams) r4.getLayoutParams()).mWidget;
    L15:
        return this.mLayoutWidget;
    L4:
        return this.mLayoutWidget;
    }

    private void init(AttributeSet r6, int r7, int r8) {
        this.mLayoutWidget.setCompanionWidget(this);
        this.mLayoutWidget.setMeasurer(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (r6 == null) goto L37;
        TypedArray r9 = getContext().obtainStyledAttributes(r6, R.styleable.ConstraintLayout_Layout, r7, r8);
        int r10 = r9.getIndexCount();
        int r3 = 0;
    L5:
        if (r3 >= r10) goto L36;
        int r4 = r9.getIndex(r3);
        if (r4 != R.styleable.ConstraintLayout_Layout_android_minWidth) goto L10;
        this.mMinWidth = r9.getDimensionPixelOffset(r4, this.mMinWidth);
    L35:
        r3 = r3 + 1;
        goto L5
    L10:
        if (r4 != R.styleable.ConstraintLayout_Layout_android_minHeight) goto L13;
        this.mMinHeight = r9.getDimensionPixelOffset(r4, this.mMinHeight);
        goto L35
    L13:
        if (r4 != R.styleable.ConstraintLayout_Layout_android_maxWidth) goto L16;
        this.mMaxWidth = r9.getDimensionPixelOffset(r4, this.mMaxWidth);
        goto L35
    L16:
        if (r4 != R.styleable.ConstraintLayout_Layout_android_maxHeight) goto L19;
        this.mMaxHeight = r9.getDimensionPixelOffset(r4, this.mMaxHeight);
        goto L35
    L19:
        if (r4 != R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) goto L22;
        this.mOptimizationLevel = r9.getInt(r4, this.mOptimizationLevel);
        goto L35
    L22:
        if (r4 != R.styleable.ConstraintLayout_Layout_layoutDescription) goto L29;
        int r5 = r9.getResourceId(r4, 0);
        if (r5 == 0) goto L35;
        parseLayoutDescription(r5);     // Catch: Resources.NotFoundException -> L27
    L27:
        this.mConstraintLayoutSpec = null;
        goto L35
    L29:
        if (r4 != R.styleable.ConstraintLayout_Layout_constraintSet) goto L35;
        int r11 = r9.getResourceId(r4, 0);
        ConstraintSet r12 = new ConstraintSet();     // Catch: Resources.NotFoundException -> L33
        this.mConstraintSet = r12;     // Catch: Resources.NotFoundException -> L33
        r12.load(getContext(), r11);     // Catch: Resources.NotFoundException -> L33
    L34:
        this.mConstraintSetId = r11;
    L33:
        this.mConstraintSet = null;
        goto L34
    L36:
        r9.recycle();
    L37:
        this.mLayoutWidget.setOptimizationLevel(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean r3 = isInEditMode();
        int r6 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L10;
        ConstraintWidget r5 = getViewWidget(getChildAt(r4));
        if (r5 == null) goto L8;
        r5.reset();
    L8:
        r4 = r4 + 1;
        goto L3
    L10:
        if (r3 == false) goto L20;
        int r7 = 0;
    L12:
        if (r7 >= r6) goto L20;
        View r8 = getChildAt(r7);
        String r9 = getResources().getResourceName(r8.getId());     // Catch: Resources.NotFoundException -> L54
        setDesignInformation(0, r9, Integer.valueOf(r8.getId()));     // Catch: Resources.NotFoundException -> L54
        int r10 = r9.indexOf(47);     // Catch: Resources.NotFoundException -> L54
        if (r10 == (-1)) goto L17;
        r9 = r9.substring(r10 + 1);     // Catch: Resources.NotFoundException -> L54
    L17:
        getTargetWidget(r8.getId()).setDebugName(r9);     // Catch: Resources.NotFoundException -> L54
    L18:
        r7 = r7 + 1;
    L20:
        if (this.mConstraintSetId == (-1)) goto L29;
        int r11 = 0;
    L22:
        if (r11 >= r6) goto L29;
        View r12 = getChildAt(r11);
        if (r12.getId() != this.mConstraintSetId) goto L28;
        if ((r12 instanceof Constraints) == false) goto L28;
        this.mConstraintSet = ((Constraints) r12).getConstraintSet();
    L28:
        r11 = r11 + 1;
    L29:
        ConstraintSet r13 = this.mConstraintSet;
        if (r13 == null) goto L32;
        r13.applyToInternal(this, true);
    L32:
        this.mLayoutWidget.removeAllChildren();
        int r14 = this.mConstraintHelpers.size();
        if (r14 <= 0) goto L37;
        int r15 = 0;
    L35:
        if (r15 >= r14) goto L37;
        this.mConstraintHelpers.get(r15).updatePreLayout(this);
        r15 = r15 + 1;
    L37:
        int r16 = 0;
    L38:
        if (r16 >= r6) goto L43;
        View r17 = getChildAt(r16);
        if ((r17 instanceof Placeholder) == false) goto L42;
        ((Placeholder) r17).updatePreLayout(this);
    L42:
        r16 = r16 + 1;
        goto L38
    L43:
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        int r18 = 0;
    L44:
        if (r18 >= r6) goto L46;
        View r19 = getChildAt(r18);
        this.mTempMapIdToWidget.put(r19.getId(), getViewWidget(r19));
        r18 = r18 + 1;
        goto L44
    L46:
        int r20 = 0;
    L47:
        if (r20 >= r6) goto L53;
        View r21 = getChildAt(r20);
        ConstraintWidget r22 = getViewWidget(r21);
        if (r22 == null) goto L52;
        LayoutParams r23 = (LayoutParams) r21.getLayoutParams();
        this.mLayoutWidget.add(r22);
        applyConstraintsFromLayoutParams(r3, r21, r22, r23, this.mTempMapIdToWidget);
    L52:
        r20 = r20 + 1;
        goto L47
    }

    private void setWidgetBaseline(ConstraintWidget r3, LayoutParams r4, SparseArray<ConstraintWidget> r5, int r6, ConstraintAnchor.Type r7) {
        View r8 = this.mChildrenByIds.get(r6);
        ConstraintWidget r9 = r5.get(r6);
        if (r9 == null) goto L12;
        if (r8 != null) goto L6;
        return;
    L6:
        if ((r8.getLayoutParams() instanceof LayoutParams) == false) goto L14;
        r4.mNeedsBaseline = true;
        ConstraintAnchor.Type r10 = ConstraintAnchor.Type.BASELINE;
        if (r7 != r10) goto L10;
        LayoutParams r11 = (LayoutParams) r8.getLayoutParams();
        r11.mNeedsBaseline = true;
        r11.mWidget.setHasBaseline(true);
    L10:
        r3.getAnchor(r10).connect(r9.getAnchor(r7), r4.baselineMargin, r4.goneBaselineMargin, true);
        r3.setHasBaseline(true);
        r3.getAnchor(ConstraintAnchor.Type.TOP).reset();
        r3.getAnchor(ConstraintAnchor.Type.BOTTOM).reset();
        return;
    L14:
        return;
    }

    private boolean updateHierarchy() {
        int r3 = getChildCount();
        boolean r4 = false;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (getChildAt(r5).isLayoutRequested() == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        r4 = true;
    L8:
        if (r4 == false) goto L10;
        setChildrenConstraints();
    L10:
        return r4;
    }

    public void addValueModifier(ValueModifier r3) {
        if (this.mModifiers != null) goto L5;
        this.mModifiers = new ArrayList();
    L5:
        this.mModifiers.add(r3);
    }

    protected void applyConstraintsFromLayoutParams(boolean r15, View r16, ConstraintWidget r17, LayoutParams r18, SparseArray<ConstraintWidget> r19) {
        r18.validate();
        r18.helped = false;
        r17.setVisibility(r16.getVisibility());
        if (r18.mIsInPlaceholder == false) goto L5;
        r17.setInPlaceholder(true);
        r17.setVisibility(8);
    L5:
        r17.setCompanionWidget(r16);
        if ((r16 instanceof ConstraintHelper) == false) goto L9;
        ((ConstraintHelper) r16).resolveRtl(r17, this.mLayoutWidget.isRtl());
    L9:
        if (r18.mIsGuideline == false) goto L20;
        androidx.constraintlayout.core.widgets.Guideline r110 = (androidx.constraintlayout.core.widgets.Guideline) r17;
        int r3 = r18.mResolvedGuideBegin;
        int r4 = r18.mResolvedGuideEnd;
        float r5 = r18.mResolvedGuidePercent;
        if (r5 == (-1.0f)) goto L14;
        r110.setGuidePercent(r5);
        return;
    L14:
        if (r3 == (-1)) goto L17;
        r110.setGuideBegin(r3);
        return;
    L17:
        if (r4 == (-1)) goto L113;
        r110.setGuideEnd(r4);
        return;
    L113:
        return;
    L20:
        int r6 = r18.mResolvedLeftToLeft;
        int r7 = r18.mResolvedLeftToRight;
        int r10 = r18.mResolvedRightToLeft;
        int r11 = r18.mResolvedRightToRight;
        int r8 = r18.mResolveGoneLeftMargin;
        int r12 = r18.mResolveGoneRightMargin;
        float r13 = r18.mResolvedHorizontalBias;
        int r9 = r18.circleConstraint;
        if (r9 == (-1)) goto L26;
        ConstraintWidget r14 = r19.get(r9);
        if (r14 == null) goto L25;
        r17.connectCircularConstraint(r14, r18.circleAngle, r18.circleRadius);
    L25:
        ConstraintWidget r20 = r17;
        LayoutParams r21 = r18;
    L79:
        if (r15 == false) goto L86;
        int r111 = r21.editorAbsoluteX;
        if (r111 == (-1)) goto L83;
    L84:
        r20.setOrigin(r111, r21.editorAbsoluteY);
        goto L86
    L83:
        if (r21.editorAbsoluteY != (-1)) goto L84;
    L86:
        if (r21.mHorizontalDimensionFixed == false) goto L88;
        r20.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
        r20.setWidth(((ViewGroup.MarginLayoutParams) r21).width);
        if (((ViewGroup.MarginLayoutParams) r21).width != (-2)) goto L99;
        r20.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
    L99:
        if (r21.mVerticalDimensionFixed == false) goto L101;
        r20.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
        r20.setHeight(((ViewGroup.MarginLayoutParams) r21).height);
        if (((ViewGroup.MarginLayoutParams) r21).height != (-2)) goto L111;
        r20.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
    L111:
        r20.setDimensionRatio(r21.dimensionRatio);
        r20.setHorizontalWeight(r21.horizontalWeight);
        r20.setVerticalWeight(r21.verticalWeight);
        r20.setHorizontalChainStyle(r21.horizontalChainStyle);
        r20.setVerticalChainStyle(r21.verticalChainStyle);
        r20.setWrapBehaviorInParent(r21.wrapBehaviorInParent);
        r20.setHorizontalMatchStyle(r21.matchConstraintDefaultWidth, r21.matchConstraintMinWidth, r21.matchConstraintMaxWidth, r21.matchConstraintPercentWidth);
        r20.setVerticalMatchStyle(r21.matchConstraintDefaultHeight, r21.matchConstraintMinHeight, r21.matchConstraintMaxHeight, r21.matchConstraintPercentHeight);
        return;
    L101:
        if (((ViewGroup.MarginLayoutParams) r21).height == (-1)) goto L103;
        r20.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
        r20.setHeight(0);
        goto L111
    L103:
        if (r21.constrainedHeight == false) goto L105;
        r20.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
    L106:
        ConstraintAnchor r112 = r20.getAnchor(ConstraintAnchor.Type.TOP);
        r112.mMargin = ((ViewGroup.MarginLayoutParams) r21).topMargin;
        ConstraintAnchor r113 = r20.getAnchor(ConstraintAnchor.Type.BOTTOM);
        r113.mMargin = ((ViewGroup.MarginLayoutParams) r21).bottomMargin;
        goto L111
    L105:
        r20.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
        goto L106
    L88:
        if (((ViewGroup.MarginLayoutParams) r21).width == (-1)) goto L90;
        r20.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
        r20.setWidth(0);
        goto L99
    L90:
        if (r21.constrainedWidth == false) goto L92;
        r20.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
    L93:
        ConstraintAnchor r114 = r20.getAnchor(ConstraintAnchor.Type.LEFT);
        r114.mMargin = ((ViewGroup.MarginLayoutParams) r21).leftMargin;
        ConstraintAnchor r115 = r20.getAnchor(ConstraintAnchor.Type.RIGHT);
        r115.mMargin = ((ViewGroup.MarginLayoutParams) r21).rightMargin;
        goto L99
    L92:
        r20.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
        goto L93
    L26:
        if (r6 == (-1)) goto L30;
        ConstraintWidget r22 = r19.get(r6);
        if (r22 == null) goto L34;
        ConstraintAnchor.Type r23 = ConstraintAnchor.Type.LEFT;
        r17.immediateConnect(r23, r22, r23, ((ViewGroup.MarginLayoutParams) r18).leftMargin, r8);
    L34:
        if (r10 == (-1)) goto L39;
        ConstraintWidget r24 = r19.get(r10);
        if (r24 == null) goto L43;
        r17.immediateConnect(ConstraintAnchor.Type.RIGHT, r24, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) r18).rightMargin, r12);
    L43:
        int r25 = r18.topToTop;
        if (r25 == (-1)) goto L48;
        ConstraintWidget r26 = r19.get(r25);
        if (r26 == null) goto L53;
        ConstraintAnchor.Type r27 = ConstraintAnchor.Type.TOP;
        r17.immediateConnect(r27, r26, r27, ((ViewGroup.MarginLayoutParams) r18).topMargin, r18.goneTopMargin);
    L53:
        int r28 = r18.bottomToTop;
        if (r28 == (-1)) goto L58;
        ConstraintWidget r29 = r19.get(r28);
        if (r29 == null) goto L63;
        r17.immediateConnect(ConstraintAnchor.Type.BOTTOM, r29, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) r18).bottomMargin, r18.goneBottomMargin);
    L63:
        int r30 = r18.baselineToBaseline;
        if (r30 == (-1)) goto L67;
        r21 = r18;
        setWidgetBaseline(r17, r21, r19, r30, ConstraintAnchor.Type.BASELINE);
    L66:
        r20 = r17;
    L74:
        if (r13 < 0.0f) goto L76;
        r20.setHorizontalBiasPercent(r13);
    L76:
        float r31 = r21.verticalBias;
        if (r31 < 0.0f) goto L79;
        r20.setVerticalBiasPercent(r31);
        goto L79
    L67:
        r21 = r18;
        int r32 = r21.baselineToTop;
        if (r32 == (-1)) goto L70;
        setWidgetBaseline(r17, r21, r19, r32, ConstraintAnchor.Type.TOP);
        goto L66
    L70:
        int r33 = r21.baselineToBottom;
        if (r33 == (-1)) goto L66;
        setWidgetBaseline(r17, r21, r19, r33, ConstraintAnchor.Type.BOTTOM);
        r20 = r17;
        goto L74
    L58:
        int r34 = r18.bottomToBottom;
        if (r34 == (-1)) goto L63;
        ConstraintWidget r35 = r19.get(r34);
        if (r35 == null) goto L63;
        ConstraintAnchor.Type r36 = ConstraintAnchor.Type.BOTTOM;
        r17.immediateConnect(r36, r35, r36, ((ViewGroup.MarginLayoutParams) r18).bottomMargin, r18.goneBottomMargin);
        goto L63
    L48:
        int r37 = r18.topToBottom;
        if (r37 == (-1)) goto L53;
        ConstraintWidget r38 = r19.get(r37);
        if (r38 == null) goto L53;
        r17.immediateConnect(ConstraintAnchor.Type.TOP, r38, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) r18).topMargin, r18.goneTopMargin);
        goto L53
    L39:
        if (r11 == (-1)) goto L43;
        ConstraintWidget r39 = r19.get(r11);
        if (r39 == null) goto L43;
        ConstraintAnchor.Type r40 = ConstraintAnchor.Type.RIGHT;
        r17.immediateConnect(r40, r39, r40, ((ViewGroup.MarginLayoutParams) r18).rightMargin, r12);
        goto L43
    L30:
        if (r7 == (-1)) goto L34;
        ConstraintWidget r41 = r19.get(r7);
        if (r41 == null) goto L34;
        r17.immediateConnect(ConstraintAnchor.Type.LEFT, r41, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) r18).leftMargin, r8);
        goto L34
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        return r3 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r18) {
        ArrayList<ConstraintHelper> r3 = this.mConstraintHelpers;
        if (r3 == null) goto L9;
        int r4 = r3.size();
        if (r4 <= 0) goto L9;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L9;
        this.mConstraintHelpers.get(r5).updatePreDraw(this);
        r5 = r5 + 1;
    L9:
        super.dispatchDraw(r18);
        if (isInEditMode() == false) goto L24;
        float r6 = getWidth();
        float r7 = getHeight();
        int r8 = getChildCount();
        int r9 = 0;
    L12:
        if (r9 >= r8) goto L32;
        View r10 = getChildAt(r9);
        if (r10.getVisibility() == 8) goto L23;
        Object r11 = r10.getTag();
        if (r11 == null) goto L23;
        if ((r11 instanceof String) == false) goto L23;
        String[] r12 = ((String) r11).split(",");
        if (r12.length != 4) goto L23;
        int r13 = Integer.parseInt(r12[0]);
        int r14 = Integer.parseInt(r12[1]);
        int r15 = Integer.parseInt(r12[2]);
        int r16 = (int) ((r13 / 1080.0f) * r6);
        int r17 = (int) ((r14 / 1920.0f) * r7);
        int r19 = (int) ((Integer.parseInt(r12[3]) / 1920.0f) * r7);
        Paint r110 = new Paint();
        r110.setColor(SupportMenu.CATEGORY_MASK);
        float r111 = r16;
        float r112 = r17;
        float r113 = r16 + ((int) ((r15 / 1080.0f) * r6));
        r18.drawLine(r111, r112, r113, r112, r110);
        float r114 = r17 + r19;
        r18.drawLine(r113, r112, r113, r114, r110);
        r18.drawLine(r113, r114, r111, r114, r110);
        r18.drawLine(r111, r114, r111, r112, r110);
        r110.setColor(-16711936);
        r18.drawLine(r111, r112, r113, r114, r110);
        r18.drawLine(r111, r114, r113, r112, r110);
    L23:
        r9 = r9 + 1;
        goto L12
    L32:
        return;
    }

    protected boolean dynamicUpdateConstraints(int r9, int r10) {
        boolean r3 = false;
        if (this.mModifiers != null) goto L5;
        return false;
    L5:
        int r4 = View.MeasureSpec.getSize(r9);
        int r5 = View.MeasureSpec.getSize(r10);
        Iterator<ValueModifier> r11 = this.mModifiers.iterator();
    L7:
        if (r11.hasNext() == false) goto L12;
        ValueModifier r6 = r11.next();
        Iterator<ConstraintWidget> r12 = this.mLayoutWidget.getChildren().iterator();
    L10:
        if (r12.hasNext() == false) goto L7;
        View r7 = (View) r12.next().getCompanionWidget();
        r3 = r3 | r6.update(r4, r5, r7.getId(), r7, (LayoutParams) r7.getLayoutParams());
        goto L10
    L12:
        return r3;
    }

    public void fillMetrics(Metrics r3) {
        this.mMetrics = r3;
        this.mLayoutWidget.fillMetrics(r3);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return generateLayoutParams(r3);
    }

    public Object getDesignInformation(int r3, Object r4) {
        if (r3 == 0) goto L4;
        return null;
    L4:
        if ((r4 instanceof String) == false) goto L13;
        String r5 = (String) r4;
        HashMap<String, Integer> r6 = this.mDesignIds;
        if (r6 != null) goto L8;
        return null;
    L8:
        if (r6.containsKey(r5) == true) goto L10;
        return null;
    L10:
        return this.mDesignIds.get(r5);
    L13:
        return null;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.getOptimizationLevel();
    }

    public String getSceneString() {
        StringBuilder r3 = new StringBuilder();
        if (this.mLayoutWidget.stringId != null) goto L9;
        int r4 = getId();
        if (r4 == (-1)) goto L7;
        this.mLayoutWidget.stringId = getContext().getResources().getResourceEntryName(r4);
        goto L9
    L7:
        this.mLayoutWidget.stringId = "parent";
    L9:
        if (this.mLayoutWidget.getDebugName() != null) goto L11;
        ConstraintWidgetContainer r5 = this.mLayoutWidget;
        r5.setDebugName(r5.stringId);
        Log.v(TAG, " setDebugName " + this.mLayoutWidget.getDebugName());
    L11:
        Iterator<ConstraintWidget> r6 = this.mLayoutWidget.getChildren().iterator();
    L13:
        if (r6.hasNext() == false) goto L24;
        ConstraintWidget r7 = r6.next();
        View r8 = (View) r7.getCompanionWidget();
        if (r8 == null) goto L13;
        if (r7.stringId != null) goto L22;
        int r9 = r8.getId();
        if (r9 == (-1)) goto L22;
        r7.stringId = getContext().getResources().getResourceEntryName(r9);
    L22:
        if (r7.getDebugName() != null) goto L13;
        r7.setDebugName(r7.stringId);
        Log.v(TAG, " setDebugName " + r7.getDebugName());
        goto L13
    L24:
        this.mLayoutWidget.getSceneString(r3);
        return r3.toString();
    }

    public View getViewById(int r3) {
        return this.mChildrenByIds.get(r3);
    }

    public final ConstraintWidget getViewWidget(View r3) {
        if (r3 == this) goto L4;
        if (r3 != null) goto L7;
        return null;
    L7:
        if ((r3.getLayoutParams() instanceof LayoutParams) == true) goto L9;
        r3.setLayoutParams(generateLayoutParams(r3.getLayoutParams()));
        if ((r3.getLayoutParams() instanceof LayoutParams) == true) goto L13;
        return null;
    L13:
        return ((LayoutParams) r3.getLayoutParams()).mWidget;
    L9:
        return ((LayoutParams) r3.getLayoutParams()).mWidget;
    L4:
        return this.mLayoutWidget;
    }

    protected boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) != 0) goto L5;
        return false;
    L5:
        if (1 != getLayoutDirection()) goto L9;
        return true;
    L9:
        return false;
    }

    public void loadLayoutDescription(int r4) {
        if (r4 != 0) goto L10;
        this.mConstraintLayoutSpec = null;
        return;
    L10:
        this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, r4);     // Catch: Resources.NotFoundException -> L6
        return;
    L6:
        this.mConstraintLayoutSpec = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        Metrics r11 = this.mMetrics;
        if (r11 == null) goto L5;
        r11.mNumberOfLayouts++;
    L5:
        int r12 = getChildCount();
        boolean r13 = isInEditMode();
        int r14 = 0;
        int r15 = 0;
    L6:
        if (r15 >= r12) goto L26;
        View r16 = getChildAt(r15);
        LayoutParams r3 = (LayoutParams) r16.getLayoutParams();
        ConstraintWidget r4 = r3.mWidget;
        if (r16.getVisibility() != 8) goto L18;
        if (r3.mIsGuideline == true) goto L18;
        if (r3.mIsHelper == true) goto L18;
        if (r3.mIsVirtualGroup == true) goto L18;
        if (r13 == true) goto L18;
    L25:
        r15 = r15 + 1;
    L18:
        if (r3.mIsInPlaceholder == true) goto L25;
        int r5 = r4.getX();
        int r17 = r4.getY();
        int r18 = r4.getWidth() + r5;
        int r19 = r4.getHeight() + r17;
        r16.layout(r5, r17, r18, r19);
        if ((r16 instanceof Placeholder) == false) goto L25;
        View r110 = ((Placeholder) r16).getContent();
        if (r110 == null) goto L25;
        r110.setVisibility(0);
        r110.layout(r5, r17, r18, r19);
        goto L25
    L26:
        int r20 = this.mConstraintHelpers.size();
        if (r20 <= 0) goto L30;
    L28:
        if (r14 >= r20) goto L38;
        this.mConstraintHelpers.get(r14).updatePostLayout(this);
        r14 = r14 + 1;
        goto L28
    L38:
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r11, int r12) {
        if (this.mMetrics == null) goto L5;
        long r3 = System.nanoTime();
        this.mMetrics.mChildCount = getChildCount();
        this.mMetrics.mMeasureCalls++;
    L6:
        boolean r4 = this.mDirtyHierarchy | dynamicUpdateConstraints(r11, r12);
        this.mDirtyHierarchy = r4;
        if (r4 == true) goto L14;
        int r5 = getChildCount();
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L14;
        if (getChildAt(r6).isLayoutRequested() == true) goto L12;
        r6 = r6 + 1;
        goto L9
    L12:
        this.mDirtyHierarchy = true;
    L14:
        this.mOnMeasureWidthMeasureSpec = r11;
        this.mOnMeasureHeightMeasureSpec = r12;
        this.mLayoutWidget.setRtl(isRtl());
        if (this.mDirtyHierarchy == false) goto L19;
        this.mDirtyHierarchy = false;
        if (updateHierarchy() == false) goto L19;
        this.mLayoutWidget.updateHierarchy();
    L19:
        this.mLayoutWidget.fillMetrics(this.mMetrics);
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, r11, r12);
        resolveMeasuredDimension(r11, r12, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
        Metrics r13 = this.mMetrics;
        if (r13 == null) goto L25;
        r13.mMeasureDuration += System.nanoTime() - r3;
        return;
    L25:
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r4) {
        super.onViewAdded(r4);
        ConstraintWidget r3 = getViewWidget(r4);
        if ((r4 instanceof Guideline) == false) goto L8;
        if ((r3 instanceof androidx.constraintlayout.core.widgets.Guideline) == true) goto L8;
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        androidx.constraintlayout.core.widgets.Guideline r6 = new androidx.constraintlayout.core.widgets.Guideline();
        r5.mWidget = r6;
        r5.mIsGuideline = true;
        r6.setOrientation(r5.orientation);
    L8:
        if ((r4 instanceof ConstraintHelper) == false) goto L12;
        ConstraintHelper r7 = (ConstraintHelper) r4;
        r7.validateParams();
        ((LayoutParams) r4.getLayoutParams()).mIsHelper = true;
        if (this.mConstraintHelpers.contains(r7) == true) goto L12;
        this.mConstraintHelpers.add(r7);
    L12:
        this.mChildrenByIds.put(r4.getId(), r4);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View r3) {
        super.onViewRemoved(r3);
        this.mChildrenByIds.remove(r3.getId());
        ConstraintWidget r4 = getViewWidget(r3);
        this.mLayoutWidget.remove(r4);
        this.mConstraintHelpers.remove(r3);
        this.mDirtyHierarchy = true;
    }

    protected void parseLayoutDescription(int r3) {
        this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, r3);
    }

    void removeValueModifier(ValueModifier r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mModifiers.remove(r3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    protected void resolveMeasuredDimension(int r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        Measurer r9 = this.mMeasurer;
        int r10 = r9.mPaddingHeight;
        int r11 = View.resolveSizeAndState(r5 + r9.mPaddingWidth, r3, 0);
        int r12 = View.resolveSizeAndState(r6 + r10, r4, 0);
        int r13 = r11 & ViewCompat.MEASURED_SIZE_MASK;
        int r14 = r12 & ViewCompat.MEASURED_SIZE_MASK;
        int r15 = Math.min(this.mMaxWidth, r13);
        int r16 = Math.min(this.mMaxHeight, r14);
        if (r7 == false) goto L5;
        r15 = r15 | 16777216;
    L5:
        if (r8 == false) goto L7;
        r16 = r16 | 16777216;
    L7:
        setMeasuredDimension(r15, r16);
        this.mLastMeasureWidth = r15;
        this.mLastMeasureHeight = r16;
    }

    protected void resolveSystem(ConstraintWidgetContainer r14, int r15, int r16, int r17) {
        int r3 = View.MeasureSpec.getMode(r16);
        int r4 = View.MeasureSpec.getSize(r16);
        int r5 = View.MeasureSpec.getMode(r17);
        int r6 = View.MeasureSpec.getSize(r17);
        int r9 = Math.max(0, getPaddingTop());
        int r10 = Math.max(0, getPaddingBottom());
        int r12 = r9 + r10;
        int r11 = getPaddingWidth();
        this.mMeasurer.captureLayoutInfo(r16, r17, r9, r10, r11, r12);
        int r7 = Math.max(0, getPaddingStart());
        int r8 = Math.max(0, getPaddingEnd());
        if (r7 > 0) goto L9;
        if (r8 > 0) goto L9;
        r7 = Math.max(0, getPaddingLeft());
    L7:
        int r13 = r7;
    L11:
        int r18 = r4 - r11;
        int r19 = r6 - r12;
        setSelfDimensionBehaviour(r14, r3, r18, r5, r19);
        r14.measure(r15, r3, r18, r5, r19, this.mLastMeasureWidth, this.mLastMeasureHeight, r13, r9);
        return;
    L9:
        if (isRtl() == false) goto L7;
        r13 = r8;
        goto L11
    }

    public void setConstraintSet(ConstraintSet r3) {
        this.mConstraintSet = r3;
    }

    public void setDesignInformation(int r3, Object r4, Object r5) {
        if (r3 == 0) goto L4;
        return;
    L4:
        if ((r4 instanceof String) == true) goto L6;
        return;
    L6:
        if ((r5 instanceof Integer) == true) goto L8;
        return;
    L8:
        if (this.mDesignIds != null) goto L10;
        this.mDesignIds = new HashMap();
    L10:
        String r6 = (String) r4;
        int r7 = r6.indexOf("/");
        if (r7 == (-1)) goto L13;
        r6 = r6.substring(r7 + 1);
    L13:
        HashMap<String, Integer> r8 = this.mDesignIds;
        r8.put(r6, (Integer) r5);
    }

    @Override // android.view.View
    public void setId(int r3) {
        this.mChildrenByIds.remove(getId());
        super.setId(r3);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int r3) {
        if (r3 != this.mMaxHeight) goto L5;
        return;
    L5:
        this.mMaxHeight = r3;
        requestLayout();
    }

    public void setMaxWidth(int r3) {
        if (r3 != this.mMaxWidth) goto L5;
        return;
    L5:
        this.mMaxWidth = r3;
        requestLayout();
    }

    public void setMinHeight(int r3) {
        if (r3 != this.mMinHeight) goto L5;
        return;
    L5:
        this.mMinHeight = r3;
        requestLayout();
    }

    public void setMinWidth(int r3) {
        if (r3 != this.mMinWidth) goto L5;
        return;
    L5:
        this.mMinWidth = r3;
        requestLayout();
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener r3) {
        ConstraintLayoutStates r4 = this.mConstraintLayoutSpec;
        if (r4 == null) goto L6;
        r4.setOnConstraintsChanged(r3);
        return;
    }

    public void setOptimizationLevel(int r3) {
        this.mOptimizationLevel = r3;
        this.mLayoutWidget.setOptimizationLevel(r3);
    }

    protected void setSelfDimensionBehaviour(ConstraintWidgetContainer r8, int r9, int r10, int r11, int r12) {
        Measurer r3 = this.mMeasurer;
        int r4 = r3.mPaddingHeight;
        int r5 = r3.mPaddingWidth;
        ConstraintWidget.DimensionBehaviour r6 = ConstraintWidget.DimensionBehaviour.FIXED;
        int r7 = getChildCount();
        if (r9 == Integer.MIN_VALUE) goto L12;
        if (r9 == 0) goto L9;
        if (r9 == 1073741824) goto L8;
        ConstraintWidget.DimensionBehaviour r13 = r6;
    L7:
        r10 = 0;
    L15:
        if (r11 == Integer.MIN_VALUE) goto L23;
        if (r11 == 0) goto L20;
        if (r11 == 1073741824) goto L19;
    L18:
        r12 = 0;
    L27:
        if (r10 == r8.getWidth()) goto L29;
    L30:
        r8.invalidateMeasures();
    L31:
        r8.setX(0);
        r8.setY(0);
        r8.setMaxWidth(this.mMaxWidth - r5);
        r8.setMaxHeight(this.mMaxHeight - r4);
        r8.setMinWidth(0);
        r8.setMinHeight(0);
        r8.setHorizontalDimensionBehaviour(r13);
        r8.setWidth(r10);
        r8.setVerticalDimensionBehaviour(r6);
        r8.setHeight(r12);
        r8.setMinWidth(this.mMinWidth - r5);
        r8.setMinHeight(this.mMinHeight - r4);
        return;
    L29:
        if (r12 == r8.getHeight()) goto L31;
    L19:
        r12 = Math.min(this.mMaxHeight - r4, r12);
        goto L27
    L20:
        r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r7 != 0) goto L18;
        r12 = Math.max(0, this.mMinHeight);
        goto L27
    L23:
        r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r7 != 0) goto L27;
        r12 = Math.max(0, this.mMinHeight);
        goto L27
    L8:
        r10 = Math.min(this.mMaxWidth - r5, r10);
        r13 = r6;
        goto L15
    L9:
        r13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r7 != 0) goto L7;
        r10 = Math.max(0, this.mMinWidth);
        goto L15
    L12:
        r13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r7 != 0) goto L15;
        r10 = Math.max(0, this.mMinWidth);
        goto L15
    }

    public void setState(int r3, int r4, int r5) {
        ConstraintLayoutStates r6 = this.mConstraintLayoutSpec;
        if (r6 == null) goto L6;
        r6.updateConstraints(r3, r4, r5);
        return;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return new LayoutParams(r3);
    }

    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, 0, 0);
    }

    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, r5, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, r5, r6);
    }
}
