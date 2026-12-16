package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: classes.dex */
public class HorizontalWidgetRun extends WidgetRun {
    private static int[] sTempDimensions;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType = null;

        static {
            int[] r3 = new int[WidgetRun.RunType.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType = r3;
            r3[WidgetRun.RunType.START.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun.RunType.END.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun.RunType.CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        sTempDimensions = new int[2];
    }

    public HorizontalWidgetRun(ConstraintWidget r3) {
        super(r3);
        DependencyNode r4 = this.start;
        r4.mType = DependencyNode.Type.LEFT;
        DependencyNode r5 = this.end;
        r5.mType = DependencyNode.Type.RIGHT;
        this.orientation = 0;
    }

    private void computeInsetRatio(int[] r3, int r4, int r5, int r6, int r7, float r8, int r9) {
        int r10 = r5 - r4;
        int r11 = r7 - r6;
        if (r9 == (-1)) goto L11;
        if (r9 == 0) goto L9;
        if (r9 != 1) goto L19;
        r3[0] = r10;
        r3[1] = (int) ((r10 * r8) + 0.5f);
        return;
    L19:
        return;
    L9:
        r3[0] = (int) ((r11 * r8) + 0.5f);
        r3[1] = r11;
        return;
    L11:
        int r12 = (int) ((r11 * r8) + 0.5f);
        int r13 = (int) ((r10 / r8) + 0.5f);
        if (r12 > r10) goto L15;
        r3[0] = r12;
        r3[1] = r11;
        return;
    L15:
        if (r13 > r11) goto L18;
        r3[0] = r10;
        r3[1] = r13;
        return;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void apply() {
        ConstraintWidget r3 = this.mWidget;
        if (r3.measured == false) goto L6;
        this.mDimension.resolve(r3.getWidth());
    L6:
        if (this.mDimension.resolved == true) goto L22;
        ConstraintWidget.DimensionBehaviour r4 = this.mWidget.getHorizontalDimensionBehaviour();
        this.mDimensionBehavior = r4;
        if (r4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L32;
        ConstraintWidget.DimensionBehaviour r5 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        if (r4 != r5) goto L20;
        ConstraintWidget r6 = this.mWidget.getParent();
        if (r6 == null) goto L20;
        if (r6.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.FIXED) goto L16;
    L17:
        int r7 = (r6.getWidth() - this.mWidget.mLeft.getMargin()) - this.mWidget.mRight.getMargin();
        addTarget(this.start, r6.mHorizontalRun.start, this.mWidget.mLeft.getMargin());
        addTarget(this.end, r6.mHorizontalRun.end, -this.mWidget.mRight.getMargin());
        this.mDimension.resolve(r7);
        return;
    L16:
        if (r6.getHorizontalDimensionBehaviour() == r5) goto L17;
    L20:
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.FIXED) goto L32;
        this.mDimension.resolve(this.mWidget.getWidth());
    L32:
        DimensionDependency r8 = this.mDimension;
        if (r8.resolved == false) goto L72;
        ConstraintWidget r9 = this.mWidget;
        if (r9.measured == false) goto L72;
        ConstraintAnchor[] r10 = r9.mListAnchors;
        ConstraintAnchor r11 = r10[0];
        ConstraintAnchor r12 = r11.mTarget;
        if (r12 != null) goto L39;
    L52:
        if (r12 == null) goto L57;
        DependencyNode r13 = getTarget(r11);
        if (r13 == null) goto L124;
        addTarget(this.start, r13, this.mWidget.mListAnchors[0].getMargin());
        addTarget(this.end, this.start, this.mDimension.value);
        return;
    L124:
        return;
    L57:
        ConstraintAnchor r14 = r10[1];
        if (r14.mTarget == null) goto L64;
        DependencyNode r15 = getTarget(r14);
        if (r15 == null) goto L125;
        addTarget(this.end, r15, -this.mWidget.mListAnchors[1].getMargin());
        addTarget(this.start, this.end, -this.mDimension.value);
        return;
    L125:
        return;
    L64:
        if ((r9 instanceof Helper) == false) goto L66;
        return;
    L66:
        if (r9.getParent() != null) goto L68;
        return;
    L68:
        if (this.mWidget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) goto L128;
        DependencyNode r16 = this.mWidget.getParent().mHorizontalRun.start;
        addTarget(this.start, r16, this.mWidget.getX());
        addTarget(this.end, this.start, this.mDimension.value);
        return;
    L128:
        return;
    L39:
        if (r10[1].mTarget == null) goto L52;
        if (r9.isInHorizontalChain() == false) goto L44;
        DependencyNode r17 = this.start;
        r17.mMargin = this.mWidget.mListAnchors[0].getMargin();
        DependencyNode r18 = this.end;
        r18.mMargin = -this.mWidget.mListAnchors[1].getMargin();
        return;
    L44:
        DependencyNode r19 = getTarget(this.mWidget.mListAnchors[0]);
        if (r19 == null) goto L47;
        addTarget(this.start, r19, this.mWidget.mListAnchors[0].getMargin());
    L47:
        DependencyNode r20 = getTarget(this.mWidget.mListAnchors[1]);
        if (r20 == null) goto L50;
        addTarget(this.end, r20, -this.mWidget.mListAnchors[1].getMargin());
    L50:
        this.start.delegateToWidgetRun = true;
        this.end.delegateToWidgetRun = true;
        return;
    L72:
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L92;
        ConstraintWidget r21 = this.mWidget;
        int r22 = r21.mMatchConstraintDefaultWidth;
        if (r22 != 2) goto L76;
        ConstraintWidget r23 = r21.getParent();
        if (r23 == null) goto L92;
        DimensionDependency r24 = r23.mVerticalRun.mDimension;
        this.mDimension.mTargets.add(r24);
        r24.mDependencies.add(this.mDimension);
        DimensionDependency r25 = this.mDimension;
        r25.delegateToWidgetRun = true;
        r25.mDependencies.add(this.start);
        this.mDimension.mDependencies.add(this.end);
        goto L92
    L76:
        if (r22 != 3) goto L92;
        if (r21.mMatchConstraintDefaultHeight != 3) goto L87;
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
        VerticalWidgetRun r26 = r21.mVerticalRun;
        r26.start.updateDelegate = this;
        r26.end.updateDelegate = this;
        r8.updateDelegate = this;
        if (r21.isInVerticalChain() == false) goto L84;
        this.mDimension.mTargets.add(this.mWidget.mVerticalRun.mDimension);
        this.mWidget.mVerticalRun.mDimension.mDependencies.add(this.mDimension);
        VerticalWidgetRun r27 = this.mWidget.mVerticalRun;
        r27.mDimension.updateDelegate = this;
        this.mDimension.mTargets.add(r27.start);
        this.mDimension.mTargets.add(this.mWidget.mVerticalRun.end);
        this.mWidget.mVerticalRun.start.mDependencies.add(this.mDimension);
        this.mWidget.mVerticalRun.end.mDependencies.add(this.mDimension);
        goto L92
    L84:
        if (this.mWidget.isInHorizontalChain() == false) goto L86;
        this.mWidget.mVerticalRun.mDimension.mTargets.add(this.mDimension);
        this.mDimension.mDependencies.add(this.mWidget.mVerticalRun.mDimension);
        goto L92
    L86:
        this.mWidget.mVerticalRun.mDimension.mTargets.add(this.mDimension);
        goto L92
    L87:
        DimensionDependency r28 = r21.mVerticalRun.mDimension;
        r8.mTargets.add(r28);
        r28.mDependencies.add(this.mDimension);
        this.mWidget.mVerticalRun.start.mDependencies.add(this.mDimension);
        this.mWidget.mVerticalRun.end.mDependencies.add(this.mDimension);
        DimensionDependency r29 = this.mDimension;
        r29.delegateToWidgetRun = true;
        r29.mDependencies.add(this.start);
        this.mDimension.mDependencies.add(this.end);
        this.start.mTargets.add(this.mDimension);
        this.end.mTargets.add(this.mDimension);
    L92:
        ConstraintWidget r30 = this.mWidget;
        ConstraintAnchor[] r31 = r30.mListAnchors;
        ConstraintAnchor r32 = r31[0];
        ConstraintAnchor r33 = r32.mTarget;
        if (r33 != null) goto L95;
    L107:
        if (r33 == null) goto L112;
        DependencyNode r34 = getTarget(r32);
        if (r34 == null) goto L129;
        addTarget(this.start, r34, this.mWidget.mListAnchors[0].getMargin());
        addTarget(this.end, this.start, 1, this.mDimension);
        return;
    L129:
        return;
    L112:
        ConstraintAnchor r35 = r31[1];
        if (r35.mTarget == null) goto L119;
        DependencyNode r36 = getTarget(r35);
        if (r36 == null) goto L130;
        addTarget(this.end, r36, -this.mWidget.mListAnchors[1].getMargin());
        addTarget(this.start, this.end, -1, this.mDimension);
        return;
    L130:
        return;
    L119:
        if ((r30 instanceof Helper) == false) goto L121;
        return;
    L121:
        if (r30.getParent() == null) goto L132;
        DependencyNode r37 = this.mWidget.getParent().mHorizontalRun.start;
        addTarget(this.start, r37, this.mWidget.getX());
        addTarget(this.end, this.start, 1, this.mDimension);
        return;
    L132:
        return;
    L95:
        if (r31[1].mTarget == null) goto L107;
        if (r30.isInHorizontalChain() == false) goto L100;
        DependencyNode r38 = this.start;
        r38.mMargin = this.mWidget.mListAnchors[0].getMargin();
        DependencyNode r39 = this.end;
        r39.mMargin = -this.mWidget.mListAnchors[1].getMargin();
        return;
    L100:
        DependencyNode r40 = getTarget(this.mWidget.mListAnchors[0]);
        DependencyNode r41 = getTarget(this.mWidget.mListAnchors[1]);
        if (r40 == null) goto L103;
        r40.addDependency(this);
    L103:
        if (r41 == null) goto L105;
        r41.addDependency(this);
    L105:
        this.mRunType = WidgetRun.RunType.CENTER;
        return;
    L22:
        ConstraintWidget.DimensionBehaviour r42 = this.mDimensionBehavior;
        ConstraintWidget.DimensionBehaviour r43 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        if (r42 != r43) goto L32;
        ConstraintWidget r44 = this.mWidget.getParent();
        if (r44 == null) goto L32;
        if (r44.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.FIXED) goto L29;
    L30:
        addTarget(this.start, r44.mHorizontalRun.start, this.mWidget.mLeft.getMargin());
        addTarget(this.end, r44.mHorizontalRun.end, -this.mWidget.mRight.getMargin());
        return;
    L29:
        if (r44.getHorizontalDimensionBehaviour() != r43) goto L32;
        goto L30
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        DependencyNode r3 = this.start;
        if (r3.resolved == false) goto L6;
        this.mWidget.setX(r3.value);
        return;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void clear() {
        this.mRunGroup = null;
        this.start.clear();
        this.end.clear();
        this.mDimension.clear();
        this.mResolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void reset() {
        this.mResolved = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.mDimension.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean supportsWrapComputation() {
        if (this.mDimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L5;
        return true;
    L5:
        if (this.mWidget.mMatchConstraintDefaultWidth != 0) goto L7;
        return true;
    L7:
        return false;
    }

    public String toString() {
        return "HorizontalRun " + this.mWidget.getDebugName();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(Dependency r14) {
        int r3 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
        if (r3 == 1) goto L10;
        if (r3 == 2) goto L9;
        if (r3 != 3) goto L12;
        ConstraintWidget r4 = this.mWidget;
        updateRunCenter(r14, r4.mLeft, r4.mRight, 0);
        return;
    L12:
        if (this.mDimension.resolved == false) goto L14;
    L131:
        DependencyNode r5 = this.start;
        if (r5.readyToSolve == false) goto L182;
        DependencyNode r6 = this.end;
        if (r6.readyToSolve == true) goto L137;
        return;
    L137:
        if (r5.resolved == false) goto L144;
        if (r6.resolved == false) goto L144;
        if (this.mDimension.resolved == false) goto L144;
        return;
    L144:
        if (this.mDimension.resolved == true) goto L154;
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L154;
        ConstraintWidget r7 = this.mWidget;
        if (r7.mMatchConstraintDefaultWidth != 0) goto L154;
        if (r7.isInHorizontalChain() == true) goto L154;
        DependencyNode r8 = this.start.mTargets.get(0);
        DependencyNode r9 = this.end.mTargets.get(0);
        int r10 = r8.value;
        DependencyNode r11 = this.start;
        int r12 = r10 + r11.mMargin;
        int r13 = r9.value + this.end.mMargin;
        r11.resolve(r12);
        this.end.resolve(r13);
        this.mDimension.resolve(r13 - r12);
        return;
    L154:
        if (this.mDimension.resolved == true) goto L168;
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L168;
        if (this.matchConstraintsType != 1) goto L168;
        if (this.start.mTargets.size() <= 0) goto L168;
        if (this.end.mTargets.size() <= 0) goto L168;
        DependencyNode r15 = this.start.mTargets.get(0);
        DependencyNode r16 = this.end.mTargets.get(0);
        int r17 = Math.min((r16.value + this.end.mMargin) - (r15.value + this.start.mMargin), this.mDimension.wrapValue);
        ConstraintWidget r18 = this.mWidget;
        int r19 = r18.mMatchConstraintMaxWidth;
        int r20 = Math.max(r18.mMatchConstraintMinWidth, r17);
        if (r19 <= 0) goto L166;
        r20 = Math.min(r19, r20);
    L166:
        this.mDimension.resolve(r20);
    L168:
        if (this.mDimension.resolved == false) goto L190;
        DependencyNode r21 = this.start.mTargets.get(0);
        DependencyNode r22 = this.end.mTargets.get(0);
        int r23 = r21.value + this.start.mMargin;
        int r24 = r22.value + this.end.mMargin;
        float r25 = this.mWidget.getHorizontalBiasPercent();
        if (r21 != r22) goto L173;
        r23 = r21.value;
        r24 = r22.value;
        r25 = 0.5f;
    L173:
        this.start.resolve((int) ((r23 + 0.5f) + (((r24 - r23) - this.mDimension.value) * r25)));
        this.end.resolve(this.start.value + this.mDimension.value);
        return;
    L190:
        return;
    L182:
        return;
    L14:
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L131;
        ConstraintWidget r26 = this.mWidget;
        int r27 = r26.mMatchConstraintDefaultWidth;
        if (r27 == 2) goto L126;
        if (r27 != 3) goto L131;
        int r28 = r26.mMatchConstraintDefaultHeight;
        if (r28 == 0) goto L34;
        if (r28 == 3) goto L34;
        int r29 = r26.getDimensionRatioSide();
        if (r29 == (-1)) goto L32;
        if (r29 == 0) goto L31;
        if (r29 == 1) goto L28;
        int r30 = 0;
    L33:
        this.mDimension.resolve(r30);
        goto L131
    L28:
        ConstraintWidget r31 = this.mWidget;
        float r32 = r31.mVerticalRun.mDimension.value;
        float r33 = r31.getDimensionRatio();
    L29:
        float r34 = r32 * r33;
    L30:
        r30 = (int) (r34 + 0.5f);
        goto L33
    L31:
        ConstraintWidget r35 = this.mWidget;
        r34 = r35.mVerticalRun.mDimension.value / r35.getDimensionRatio();
        goto L30
    L32:
        ConstraintWidget r36 = this.mWidget;
        r32 = r36.mVerticalRun.mDimension.value;
        r33 = r36.getDimensionRatio();
    L34:
        VerticalWidgetRun r37 = r26.mVerticalRun;
        DependencyNode r110 = r37.start;
        DependencyNode r111 = r37.end;
        if (r26.mLeft.mTarget == null) goto L37;
        boolean r38 = true;
    L39:
        if (r26.mTop.mTarget == null) goto L41;
        boolean r39 = true;
    L43:
        if (r26.mRight.mTarget == null) goto L45;
        boolean r40 = true;
    L47:
        if (r26.mBottom.mTarget == null) goto L49;
        boolean r41 = true;
    L50:
        int r42 = r26.getDimensionRatioSide();
        if (r38 == false) goto L86;
        if (r39 == false) goto L86;
        if (r40 == false) goto L86;
        if (r41 == false) goto L86;
        float r43 = this.mWidget.getDimensionRatio();
        if (r110.resolved == true) goto L58;
    L66:
        DependencyNode r44 = this.start;
        if (r44.resolved == false) goto L76;
        DependencyNode r45 = this.end;
        if (r45.resolved == false) goto L76;
        if (r110.readyToSolve == true) goto L73;
        return;
    L73:
        if (r111.readyToSolve == false) goto L184;
        computeInsetRatio(sTempDimensions, r44.value + r44.mMargin, r45.value - r45.mMargin, r110.mMargin + r110.mTargets.get(0).value, r111.mTargets.get(0).value - r111.mMargin, r43, r42);
        this.mDimension.resolve(sTempDimensions[0]);
        this.mWidget.mVerticalRun.mDimension.resolve(sTempDimensions[1]);
        goto L76
    L184:
        return;
    L76:
        DependencyNode r46 = this.start;
        if (r46.readyToSolve == true) goto L79;
        return;
    L79:
        if (this.end.readyToSolve == true) goto L81;
        return;
    L81:
        if (r110.readyToSolve == true) goto L83;
        return;
    L83:
        if (r111.readyToSolve == false) goto L185;
        computeInsetRatio(sTempDimensions, this.start.mMargin + r46.mTargets.get(0).value, this.end.mTargets.get(0).value - this.end.mMargin, r110.mMargin + r110.mTargets.get(0).value, r111.mTargets.get(0).value - r111.mMargin, r43, r42);
        this.mDimension.resolve(sTempDimensions[0]);
        this.mWidget.mVerticalRun.mDimension.resolve(sTempDimensions[1]);
        goto L131
    L185:
        return;
    L58:
        if (r111.resolved == false) goto L66;
        DependencyNode r47 = this.start;
        if (r47.readyToSolve == true) goto L62;
        return;
    L62:
        if (this.end.readyToSolve == false) goto L183;
        computeInsetRatio(sTempDimensions, this.start.mMargin + r47.mTargets.get(0).value, this.end.mTargets.get(0).value - this.end.mMargin, r110.mMargin + r110.value, r111.value - r111.mMargin, r43, r42);
        this.mDimension.resolve(sTempDimensions[0]);
        this.mWidget.mVerticalRun.mDimension.resolve(sTempDimensions[1]);
        return;
    L183:
        return;
    L86:
        if (r38 == false) goto L106;
        if (r40 == false) goto L106;
        if (this.start.readyToSolve == true) goto L91;
        return;
    L91:
        if (this.end.readyToSolve == false) goto L186;
        float r48 = this.mWidget.getDimensionRatio();
        int r49 = this.start.mTargets.get(0).value + this.start.mMargin;
        int r50 = this.end.mTargets.get(0).value - this.end.mMargin;
        if (r42 == (-1)) goto L102;
        if (r42 == 0) goto L102;
        if (r42 != 1) goto L131;
        int r51 = getLimitedDimension(r50 - r49, 0);
        int r52 = (int) ((r51 / r48) + 0.5f);
        int r53 = getLimitedDimension(r52, 1);
        if (r52 == r53) goto L101;
        r51 = (int) ((r53 * r48) + 0.5f);
    L101:
        this.mDimension.resolve(r51);
        this.mWidget.mVerticalRun.mDimension.resolve(r53);
    L102:
        int r54 = getLimitedDimension(r50 - r49, 0);
        int r55 = (int) ((r54 * r48) + 0.5f);
        int r56 = getLimitedDimension(r55, 1);
        if (r55 == r56) goto L105;
        r54 = (int) ((r56 / r48) + 0.5f);
    L105:
        this.mDimension.resolve(r54);
        this.mWidget.mVerticalRun.mDimension.resolve(r56);
        goto L131
    L186:
        return;
    L106:
        if (r39 == false) goto L131;
        if (r41 == false) goto L131;
        if (r110.readyToSolve == true) goto L111;
        return;
    L111:
        if (r111.readyToSolve == false) goto L187;
        float r57 = this.mWidget.getDimensionRatio();
        int r58 = r110.mTargets.get(0).value + r110.mMargin;
        int r59 = r111.mTargets.get(0).value - r111.mMargin;
        if (r42 == (-1)) goto L122;
        if (r42 == 0) goto L118;
        if (r42 == 1) goto L122;
    L118:
        int r60 = getLimitedDimension(r59 - r58, 1);
        int r61 = (int) ((r60 * r57) + 0.5f);
        int r62 = getLimitedDimension(r61, 0);
        if (r61 == r62) goto L121;
        r60 = (int) ((r62 / r57) + 0.5f);
    L121:
        this.mDimension.resolve(r62);
        this.mWidget.mVerticalRun.mDimension.resolve(r60);
    L122:
        int r63 = getLimitedDimension(r59 - r58, 1);
        int r64 = (int) ((r63 / r57) + 0.5f);
        int r65 = getLimitedDimension(r64, 0);
        if (r64 == r65) goto L125;
        r63 = (int) ((r65 * r57) + 0.5f);
    L125:
        this.mDimension.resolve(r65);
        this.mWidget.mVerticalRun.mDimension.resolve(r63);
        goto L131
    L187:
        return;
    L49:
        r41 = false;
        goto L50
    L45:
        r40 = false;
        goto L47
    L41:
        r39 = false;
        goto L43
    L37:
        r38 = false;
        goto L39
    L126:
        ConstraintWidget r66 = r26.getParent();
        if (r66 == null) goto L131;
        DimensionDependency r67 = r66.mHorizontalRun.mDimension;
        if (r67.resolved == false) goto L131;
        this.mDimension.resolve((int) ((r67.value * this.mWidget.mMatchConstraintPercentWidth) + 0.5f));
        goto L131
    L9:
        updateRunEnd(r14);
        goto L12
    L10:
        updateRunStart(r14);
        goto L12
    }
}
