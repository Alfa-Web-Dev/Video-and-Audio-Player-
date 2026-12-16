package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.Direct;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {
    private static final boolean DEBUG = false;
    static final boolean DEBUG_GRAPH = false;
    private static final boolean DEBUG_LAYOUT = false;
    private static final int MAX_ITERATIONS = 8;
    static int sMyCounter;
    BasicMeasure mBasicMeasureSolver;
    int mDebugSolverPassCount;
    public DependencyGraph mDependencyGraph;
    public boolean mGroupsWrapOptimized;
    private boolean mHeightMeasuredTooSmall;
    ChainHead[] mHorizontalChainsArray;
    public int mHorizontalChainsSize;
    private WeakReference<ConstraintAnchor> mHorizontalWrapMax;
    private WeakReference<ConstraintAnchor> mHorizontalWrapMin;
    public boolean mHorizontalWrapOptimized;
    private boolean mIsRtl;
    public BasicMeasure.Measure mMeasure;
    protected BasicMeasure.Measurer mMeasurer;
    public Metrics mMetrics;
    private int mOptimizationLevel;
    int mPaddingBottom;
    int mPaddingLeft;
    int mPaddingRight;
    int mPaddingTop;
    private int mPass;
    public boolean mSkipSolver;
    protected LinearSystem mSystem;
    ChainHead[] mVerticalChainsArray;
    public int mVerticalChainsSize;
    private WeakReference<ConstraintAnchor> mVerticalWrapMax;
    private WeakReference<ConstraintAnchor> mVerticalWrapMin;
    public boolean mVerticalWrapOptimized;
    HashSet<ConstraintWidget> mWidgetsToAdd;
    private boolean mWidthMeasuredTooSmall;
    public int mWrapFixedHeight;
    public int mWrapFixedWidth;

    static {
    }

    public ConstraintWidgetContainer() {
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 257;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
        this.mVerticalWrapMin = null;
        this.mHorizontalWrapMin = null;
        this.mVerticalWrapMax = null;
        this.mHorizontalWrapMax = null;
        this.mWidgetsToAdd = new HashSet();
        this.mMeasure = new BasicMeasure.Measure();
    }

    private void addHorizontalChain(ConstraintWidget r6) {
        int r3 = this.mHorizontalChainsSize + 1;
        ChainHead[] r4 = this.mHorizontalChainsArray;
        if (r3 < r4.length) goto L5;
        this.mHorizontalChainsArray = (ChainHead[]) Arrays.copyOf(r4, r4.length * 2);
    L5:
        this.mHorizontalChainsArray[this.mHorizontalChainsSize] = new ChainHead(r6, 0, isRtl());
        this.mHorizontalChainsSize++;
    }

    private void addMaxWrap(ConstraintAnchor r4, SolverVariable r5) {
        SolverVariable r6 = this.mSystem.createObjectVariable(r4);
        this.mSystem.addGreaterThan(r5, r6, 0, 5);
    }

    private void addMinWrap(ConstraintAnchor r4, SolverVariable r5) {
        SolverVariable r6 = this.mSystem.createObjectVariable(r4);
        this.mSystem.addGreaterThan(r6, r5, 0, 5);
    }

    private void addVerticalChain(ConstraintWidget r6) {
        int r3 = this.mVerticalChainsSize + 1;
        ChainHead[] r4 = this.mVerticalChainsArray;
        if (r3 < r4.length) goto L5;
        this.mVerticalChainsArray = (ChainHead[]) Arrays.copyOf(r4, r4.length * 2);
    L5:
        this.mVerticalChainsArray[this.mVerticalChainsSize] = new ChainHead(r6, 1, isRtl());
        this.mVerticalChainsSize++;
    }

    private void resetChains() {
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
    }

    void addChain(ConstraintWidget r3, int r4) {
        if (r4 != 0) goto L6;
        addHorizontalChain(r3);
        return;
    L6:
        if (r4 != 1) goto L9;
        addVerticalChain(r3);
        return;
    }

    public boolean addChildrenToSolver(LinearSystem r13) {
        boolean r3 = optimizeFor(64);
        addToSolver(r13, r3);
        int r4 = this.mChildren.size();
        int r5 = 0;
        boolean r6 = false;
    L4:
        if (r5 >= r4) goto L9;
        ConstraintWidget r7 = this.mChildren.get(r5);
        r7.setInBarrier(0, false);
        r7.setInBarrier(1, false);
        if ((r7 instanceof Barrier) == false) goto L8;
        r6 = true;
    L8:
        r5 = r5 + 1;
        goto L4
    L9:
        if (r6 == false) goto L16;
        int r8 = 0;
    L11:
        if (r8 >= r4) goto L16;
        ConstraintWidget r9 = this.mChildren.get(r8);
        if ((r9 instanceof Barrier) == false) goto L15;
        ((Barrier) r9).markWidgets();
    L15:
        r8 = r8 + 1;
    L16:
        this.mWidgetsToAdd.clear();
        int r10 = 0;
    L17:
        if (r10 >= r4) goto L26;
        ConstraintWidget r11 = this.mChildren.get(r10);
        if (r11.addFirst() == false) goto L24;
        if ((r11 instanceof VirtualLayout) == false) goto L23;
        this.mWidgetsToAdd.add(r11);
        goto L24
    L23:
        r11.addToSolver(r13, r3);
    L24:
        r10 = r10 + 1;
    L26:
        if (this.mWidgetsToAdd.size() <= 0) goto L41;
        int r12 = this.mWidgetsToAdd.size();
        Iterator<ConstraintWidget> r14 = this.mWidgetsToAdd.iterator();
    L29:
        if (r14.hasNext() == false) goto L34;
        VirtualLayout r15 = (VirtualLayout) r14.next();
        if (r15.contains(this.mWidgetsToAdd) == false) goto L29;
        r15.addToSolver(r13, r3);
        this.mWidgetsToAdd.remove(r15);
    L34:
        if (r12 != this.mWidgetsToAdd.size()) goto L26;
        Iterator<ConstraintWidget> r16 = this.mWidgetsToAdd.iterator();
    L37:
        if (r16.hasNext() == false) goto L39;
        r16.next().addToSolver(r13, r3);
        goto L37
    L39:
        this.mWidgetsToAdd.clear();
        goto L26
    L41:
        if (LinearSystem.USE_DEPENDENCY_ORDERING == false) goto L56;
        HashSet<ConstraintWidget> r17 = new HashSet();
        int r18 = 0;
    L43:
        if (r18 >= r4) goto L49;
        ConstraintWidget r19 = this.mChildren.get(r18);
        if (r19.addFirst() == true) goto L47;
        r17.add(r19);
    L47:
        r18 = r18 + 1;
        goto L43
    L49:
        if (getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L51;
        int r110 = 0;
    L52:
        ConstraintWidgetContainer r20 = this;
        LinearSystem r21 = r13;
        r20.addChildrenToSolverByDependency(this, r21, r17, r110, false);
        Iterator<ConstraintWidget> r111 = r17.iterator();
    L54:
        if (r111.hasNext() == false) goto L75;
        ConstraintWidget r22 = r111.next();
        Optimizer.checkMatchParent(this, r21, r22);
        r22.addToSolver(r21, r3);
    L75:
        if (r20.mHorizontalChainsSize <= 0) goto L78;
        Chain.applyChainConstraints(this, r21, null, 0);
    L78:
        if (r20.mVerticalChainsSize <= 0) goto L80;
        Chain.applyChainConstraints(this, r21, null, 1);
    L80:
        return true;
    L51:
        r110 = 1;
        goto L52
    L56:
        r20 = this;
        r21 = r13;
        int r112 = 0;
    L57:
        if (r112 >= r4) goto L75;
        ConstraintWidget r23 = r20.mChildren.get(r112);
        if ((r23 instanceof ConstraintWidgetContainer) == false) goto L70;
        ConstraintWidget.DimensionBehaviour[] r24 = r23.mListDimensionBehaviors;
        ConstraintWidget.DimensionBehaviour r25 = r24[0];
        ConstraintWidget.DimensionBehaviour r26 = r24[1];
        ConstraintWidget.DimensionBehaviour r27 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r25 != r27) goto L63;
        r23.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
    L63:
        if (r26 != r27) goto L65;
        r23.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
    L65:
        r23.addToSolver(r21, r3);
        if (r25 != r27) goto L68;
        r23.setHorizontalDimensionBehaviour(r25);
    L68:
        if (r26 != r27) goto L73;
        r23.setVerticalDimensionBehaviour(r26);
    L73:
        r112 = r112 + 1;
        goto L57
    L70:
        Optimizer.checkMatchParent(this, r21, r23);
        if (r23.addFirst() == true) goto L73;
        r23.addToSolver(r21, r3);
        goto L73
    }

    public void addHorizontalWrapMaxVariable(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r4 = this.mHorizontalWrapMax;
        if (r4 != null) goto L5;
    L10:
        this.mHorizontalWrapMax = new WeakReference(r3);
        return;
    L5:
        if (r4.get() == null) goto L10;
        if (r3.getFinalValue() > this.mHorizontalWrapMax.get().getFinalValue()) goto L10;
    }

    public void addHorizontalWrapMinVariable(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r4 = this.mHorizontalWrapMin;
        if (r4 != null) goto L5;
    L10:
        this.mHorizontalWrapMin = new WeakReference(r3);
        return;
    L5:
        if (r4.get() == null) goto L10;
        if (r3.getFinalValue() > this.mHorizontalWrapMin.get().getFinalValue()) goto L10;
    }

    void addVerticalWrapMaxVariable(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r4 = this.mVerticalWrapMax;
        if (r4 != null) goto L5;
    L10:
        this.mVerticalWrapMax = new WeakReference(r3);
        return;
    L5:
        if (r4.get() == null) goto L10;
        if (r3.getFinalValue() > this.mVerticalWrapMax.get().getFinalValue()) goto L10;
    }

    void addVerticalWrapMinVariable(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r4 = this.mVerticalWrapMin;
        if (r4 != null) goto L5;
    L10:
        this.mVerticalWrapMin = new WeakReference(r3);
        return;
    L5:
        if (r4.get() == null) goto L10;
        if (r3.getFinalValue() > this.mVerticalWrapMin.get().getFinalValue()) goto L10;
    }

    public void defineTerminalWidgets() {
        this.mDependencyGraph.defineTerminalWidgets(getHorizontalDimensionBehaviour(), getVerticalDimensionBehaviour());
    }

    public boolean directMeasure(boolean r3) {
        return this.mDependencyGraph.directMeasure(r3);
    }

    public boolean directMeasureSetup(boolean r3) {
        return this.mDependencyGraph.directMeasureSetup(r3);
    }

    public boolean directMeasureWithOrientation(boolean r3, int r4) {
        return this.mDependencyGraph.directMeasureWithOrientation(r3, r4);
    }

    public void fillMetrics(Metrics r3) {
        this.mMetrics = r3;
        this.mSystem.fillMetrics(r3);
    }

    public ArrayList<Guideline> getHorizontalGuidelines() {
        ArrayList<Guideline> r3 = new ArrayList();
        int r4 = this.mChildren.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L10;
        ConstraintWidget r6 = this.mChildren.get(r5);
        if ((r6 instanceof Guideline) == false) goto L9;
        Guideline r7 = (Guideline) r6;
        if (r7.getOrientation() != 0) goto L9;
        r3.add(r7);
    L9:
        r5 = r5 + 1;
        goto L3
    L10:
        return r3;
    }

    public BasicMeasure.Measurer getMeasurer() {
        return this.mMeasurer;
    }

    public int getOptimizationLevel() {
        return this.mOptimizationLevel;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void getSceneString(StringBuilder r4) {
        r4.append(this.stringId + ":{\n");
        r4.append("  actualWidth:" + this.mWidth);
        r4.append("\n");
        r4.append("  actualHeight:" + this.mHeight);
        r4.append("\n");
        Iterator<ConstraintWidget> r3 = getChildren().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().getSceneString(r4);
        r4.append(",\n");
        goto L4
    L6:
        r4.append("}");
    }

    public LinearSystem getSystem() {
        return this.mSystem;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String getType() {
        return "ConstraintLayout";
    }

    public ArrayList<Guideline> getVerticalGuidelines() {
        ArrayList<Guideline> r3 = new ArrayList();
        int r4 = this.mChildren.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L10;
        ConstraintWidget r6 = this.mChildren.get(r5);
        if ((r6 instanceof Guideline) == false) goto L9;
        Guideline r7 = (Guideline) r6;
        if (r7.getOrientation() != 1) goto L9;
        r3.add(r7);
    L9:
        r5 = r5 + 1;
        goto L3
    L10:
        return r3;
    }

    public boolean handlesInternalConstraints() {
        return false;
    }

    public void invalidateGraph() {
        this.mDependencyGraph.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.mDependencyGraph.invalidateMeasures();
    }

    public boolean isHeightMeasuredTooSmall() {
        return this.mHeightMeasuredTooSmall;
    }

    public boolean isRtl() {
        return this.mIsRtl;
    }

    public boolean isWidthMeasuredTooSmall() {
        return this.mWidthMeasuredTooSmall;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // androidx.constraintlayout.core.widgets.WidgetContainer
    public void layout() {
        int r3 = 0;
        this.mX = 0;
        this.mY = 0;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        int r4 = this.mChildren.size();
        int r5 = Math.max(0, getWidth());
        int r6 = Math.max(0, getHeight());
        ConstraintWidget.DimensionBehaviour[] r7 = this.mListDimensionBehaviors;
        boolean r8 = true;
        ConstraintWidget.DimensionBehaviour r9 = r7[1];
        ConstraintWidget.DimensionBehaviour r10 = r7[0];
        Metrics r11 = this.mMetrics;
        if (r11 == null) goto L6;
        r11.layouts++;
    L6:
        if (this.mPass == 0) goto L8;
    L31:
        char r12 = 2;
        if (r4 <= 2) goto L53;
        ConstraintWidget.DimensionBehaviour r13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r10 == r13) goto L37;
        if (r9 != r13) goto L53;
    L37:
        if (Optimizer.enabled(this.mOptimizationLevel, 1024) == false) goto L53;
        if (Grouping.simpleSolvingPass(this, getMeasurer()) == false) goto L53;
        if (r10 == r13) goto L42;
    L46:
        if (r9 == r13) goto L48;
    L52:
        int r14 = r6;
        int r15 = r5;
        boolean r16 = true;
    L55:
        if (optimizeFor(64) == false) goto L57;
    L60:
        boolean r17 = true;
    L61:
        LinearSystem r18 = this.mSystem;
        r18.graphOptimizer = false;
        r18.newgraphOptimizer = false;
        if (this.mOptimizationLevel == 0) goto L65;
        if (r17 == false) goto L65;
        r18.newgraphOptimizer = true;
    L65:
        ArrayList<ConstraintWidget> r19 = this.mChildren;
        ConstraintWidget.DimensionBehaviour r110 = getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour r111 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r110 != r111) goto L68;
    L71:
        boolean r112 = true;
    L72:
        resetChains();
        int r113 = 0;
    L73:
        if (r113 >= r4) goto L78;
        ConstraintWidget r114 = this.mChildren.get(r113);
        if ((r114 instanceof WidgetContainer) == false) goto L77;
        ((WidgetContainer) r114).layout();
    L77:
        r113 = r113 + 1;
        goto L73
    L78:
        boolean r115 = optimizeFor(64);
        ?? r116 = r16;
        int r20 = 0;
        ?? r117 = 1;
    L79:
        if (r117 == 0) goto L172;
        int r118 = r20 + 1;
        this.mSystem.reset();     // Catch: Exception -> L120
        resetChains();     // Catch: Exception -> L120
        createObjectVariables(this.mSystem);     // Catch: Exception -> L120
        int r21 = r3;
    L83:
        if (r21 >= r4) goto L92;
        int r119 = r3;
        char r120 = r12;
        this.mChildren.get(r21).createObjectVariables(this.mSystem);     // Catch: Exception -> L88
        r21 = r21 + 1;     // Catch: Exception -> L88
        r3 = r119;
        r12 = r120;
    L88:
        e = e;
    L89:
        ?? r121 = r8;
        ?? r122 = r117;
    L122:
        e.printStackTrace();
        System.out.println("EXCEPTION : " + e);
    L123:
        if (r122 == 0) goto L125;
        ?? r22 = updateChildrenFromSolver(this.mSystem, Optimizer.sFlags);
    L130:
        if (r112 == false) goto L146;
        if (r118 >= 8) goto L146;
        if (Optimizer.sFlags[r120] == false) goto L146;
        int r23 = r119;
        int r24 = r23;
        int r123 = r24;
        ?? r25 = r22;
    L135:
        if (r23 >= r4) goto L137;
        ConstraintWidget r26 = this.mChildren.get(r23);
        r24 = Math.max(r24, r26.mX + r26.getWidth());
        r123 = Math.max(r123, r26.mY + r26.getHeight());
        r23 = r23 + 1;
        r25 = r25 == true ? 1 : 0;
        goto L135
    L137:
        ?? r124 = r25;
        int r27 = Math.max(this.mMinWidth, r24);
        int r28 = Math.max(this.mMinHeight, r123);
        ConstraintWidget.DimensionBehaviour r29 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r116 = r116;
        ?? r125 = r124;
        if (r10 != r29) goto L142;
        r116 = r116;
        r125 = r124;
        if (getWidth() >= r27) goto L142;
        setWidth(r27);
        this.mListDimensionBehaviors[r119] = r29;
        ?? r126 = r121;
        r125 = r126 == true ? 1 : 0;
        r116 = r126;
    L142:
        if (r9 == r29) goto L144;
    L147:
        int r30 = Math.max(this.mMinWidth, getWidth());
        ?? r127 = r116;
        ?? r128 = r125;
        if (r30 <= getWidth()) goto L150;
        setWidth(r30);
        this.mListDimensionBehaviors[r119] = ConstraintWidget.DimensionBehaviour.FIXED;
        ?? r129 = r121;
        r128 = r129 == true ? 1 : 0;
        r127 = r129;
    L150:
        int r31 = Math.max(this.mMinHeight, getHeight());
        ?? r130 = r127;
        ?? r131 = r128;
        if (r31 <= getHeight()) goto L153;
        setHeight(r31);
        this.mListDimensionBehaviors[r121] = ConstraintWidget.DimensionBehaviour.FIXED;
        ?? r132 = r121;
        r131 = r132 == true ? 1 : 0;
        r130 = r132;
    L153:
        if (r130 != 0) goto L167;
        ConstraintWidget.DimensionBehaviour r32 = this.mListDimensionBehaviors[r119];
        ConstraintWidget.DimensionBehaviour r33 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r32 != r33) goto L160;
        if (r15 <= 0) goto L160;
        if (getWidth() <= r15) goto L160;
        ?? r34 = r121;
        this.mWidthMeasuredTooSmall = r34;
        this.mListDimensionBehaviors[r119] = ConstraintWidget.DimensionBehaviour.FIXED;
        setWidth(r15);
        boolean r133 = r34 == true ? 1 : 0;
        r131 = r133 ? 1 : 0;
        ?? r35 = r34;
        r130 = r133;
    L162:
        if (this.mListDimensionBehaviors[r35] != r33) goto L167;
        if (r14 <= 0) goto L167;
        if (getHeight() <= r14) goto L167;
        this.mHeightMeasuredTooSmall = r35;
        this.mListDimensionBehaviors[r35] = ConstraintWidget.DimensionBehaviour.FIXED;
        setHeight(r14);
        int r36 = 8;
        ?? r134 = 1;
        ?? r135 = 1;
    L168:
        if (r118 <= r36) goto L170;
        ?? r136 = r119;
    L171:
        r20 = r118;
        r3 = r119;
        r12 = r120;
        r8 = true;
        r116 = r134;
        r117 = r136;
        goto L79
    L170:
        r136 = r135;
    L160:
        r35 = r121;
        r130 = r130;
        r131 = r131;
    L167:
        r36 = 8;
        r134 = r130;
        r135 = r131;
        goto L168
    L144:
        if (getHeight() >= r28) goto L147;
        setHeight(r28);
        this.mListDimensionBehaviors[r121] = r29;
        r116 = r121;
        r125 = r116 == true ? 1 : 0;
    L146:
        r125 = r22 == true ? 1 : 0;
        goto L147
    L125:
        updateFromSolver(this.mSystem, r115);
        int r37 = r119;
    L126:
        if (r37 >= r4) goto L128;
        this.mChildren.get(r37).updateFromSolver(this.mSystem, r115);
        r37 = r37 + 1;
        goto L126
    L128:
        r22 = r119;
    L90:
        e = e;
        r120 = r12;
        goto L89
    L92:
        r119 = r3;
        r120 = r12;
        r122 = addChildrenToSolver(this.mSystem);     // Catch: Exception -> L88
        WeakReference<ConstraintAnchor> r38 = this.mVerticalWrapMin;     // Catch: Exception -> L88
        if (r38 != null) goto L95;
    L101:
        r121 = r8;
    L102:
        WeakReference<ConstraintAnchor> r39 = this.mVerticalWrapMax;     // Catch: Exception -> L99
        if (r39 != null) goto L105;
    L107:
        WeakReference<ConstraintAnchor> r40 = this.mHorizontalWrapMin;     // Catch: Exception -> L99
        if (r40 != null) goto L110;
    L112:
        WeakReference<ConstraintAnchor> r41 = this.mHorizontalWrapMax;     // Catch: Exception -> L99
        if (r41 != null) goto L115;
    L117:
        if (r122 == 0) goto L123;
        this.mSystem.minimize();     // Catch: Exception -> L99
        goto L123
    L115:
        if (r41.get() == null) goto L117;
        addMaxWrap(this.mHorizontalWrapMax.get(), this.mSystem.createObjectVariable(this.mRight));     // Catch: Exception -> L99
        this.mHorizontalWrapMax = null;     // Catch: Exception -> L99
        goto L117
    L110:
        if (r40.get() == null) goto L112;
        addMinWrap(this.mHorizontalWrapMin.get(), this.mSystem.createObjectVariable(this.mLeft));     // Catch: Exception -> L99
        this.mHorizontalWrapMin = null;     // Catch: Exception -> L99
        goto L112
    L105:
        if (r39.get() == null) goto L107;
        addMaxWrap(this.mVerticalWrapMax.get(), this.mSystem.createObjectVariable(this.mBottom));     // Catch: Exception -> L99
        this.mVerticalWrapMax = null;     // Catch: Exception -> L99
        goto L107
    L95:
        if (r38.get() == null) goto L101;
        boolean r137 = r8;
        addMinWrap(this.mVerticalWrapMin.get(), this.mSystem.createObjectVariable(this.mTop));     // Catch: Exception -> L99
        this.mVerticalWrapMin = null;     // Catch: Exception -> L99
        r121 = r137;
    L99:
        e = e;
        r122 = r122;
        r121 = r137;
    L120:
        e = e;
        r119 = r3;
        r121 = r8;
        r120 = r12;
        r122 = r117;
        goto L122
    L172:
        int r138 = r3;
        this.mChildren = r19;
        if (r116 == 0) goto L175;
        ConstraintWidget.DimensionBehaviour[] r42 = this.mListDimensionBehaviors;
        r42[r138] = r10;
        r42[1] = r9;
    L175:
        resetSolverVariables(this.mSystem.getCache());
        return;
    L68:
        if (getVerticalDimensionBehaviour() == r111) goto L71;
        r112 = false;
        goto L72
    L57:
        if (optimizeFor(128) == true) goto L60;
        r17 = false;
        goto L61
    L48:
        if (r6 >= getHeight()) goto L51;
        if (r6 <= 0) goto L51;
        setHeight(r6);
        this.mHeightMeasuredTooSmall = true;
    L51:
        r6 = getHeight();
        goto L52
    L42:
        if (r5 >= getWidth()) goto L45;
        if (r5 <= 0) goto L45;
        setWidth(r5);
        this.mWidthMeasuredTooSmall = true;
    L45:
        r5 = getWidth();
    L53:
        r14 = r6;
        r15 = r5;
        r16 = false;
        goto L55
    L8:
        if (Optimizer.enabled(this.mOptimizationLevel, 1) == false) goto L31;
        Direct.solvingPass(this, getMeasurer());
        int r43 = 0;
    L10:
        if (r43 >= r4) goto L31;
        ConstraintWidget r44 = this.mChildren.get(r43);
        if (r44.isMeasureRequested() == false) goto L30;
        if ((r44 instanceof Guideline) == true) goto L30;
        if ((r44 instanceof Barrier) == true) goto L30;
        if ((r44 instanceof VirtualLayout) == true) goto L30;
        if (r44.isInVirtualLayout() == true) goto L30;
        ConstraintWidget.DimensionBehaviour r139 = r44.getDimensionBehaviour(0);
        ConstraintWidget.DimensionBehaviour r140 = r44.getDimensionBehaviour(1);
        ConstraintWidget.DimensionBehaviour r141 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r139 == r141) goto L24;
    L29:
        measure(0, r44, this.mMeasurer, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
        goto L30
    L24:
        if (r44.mMatchConstraintDefaultWidth == 1) goto L29;
        if (r140 != r141) goto L29;
        if (r44.mMatchConstraintDefaultHeight == 1) goto L29;
    L30:
        r43 = r43 + 1;
        goto L10
    }

    public long measure(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20) {
        this.mPaddingLeft = r19;
        this.mPaddingTop = r20;
        return this.mBasicMeasureSolver.solverMeasure(this, r12, r19, r20, r13, r14, r15, r16, r17, r18);
    }

    public boolean optimizeFor(int r3) {
        if ((this.mOptimizationLevel & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.WidgetContainer, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void reset() {
        this.mSystem.reset();
        this.mPaddingLeft = 0;
        this.mPaddingRight = 0;
        this.mPaddingTop = 0;
        this.mPaddingBottom = 0;
        this.mSkipSolver = false;
        super.reset();
    }

    public void setMeasurer(BasicMeasure.Measurer r3) {
        this.mMeasurer = r3;
        this.mDependencyGraph.setMeasurer(r3);
    }

    public void setOptimizationLevel(int r3) {
        this.mOptimizationLevel = r3;
        LinearSystem.USE_DEPENDENCY_ORDERING = optimizeFor(512);
    }

    public void setPadding(int r3, int r4, int r5, int r6) {
        this.mPaddingLeft = r3;
        this.mPaddingTop = r4;
        this.mPaddingRight = r5;
        this.mPaddingBottom = r6;
    }

    public void setPass(int r3) {
        this.mPass = r3;
    }

    public void setRtl(boolean r3) {
        this.mIsRtl = r3;
    }

    public boolean updateChildrenFromSolver(LinearSystem r5, boolean[] r6) {
        int r3 = 0;
        r6[2] = false;
        boolean r7 = optimizeFor(64);
        updateFromSolver(r5, r7);
        int r4 = this.mChildren.size();
        boolean r8 = false;
    L3:
        if (r3 >= r4) goto L8;
        ConstraintWidget r9 = this.mChildren.get(r3);
        r9.updateFromSolver(r5, r7);
        if (r9.hasDimensionOverride() == false) goto L7;
        r8 = true;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r8;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void updateFromRuns(boolean r4, boolean r5) {
        super.updateFromRuns(r4, r5);
        int r3 = this.mChildren.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        this.mChildren.get(r6).updateFromRuns(r4, r5);
        r6 = r6 + 1;
        goto L3
    }

    public void updateHierarchy() {
        this.mBasicMeasureSolver.updateHierarchy(this);
    }

    public static boolean measure(int r5, ConstraintWidget r6, BasicMeasure.Measurer r7, BasicMeasure.Measure r8, int r9) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (r6.getVisibility() != 8) goto L8;
    L87:
        r8.measuredWidth = 0;
        r8.measuredHeight = 0;
        return false;
    L8:
        if ((r6 instanceof Guideline) == true) goto L87;
        if ((r6 instanceof Barrier) == true) goto L87;
        r8.horizontalBehavior = r6.getHorizontalDimensionBehaviour();
        r8.verticalBehavior = r6.getVerticalDimensionBehaviour();
        r8.horizontalDimension = r6.getWidth();
        r8.verticalDimension = r6.getHeight();
        r8.measuredNeedsSolverPass = false;
        r8.measureStrategy = r9;
        ConstraintWidget.DimensionBehaviour r10 = r8.horizontalBehavior;
        ConstraintWidget.DimensionBehaviour r3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r10 != r3) goto L15;
        boolean r11 = true;
    L17:
        if (r8.verticalBehavior != r3) goto L19;
        boolean r4 = true;
    L21:
        if (r11 == true) goto L23;
    L25:
        boolean r12 = false;
    L26:
        if (r4 == true) goto L28;
    L30:
        boolean r13 = false;
    L31:
        if (r11 == true) goto L33;
    L43:
        if (r4 == false) goto L56;
        if (r6.hasDanglingDimension(1) == false) goto L56;
        if (r6.mMatchConstraintDefaultHeight != 0) goto L56;
        if (r13 == true) goto L56;
        r8.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r11 == true) goto L52;
    L54:
        r4 = false;
        goto L56
    L52:
        if (r6.mMatchConstraintDefaultWidth != 0) goto L54;
        r8.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
    L56:
        if (r6.isResolvedHorizontally() == false) goto L59;
        r8.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        r11 = false;
    L59:
        if (r6.isResolvedVertically() == false) goto L62;
        r8.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        r4 = false;
    L62:
        if (r12 == true) goto L64;
    L72:
        if (r13 == true) goto L74;
    L85:
        r7.measure(r6, r8);
        r6.setWidth(r8.measuredWidth);
        r6.setHeight(r8.measuredHeight);
        r6.setHasBaseline(r8.measuredHasBaseline);
        r6.setBaselineDistance(r8.measuredBaseline);
        r8.measureStrategy = BasicMeasure.Measure.SELF_DIMENSIONS;
        return r8.measuredNeedsSolverPass;
    L74:
        if (r6.mResolvedMatchConstraintDefault[1] != 4) goto L76;
        r8.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L85
    L76:
        if (r11 == true) goto L85;
        ConstraintWidget.DimensionBehaviour r14 = r8.horizontalBehavior;
        ConstraintWidget.DimensionBehaviour r15 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r14 != r15) goto L80;
        int r16 = r8.horizontalDimension;
    L81:
        r8.verticalBehavior = r15;
        if (r6.getDimensionRatioSide() != (-1)) goto L84;
        r8.verticalDimension = (int) (r16 / r6.getDimensionRatio());
        goto L85
    L84:
        r8.verticalDimension = (int) (r6.getDimensionRatio() * r16);
        goto L85
    L80:
        r8.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r7.measure(r6, r8);
        r16 = r8.measuredWidth;
        goto L81
    L64:
        if (r6.mResolvedMatchConstraintDefault[0] != 4) goto L66;
        r8.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L72
    L66:
        if (r4 == true) goto L72;
        ConstraintWidget.DimensionBehaviour r17 = r8.verticalBehavior;
        ConstraintWidget.DimensionBehaviour r18 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r17 != r18) goto L70;
        int r19 = r8.verticalDimension;
    L71:
        r8.horizontalBehavior = r18;
        r8.horizontalDimension = (int) (r6.getDimensionRatio() * r19);
        goto L72
    L70:
        r8.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r7.measure(r6, r8);
        r19 = r8.measuredHeight;
        goto L71
    L33:
        if (r6.hasDanglingDimension(0) == false) goto L43;
        if (r6.mMatchConstraintDefaultWidth != 0) goto L43;
        if (r12 == true) goto L43;
        r8.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 == true) goto L40;
    L42:
        r11 = false;
        goto L43
    L40:
        if (r6.mMatchConstraintDefaultHeight != 0) goto L42;
        r8.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L42
    L28:
        if (r6.mDimensionRatio <= 0.0f) goto L30;
        r13 = true;
        goto L31
    L23:
        if (r6.mDimensionRatio <= 0.0f) goto L25;
        r12 = true;
        goto L26
    L19:
        r4 = false;
        goto L21
    L15:
        r11 = false;
        goto L17
    }

    public ConstraintWidgetContainer(int r3, int r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 257;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
        this.mVerticalWrapMin = null;
        this.mHorizontalWrapMin = null;
        this.mVerticalWrapMax = null;
        this.mHorizontalWrapMax = null;
        this.mWidgetsToAdd = new HashSet();
        this.mMeasure = new BasicMeasure.Measure();
    }

    public ConstraintWidgetContainer(int r3, int r4) {
        super(r3, r4);
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 257;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
        this.mVerticalWrapMin = null;
        this.mHorizontalWrapMin = null;
        this.mVerticalWrapMax = null;
        this.mHorizontalWrapMax = null;
        this.mWidgetsToAdd = new HashSet();
        this.mMeasure = new BasicMeasure.Measure();
    }

    public ConstraintWidgetContainer(String r3, int r4, int r5) {
        super(r4, r5);
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 257;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
        this.mVerticalWrapMin = null;
        this.mHorizontalWrapMin = null;
        this.mVerticalWrapMax = null;
        this.mHorizontalWrapMax = null;
        this.mWidgetsToAdd = new HashSet();
        this.mMeasure = new BasicMeasure.Measure();
        setDebugName(r3);
    }
}
