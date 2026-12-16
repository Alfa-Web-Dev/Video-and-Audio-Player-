package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    private static final boolean DO_NOT_USE = false;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public WidgetFrame frame;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    private boolean mAnimated;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    public float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    private boolean mHasBaseline;
    int mHeight;
    private int mHeightOverride;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    public HorizontalWidgetRun mHorizontalRun;
    private boolean mHorizontalSolvingPass;
    boolean mHorizontalWrapVisited;
    private boolean mInPlaceholder;
    private boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    private boolean mOptimizeWrapO;
    private boolean mOptimizeWrapOnResolved;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    private boolean mResolvedHorizontal;
    public int[] mResolvedMatchConstraintDefault;
    private boolean mResolvedVertical;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    public VerticalWidgetRun mVerticalRun;
    private boolean mVerticalSolvingPass;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    private int mWidthOverride;
    private int mWrapBehaviorInParent;
    protected int mX;
    protected int mY;
    public boolean measured;
    public WidgetRun[] run;
    public String stringId;
    public ChainRun verticalChainRun;
    public int verticalGroup;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = null;

        static {
            int[] r3 = new int[ConstraintAnchor.Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = r3;
            r3[ConstraintAnchor.Type.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.TOP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.NONE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    public static final enum DimensionBehaviour extends Enum<DimensionBehaviour> {
        private static final /* synthetic */ DimensionBehaviour[] $VALUES = null;
        public static final DimensionBehaviour FIXED = null;
        public static final DimensionBehaviour MATCH_CONSTRAINT = null;
        public static final DimensionBehaviour MATCH_PARENT = null;
        public static final DimensionBehaviour WRAP_CONTENT = null;

        private static /* synthetic */ DimensionBehaviour[] $values() {
            return new DimensionBehaviour[]{FIXED, WRAP_CONTENT, MATCH_CONSTRAINT, MATCH_PARENT};
        }

        static {
            FIXED = new DimensionBehaviour("FIXED", 0);
            WRAP_CONTENT = new DimensionBehaviour("WRAP_CONTENT", 1);
            MATCH_CONSTRAINT = new DimensionBehaviour("MATCH_CONSTRAINT", 2);
            MATCH_PARENT = new DimensionBehaviour("MATCH_PARENT", 3);
            $VALUES = $values();
        }

        private DimensionBehaviour(String r3, int r4) {
            super(r3, r4);
        }

        public static DimensionBehaviour valueOf(String r3) {
            return (DimensionBehaviour) Enum.valueOf(DimensionBehaviour.class, r3);
        }

        public static DimensionBehaviour[] values() {
            return (DimensionBehaviour[]) $VALUES.clone();
        }
    }

    static {
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor r11 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = r11;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, r11};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour r4 = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{r4, r4};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float r5 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = r5;
        this.mVerticalBiasPercent = r5;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    private void applyConstraints(LinearSystem r29, boolean r30, boolean r31, boolean r32, boolean r33, SolverVariable r34, SolverVariable r35, DimensionBehaviour r36, boolean r37, ConstraintAnchor r38, ConstraintAnchor r39, int r40, int r41, int r42, int r43, float r44, boolean r45, boolean r46, boolean r47, boolean r48, boolean r49, int r50, int r51, int r52, int r53, float r54, boolean r55) {
        r29 = r29;
        SolverVariable r6 = r29.createObjectVariable(r38);
        SolverVariable r7 = r29.createObjectVariable(r39);
        SolverVariable r15 = r29.createObjectVariable(r38.getTarget());
        SolverVariable r8 = r29.createObjectVariable(r39.getTarget());
        if (LinearSystem.getMetrics() == null) goto L5;
        LinearSystem.getMetrics().nonresolvedWidgets++;
    L5:
        boolean r10 = r38.isConnected();
        boolean r11 = r39.isConnected();
        boolean r16 = this.mCenter.isConnected();
        if (r11 == false) goto L8;
        int r9 = (r10 ? 1 : 0) + 1;
    L9:
        if (r16 == false) goto L12;
        r9 = r9 + 1;
    L12:
        if (r45 == false) goto L15;
        int r12 = 3;
    L14:
        SolverVariable r18 = r8;
        int r13 = r36.ordinal();
        if (r13 == 0) goto L21;
        if (r13 == 1) goto L21;
        if (r13 != 2) goto L21;
        if (r12 == 4) goto L21;
        boolean r14 = true;
    L25:
        int r17 = this.mWidthOverride;
        if (r17 == (-1)) goto L29;
        if (r30 == false) goto L29;
        this.mWidthOverride = -1;
        boolean r410 = false;
    L30:
        int r19 = this.mHeightOverride;
        if (r19 == (-1)) goto L34;
        if (r30 == true) goto L34;
        this.mHeightOverride = -1;
        r17 = r19;
        boolean r20 = false;
    L35:
        int r411 = r17;
        if (this.mVisibility != 8) goto L38;
        boolean r3 = false;
        int r21 = 0;
    L39:
        if (r55 == false) goto L48;
        if (r10 == true) goto L45;
        if (r11 == true) goto L45;
        if (r16 == true) goto L45;
        r29.addEquality(r6, r40);
    L44:
        int r4 = 8;
    L49:
        if (r3 != 0) goto L60;
        if (r37 == false) goto L57;
        r29.addEquality(r7, r6, 0, 3);
        if (r42 <= 0) goto L55;
        r29.addGreaterThan(r7, r6, r42, 8);
    L55:
        if (r43 >= Integer.MAX_VALUE) goto L58;
        r29.addLowerThan(r7, r6, r43, 8);
    L58:
        int r5 = r53;
        SolverVariable r22 = r7;
        r9 = r9 == true ? 1 : 0;
        r18 = r18;
        boolean r24 = r3;
        boolean r110 = r33;
        int r23 = r52;
    L113:
        if (r55 == false) goto L348;
        if (r47 == true) goto L348;
        if (r10 == true) goto L120;
        if (r11 == true) goto L120;
        if (r16 == true) goto L120;
    L119:
        int r25 = 5;
    L325:
        boolean r26 = r31;
    L324:
        int r111 = r25;
    L326:
        if (r26 == false) goto L376;
        if (r110 == true) goto L329;
        return;
    L329:
        if (r39.mTarget == null) goto L332;
        int r27 = r39.getMargin();
    L333:
        if (r18 != r35) goto L335;
        return;
    L335:
        if (this.mOptimizeWrapO == true) goto L337;
    L346:
        r29.addGreaterThan(r35, r22, r27, r111);
        return;
    L337:
        if (r22.isFinalValue == false) goto L346;
        ConstraintWidget r28 = this.mParent;
        if (r28 == null) goto L346;
        ConstraintWidgetContainer r56 = (ConstraintWidgetContainer) r28;
        if (r30 == false) goto L344;
        r56.addHorizontalWrapMaxVariable(r39);
        return;
    L344:
        r56.addVerticalWrapMaxVariable(r39);
        return;
    L332:
        r27 = 0;
        goto L333
    L376:
        return;
    L120:
        if (r10 == false) goto L129;
        if (r11 == true) goto L129;
        ConstraintWidget r57 = r38.mTarget.mOwner;
        if (r31 == true) goto L125;
    L127:
        int r58 = 5;
    L128:
        SolverVariable r59 = r18;
        r111 = r58;
        r18 = r59;
        r26 = r31;
        goto L326
    L125:
        if ((r57 instanceof Barrier) == false) goto L127;
        r58 = 8;
    L129:
        if (r10 == true) goto L145;
        if (r11 == false) goto L145;
        r29.addEquality(r22, r18, -r39.getMargin(), 8);
        if (r31 == false) goto L119;
        if (this.mOptimizeWrapO == true) goto L136;
    L143:
        r25 = 5;
        r29.addGreaterThan(r6, r34, 0, 5);
        goto L325
    L136:
        if (r6.isFinalValue == false) goto L143;
        ConstraintWidget r60 = this.mParent;
        if (r60 == null) goto L143;
        ConstraintWidgetContainer r61 = (ConstraintWidgetContainer) r60;
        if (r30 == false) goto L142;
        r61.addHorizontalWrapMinVariable(r38);
        goto L119
    L142:
        r61.addVerticalWrapMinVariable(r38);
    L145:
        if (r10 == false) goto L119;
        if (r11 == false) goto L119;
        ConstraintWidget r62 = r38.mTarget.mOwner;
        ConstraintWidget r63 = r39.mTarget.mOwner;
        ConstraintWidget r64 = getParent();
        int r112 = 6;
        if (r24 == false) goto L221;
        if (r12 != 0) goto L169;
        if (r5 != 0) goto L159;
        if (r23 != 0) goto L159;
        if (r15.isFinalValue == true) goto L155;
    L158:
        boolean r113 = false;
        boolean r210 = false;
        int r65 = 8;
        int r114 = 8;
        boolean r211 = true;
    L161:
        if ((r62 instanceof Barrier) == false) goto L163;
    L167:
        r114 = 4;
    L166:
        boolean r212 = r113;
        int r115 = r65;
        r15 = r15;
        r112 = 6;
    L236:
        if (r210 == false) goto L240;
        if (r15 != r18) goto L240;
        if (r62 == r64) goto L240;
        r210 = false;
        boolean r213 = false;
    L241:
        if (r212 == false) goto L251;
        if (r24 == true) goto L248;
        if (r46 == true) goto L248;
        if (r48 == true) goto L248;
        if (r15 != r34) goto L248;
        if (r18 != r35) goto L248;
        int r66 = 8;
        boolean r116 = false;
        r115 = 8;
        r213 = false;
    L249:
        SolverVariable r117 = r34;
        r31 = r116;
        ConstraintWidget r118 = r63;
        SolverVariable r67 = r22;
        r29.addCentering(r6, r15, r38.getMargin(), r44, r18, r67, r39.getMargin(), r66);
        r18 = r18;
        r22 = r67;
    L250:
        r26 = r31;
        if (this.mVisibility == 8) goto L255;
    L257:
        if (r210 == false) goto L268;
        if (r26 == false) goto L266;
        if (r15 == r18) goto L266;
        if (r24 == true) goto L266;
        if ((r62 instanceof Barrier) == false) goto L264;
    L265:
        int r68 = 6;
    L267:
        r29.addGreaterThan(r6, r15, r38.getMargin(), r68);
        r29.addLowerThan(r22, r18, -r39.getMargin(), r68);
        r115 = r68;
        goto L268
    L264:
        if ((r118 instanceof Barrier) == true) goto L265;
    L266:
        r68 = r115;
    L268:
        if (r26 == false) goto L276;
        if (r49 == false) goto L276;
        if ((r62 instanceof Barrier) == true) goto L276;
        if ((r118 instanceof Barrier) == true) goto L276;
        if (r118 == r64) goto L276;
        int r69 = 6;
        int r70 = 6;
        boolean r214 = true;
    L277:
        if (r214 == false) goto L308;
        if (r211 == false) goto L299;
        if (r48 == false) goto L281;
        if (r32 == false) goto L299;
    L281:
        if (r62 == r64) goto L286;
        if (r118 == r64) goto L286;
        r112 = r69;
    L286:
        if ((r62 instanceof Guideline) == false) goto L288;
    L289:
        r112 = 5;
    L291:
        if ((r62 instanceof Barrier) == false) goto L293;
    L294:
        r112 = 5;
    L295:
        if (r48 == false) goto L297;
        int r71 = 5;
    L298:
        r69 = Math.max(r71, r69);
        goto L299
    L297:
        r71 = r112;
        goto L298
    L293:
        if ((r118 instanceof Barrier) == false) goto L295;
    L288:
        if ((r118 instanceof Guideline) == false) goto L291;
    L299:
        if (r26 == false) goto L306;
        r69 = Math.min(r70, r69);
        if (r45 == false) goto L306;
        if (r48 == true) goto L306;
        if (r62 == r64) goto L305;
        if (r118 != r64) goto L306;
    L305:
        int r119 = 4;
    L307:
        r29.addEquality(r6, r15, r38.getMargin(), r119);
        r29.addEquality(r22, r18, -r39.getMargin(), r119);
    L306:
        r119 = r69;
    L308:
        if (r26 == false) goto L314;
        if (r117 != r15) goto L311;
        int r72 = r38.getMargin();
    L312:
        if (r15 == r117) goto L314;
        r29.addGreaterThan(r6, r117, r72, 5);
        goto L314
    L311:
        r72 = 0;
    L314:
        if (r26 == false) goto L322;
        if (r24 == false) goto L322;
        if (r42 != 0) goto L322;
        if (r23 != 0) goto L322;
        if (r24 == true) goto L320;
    L323:
        r25 = 5;
        r29.addGreaterThan(r22, r6, 0, 5);
        goto L324
    L320:
        if (r12 != 3) goto L323;
        r29.addGreaterThan(r22, r6, 0, 8);
    L322:
        r25 = 5;
    L276:
        r69 = r114;
        r70 = r115;
        r214 = r213;
        goto L277
    L255:
        if (r39.hasDependents() == true) goto L257;
        return;
    L248:
        r66 = r112;
        r116 = r31;
        goto L249
    L251:
        r18 = r18;
        r117 = r34;
        r118 = r63;
    L240:
        r213 = true;
        goto L241
    L163:
        if ((r63 instanceof Barrier) == false) goto L166;
    L155:
        if (r18.isFinalValue == false) goto L158;
        r29.addEquality(r6, r15, r38.getMargin(), 8);
        r29.addEquality(r22, r18, -r39.getMargin(), 8);
        return;
    L159:
        r211 = false;
        r65 = 5;
        r114 = 5;
        r113 = true;
        r210 = true;
        goto L161
    L169:
        if (r12 != 2) goto L182;
        if ((r62 instanceof Barrier) == false) goto L173;
    L180:
        r114 = 4;
    L176:
        r115 = 5;
    L177:
        r212 = true;
        r210 = true;
    L178:
        r211 = false;
        goto L236
    L173:
        if ((r63 instanceof Barrier) == true) goto L180;
        r114 = 5;
        goto L176
    L182:
        if (r12 != 1) goto L185;
        r6 = r6;
        r18 = r18;
        r15 = r15;
        r112 = 6;
        r114 = 4;
        r115 = 8;
        goto L177
    L185:
        if (r12 == 3) goto L187;
        r29 = r29;
        r6 = r6;
        r18 = r18;
        r15 = r15;
        r112 = 6;
        r114 = 4;
        r115 = 5;
        r212 = false;
        r210 = false;
        goto L178
    L187:
        if (this.mResolvedDimensionRatioSide != (-1)) goto L196;
        if (r48 == false) goto L195;
        r29 = r29;
        r6 = r6;
        r18 = r18;
        r15 = r15;
        if (r31 == false) goto L194;
        r112 = 5;
    L192:
        r114 = 5;
        r115 = 8;
    L193:
        r212 = true;
        r210 = true;
        r211 = true;
        goto L236
    L194:
        r112 = 4;
        goto L192
    L195:
        r29 = r29;
        r6 = r6;
        r18 = r18;
        r15 = r15;
        r112 = 8;
        goto L192
    L196:
        if (r45 == true) goto L198;
        if (r5 <= 0) goto L209;
        r114 = 5;
    L208:
        r115 = 5;
        goto L193
    L209:
        if (r5 != 0) goto L218;
        if (r23 != 0) goto L218;
        if (r48 == true) goto L213;
        r114 = 8;
        goto L208
    L213:
        if (r62 == r64) goto L216;
        if (r63 == r64) goto L216;
        int r73 = 4;
    L217:
        r115 = r73;
        r114 = 4;
    L205:
        r212 = true;
        r210 = true;
        r211 = true;
        r29 = r29;
    L216:
        r73 = 5;
    L218:
        r114 = 4;
        goto L208
    L198:
        if (r51 != 2) goto L200;
    L203:
        int r74 = 5;
        int r75 = 4;
    L204:
        r115 = r74;
        r114 = r75;
        goto L205
    L200:
        if (r51 == 1) goto L203;
        r74 = 8;
        r75 = 5;
        goto L204
    L221:
        if (r15.isFinalValue == true) goto L223;
    L235:
        r29 = r29;
        r6 = r6;
        r18 = r18;
        r15 = r15;
        r112 = 6;
        r114 = 4;
        r115 = 5;
        r212 = true;
        r210 = true;
        r211 = false;
        goto L236
    L223:
        if (r18.isFinalValue == false) goto L235;
        SolverVariable r510 = r18;
        r29.addCentering(r6, r15, r38.getMargin(), r44, r510, r22, r39.getMargin(), 8);
        if (r31 == false) goto L373;
        if (r110 == true) goto L228;
        return;
    L228:
        if (r39.mTarget == null) goto L231;
        int r76 = r39.getMargin();
    L232:
        if (r510 == r35) goto L375;
        r29.addGreaterThan(r35, r22, r76, 5);
        return;
    L375:
        return;
    L231:
        r76 = 0;
        goto L232
    L373:
        return;
    L348:
        if (r9 >= 2) goto L379;
        if (r31 == false) goto L380;
        if (r110 == false) goto L381;
        r29.addGreaterThan(r6, r34, 0, 8);
        if (r30 == false) goto L354;
    L357:
        boolean r77 = true;
    L358:
        if (r30 == true) goto L369;
        ConstraintAnchor r78 = this.mBaseline.mTarget;
        if (r78 == null) goto L369;
        ConstraintWidget r79 = r78.mOwner;
        if (r79.mDimensionRatio == 0.0f) goto L368;
        DimensionBehaviour[] r80 = r79.mListDimensionBehaviors;
        DimensionBehaviour r81 = r80[0];
        DimensionBehaviour r82 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r81 != r82) goto L368;
        if (r80[1] != r82) goto L368;
        boolean r120 = true;
    L370:
        if (r120 == false) goto L382;
        r29.addGreaterThan(r35, r22, 0, 8);
        return;
    L382:
        return;
    L368:
        r120 = false;
    L369:
        r120 = r77;
        goto L370
    L354:
        if (this.mBaseline.mTarget == null) goto L357;
        r77 = false;
        goto L358
    L381:
        return;
    L380:
        return;
    L379:
        return;
    L57:
        r29.addEquality(r7, r6, r21, r4);
        goto L58
    L60:
        if (r9 == 2) goto L70;
        if (r45 == true) goto L70;
        if (r12 == 1) goto L65;
        if (r12 != 0) goto L70;
    L65:
        int r83 = Math.max(r52, r21);
        if (r53 <= 0) goto L68;
        r83 = Math.min(r53, r83);
    L68:
        r29.addEquality(r7, r6, r83, 8);
        r23 = r52;
        r5 = r53;
        r22 = r7;
        r9 = r9 == true ? 1 : 0;
        r18 = r18;
        r24 = false;
        r110 = r33;
    L70:
        if (r52 != (-2)) goto L72;
        int r84 = r21;
    L73:
        if (r53 != (-2)) goto L75;
        int r85 = r21;
    L76:
        if (r21 <= 0) goto L81;
        if (r12 == 1) goto L81;
        r21 = 0;
    L81:
        if (r84 <= 0) goto L84;
        r29.addGreaterThan(r7, r6, r84, 8);
        r21 = Math.max(r21, r84);
    L84:
        if (r85 <= 0) goto L90;
        if (r31 == false) goto L88;
        if (r12 != 1) goto L88;
    L89:
        r21 = Math.min(r21, r85);
    L88:
        r29.addLowerThan(r7, r6, r85, 8);
    L90:
        if (r12 != 1) goto L98;
        if (r31 == false) goto L93;
        r29.addEquality(r7, r6, r21, 8);
    L96:
        r22 = r7;
        r18 = r18;
        r24 = r3;
        r110 = r33;
        r23 = r84;
        r5 = r85;
        r9 = r9 == true ? 1 : 0;
        goto L113
    L93:
        if (r47 == false) goto L95;
        r29.addEquality(r7, r6, r21, 5);
        r29.addLowerThan(r7, r6, r21, 8);
        goto L96
    L95:
        r29.addEquality(r7, r6, r21, 5);
        r29.addLowerThan(r7, r6, r21, 8);
        goto L96
    L98:
        if (r12 != 2) goto L112;
        ConstraintAnchor.Type r86 = r38.getType();
        ConstraintAnchor.Type r87 = ConstraintAnchor.Type.TOP;
        if (r86 != r87) goto L102;
    L106:
        SolverVariable r88 = r29.createObjectVariable(this.mParent.getAnchor(r87));
        SolverVariable r89 = r29.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
    L107:
        SolverVariable r90 = r89;
        r22 = r7;
        r29.addConstraint(r29.createRow().createRowDimensionRatio(r22, r6, r90, r88, r54));
        if (r31 == false) goto L110;
        r3 = false;
    L110:
        r110 = r33;
        r24 = r3;
    L111:
        r23 = r84;
        r5 = r85;
        goto L113
    L102:
        if (r38.getType() == ConstraintAnchor.Type.BOTTOM) goto L106;
        r88 = r29.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
        r89 = r29.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
        goto L107
    L112:
        r22 = r7;
        r24 = r3;
        r110 = true;
        goto L111
    L75:
        r85 = r53;
        goto L76
    L72:
        r84 = r52;
    L45:
        if (r10 == false) goto L44;
        if (r11 == true) goto L44;
        r4 = 8;
        r29.addEquality(r6, r15, r38.getMargin(), 8);
        goto L49
    L48:
        r4 = 8;
        goto L49
    L38:
        r3 = r20;
        r21 = r411;
    L34:
        r20 = r410;
    L29:
        r17 = r41;
        r410 = r14;
    L21:
        r14 = false;
        goto L25
    L15:
        r12 = r50;
        goto L14
    L8:
        r9 = r10 ? 1 : 0;
        goto L9
    }

    private boolean isChainHead(int r4) {
        int r5 = r4 * 2;
        ConstraintAnchor[] r3 = this.mListAnchors;
        ConstraintAnchor r6 = r3[r5];
        ConstraintAnchor r7 = r6.mTarget;
        if (r7 != null) goto L5;
        return false;
    L5:
        if (r7.mTarget == r6) goto L13;
        ConstraintAnchor r8 = r3[r5 + 1];
        ConstraintAnchor r9 = r8.mTarget;
        if (r9 != null) goto L9;
        return false;
    L9:
        if (r9.mTarget != r8) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    }

    private void serializeAnchor(StringBuilder r3, String r4, ConstraintAnchor r5) {
        if (r5.mTarget != null) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(" : [ '");
        r3.append(r5.mTarget);
        r3.append("',");
        r3.append(r5.mMargin);
        r3.append(",");
        r3.append(r5.mGoneMargin);
        r3.append(",");
        r3.append(" ] ,\n");
    }

    private void serializeAttribute(StringBuilder r3, String r4, float r5, float r6) {
        if (r5 != r6) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(" :   ");
        r3.append(r5);
        r3.append(",\n");
    }

    private void serializeCircle(StringBuilder r3, ConstraintAnchor r4, float r5) {
        if (r4.mTarget != null) goto L5;
        return;
    L5:
        if (Float.isNaN(r5) == true) goto L10;
        r3.append("circle : [ '");
        r3.append(r4.mTarget);
        r3.append("',");
        r3.append(r4.mMargin);
        r3.append(",");
        r3.append(r5);
        r3.append(",");
        r3.append(" ] ,\n");
        return;
    }

    private void serializeDimensionRatio(StringBuilder r3, String r4, float r5, int r6) {
        if (r5 != 0.0f) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(" :  [");
        r3.append(r5);
        r3.append(",");
        r3.append(r6);
        r3.append("");
        r3.append("],\n");
    }

    private void serializeSize(StringBuilder r3, String r4, int r5, int r6, int r7, int r8, int r9, int r10, float r11, float r12) {
        r3.append(r4);
        r3.append(" :  {\n");
        serializeAttribute(r3, "size", r5, Integer.MIN_VALUE);
        serializeAttribute(r3, "min", r6, 0);
        serializeAttribute(r3, "max", r7, Integer.MAX_VALUE);
        serializeAttribute(r3, "matchMin", r9, 0);
        serializeAttribute(r3, "matchDef", r10, 0);
        serializeAttribute(r3, "matchPercent", r10, 1);
        serializeAttribute(r3, "matchConstraintPercent", r11, 1.0f);
        serializeAttribute(r3, "weight", r12, 1.0f);
        serializeAttribute(r3, "override", r8, 1);
        r3.append("},\n");
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer r8, LinearSystem r9, HashSet<ConstraintWidget> r10, int r11, boolean r12) {
        if (r12 == true) goto L4;
    L7:
        if (r11 != 0) goto L20;
        HashSet<ConstraintAnchor> r3 = this.mLeft.getDependents();
        if (r3 == null) goto L14;
        Iterator<ConstraintAnchor> r6 = r3.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        r6.next().mOwner.addChildrenToSolverByDependency(r8, r9, r10, r11, true);
    L14:
        HashSet<ConstraintAnchor> r4 = this.mRight.getDependents();
        if (r4 == null) goto L38;
        Iterator<ConstraintAnchor> r7 = r4.iterator();
    L18:
        if (r7.hasNext() == false) goto L46;
        r7.next().mOwner.addChildrenToSolverByDependency(r8, r9, r10, r11, true);
        goto L18
    L46:
        return;
    L38:
        return;
    L20:
        HashSet<ConstraintAnchor> r5 = this.mTop.getDependents();
        if (r5 == null) goto L26;
        Iterator<ConstraintAnchor> r13 = r5.iterator();
    L24:
        if (r13.hasNext() == false) goto L26;
        r13.next().mOwner.addChildrenToSolverByDependency(r8, r9, r10, r11, true);
    L26:
        HashSet<ConstraintAnchor> r14 = this.mBottom.getDependents();
        if (r14 == null) goto L32;
        Iterator<ConstraintAnchor> r15 = r14.iterator();
    L30:
        if (r15.hasNext() == false) goto L32;
        r15.next().mOwner.addChildrenToSolverByDependency(r8, r9, r10, r11, true);
    L32:
        HashSet<ConstraintAnchor> r16 = this.mBaseline.getDependents();
        if (r16 == null) goto L44;
        Iterator<ConstraintAnchor> r17 = r16.iterator();
    L36:
        if (r17.hasNext() == false) goto L47;
        r17.next().mOwner.addChildrenToSolverByDependency(r8, r9, r10, r11, true);
        goto L36
    L47:
        return;
    L44:
        return;
    L4:
        if (r10.contains(this) == false) goto L45;
        Optimizer.checkMatchParent(r8, r9, this);
        r10.remove(this);
        addToSolver(r9, r8.optimizeFor(64));
        goto L7
    }

    boolean addFirst() {
        if ((this instanceof VirtualLayout) == false) goto L5;
        return true;
    L5:
        if ((this instanceof Guideline) == true) goto L11;
        return false;
    L11:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addToSolver(LinearSystem r51, boolean r52) {
        LinearSystem r3 = r51;
        SolverVariable r4 = r3.createObjectVariable(this.mLeft);
        SolverVariable r5 = r3.createObjectVariable(this.mRight);
        SolverVariable r6 = r3.createObjectVariable(this.mTop);
        SolverVariable r7 = r3.createObjectVariable(this.mBottom);
        SolverVariable r8 = r3.createObjectVariable(this.mBaseline);
        ConstraintWidget r9 = this.mParent;
        if (r9 == null) goto L19;
        if (r9 != null) goto L6;
    L8:
        boolean r12 = false;
    L9:
        if (r9 != null) goto L11;
    L13:
        boolean r10 = false;
    L14:
        int r13 = this.mWrapBehaviorInParent;
        if (r13 == 1) goto L21;
        if (r13 == 2) goto L20;
        if (r13 == 3) goto L19;
    L23:
        if (this.mVisibility == 8) goto L25;
    L33:
        boolean r14 = this.mResolvedHorizontal;
        if (r14 == false) goto L36;
    L37:
        if (r14 == false) goto L47;
        r3.addEquality(r4, this.mX);
        r3.addEquality(r5, this.mX + this.mWidth);
        if (r12 == false) goto L47;
        ConstraintWidget r11 = this.mParent;
        if (r11 == null) goto L47;
        if (this.mOptimizeWrapOnResolved == false) goto L45;
        ConstraintWidgetContainer r15 = (ConstraintWidgetContainer) r11;
        r15.addHorizontalWrapMinVariable(this.mLeft);
        r15.addHorizontalWrapMaxVariable(this.mRight);
        goto L47
    L45:
        r3.addGreaterThan(r3.createObjectVariable(r11.mRight), r5, 0, 5);
    L47:
        if (this.mResolvedVertical == false) goto L59;
        r3.addEquality(r6, this.mY);
        r3.addEquality(r7, this.mY + this.mHeight);
        if (this.mBaseline.hasDependents() == false) goto L51;
        r3.addEquality(r8, this.mY + this.mBaselineDistance);
    L51:
        if (r10 == false) goto L59;
        ConstraintWidget r16 = this.mParent;
        if (r16 == null) goto L59;
        if (this.mOptimizeWrapOnResolved == false) goto L57;
        ConstraintWidgetContainer r17 = (ConstraintWidgetContainer) r16;
        r17.addVerticalWrapMinVariable(this.mTop);
        r17.addVerticalWrapMaxVariable(this.mBottom);
        goto L59
    L57:
        r3.addGreaterThan(r3.createObjectVariable(r16.mBottom), r7, 0, 5);
    L59:
        if (this.mResolvedHorizontal == true) goto L61;
    L64:
        Metrics r18 = LinearSystem.sMetrics;
        if (r18 == null) goto L67;
        r18.widgets++;
    L67:
        if (r52 == false) goto L98;
        HorizontalWidgetRun r19 = this.mHorizontalRun;
        if (r19 == null) goto L98;
        VerticalWidgetRun r110 = this.mVerticalRun;
        if (r110 == null) goto L98;
        DependencyNode r111 = r19.start;
        if (r111.resolved == false) goto L98;
        if (r19.end.resolved == false) goto L98;
        if (r110.start.resolved == false) goto L98;
        if (r110.end.resolved == false) goto L98;
        if (r18 == null) goto L82;
        r18.graphSolved++;
    L82:
        r3.addEquality(r4, r111.value);
        r3.addEquality(r5, this.mHorizontalRun.end.value);
        r3.addEquality(r6, this.mVerticalRun.start.value);
        r3.addEquality(r7, this.mVerticalRun.end.value);
        r3.addEquality(r8, this.mVerticalRun.baseline.value);
        if (this.mParent == null) goto L96;
        if (r12 == true) goto L86;
    L90:
        if (r10 == false) goto L96;
        if (this.isTerminalWidget[1] == false) goto L96;
        if (isInVerticalChain() == true) goto L96;
        r3.addGreaterThan(r3.createObjectVariable(this.mParent.mBottom), r7, 0, 8);
        goto L96
    L86:
        if (this.isTerminalWidget[0] == false) goto L90;
        if (isInHorizontalChain() == true) goto L90;
        r3.addGreaterThan(r3.createObjectVariable(this.mParent.mRight), r5, 0, 8);
    L96:
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        return;
    L98:
        if (r18 == null) goto L101;
        r18.linearSolved++;
    L101:
        if (this.mParent != null) goto L103;
        boolean r20 = false;
        boolean r21 = false;
    L131:
        int r112 = this.mWidth;
        int r113 = this.mMinWidth;
        if (r112 < r113) goto L135;
        r113 = r112;
    L135:
        int r114 = this.mHeight;
        int r115 = this.mMinHeight;
        if (r114 < r115) goto L139;
        r115 = r114;
    L139:
        DimensionBehaviour[] r116 = this.mListDimensionBehaviors;
        DimensionBehaviour r22 = r116[0];
        SolverVariable r23 = r7;
        DimensionBehaviour r24 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r22 == r24) goto L143;
        boolean r25 = true;
    L144:
        DimensionBehaviour r117 = r116[1];
        boolean r26 = r20;
        if (r117 == r24) goto L148;
        boolean r27 = true;
    L147:
        boolean r28 = r21;
        int r29 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = r29;
        int r210 = r115;
        float r118 = this.mDimensionRatio;
        this.mResolvedDimensionRatio = r118;
        int r119 = this.mMatchConstraintDefaultWidth;
        int r120 = this.mMatchConstraintDefaultHeight;
        if (r118 <= 0.0f) goto L188;
        int r32 = r113;
        if (this.mVisibility == 8) goto L187;
        if (r22 != r24) goto L156;
        if (r119 != 0) goto L156;
        int r121 = 3;
    L157:
        if (r117 != r24) goto L160;
        if (r120 != 0) goto L160;
        int r122 = 3;
    L161:
        if (r22 != r24) goto L167;
        if (r117 != r24) goto L167;
        SolverVariable r33 = r5;
        int r30 = 3;
        if (r121 != 3) goto L169;
        if (r122 != 3) goto L169;
        setupDimensionRatio(r12, r10, r25, r27);
    L186:
        r210 = r210;
    L185:
        boolean r31 = true;
        int r211 = r122;
        int r123 = r32;
    L190:
        int[] r34 = this.mResolvedMatchConstraintDefault;
        r34[0] = r121;
        r34[1] = r211;
        this.mResolvedHasRatio = r31;
        if (r31 == false) goto L196;
        int r35 = this.mResolvedDimensionRatioSide;
        int r36 = -1;
        if (r35 == 0) goto L195;
        if (r35 == (-1)) goto L195;
    L197:
        boolean r37 = false;
    L198:
        if (r31 == false) goto L203;
        int r38 = this.mResolvedDimensionRatioSide;
        if (r38 == 1) goto L202;
        if (r38 != r36) goto L203;
    L202:
        boolean r212 = true;
    L204:
        DimensionBehaviour r39 = this.mListDimensionBehaviors[0];
        DimensionBehaviour r40 = DimensionBehaviour.WRAP_CONTENT;
        if (r39 == r40) goto L207;
    L209:
        boolean r41 = false;
    L210:
        if (r41 == false) goto L212;
        r123 = 0;
    L212:
        boolean r213 = !this.mCenter.isConnected();
        boolean[] r124 = this.mIsInBarrier;
        boolean r214 = r124[0];
        boolean r310 = r124[1];
        SolverVariable r311 = null;
        if (this.mHorizontalResolution == 2) goto L234;
        if (this.mResolvedHorizontal == true) goto L234;
        if (r52 == false) goto L223;
        HorizontalWidgetRun r125 = this.mHorizontalRun;
        if (r125 == null) goto L223;
        DependencyNode r126 = r125.start;
        if (r126.resolved == false) goto L223;
        if (r125.end.resolved == false) goto L223;
        if (r52 == false) goto L234;
        r3.addEquality(r4, r126.value);
        SolverVariable r127 = r33;
        r3.addEquality(r127, this.mHorizontalRun.end.value);
        if (this.mParent == null) goto L233;
        if (r12 == false) goto L233;
        if (this.isTerminalWidget[0] == false) goto L233;
        if (isInHorizontalChain() == true) goto L233;
        r3.addGreaterThan(r3.createObjectVariable(this.mParent.mRight), r127, 0, 8);
    L233:
        r33 = r127;
    L223:
        SolverVariable r128 = r33;
        ConstraintWidget r129 = this.mParent;
        if (r129 == null) goto L239;
        SolverVariable r130 = r3.createObjectVariable(r129.mRight);
    L240:
        ConstraintWidget r131 = this.mParent;
        if (r131 == null) goto L243;
        SolverVariable r132 = r3.createObjectVariable(r131.mLeft);
    L244:
        boolean r42 = this.isTerminalWidget[0];
        DimensionBehaviour[] r43 = this.mListDimensionBehaviors;
        DimensionBehaviour r44 = r43[0];
        ConstraintAnchor r133 = this.mLeft;
        int r215 = r121;
        ConstraintAnchor r134 = this.mRight;
        r31 = r31;
        boolean r45 = r12;
        int r135 = this.mX;
        boolean r136 = r37;
        SolverVariable r46 = r132;
        int r137 = this.mMinWidth;
        int r47 = this.mMaxDimension[0];
        float r48 = this.mHorizontalBiasPercent;
        if (r43[1] != r24) goto L247;
        boolean r138 = true;
    L248:
        r4 = r4;
        r23 = r23;
        r24 = r24;
        r10 = r10;
        boolean r139 = r26;
        boolean r216 = r28;
        r40 = r40;
        r33 = r128;
        SolverVariable r49 = r6;
        r3 = r51;
        applyConstraints(r3, true, r45, r10, r42, r46, r130, r44, r41, r133, r134, r135, r123, r137, r47, r48, r136, r138, r139, r216, r214, r215, r211, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, r213);
    L249:
        if (r52 == false) goto L267;
        VerticalWidgetRun r50 = this.mVerticalRun;
        if (r50 == null) goto L267;
        DependencyNode r53 = r50.start;
        if (r53.resolved == false) goto L267;
        if (r50.end.resolved == false) goto L267;
        int r54 = r53.value;
        SolverVariable r55 = r49;
        r3.addEquality(r55, r54);
        SolverVariable r56 = r23;
        r3.addEquality(r56, this.mVerticalRun.end.value);
        SolverVariable r57 = r8;
        r3.addEquality(r57, this.mVerticalRun.baseline.value);
        ConstraintWidget r58 = this.mParent;
        if (r58 == null) goto L265;
        if (r216 == true) goto L265;
        if (r10 == false) goto L265;
        char r140 = 1;
        if (this.isTerminalWidget[1] == false) goto L263;
        int r59 = 0;
        int r141 = 8;
        r3.addGreaterThan(r3.createObjectVariable(r58.mBottom), r56, 0, 8);
    L266:
        int r142 = r59;
    L269:
        if (this.mVerticalResolution != 2) goto L271;
        int r143 = r59;
    L272:
        if (r143 == 0) goto L311;
        if (this.mResolvedVertical == true) goto L311;
        if (this.mListDimensionBehaviors[r140] == r40) goto L278;
    L280:
        boolean r60 = r59;
    L281:
        if (r60 == 0) goto L283;
        int r144 = r59;
    L284:
        ConstraintWidget r61 = this.mParent;
        if (r61 == null) goto L287;
        SolverVariable r62 = r3.createObjectVariable(r61.mBottom);
    L288:
        ConstraintWidget r145 = this.mParent;
        if (r145 == null) goto L292;
        r311 = r3.createObjectVariable(r145.mTop);
    L292:
        if (this.mBaselineDistance > 0) goto L295;
        boolean r217 = r213;
        if (this.mVisibility == r141) goto L295;
    L305:
        boolean r63 = this.isTerminalWidget[r140];
        DimensionBehaviour[] r146 = this.mListDimensionBehaviors;
        int r147 = r59;
        DimensionBehaviour r64 = r146[r140];
        ConstraintAnchor r148 = this.mTop;
        char r410 = r140;
        int r149 = r144;
        ConstraintAnchor r150 = this.mBottom;
        int r151 = this.mY;
        int r152 = this.mMinHeight;
        int r65 = this.mMaxDimension[r410];
        float r66 = this.mVerticalBiasPercent;
        if (r146[r147] != r24) goto L308;
        boolean r153 = r410;
    L309:
        boolean r154 = r10;
        boolean r67 = r45;
        boolean r155 = r212;
        SolverVariable r68 = r311;
        applyConstraints(r51, false, r154, r67, r63, r68, r62, r64, r60, r148, r150, r151, r149, r152, r65, r66, r155, r153, r216, r139, r310, r211, r215, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, r217);
        goto L311
    L308:
        r153 = r147;
    L295:
        ConstraintAnchor r156 = this.mBaseline;
        if (r156.mTarget == null) goto L302;
        r3.addEquality(r57, r55, getBaselineDistance(), r141);
        r3.addEquality(r57, r3.createObjectVariable(this.mBaseline.mTarget), this.mBaseline.getMargin(), r141);
        if (r10 == false) goto L300;
        r3.addGreaterThan(r62, r3.createObjectVariable(this.mBottom), r59, 5);
    L300:
        r217 = r59;
        goto L305
    L302:
        if (this.mVisibility != r141) goto L304;
        r3.addEquality(r57, r55, r156.getMargin(), r141);
        r217 = r213;
        goto L305
    L304:
        r3.addEquality(r57, r55, getBaselineDistance(), r141);
        r217 = r213;
        goto L305
    L287:
        r62 = null;
        goto L288
    L283:
        r144 = r210;
        goto L284
    L278:
        if ((this instanceof ConstraintWidgetContainer) == false) goto L280;
        r60 = r140;
    L311:
        if (r31 == true) goto L313;
    L315:
        LinearSystem r69 = r51;
    L318:
        if (this.mCenter.isConnected() == false) goto L320;
        r69.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
    L320:
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        Metrics r70 = LinearSystem.sMetrics;
        if (r70 == null) goto L325;
        r70.mEquations = r69.getNumEquations();
        LinearSystem.sMetrics.mVariables = r69.getNumVariables();
        return;
    L325:
        return;
    L313:
        if (this.mResolvedDimensionRatioSide != 1) goto L316;
        SolverVariable r71 = r55;
        SolverVariable r72 = r56;
        r51.addRatio(r72, r71, r33, r4, this.mResolvedDimensionRatio, 8);
        goto L315
    L316:
        SolverVariable r73 = r56;
        r51.addRatio(r33, r4, r73, r55, this.mResolvedDimensionRatio, 8);
        r69 = r51;
        goto L318
    L271:
        r143 = r142;
        goto L272
    L263:
        r59 = 0;
    L264:
        r141 = 8;
    L265:
        r59 = 0;
        r140 = 1;
    L267:
        r55 = r49;
        r56 = r23;
        r57 = r24;
        r59 = 0;
        r140 = 1;
        r141 = 8;
        r142 = 1;
        goto L269
    L247:
        r138 = false;
        goto L248
    L243:
        r132 = null;
        goto L244
    L239:
        r130 = null;
    L234:
        r45 = r12;
        r49 = r6;
        r139 = r26;
        r216 = r28;
        r215 = r121;
        goto L249
    L207:
        if ((this instanceof ConstraintWidgetContainer) == false) goto L209;
        r41 = true;
    L203:
        r212 = false;
    L195:
        r37 = true;
        goto L198
    L196:
        r36 = -1;
    L169:
        if (r22 != r24) goto L176;
        if (r121 != r30) goto L176;
        this.mResolvedDimensionRatioSide = 0;
        int r74 = (int) (r114 * r118);
        if (r117 == r24) goto L175;
        r121 = 4;
        r211 = r122;
        r123 = r74;
    L174:
        r31 = false;
        goto L190
    L175:
        r23 = r23;
        r210 = r210;
        r211 = r122;
        r123 = r74;
        r31 = true;
    L176:
        if (r117 != r24) goto L186;
        if (r122 != r30) goto L186;
        this.mResolvedDimensionRatioSide = 1;
        if (r29 != (-1)) goto L181;
        this.mResolvedDimensionRatio = 1.0f / r118;
    L181:
        r210 = (int) (this.mResolvedDimensionRatio * r112);
        if (r22 == r24) goto L185;
        r23 = r23;
        r123 = r32;
        r31 = false;
        r211 = 4;
    L167:
        r33 = r5;
        r30 = 3;
    L160:
        r122 = r120;
    L156:
        r121 = r119;
    L187:
        r33 = r5;
        r121 = r119;
        r211 = r120;
        r123 = r32;
        goto L174
    L188:
        r32 = r113;
        goto L187
    L148:
        r27 = false;
        goto L147
    L143:
        r25 = false;
        goto L144
    L103:
        if (isChainHead(0) == false) goto L105;
        ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
        r20 = true;
        int r75 = 1;
    L107:
        if (isChainHead(r75) == false) goto L109;
        ((ConstraintWidgetContainer) this.mParent).addChain(this, r75);
        r21 = true;
    L110:
        if (r20 == true) goto L119;
        if (r12 == false) goto L119;
        if (this.mVisibility == 8) goto L119;
        if (this.mLeft.mTarget != null) goto L119;
        if (this.mRight.mTarget != null) goto L119;
        r3.addGreaterThan(r3.createObjectVariable(this.mParent.mRight), r5, 0, 1);
    L119:
        if (r21 == true) goto L131;
        if (r10 == false) goto L131;
        if (this.mVisibility == 8) goto L131;
        if (this.mTop.mTarget != null) goto L131;
        if (this.mBottom.mTarget != null) goto L131;
        if (this.mBaseline != null) goto L131;
        r3.addGreaterThan(r3.createObjectVariable(this.mParent.mBottom), r7, 0, 1);
        goto L131
    L109:
        r21 = isInVerticalChain();
        goto L110
    L105:
        r20 = isInHorizontalChain();
        r75 = 1;
        goto L107
    L61:
        if (this.mResolvedVertical == false) goto L64;
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        return;
    L36:
        if (this.mResolvedVertical == false) goto L64;
    L25:
        if (this.mAnimated == true) goto L33;
        if (hasDependencies() == true) goto L33;
        boolean[] r157 = this.mIsInBarrier;
        if (r157[0] == true) goto L33;
        if (r157[1] == true) goto L33;
        return;
    L20:
        r12 = false;
        goto L23
    L21:
        r10 = false;
        goto L23
    L11:
        if (r9.mListDimensionBehaviors[1] != DimensionBehaviour.WRAP_CONTENT) goto L13;
        r10 = true;
        goto L14
    L6:
        if (r9.mListDimensionBehaviors[0] != DimensionBehaviour.WRAP_CONTENT) goto L8;
        r12 = true;
    L19:
        r10 = false;
        r12 = false;
        goto L23
    }

    public boolean allowedInBarrier() {
        if (this.mVisibility == 8) goto L6;
        return true;
    L6:
        return false;
    }

    public void connect(ConstraintAnchor r3, ConstraintAnchor r4, int r5) {
        if (r3.getOwner() != this) goto L6;
        connect(r3.getType(), r4.getOwner(), r4.getType(), r5);
        return;
    }

    public void connectCircularConstraint(ConstraintWidget r7, float r8, int r9) {
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.CENTER;
        immediateConnect(r3, r7, r3, r9, 0);
        this.mCircleConstraintAngle = r8;
    }

    public void copy(ConstraintWidget r7, HashMap<ConstraintWidget, ConstraintWidget> r8) {
        this.mHorizontalResolution = r7.mHorizontalResolution;
        this.mVerticalResolution = r7.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = r7.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = r7.mMatchConstraintDefaultHeight;
        int[] r3 = this.mResolvedMatchConstraintDefault;
        int[] r4 = r7.mResolvedMatchConstraintDefault;
        r3[0] = r4[0];
        r3[1] = r4[1];
        this.mMatchConstraintMinWidth = r7.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = r7.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = r7.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = r7.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = r7.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = r7.mIsWidthWrapContent;
        this.mIsHeightWrapContent = r7.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = r7.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = r7.mResolvedDimensionRatio;
        int[] r5 = r7.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(r5, r5.length);
        this.mCircleConstraintAngle = r7.mCircleConstraintAngle;
        this.mHasBaseline = r7.mHasBaseline;
        this.mInPlaceholder = r7.mInPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        ConstraintWidget r6 = null;
        if (this.mParent != null) goto L5;
        ConstraintWidget r9 = null;
    L6:
        this.mParent = r9;
        this.mWidth = r7.mWidth;
        this.mHeight = r7.mHeight;
        this.mDimensionRatio = r7.mDimensionRatio;
        this.mDimensionRatioSide = r7.mDimensionRatioSide;
        this.mX = r7.mX;
        this.mY = r7.mY;
        this.mRelX = r7.mRelX;
        this.mRelY = r7.mRelY;
        this.mOffsetX = r7.mOffsetX;
        this.mOffsetY = r7.mOffsetY;
        this.mBaselineDistance = r7.mBaselineDistance;
        this.mMinWidth = r7.mMinWidth;
        this.mMinHeight = r7.mMinHeight;
        this.mHorizontalBiasPercent = r7.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = r7.mVerticalBiasPercent;
        this.mCompanionWidget = r7.mCompanionWidget;
        this.mContainerItemSkip = r7.mContainerItemSkip;
        this.mVisibility = r7.mVisibility;
        this.mAnimated = r7.mAnimated;
        this.mDebugName = r7.mDebugName;
        this.mType = r7.mType;
        this.mDistToTop = r7.mDistToTop;
        this.mDistToLeft = r7.mDistToLeft;
        this.mDistToRight = r7.mDistToRight;
        this.mDistToBottom = r7.mDistToBottom;
        this.mLeftHasCentered = r7.mLeftHasCentered;
        this.mRightHasCentered = r7.mRightHasCentered;
        this.mTopHasCentered = r7.mTopHasCentered;
        this.mBottomHasCentered = r7.mBottomHasCentered;
        this.mHorizontalWrapVisited = r7.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = r7.mVerticalWrapVisited;
        this.mHorizontalChainStyle = r7.mHorizontalChainStyle;
        this.mVerticalChainStyle = r7.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = r7.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = r7.mVerticalChainFixedPosition;
        float[] r10 = this.mWeight;
        float[] r11 = r7.mWeight;
        r10[0] = r11[0];
        r10[1] = r11[1];
        ConstraintWidget[] r12 = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] r13 = r7.mListNextMatchConstraintsWidget;
        r12[0] = r13[0];
        r12[1] = r13[1];
        ConstraintWidget[] r14 = this.mNextChainWidget;
        ConstraintWidget[] r15 = r7.mNextChainWidget;
        r14[0] = r15[0];
        r14[1] = r15[1];
        ConstraintWidget r16 = r7.mHorizontalNextWidget;
        if (r16 != null) goto L9;
        ConstraintWidget r17 = null;
    L10:
        this.mHorizontalNextWidget = r17;
        ConstraintWidget r18 = r7.mVerticalNextWidget;
        if (r18 == null) goto L14;
        r6 = r8.get(r18);
    L14:
        this.mVerticalNextWidget = r6;
        return;
    L9:
        r17 = r8.get(r16);
        goto L10
    L5:
        r9 = r8.get(r7.mParent);
        goto L6
    }

    public void createObjectVariables(LinearSystem r3) {
        r3.createObjectVariable(this.mLeft);
        r3.createObjectVariable(this.mTop);
        r3.createObjectVariable(this.mRight);
        r3.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance <= 0) goto L6;
        r3.createObjectVariable(this.mBaseline);
        return;
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public void ensureWidgetRuns() {
        if (this.mHorizontalRun != null) goto L6;
        this.mHorizontalRun = new HorizontalWidgetRun(this);
    L6:
        if (this.mVerticalRun != null) goto L9;
        this.mVerticalRun = new VerticalWidgetRun(this);
        return;
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type r3) {
        switch(AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[r3.ordinal()]) {
            case 1: goto L23;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        return null;
    L5:
        throw new AssertionError(r3.name());
    L9:
        return this.mCenterY;
    L11:
        return this.mCenterX;
    L13:
        return this.mCenter;
    L15:
        return this.mBaseline;
    L17:
        return this.mBottom;
    L19:
        return this.mRight;
    L21:
        return this.mTop;
    L23:
        return this.mLeft;
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public float getBiasPercent(int r3) {
        if (r3 != 0) goto L6;
        return this.mHorizontalBiasPercent;
    L6:
        if (r3 == 1) goto L8;
        return -1.0f;
    L8:
        return this.mVerticalBiasPercent;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public DimensionBehaviour getDimensionBehaviour(int r3) {
        if (r3 != 0) goto L6;
        return getHorizontalDimensionBehaviour();
    L6:
        if (r3 == 1) goto L8;
        return null;
    L8:
        return getVerticalDimensionBehaviour();
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public boolean getHasBaseline() {
        return this.mHasBaseline;
    }

    public int getHeight() {
        if (this.mVisibility != 8) goto L7;
        return 0;
    L7:
        return this.mHeight;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (isInHorizontalChain() == false) goto L26;
        ConstraintWidget r3 = this;
        ConstraintWidget r4 = null;
    L5:
        if (r4 != null) goto L25;
        if (r3 == null) goto L25;
        ConstraintAnchor r5 = r3.getAnchor(ConstraintAnchor.Type.LEFT);
        if (r5 != null) goto L10;
        ConstraintAnchor r6 = null;
    L11:
        if (r6 != null) goto L13;
        ConstraintWidget r7 = null;
    L15:
        if (r7 == getParent()) goto L16;
        if (r7 != null) goto L19;
        ConstraintAnchor r8 = null;
    L20:
        if (r8 == null) goto L24;
        if (r8.getOwner() == r3) goto L24;
        r4 = r3;
    L24:
        r3 = r7;
        goto L5
    L19:
        r8 = r7.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
        goto L20
    L16:
        return r3;
    L13:
        r7 = r6.getOwner();
        goto L15
    L10:
        r6 = r5.getTarget();
    L25:
        return r4;
    L26:
        return null;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        ConstraintAnchor r3 = this.mLeft;
        if (r3 == null) goto L5;
        int r4 = r3.mMargin;
    L6:
        ConstraintAnchor r5 = this.mRight;
        if (r5 != null) goto L9;
        return r4;
    L9:
        return r4 + r5.mMargin;
    L5:
        r4 = 0;
        goto L6
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public int getLeft() {
        return getX();
    }

    public int getLength(int r3) {
        if (r3 != 0) goto L6;
        return getWidth();
    L6:
        if (r3 == 1) goto L8;
        return 0;
    L8:
        return getHeight();
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public ConstraintWidget getNextChainMember(int r3) {
        if (r3 != 0) goto L10;
        ConstraintAnchor r4 = this.mRight;
        ConstraintAnchor r5 = r4.mTarget;
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r5.mTarget == r4) goto L8;
        return null;
    L8:
        return r5.mOwner;
    L10:
        if (r3 != 1) goto L20;
        ConstraintAnchor r6 = this.mBottom;
        ConstraintAnchor r7 = r6.mTarget;
        if (r7 != null) goto L14;
        return null;
    L14:
        if (r7.mTarget == r6) goto L16;
        return null;
    L16:
        return r7.mOwner;
    L20:
        return null;
    }

    public int getOptimizerWrapHeight() {
        int r3 = this.mHeight;
        if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) goto L5;
    L15:
        return r3;
    L5:
        if (this.mMatchConstraintDefaultHeight != 1) goto L7;
        r3 = Math.max(this.mMatchConstraintMinHeight, r3);
    L11:
        int r4 = this.mMatchConstraintMaxHeight;
        if (r4 <= 0) goto L15;
        if (r4 >= r3) goto L15;
        return r4;
    L7:
        r3 = this.mMatchConstraintMinHeight;
        if (r3 <= 0) goto L10;
        this.mHeight = r3;
        goto L11
    L10:
        r3 = 0;
        goto L11
    }

    public int getOptimizerWrapWidth() {
        int r3 = this.mWidth;
        int r4 = 0;
        if (this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT) goto L5;
        return r3;
    L5:
        if (this.mMatchConstraintDefaultWidth != 1) goto L7;
        r4 = Math.max(this.mMatchConstraintMinWidth, r3);
    L10:
        int r5 = this.mMatchConstraintMaxWidth;
        if (r5 <= 0) goto L14;
        if (r5 >= r4) goto L14;
        return r5;
    L14:
        return r4;
    L7:
        int r6 = this.mMatchConstraintMinWidth;
        if (r6 <= 0) goto L10;
        this.mWidth = r6;
        r4 = r6;
        goto L10
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public ConstraintWidget getPreviousChainMember(int r3) {
        if (r3 != 0) goto L10;
        ConstraintAnchor r4 = this.mLeft;
        ConstraintAnchor r5 = r4.mTarget;
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r5.mTarget == r4) goto L8;
        return null;
    L8:
        return r5.mOwner;
    L10:
        if (r3 != 1) goto L20;
        ConstraintAnchor r6 = this.mTop;
        ConstraintAnchor r7 = r6.mTarget;
        if (r7 != null) goto L14;
        return null;
    L14:
        if (r7.mTarget == r6) goto L16;
        return null;
    L16:
        return r7.mOwner;
    L20:
        return null;
    }

    int getRelativePositioning(int r3) {
        if (r3 != 0) goto L6;
        return this.mRelX;
    L6:
        if (r3 == 1) goto L8;
        return 0;
    L8:
        return this.mRelY;
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    protected int getRootX() {
        return this.mX + this.mOffsetX;
    }

    protected int getRootY() {
        return this.mY + this.mOffsetY;
    }

    public WidgetRun getRun(int r3) {
        if (r3 != 0) goto L6;
        return this.mHorizontalRun;
    L6:
        if (r3 == 1) goto L8;
        return null;
    L8:
        return this.mVerticalRun;
    }

    public void getSceneString(StringBuilder r14) {
        r14.append("  " + this.stringId + ":{\n");
        StringBuilder r3 = new StringBuilder();
        r3.append("    actualWidth:");
        r3.append(this.mWidth);
        r14.append(r3.toString());
        r14.append("\n");
        r14.append("    actualHeight:" + this.mHeight);
        r14.append("\n");
        r14.append("    actualLeft:" + this.mX);
        r14.append("\n");
        r14.append("    actualTop:" + this.mY);
        r14.append("\n");
        getSceneString(r14, "left", this.mLeft);
        getSceneString(r14, ViewHierarchyConstants.DIMENSION_TOP_KEY, this.mTop);
        getSceneString(r14, "right", this.mRight);
        getSceneString(r14, "bottom", this.mBottom);
        getSceneString(r14, "baseline", this.mBaseline);
        getSceneString(r14, "centerX", this.mCenterX);
        getSceneString(r14, "centerY", this.mCenterY);
        getSceneString(r14, "    width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mListDimensionBehaviors[0], this.mWeight[0]);
        getSceneString(r14, "    height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mListDimensionBehaviors[1], this.mWeight[1]);
        serializeDimensionRatio(r14, "    dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(r14, "    horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(r14, "    verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(r14, "    horizontalChainStyle", this.mHorizontalChainStyle, 0);
        serializeAttribute(r14, "    verticalChainStyle", this.mVerticalChainStyle, 0);
        r14.append("  }");
    }

    public int getTop() {
        return getY();
    }

    public String getType() {
        return this.mType;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (isInVerticalChain() == false) goto L26;
        ConstraintWidget r3 = this;
        ConstraintWidget r4 = null;
    L5:
        if (r4 != null) goto L25;
        if (r3 == null) goto L25;
        ConstraintAnchor r5 = r3.getAnchor(ConstraintAnchor.Type.TOP);
        if (r5 != null) goto L10;
        ConstraintAnchor r6 = null;
    L11:
        if (r6 != null) goto L13;
        ConstraintWidget r7 = null;
    L15:
        if (r7 == getParent()) goto L16;
        if (r7 != null) goto L19;
        ConstraintAnchor r8 = null;
    L20:
        if (r8 == null) goto L24;
        if (r8.getOwner() == r3) goto L24;
        r4 = r3;
    L24:
        r3 = r7;
        goto L5
    L19:
        r8 = r7.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
        goto L20
    L16:
        return r3;
    L13:
        r7 = r6.getOwner();
        goto L15
    L10:
        r6 = r5.getTarget();
    L25:
        return r4;
    L26:
        return null;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        if (this.mLeft == null) goto L5;
        int r3 = this.mTop.mMargin;
    L7:
        if (this.mRight != null) goto L9;
        return r3;
    L9:
        return r3 + this.mBottom.mMargin;
    L5:
        r3 = 0;
        goto L7
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public int getWidth() {
        if (this.mVisibility != 8) goto L7;
        return 0;
    L7:
        return this.mWidth;
    }

    public int getWrapBehaviorInParent() {
        return this.mWrapBehaviorInParent;
    }

    public int getX() {
        ConstraintWidget r3 = this.mParent;
        if (r3 == null) goto L9;
        if ((r3 instanceof ConstraintWidgetContainer) == false) goto L9;
        return ((ConstraintWidgetContainer) r3).mPaddingLeft + this.mX;
    L9:
        return this.mX;
    }

    public int getY() {
        ConstraintWidget r3 = this.mParent;
        if (r3 == null) goto L9;
        if ((r3 instanceof ConstraintWidgetContainer) == false) goto L9;
        return ((ConstraintWidgetContainer) r3).mPaddingTop + this.mY;
    L9:
        return this.mY;
    }

    public boolean hasBaseline() {
        return this.mHasBaseline;
    }

    public boolean hasDanglingDimension(int r5) {
        if (r5 != 0) goto L17;
        if (this.mLeft.mTarget == null) goto L7;
        int r6 = 1;
    L9:
        if (this.mRight.mTarget == null) goto L11;
        int r3 = 1;
    L13:
        if ((r6 + r3) >= 2) goto L15;
        return true;
    L15:
        return false;
    L11:
        r3 = 0;
        goto L13
    L7:
        r6 = 0;
        goto L9
    L17:
        if (this.mTop.mTarget == null) goto L19;
        int r7 = 1;
    L21:
        if (this.mBottom.mTarget == null) goto L23;
        int r4 = 1;
    L24:
        int r8 = r7 + r4;
        if (this.mBaseline.mTarget == null) goto L27;
        int r9 = 1;
    L29:
        if ((r8 + r9) >= 2) goto L31;
        return true;
    L31:
        return false;
    L27:
        r9 = 0;
        goto L29
    L23:
        r4 = 0;
        goto L24
    L19:
        r7 = 0;
        goto L21
    }

    public boolean hasDependencies() {
        int r3 = this.mAnchors.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (this.mAnchors.get(r4).hasDependents() == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public boolean hasDimensionOverride() {
        if (this.mWidthOverride == (-1)) goto L5;
        return true;
    L5:
        if (this.mHeightOverride != (-1)) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean hasResolvedTargets(int r5, int r6) {
        if (r5 != 0) goto L16;
        ConstraintAnchor r7 = this.mLeft.mTarget;
        if (r7 != null) goto L7;
    L27:
        return false;
    L7:
        if (r7.hasFinalValue() == false) goto L27;
        ConstraintAnchor r8 = this.mRight.mTarget;
        if (r8 == null) goto L27;
        if (r8.hasFinalValue() == false) goto L27;
        if (((this.mRight.mTarget.getFinalValue() - this.mRight.getMargin()) - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin())) < r6) goto L15;
        return true;
    L15:
        return false;
    L16:
        ConstraintAnchor r9 = this.mTop.mTarget;
        if (r9 == null) goto L27;
        if (r9.hasFinalValue() == false) goto L27;
        ConstraintAnchor r10 = this.mBottom.mTarget;
        if (r10 == null) goto L27;
        if (r10.hasFinalValue() == false) goto L27;
        if (((this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin()) - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin())) < r6) goto L27;
        return true;
    }

    public void immediateConnect(ConstraintAnchor.Type r3, ConstraintWidget r4, ConstraintAnchor.Type r5, int r6, int r7) {
        getAnchor(r3).connect(r4.getAnchor(r5), r6, r7, true);
    }

    public boolean isAnimated() {
        return this.mAnimated;
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.mHorizontalSolvingPass;
    }

    public boolean isInBarrier(int r3) {
        return this.mIsInBarrier[r3];
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor r3 = this.mLeft;
        ConstraintAnchor r4 = r3.mTarget;
        if (r4 != null) goto L5;
    L6:
        ConstraintAnchor r5 = this.mRight;
        ConstraintAnchor r6 = r5.mTarget;
        if (r6 != null) goto L9;
        return false;
    L9:
        if (r6.mTarget != r5) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r4.mTarget != r3) goto L6;
        return true;
    }

    public boolean isInPlaceholder() {
        return this.mInPlaceholder;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor r3 = this.mTop;
        ConstraintAnchor r4 = r3.mTarget;
        if (r4 != null) goto L5;
    L6:
        ConstraintAnchor r5 = this.mBottom;
        ConstraintAnchor r6 = r5.mTarget;
        if (r6 != null) goto L9;
        return false;
    L9:
        if (r6.mTarget != r5) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r4.mTarget != r3) goto L6;
        return true;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtualLayout;
    }

    public boolean isMeasureRequested() {
        if (this.mMeasureRequested == true) goto L5;
        return false;
    L5:
        if (this.mVisibility == 8) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isResolvedHorizontally() {
        if (this.mResolvedHorizontal == false) goto L5;
        return true;
    L5:
        if (this.mLeft.hasFinalValue() == true) goto L7;
        return false;
    L7:
        if (this.mRight.hasFinalValue() == true) goto L14;
        return false;
    L14:
        return true;
    }

    public boolean isResolvedVertically() {
        if (this.mResolvedVertical == false) goto L5;
        return true;
    L5:
        if (this.mTop.hasFinalValue() == true) goto L7;
        return false;
    L7:
        if (this.mBottom.hasFinalValue() == true) goto L14;
        return false;
    L14:
        return true;
    }

    public boolean isRoot() {
        if (this.mParent != null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isSpreadHeight() {
        if (this.mMatchConstraintDefaultHeight == 0) goto L5;
        return false;
    L5:
        if (this.mDimensionRatio == 0.0f) goto L7;
        return false;
    L7:
        if (this.mMatchConstraintMinHeight == 0) goto L9;
        return false;
    L9:
        if (this.mMatchConstraintMaxHeight == 0) goto L11;
        return false;
    L11:
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT) goto L18;
        return true;
    L18:
        return false;
    }

    public boolean isSpreadWidth() {
        if (this.mMatchConstraintDefaultWidth == 0) goto L5;
    L14:
        return false;
    L5:
        if (this.mDimensionRatio != 0.0f) goto L14;
        if (this.mMatchConstraintMinWidth != 0) goto L14;
        if (this.mMatchConstraintMaxWidth != 0) goto L14;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) goto L14;
        return true;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.mVerticalSolvingPass;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public void markHorizontalSolvingPassDone() {
        this.mHorizontalSolvingPass = true;
    }

    public void markVerticalSolvingPassDone() {
        this.mVerticalSolvingPass = true;
    }

    public boolean oppositeDimensionDependsOn(int r5) {
        if (r5 != 0) goto L5;
        char r3 = 1;
    L6:
        DimensionBehaviour[] r4 = this.mListDimensionBehaviors;
        DimensionBehaviour r6 = r4[r5];
        DimensionBehaviour r7 = r4[r3];
        DimensionBehaviour r8 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r6 != r8) goto L10;
        if (r7 != r8) goto L10;
        return true;
    L10:
        return false;
    L5:
        r3 = 0;
        goto L6
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] r3 = this.mListDimensionBehaviors;
        DimensionBehaviour r4 = r3[0];
        DimensionBehaviour r5 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r4 == r5) goto L5;
    L7:
        return false;
    L5:
        if (r3[1] != r5) goto L7;
        return true;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = Float.NaN;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float r3 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = r3;
        this.mVerticalBiasPercent = r3;
        DimensionBehaviour[] r4 = this.mListDimensionBehaviors;
        DimensionBehaviour r5 = DimensionBehaviour.FIXED;
        r4[0] = r5;
        r4[1] = r5;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] r6 = this.mWeight;
        r6[0] = -1.0f;
        r6[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] r7 = this.mMaxDimension;
        r7[0] = Integer.MAX_VALUE;
        r7[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] r8 = this.isTerminalWidget;
        r8[0] = true;
        r8[1] = true;
        this.mInVirtualLayout = false;
        boolean[] r9 = this.mIsInBarrier;
        r9[0] = false;
        r9[1] = false;
        this.mMeasureRequested = true;
        int[] r10 = this.mResolvedMatchConstraintDefault;
        r10[0] = 0;
        r10[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor r9) {
        if (getParent() != null) goto L5;
    L9:
        ConstraintAnchor r3 = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor r4 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor r5 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor r6 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor r7 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor r8 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor r10 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (r9 == r7) goto L12;
        if (r9 == r8) goto L28;
        if (r9 == r10) goto L37;
        if (r9 == r3) goto L55;
        if (r9 == r4) goto L55;
        if (r9 == r5) goto L50;
        if (r9 == r6) goto L50;
    L59:
        r9.reset();
        return;
    L50:
        if (r5.isConnected() == false) goto L59;
        if (r5.getTarget() != r6.getTarget()) goto L59;
        r7.reset();
    L55:
        if (r3.isConnected() == false) goto L59;
        if (r3.getTarget() != r4.getTarget()) goto L59;
        r7.reset();
        goto L59
    L37:
        if (r5.isConnected() == true) goto L39;
    L43:
        this.mVerticalBiasPercent = 0.5f;
        goto L59
    L39:
        if (r6.isConnected() == false) goto L43;
        if (r5.getTarget().getOwner() != r6.getTarget().getOwner()) goto L43;
        r5.reset();
        r6.reset();
        goto L43
    L28:
        if (r3.isConnected() == true) goto L30;
    L34:
        this.mHorizontalBiasPercent = 0.5f;
        goto L59
    L30:
        if (r4.isConnected() == false) goto L34;
        if (r3.getTarget().getOwner() != r4.getTarget().getOwner()) goto L34;
        r3.reset();
        r4.reset();
        goto L34
    L12:
        if (r3.isConnected() == false) goto L19;
        if (r4.isConnected() == false) goto L19;
        if (r3.getTarget() != r4.getTarget()) goto L19;
        r3.reset();
        r4.reset();
    L19:
        if (r5.isConnected() == true) goto L21;
    L25:
        this.mHorizontalBiasPercent = 0.5f;
        this.mVerticalBiasPercent = 0.5f;
        goto L59
    L21:
        if (r6.isConnected() == false) goto L25;
        if (r5.getTarget() != r6.getTarget()) goto L25;
        r5.reset();
        r6.reset();
        goto L25
    L5:
        if ((getParent() instanceof ConstraintWidgetContainer) == false) goto L9;
        if (((ConstraintWidgetContainer) getParent()).handlesInternalConstraints() == false) goto L9;
    }

    public void resetAnchors() {
        ConstraintWidget r3 = getParent();
        if (r3 != null) goto L5;
    L9:
        int r4 = this.mAnchors.size();
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L14;
        this.mAnchors.get(r5).reset();
        r5 = r5 + 1;
        goto L10
    L14:
        return;
    L5:
        if ((r3 instanceof ConstraintWidgetContainer) == false) goto L9;
        if (((ConstraintWidgetContainer) getParent()).handlesInternalConstraints() == false) goto L9;
    }

    public void resetFinalResolution() {
        int r3 = 0;
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        int r4 = this.mAnchors.size();
    L3:
        if (r3 >= r4) goto L5;
        this.mAnchors.get(r3).resetFinalResolution();
        r3 = r3 + 1;
        goto L3
    }

    public void resetSolverVariables(Cache r3) {
        this.mLeft.resetSolverVariable(r3);
        this.mTop.resetSolverVariable(r3);
        this.mRight.resetSolverVariable(r3);
        this.mBottom.resetSolverVariable(r3);
        this.mBaseline.resetSolverVariable(r3);
        this.mCenter.resetSolverVariable(r3);
        this.mCenterX.resetSolverVariable(r3);
        this.mCenterY.resetSolverVariable(r3);
    }

    public void resetSolvingPassFlag() {
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
    }

    public StringBuilder serialize(StringBuilder r12) {
        r12.append("{\n");
        serializeAnchor(r12, "left", this.mLeft);
        serializeAnchor(r12, ViewHierarchyConstants.DIMENSION_TOP_KEY, this.mTop);
        serializeAnchor(r12, "right", this.mRight);
        serializeAnchor(r12, "bottom", this.mBottom);
        serializeAnchor(r12, "baseline", this.mBaseline);
        serializeAnchor(r12, "centerX", this.mCenterX);
        serializeAnchor(r12, "centerY", this.mCenterY);
        serializeCircle(r12, this.mCenter, this.mCircleConstraintAngle);
        serializeSize(r12, "width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        serializeSize(r12, "height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(r12, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(r12, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(r12, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        r12.append("}\n");
        return r12;
    }

    public void setAnimated(boolean r3) {
        this.mAnimated = r3;
    }

    public void setBaselineDistance(int r3) {
        this.mBaselineDistance = r3;
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        this.mHasBaseline = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public void setCompanionWidget(Object r3) {
        this.mCompanionWidget = r3;
    }

    public void setContainerItemSkip(int r3) {
        if (r3 < 0) goto L5;
        this.mContainerItemSkip = r3;
        return;
    L5:
        this.mContainerItemSkip = 0;
    }

    public void setDebugName(String r3) {
        this.mDebugName = r3;
    }

    public void setDebugSolverName(LinearSystem r7, String r8) {
        this.mDebugName = r8;
        SolverVariable r3 = r7.createObjectVariable(this.mLeft);
        SolverVariable r4 = r7.createObjectVariable(this.mTop);
        SolverVariable r5 = r7.createObjectVariable(this.mRight);
        SolverVariable r6 = r7.createObjectVariable(this.mBottom);
        r3.setName(r8 + ".left");
        r4.setName(r8 + ".top");
        r5.setName(r8 + ".right");
        r6.setName(r8 + ".bottom");
        r7.createObjectVariable(this.mBaseline).setName(r8 + ".baseline");
    }

    public void setDimension(int r3, int r4) {
        this.mWidth = r3;
        int r5 = this.mMinWidth;
        if (r3 >= r5) goto L5;
        this.mWidth = r5;
    L5:
        this.mHeight = r4;
        int r6 = this.mMinHeight;
        if (r4 >= r6) goto L9;
        this.mHeight = r6;
        return;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String r9) {
        int r3 = 0;
        if (r9 != null) goto L5;
    L44:
        this.mDimensionRatio = 0.0f;
        return;
    L5:
        if (r9.length() == 0) goto L44;
        int r4 = r9.length();
        int r5 = r9.indexOf(44);
        int r6 = 0;
        int r7 = -1;
        if (r5 > 0) goto L10;
    L19:
        int r8 = r9.indexOf(58);
        if (r8 >= 0) goto L22;
    L35:
        String r10 = r9.substring(r6);
        if (r10.length() <= 0) goto L39;
        float r11 = Float.parseFloat(r10);     // Catch: NumberFormatException -> L46
    L40:
        r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1));
        if (r3 <= 0) goto L49;
        this.mDimensionRatio = r11;
        this.mDimensionRatioSide = r7;
        return;
    L49:
        return;
    L22:
        if (r8 >= (r4 - 1)) goto L35;
        String r12 = r9.substring(r6, r8);
        String r13 = r9.substring(r8 + 1);
        if (r12.length() <= 0) goto L39;
        if (r13.length() <= 0) goto L39;
        float r14 = Float.parseFloat(r12);     // Catch: NumberFormatException -> L46
        float r15 = Float.parseFloat(r13);     // Catch: NumberFormatException -> L46
        if (r14 <= 0.0f) goto L39;
        if (r15 <= 0.0f) goto L39;
        if (r7 != 1) goto L33;
        r11 = Math.abs(r15 / r14);     // Catch: NumberFormatException -> L46
        goto L40
    L33:
        r11 = Math.abs(r14 / r15);     // Catch: NumberFormatException -> L46
    L39:
        r11 = r3;
        goto L40
    L10:
        if (r5 >= (r4 - 1)) goto L19;
        String r16 = r9.substring(0, r5);
        if (r16.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST) == false) goto L15;
    L18:
        r7 = r6;
        r6 = r5 + 1;
        goto L19
    L15:
        if (r16.equalsIgnoreCase("H") == false) goto L17;
        r6 = 1;
        goto L18
    L17:
        r6 = -1;
        goto L18
    }

    public void setFinalBaseline(int r4) {
        if (this.mHasBaseline == true) goto L5;
        return;
    L5:
        int r3 = r4 - this.mBaselineDistance;
        int r5 = this.mHeight + r3;
        this.mY = r3;
        this.mTop.setFinalValue(r3);
        this.mBottom.setFinalValue(r5);
        this.mBaseline.setFinalValue(r4);
        this.mResolvedVertical = true;
    }

    public void setFinalFrame(int r3, int r4, int r5, int r6, int r7, int r8) {
        setFrame(r3, r4, r5, r6);
        setBaselineDistance(r7);
        if (r8 != 0) goto L6;
        this.mResolvedHorizontal = true;
        this.mResolvedVertical = false;
        return;
    L6:
        if (r8 != 1) goto L10;
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = true;
        return;
    L10:
        if (r8 != 2) goto L13;
        this.mResolvedHorizontal = true;
        this.mResolvedVertical = true;
        return;
    L13:
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
    }

    public void setFinalHorizontal(int r3, int r4) {
        if (this.mResolvedHorizontal == false) goto L5;
        return;
    L5:
        this.mLeft.setFinalValue(r3);
        this.mRight.setFinalValue(r4);
        this.mX = r3;
        this.mWidth = r4 - r3;
        this.mResolvedHorizontal = true;
    }

    public void setFinalLeft(int r3) {
        this.mLeft.setFinalValue(r3);
        this.mX = r3;
    }

    public void setFinalTop(int r3) {
        this.mTop.setFinalValue(r3);
        this.mY = r3;
    }

    public void setFinalVertical(int r3, int r4) {
        if (this.mResolvedVertical == false) goto L5;
        return;
    L5:
        this.mTop.setFinalValue(r3);
        this.mBottom.setFinalValue(r4);
        this.mY = r3;
        this.mHeight = r4 - r3;
        if (this.mHasBaseline == false) goto L8;
        this.mBaseline.setFinalValue(r3 + this.mBaselineDistance);
    L8:
        this.mResolvedVertical = true;
    }

    public void setFrame(int r3, int r4, int r5, int r6) {
        int r7 = r5 - r3;
        int r8 = r6 - r4;
        this.mX = r3;
        this.mY = r4;
        if (this.mVisibility != 8) goto L6;
        this.mWidth = 0;
        this.mHeight = 0;
        return;
    L6:
        DimensionBehaviour[] r9 = this.mListDimensionBehaviors;
        DimensionBehaviour r10 = r9[0];
        DimensionBehaviour r11 = DimensionBehaviour.FIXED;
        if (r10 != r11) goto L12;
        int r12 = this.mWidth;
        if (r7 >= r12) goto L12;
        r7 = r12;
    L12:
        if (r9[1] != r11) goto L16;
        int r13 = this.mHeight;
        if (r8 >= r13) goto L16;
        r8 = r13;
    L16:
        this.mWidth = r7;
        this.mHeight = r8;
        int r14 = this.mMinHeight;
        if (r8 >= r14) goto L19;
        this.mHeight = r14;
    L19:
        int r15 = this.mMinWidth;
        if (r7 >= r15) goto L22;
        this.mWidth = r15;
    L22:
        int r16 = this.mMatchConstraintMaxWidth;
        if (r16 > 0) goto L25;
    L27:
        int r17 = this.mMatchConstraintMaxHeight;
        if (r17 > 0) goto L30;
    L32:
        int r18 = this.mWidth;
        if (r7 == r18) goto L35;
        this.mWidthOverride = r18;
    L35:
        int r19 = this.mHeight;
        if (r8 == r19) goto L39;
        this.mHeightOverride = r19;
        return;
    L39:
        return;
    L30:
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT) goto L32;
        this.mHeight = Math.min(this.mHeight, r17);
        goto L32
    L25:
        if (r10 != DimensionBehaviour.MATCH_CONSTRAINT) goto L27;
        this.mWidth = Math.min(this.mWidth, r16);
        goto L27
    }

    public void setGoneMargin(ConstraintAnchor.Type r3, int r4) {
        int r5 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[r3.ordinal()];
        if (r5 != 1) goto L5;
        this.mLeft.mGoneMargin = r4;
        return;
    L5:
        if (r5 != 2) goto L7;
        this.mTop.mGoneMargin = r4;
        return;
    L7:
        if (r5 != 3) goto L9;
        this.mRight.mGoneMargin = r4;
        return;
    L9:
        if (r5 != 4) goto L11;
        this.mBottom.mGoneMargin = r4;
        return;
    L11:
        if (r5 == 5) goto L13;
        return;
    L13:
        this.mBaseline.mGoneMargin = r4;
    }

    public void setHasBaseline(boolean r3) {
        this.mHasBaseline = r3;
    }

    public void setHeight(int r3) {
        this.mHeight = r3;
        int r4 = this.mMinHeight;
        if (r3 >= r4) goto L6;
        this.mHeight = r4;
        return;
    }

    public void setHeightWrapContent(boolean r3) {
        this.mIsHeightWrapContent = r3;
    }

    public void setHorizontalBiasPercent(float r3) {
        this.mHorizontalBiasPercent = r3;
    }

    public void setHorizontalChainStyle(int r3) {
        this.mHorizontalChainStyle = r3;
    }

    public void setHorizontalDimension(int r3, int r4) {
        this.mX = r3;
        int r5 = r4 - r3;
        this.mWidth = r5;
        int r6 = this.mMinWidth;
        if (r5 >= r6) goto L6;
        this.mWidth = r6;
        return;
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour r3) {
        this.mListDimensionBehaviors[0] = r3;
    }

    public void setHorizontalMatchStyle(int r3, int r4, int r5, float r6) {
        this.mMatchConstraintDefaultWidth = r3;
        this.mMatchConstraintMinWidth = r4;
        if (r5 != Integer.MAX_VALUE) goto L5;
        r5 = 0;
    L5:
        this.mMatchConstraintMaxWidth = r5;
        this.mMatchConstraintPercentWidth = r6;
        if (r6 > 0.0f) goto L8;
        return;
    L8:
        if (r6 >= 1.0f) goto L13;
        if (r3 != 0) goto L14;
        this.mMatchConstraintDefaultWidth = 2;
        return;
    L14:
        return;
    }

    public void setHorizontalWeight(float r3) {
        this.mWeight[0] = r3;
    }

    protected void setInBarrier(int r3, boolean r4) {
        this.mIsInBarrier[r3] = r4;
    }

    public void setInPlaceholder(boolean r3) {
        this.mInPlaceholder = r3;
    }

    public void setInVirtualLayout(boolean r3) {
        this.mInVirtualLayout = r3;
    }

    public void setLastMeasureSpec(int r3, int r4) {
        this.mLastHorizontalMeasureSpec = r3;
        this.mLastVerticalMeasureSpec = r4;
        setMeasureRequested(false);
    }

    public void setLength(int r3, int r4) {
        if (r4 != 0) goto L6;
        setWidth(r3);
        return;
    L6:
        if (r4 != 1) goto L9;
        setHeight(r3);
        return;
    }

    public void setMaxHeight(int r3) {
        this.mMaxDimension[1] = r3;
    }

    public void setMaxWidth(int r3) {
        this.mMaxDimension[0] = r3;
    }

    public void setMeasureRequested(boolean r3) {
        this.mMeasureRequested = r3;
    }

    public void setMinHeight(int r3) {
        if (r3 >= 0) goto L5;
        this.mMinHeight = 0;
        return;
    L5:
        this.mMinHeight = r3;
    }

    public void setMinWidth(int r3) {
        if (r3 >= 0) goto L5;
        this.mMinWidth = 0;
        return;
    L5:
        this.mMinWidth = r3;
    }

    public void setOffset(int r3, int r4) {
        this.mOffsetX = r3;
        this.mOffsetY = r4;
    }

    public void setOrigin(int r3, int r4) {
        this.mX = r3;
        this.mY = r4;
    }

    public void setParent(ConstraintWidget r3) {
        this.mParent = r3;
    }

    void setRelativePositioning(int r3, int r4) {
        if (r4 != 0) goto L6;
        this.mRelX = r3;
        return;
    L6:
        if (r4 != 1) goto L9;
        this.mRelY = r3;
        return;
    }

    public void setType(String r3) {
        this.mType = r3;
    }

    public void setVerticalBiasPercent(float r3) {
        this.mVerticalBiasPercent = r3;
    }

    public void setVerticalChainStyle(int r3) {
        this.mVerticalChainStyle = r3;
    }

    public void setVerticalDimension(int r3, int r4) {
        this.mY = r3;
        int r5 = r4 - r3;
        this.mHeight = r5;
        int r6 = this.mMinHeight;
        if (r5 >= r6) goto L6;
        this.mHeight = r6;
        return;
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour r3) {
        this.mListDimensionBehaviors[1] = r3;
    }

    public void setVerticalMatchStyle(int r3, int r4, int r5, float r6) {
        this.mMatchConstraintDefaultHeight = r3;
        this.mMatchConstraintMinHeight = r4;
        if (r5 != Integer.MAX_VALUE) goto L5;
        r5 = 0;
    L5:
        this.mMatchConstraintMaxHeight = r5;
        this.mMatchConstraintPercentHeight = r6;
        if (r6 > 0.0f) goto L8;
        return;
    L8:
        if (r6 >= 1.0f) goto L13;
        if (r3 != 0) goto L14;
        this.mMatchConstraintDefaultHeight = 2;
        return;
    L14:
        return;
    }

    public void setVerticalWeight(float r3) {
        this.mWeight[1] = r3;
    }

    public void setVisibility(int r3) {
        this.mVisibility = r3;
    }

    public void setWidth(int r3) {
        this.mWidth = r3;
        int r4 = this.mMinWidth;
        if (r3 >= r4) goto L6;
        this.mWidth = r4;
        return;
    }

    public void setWidthWrapContent(boolean r3) {
        this.mIsWidthWrapContent = r3;
    }

    public void setWrapBehaviorInParent(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 > 3) goto L8;
        this.mWrapBehaviorInParent = r3;
        return;
    }

    public void setX(int r3) {
        this.mX = r3;
    }

    public void setY(int r3) {
        this.mY = r3;
    }

    public void setupDimensionRatio(boolean r4, boolean r5, boolean r6, boolean r7) {
        if (this.mResolvedDimensionRatioSide != (-1)) goto L13;
        if (r6 == false) goto L7;
        if (r7 == true) goto L7;
        this.mResolvedDimensionRatioSide = 0;
    L7:
        if (r6 == true) goto L13;
        if (r7 == false) goto L13;
        this.mResolvedDimensionRatioSide = 1;
        if (this.mDimensionRatioSide != (-1)) goto L13;
        this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
    L13:
        if (this.mResolvedDimensionRatioSide != 0) goto L20;
        if (this.mTop.isConnected() == true) goto L17;
    L18:
        this.mResolvedDimensionRatioSide = 1;
    L27:
        if (this.mResolvedDimensionRatioSide != (-1)) goto L47;
        if (this.mTop.isConnected() == false) goto L37;
        if (this.mBottom.isConnected() == false) goto L37;
        if (this.mLeft.isConnected() == false) goto L37;
        if (this.mRight.isConnected() == true) goto L47;
    L37:
        if (this.mTop.isConnected() == false) goto L42;
        if (this.mBottom.isConnected() == false) goto L42;
        this.mResolvedDimensionRatioSide = 0;
    L42:
        if (this.mLeft.isConnected() == false) goto L47;
        if (this.mRight.isConnected() == false) goto L47;
        this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
        this.mResolvedDimensionRatioSide = 1;
    L47:
        if (this.mResolvedDimensionRatioSide != (-1)) goto L59;
        int r8 = this.mMatchConstraintMinWidth;
        if (r8 > 0) goto L51;
    L54:
        if (r8 == 0) goto L56;
        return;
    L56:
        if (this.mMatchConstraintMinHeight <= 0) goto L61;
        this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
        this.mResolvedDimensionRatioSide = 1;
        return;
    L61:
        return;
    L51:
        if (this.mMatchConstraintMinHeight != 0) goto L54;
        this.mResolvedDimensionRatioSide = 0;
        return;
    L59:
        return;
    L17:
        if (this.mBottom.isConnected() == false) goto L18;
    L20:
        if (this.mResolvedDimensionRatioSide != 1) goto L27;
        if (this.mLeft.isConnected() == true) goto L24;
    L25:
        this.mResolvedDimensionRatioSide = 0;
        goto L27
    L24:
        if (this.mRight.isConnected() == true) goto L27;
        goto L25
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        String r4 = "";
        if (this.mType == null) goto L5;
        String r5 = "type: " + this.mType + " ";
    L6:
        r3.append(r5);
        if (this.mDebugName == null) goto L9;
        r4 = "id: " + this.mDebugName + " ";
    L9:
        r3.append(r4);
        r3.append("(");
        r3.append(this.mX);
        r3.append(", ");
        r3.append(this.mY);
        r3.append(") - (");
        r3.append(this.mWidth);
        r3.append(" x ");
        r3.append(this.mHeight);
        r3.append(")");
        return r3.toString();
    L5:
        r5 = "";
        goto L6
    }

    public void updateFromRuns(boolean r8, boolean r9) {
        boolean r10 = r8 & this.mHorizontalRun.isResolved();
        boolean r11 = r9 & this.mVerticalRun.isResolved();
        HorizontalWidgetRun r3 = this.mHorizontalRun;
        int r4 = r3.start.value;
        VerticalWidgetRun r5 = this.mVerticalRun;
        int r6 = r5.start.value;
        int r7 = r3.end.value;
        int r12 = r5.end.value;
        int r13 = r12 - r6;
        if ((r7 - r4) < 0) goto L15;
        if (r13 < 0) goto L15;
        if (r4 == Integer.MIN_VALUE) goto L15;
        if (r4 == Integer.MAX_VALUE) goto L15;
        if (r6 == Integer.MIN_VALUE) goto L15;
        if (r6 == Integer.MAX_VALUE) goto L15;
        if (r7 == Integer.MIN_VALUE) goto L15;
        if (r7 == Integer.MAX_VALUE) goto L15;
        if (r12 == Integer.MIN_VALUE) goto L15;
        if (r12 == Integer.MAX_VALUE) goto L15;
    L16:
        int r14 = r7 - r4;
        int r15 = r12 - r6;
        if (r10 == false) goto L19;
        this.mX = r4;
    L19:
        if (r11 == false) goto L22;
        this.mY = r6;
    L22:
        if (this.mVisibility != 8) goto L25;
        this.mWidth = 0;
        this.mHeight = 0;
        return;
    L25:
        if (r10 == true) goto L27;
    L34:
        if (r11 == true) goto L36;
        return;
    L36:
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.FIXED) goto L40;
        int r16 = this.mHeight;
        if (r15 >= r16) goto L40;
        r15 = r16;
    L40:
        this.mHeight = r15;
        int r17 = this.mMinHeight;
        if (r15 >= r17) goto L45;
        this.mHeight = r17;
        return;
    L45:
        return;
    L27:
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.FIXED) goto L31;
        int r18 = this.mWidth;
        if (r14 >= r18) goto L31;
        r14 = r18;
    L31:
        this.mWidth = r14;
        int r19 = this.mMinWidth;
        if (r14 >= r19) goto L34;
        this.mWidth = r19;
    L15:
        r7 = 0;
        r4 = 0;
        r12 = 0;
        r6 = 0;
        goto L16
    }

    public void updateFromSolver(LinearSystem r7, boolean r8) {
        int r3 = r7.getObjectVariableValue(this.mLeft);
        int r4 = r7.getObjectVariableValue(this.mTop);
        int r5 = r7.getObjectVariableValue(this.mRight);
        int r9 = r7.getObjectVariableValue(this.mBottom);
        if (r8 == false) goto L11;
        HorizontalWidgetRun r6 = this.mHorizontalRun;
        if (r6 == null) goto L11;
        DependencyNode r10 = r6.start;
        if (r10.resolved == false) goto L11;
        DependencyNode r11 = r6.end;
        if (r11.resolved == false) goto L11;
        r3 = r10.value;
        r5 = r11.value;
    L11:
        if (r8 == false) goto L19;
        VerticalWidgetRun r12 = this.mVerticalRun;
        if (r12 == null) goto L19;
        DependencyNode r13 = r12.start;
        if (r13.resolved == false) goto L19;
        DependencyNode r14 = r12.end;
        if (r14.resolved == false) goto L19;
        r4 = r13.value;
        r9 = r14.value;
    L19:
        int r15 = r9 - r4;
        if ((r5 - r3) < 0) goto L32;
        if (r15 < 0) goto L32;
        if (r3 == Integer.MIN_VALUE) goto L32;
        if (r3 == Integer.MAX_VALUE) goto L32;
        if (r4 == Integer.MIN_VALUE) goto L32;
        if (r4 == Integer.MAX_VALUE) goto L32;
        if (r5 == Integer.MIN_VALUE) goto L32;
        if (r5 == Integer.MAX_VALUE) goto L32;
        if (r9 == Integer.MIN_VALUE) goto L32;
        if (r9 == Integer.MAX_VALUE) goto L32;
    L33:
        setFrame(r3, r4, r5, r9);
        return;
    L32:
        r3 = 0;
        r9 = 0;
        r4 = 0;
        r5 = 0;
        goto L33
    }

    public void connect(ConstraintAnchor.Type r3, ConstraintWidget r4, ConstraintAnchor.Type r5) {
        connect(r3, r4, r5, 0);
    }

    public void connect(ConstraintAnchor.Type r9, ConstraintWidget r10, ConstraintAnchor.Type r11, int r12) {
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.CENTER;
        if (r9 != r3) goto L45;
        if (r11 != r3) goto L32;
        ConstraintAnchor.Type r13 = ConstraintAnchor.Type.LEFT;
        ConstraintAnchor r14 = getAnchor(r13);
        ConstraintAnchor.Type r15 = ConstraintAnchor.Type.RIGHT;
        ConstraintAnchor r4 = getAnchor(r15);
        ConstraintAnchor.Type r5 = ConstraintAnchor.Type.TOP;
        ConstraintAnchor r6 = getAnchor(r5);
        ConstraintAnchor.Type r7 = ConstraintAnchor.Type.BOTTOM;
        ConstraintAnchor r8 = getAnchor(r7);
        boolean r16 = true;
        if (r14 != null) goto L8;
    L9:
        if (r4 != null) goto L11;
    L13:
        connect(r13, r10, r13, 0);
        connect(r15, r10, r15, 0);
        boolean r17 = true;
    L14:
        if (r6 != null) goto L16;
    L17:
        if (r8 != null) goto L19;
    L21:
        connect(r5, r10, r5, 0);
        connect(r7, r10, r7, 0);
    L22:
        if (r17 == false) goto L26;
        if (r16 == false) goto L26;
        getAnchor(r3).connect(r10.getAnchor(r3), 0);
        return;
    L26:
        if (r17 == false) goto L29;
        ConstraintAnchor.Type r18 = ConstraintAnchor.Type.CENTER_X;
        getAnchor(r18).connect(r10.getAnchor(r18), 0);
        return;
    L29:
        if (r16 == false) goto L104;
        ConstraintAnchor.Type r19 = ConstraintAnchor.Type.CENTER_Y;
        getAnchor(r19).connect(r10.getAnchor(r19), 0);
        return;
    L104:
        return;
    L19:
        if (r8.isConnected() == false) goto L21;
    L20:
        r16 = false;
        goto L22
    L16:
        if (r6.isConnected() == true) goto L20;
    L11:
        if (r4.isConnected() == false) goto L13;
    L12:
        r17 = false;
        goto L14
    L8:
        if (r14.isConnected() == true) goto L12;
    L32:
        ConstraintAnchor.Type r20 = ConstraintAnchor.Type.LEFT;
        if (r11 != r20) goto L35;
    L43:
        connect(r20, r10, r11, 0);
        connect(ConstraintAnchor.Type.RIGHT, r10, r11, 0);
        getAnchor(r3).connect(r10.getAnchor(r11), 0);
        return;
    L35:
        if (r11 == ConstraintAnchor.Type.RIGHT) goto L43;
        ConstraintAnchor.Type r21 = ConstraintAnchor.Type.TOP;
        if (r11 != r21) goto L40;
    L41:
        connect(r21, r10, r11, 0);
        connect(ConstraintAnchor.Type.BOTTOM, r10, r11, 0);
        getAnchor(r3).connect(r10.getAnchor(r11), 0);
        return;
    L40:
        if (r11 == ConstraintAnchor.Type.BOTTOM) goto L41;
        return;
    L45:
        ConstraintAnchor.Type r22 = ConstraintAnchor.Type.CENTER_X;
        if (r9 != r22) goto L53;
        ConstraintAnchor.Type r23 = ConstraintAnchor.Type.LEFT;
        if (r11 != r23) goto L50;
    L51:
        ConstraintAnchor r24 = getAnchor(r23);
        ConstraintAnchor r110 = r10.getAnchor(r11);
        ConstraintAnchor r111 = getAnchor(ConstraintAnchor.Type.RIGHT);
        r24.connect(r110, 0);
        r111.connect(r110, 0);
        getAnchor(r22).connect(r110, 0);
        return;
    L50:
        if (r11 == ConstraintAnchor.Type.RIGHT) goto L51;
    L53:
        ConstraintAnchor.Type r25 = ConstraintAnchor.Type.CENTER_Y;
        if (r9 != r25) goto L61;
        ConstraintAnchor.Type r26 = ConstraintAnchor.Type.TOP;
        if (r11 != r26) goto L58;
    L59:
        ConstraintAnchor r27 = r10.getAnchor(r11);
        getAnchor(r26).connect(r27, 0);
        getAnchor(ConstraintAnchor.Type.BOTTOM).connect(r27, 0);
        getAnchor(r25).connect(r27, 0);
        return;
    L58:
        if (r11 == ConstraintAnchor.Type.BOTTOM) goto L59;
    L61:
        if (r9 != r22) goto L65;
        if (r11 != r22) goto L65;
        ConstraintAnchor.Type r28 = ConstraintAnchor.Type.LEFT;
        getAnchor(r28).connect(r10.getAnchor(r28), 0);
        ConstraintAnchor.Type r29 = ConstraintAnchor.Type.RIGHT;
        getAnchor(r29).connect(r10.getAnchor(r29), 0);
        getAnchor(r22).connect(r10.getAnchor(r11), 0);
        return;
    L65:
        if (r9 != r25) goto L69;
        if (r11 != r25) goto L69;
        ConstraintAnchor.Type r30 = ConstraintAnchor.Type.TOP;
        getAnchor(r30).connect(r10.getAnchor(r30), 0);
        ConstraintAnchor.Type r31 = ConstraintAnchor.Type.BOTTOM;
        getAnchor(r31).connect(r10.getAnchor(r31), 0);
        getAnchor(r25).connect(r10.getAnchor(r11), 0);
        return;
    L69:
        ConstraintAnchor r32 = getAnchor(r9);
        ConstraintAnchor r112 = r10.getAnchor(r11);
        if (r32.isValidConnection(r112) == false) goto L106;
        ConstraintAnchor.Type r113 = ConstraintAnchor.Type.BASELINE;
        if (r9 != r113) goto L79;
        ConstraintAnchor r33 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor r114 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        if (r33 == null) goto L76;
        r33.reset();
    L76:
        if (r114 == null) goto L102;
        r114.reset();
    L102:
        r32.connect(r112, r12);
        return;
    L79:
        if (r9 != ConstraintAnchor.Type.TOP) goto L81;
    L93:
        ConstraintAnchor r115 = getAnchor(r113);
        if (r115 == null) goto L96;
        r115.reset();
    L96:
        ConstraintAnchor r116 = getAnchor(r3);
        if (r116.getTarget() == r112) goto L99;
        r116.reset();
    L99:
        ConstraintAnchor r34 = getAnchor(r9).getOpposite();
        ConstraintAnchor r117 = getAnchor(r25);
        if (r117.isConnected() == false) goto L102;
        r34.reset();
        r117.reset();
        goto L102
    L81:
        if (r9 == ConstraintAnchor.Type.BOTTOM) goto L93;
        if (r9 != ConstraintAnchor.Type.LEFT) goto L86;
    L87:
        ConstraintAnchor r118 = getAnchor(r3);
        if (r118.getTarget() == r112) goto L90;
        r118.reset();
    L90:
        ConstraintAnchor r35 = getAnchor(r9).getOpposite();
        ConstraintAnchor r119 = getAnchor(r22);
        if (r119.isConnected() == false) goto L102;
        r35.reset();
        r119.reset();
        goto L102
    L86:
        if (r9 != ConstraintAnchor.Type.RIGHT) goto L102;
    }

    private void serializeAttribute(StringBuilder r3, String r4, int r5, int r6) {
        if (r5 != r6) goto L4;
        return;
    L4:
        r3.append(r4);
        r3.append(" :   ");
        r3.append(r5);
        r3.append(",\n");
    }

    private void serializeAttribute(StringBuilder r3, String r4, String r5, String r6) {
        if (r6.equals(r5) == false) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(" :   ");
        r3.append(r5);
        r3.append(",\n");
    }

    public void setDimensionRatio(float r3, int r4) {
        this.mDimensionRatio = r3;
        this.mDimensionRatioSide = r4;
    }

    public void setFrame(int r3, int r4, int r5) {
        if (r5 != 0) goto L6;
        setHorizontalDimension(r3, r4);
        return;
    L6:
        if (r5 != 1) goto L9;
        setVerticalDimension(r3, r4);
        return;
    }

    private void getSceneString(StringBuilder r3, String r4, int r5, int r6, int r7, int r8, int r9, int r10, float r11, DimensionBehaviour r12, float r13) {
        r3.append(r4);
        r3.append(" :  {\n");
        serializeAttribute(r3, "      behavior", r12.toString(), DimensionBehaviour.FIXED.toString());
        serializeAttribute(r3, "      size", r5, 0);
        serializeAttribute(r3, "      min", r6, 0);
        serializeAttribute(r3, "      max", r7, Integer.MAX_VALUE);
        serializeAttribute(r3, "      matchMin", r9, 0);
        serializeAttribute(r3, "      matchDef", r10, 0);
        serializeAttribute(r3, "      matchPercent", r11, 1.0f);
        r3.append("    },\n");
    }

    private void getSceneString(StringBuilder r3, String r4, ConstraintAnchor r5) {
        if (r5.mTarget != null) goto L5;
        return;
    L5:
        r3.append("    ");
        r3.append(r4);
        r3.append(" : [ '");
        r3.append(r5.mTarget);
        r3.append("'");
        if (r5.mGoneMargin == Integer.MIN_VALUE) goto L8;
    L9:
        r3.append(",");
        r3.append(r5.mMargin);
        if (r5.mGoneMargin == Integer.MIN_VALUE) goto L12;
        r3.append(",");
        r3.append(r5.mGoneMargin);
        r3.append(",");
    L12:
        r3.append(" ] ,\n");
        return;
    L8:
        if (r5.mMargin == 0) goto L12;
        goto L9
    }

    public ConstraintWidget(String r13) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor r11 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = r11;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, r11};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour r4 = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{r4, r4};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float r5 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = r5;
        this.mVerticalBiasPercent = r5;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(r13);
    }

    public ConstraintWidget(int r13, int r14, int r15, int r16) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor r11 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = r11;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, r11};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour r4 = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{r4, r4};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float r5 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = r5;
        this.mVerticalBiasPercent = r5;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.mX = r13;
        this.mY = r14;
        this.mWidth = r15;
        this.mHeight = r16;
        addAnchors();
    }

    public ConstraintWidget(String r3, int r4, int r5, int r6, int r7) {
        this(r4, r5, r6, r7);
        setDebugName(r3);
    }

    public ConstraintWidget(int r3, int r4) {
        this(0, 0, r3, r4);
    }

    public ConstraintWidget(String r3, int r4, int r5) {
        this(r4, r5);
        setDebugName(r3);
    }
}
