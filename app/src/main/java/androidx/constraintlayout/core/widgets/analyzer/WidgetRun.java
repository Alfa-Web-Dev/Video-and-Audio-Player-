package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {
    public DependencyNode end;
    DimensionDependency mDimension;
    protected ConstraintWidget.DimensionBehaviour mDimensionBehavior;
    boolean mResolved;
    RunGroup mRunGroup;
    protected RunType mRunType;
    ConstraintWidget mWidget;
    public int matchConstraintsType;
    public int orientation;
    public DependencyNode start;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = null;

        static {
            int[] r3 = new int[ConstraintAnchor.Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = r3;
            r3[ConstraintAnchor.Type.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.TOP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static final enum RunType extends Enum<RunType> {
        private static final /* synthetic */ RunType[] $VALUES = null;
        public static final RunType CENTER = null;
        public static final RunType END = null;
        public static final RunType NONE = null;
        public static final RunType START = null;

        private static /* synthetic */ RunType[] $values() {
            return new RunType[]{NONE, START, END, CENTER};
        }

        static {
            NONE = new RunType(ListAdTypeShortCode.NONE, 0);
            START = new RunType("START", 1);
            END = new RunType("END", 2);
            CENTER = new RunType("CENTER", 3);
            $VALUES = $values();
        }

        private RunType(String r3, int r4) {
            super(r3, r4);
        }

        public static RunType valueOf(String r3) {
            return (RunType) Enum.valueOf(RunType.class, r3);
        }

        public static RunType[] values() {
            return (RunType[]) $VALUES.clone();
        }
    }

    public WidgetRun(ConstraintWidget r3) {
        this.mDimension = new DimensionDependency(this);
        this.orientation = 0;
        this.mResolved = false;
        this.start = new DependencyNode(this);
        this.end = new DependencyNode(this);
        this.mRunType = RunType.NONE;
        this.mWidget = r3;
    }

    private void resolveDimension(int r8, int r9) {
        int r3 = this.matchConstraintsType;
        if (r3 != 0) goto L5;
        this.mDimension.resolve(getLimitedDimension(r9, r8));
        return;
    L5:
        if (r3 != 1) goto L7;
        this.mDimension.resolve(Math.min(getLimitedDimension(this.mDimension.wrapValue, r8), r9));
        return;
    L7:
        if (r3 != 2) goto L9;
        ConstraintWidget r10 = this.mWidget.getParent();
        if (r10 == null) goto L47;
        if (r8 != 0) goto L34;
        WidgetRun r11 = r10.mHorizontalRun;
    L35:
        DimensionDependency r12 = r11.mDimension;
        if (r12.resolved == false) goto L48;
        if (r8 != 0) goto L39;
        float r4 = this.mWidget.mMatchConstraintPercentWidth;
    L40:
        this.mDimension.resolve(getLimitedDimension((int) ((r12.value * r4) + 0.5f), r8));
        return;
    L39:
        r4 = this.mWidget.mMatchConstraintPercentHeight;
        goto L40
    L48:
        return;
    L34:
        r11 = r10.mVerticalRun;
        goto L35
    L47:
        return;
    L9:
        if (r3 != 3) goto L49;
        ConstraintWidget r5 = this.mWidget;
        WidgetRun r6 = r5.mHorizontalRun;
        ConstraintWidget.DimensionBehaviour r7 = r6.mDimensionBehavior;
        ConstraintWidget.DimensionBehaviour r13 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r7 == r13) goto L14;
    L20:
        if (r8 != 0) goto L23;
        r6 = r5.mVerticalRun;
    L23:
        if (r6.mDimension.resolved == false) goto L46;
        float r14 = r5.getDimensionRatio();
        if (r8 != 1) goto L27;
        int r15 = (int) ((r6.mDimension.value / r14) + 0.5f);
    L28:
        this.mDimension.resolve(r15);
        return;
    L27:
        r15 = (int) ((r14 * r6.mDimension.value) + 0.5f);
        goto L28
    L46:
        return;
    L14:
        if (r6.matchConstraintsType != 3) goto L20;
        VerticalWidgetRun r16 = r5.mVerticalRun;
        if (r16.mDimensionBehavior != r13) goto L20;
        if (r16.matchConstraintsType != 3) goto L20;
        return;
    }

    protected final void addTarget(DependencyNode r3, DependencyNode r4, int r5) {
        r3.mTargets.add(r4);
        r3.mMargin = r5;
        r4.mDependencies.add(r3);
    }

    abstract void apply();

    abstract void applyToWidget();

    abstract void clear();

    protected final int getLimitedDimension(int r3, int r4) {
        if (r4 != 0) goto L8;
        ConstraintWidget r5 = this.mWidget;
        int r6 = r5.mMatchConstraintMaxWidth;
        int r7 = Math.max(r5.mMatchConstraintMinWidth, r3);
        if (r6 <= 0) goto L6;
        r7 = Math.min(r6, r3);
    L6:
        if (r7 == r3) goto L13;
        return r7;
    L13:
        return r3;
    L8:
        ConstraintWidget r8 = this.mWidget;
        int r9 = r8.mMatchConstraintMaxHeight;
        int r10 = Math.max(r8.mMatchConstraintMinHeight, r3);
        if (r9 <= 0) goto L11;
        r10 = Math.min(r9, r3);
    L11:
        if (r10 == r3) goto L13;
        return r10;
    }

    protected final DependencyNode getTarget(ConstraintAnchor r4) {
        ConstraintAnchor r5 = r4.mTarget;
        if (r5 != null) goto L5;
        return null;
    L5:
        ConstraintWidget r3 = r5.mOwner;
        ConstraintAnchor.Type r6 = r5.mType;
        int r7 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[r6.ordinal()];
        if (r7 == 1) goto L25;
        if (r7 == 2) goto L23;
        if (r7 == 3) goto L21;
        if (r7 == 4) goto L19;
        if (r7 == 5) goto L17;
        return null;
    L17:
        return r3.mVerticalRun.end;
    L19:
        return r3.mVerticalRun.baseline;
    L21:
        return r3.mVerticalRun.start;
    L23:
        return r3.mHorizontalRun.end;
    L25:
        return r3.mHorizontalRun.start;
    }

    public long getWrapDimension() {
        DimensionDependency r3 = this.mDimension;
        if (r3.resolved == true) goto L5;
        return 0;
    L5:
        return r3.value;
    }

    public boolean isCenterConnection() {
        int r3 = this.start.mTargets.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (this.start.mTargets.get(r4).mRun == this) goto L7;
        r5 = r5 + 1;
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        int r6 = this.end.mTargets.size();
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L15;
        if (this.end.mTargets.get(r7).mRun == this) goto L13;
        r5 = r5 + 1;
    L13:
        r7 = r7 + 1;
        goto L9
    L15:
        if (r5 < 2) goto L18;
        return true;
    L18:
        return false;
    }

    public boolean isDimensionResolved() {
        return this.mDimension.resolved;
    }

    public boolean isResolved() {
        return this.mResolved;
    }

    abstract void reset();

    abstract boolean supportsWrapComputation();

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(Dependency r3) {
    }

    protected void updateRunCenter(Dependency r5, ConstraintAnchor r6, ConstraintAnchor r7, int r8) {
        DependencyNode r9 = getTarget(r6);
        DependencyNode r3 = getTarget(r7);
        if (r9.resolved == true) goto L5;
        return;
    L5:
        if (r3.resolved == false) goto L28;
        int r4 = r9.value + r6.getMargin();
        int r10 = r3.value - r7.getMargin();
        int r11 = r10 - r4;
        if (this.mDimension.resolved == false) goto L10;
    L12:
        DimensionDependency r12 = this.mDimension;
        if (r12.resolved == true) goto L16;
        return;
    L16:
        if (r12.value != r11) goto L19;
        this.start.resolve(r4);
        this.end.resolve(r10);
        return;
    L19:
        if (r8 != 0) goto L21;
        float r13 = this.mWidget.getHorizontalBiasPercent();
    L23:
        if (r9 != r3) goto L25;
        r4 = r9.value;
        r10 = r3.value;
        r13 = 0.5f;
    L25:
        this.start.resolve((int) ((r4 + 0.5f) + (((r10 - r4) - this.mDimension.value) * r13)));
        this.end.resolve(this.start.value + this.mDimension.value);
        return;
    L21:
        r13 = this.mWidget.getVerticalBiasPercent();
        goto L23
    L10:
        if (this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L12;
        resolveDimension(r8, r11);
        goto L12
    }

    protected void updateRunEnd(Dependency r3) {
    }

    protected void updateRunStart(Dependency r3) {
    }

    public long wrapSize(int r5) {
        DimensionDependency r3 = this.mDimension;
        if (r3.resolved == false) goto L13;
        long r4 = r3.value;
        if (isCenterConnection() == true) goto L7;
        if (r5 != 0) goto L12;
        return r4 + ((long) this.start.mMargin);
    L12:
        return r4 - ((long) this.end.mMargin);
    L7:
        return r4 + ((long) (this.start.mMargin - this.end.mMargin));
    L13:
        return 0;
    }

    protected final void addTarget(DependencyNode r3, DependencyNode r4, int r5, DimensionDependency r6) {
        r3.mTargets.add(r4);
        r3.mTargets.add(this.mDimension);
        r3.mMarginFactor = r5;
        r3.mMarginDependency = r6;
        r4.mDependencies.add(r3);
        r6.mDependencies.add(r3);
    }

    protected final DependencyNode getTarget(ConstraintAnchor r3, int r4) {
        ConstraintAnchor r5 = r3.mTarget;
        if (r5 != null) goto L5;
        return null;
    L5:
        ConstraintWidget r6 = r5.mOwner;
        if (r4 != 0) goto L8;
        WidgetRun r7 = r6.mHorizontalRun;
    L9:
        ConstraintAnchor.Type r8 = r5.mType;
        int r9 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[r8.ordinal()];
        if (r9 == 1) goto L21;
        if (r9 == 2) goto L19;
        if (r9 == 3) goto L21;
        if (r9 == 5) goto L19;
        return null;
    L19:
        return r7.end;
    L21:
        return r7.start;
    L8:
        r7 = r6.mVerticalRun;
        goto L9
    }
}
