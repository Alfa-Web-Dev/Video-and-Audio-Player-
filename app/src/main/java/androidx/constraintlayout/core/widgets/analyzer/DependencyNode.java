package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements Dependency {
    public boolean delegateToWidgetRun;
    List<Dependency> mDependencies;
    int mMargin;
    DimensionDependency mMarginDependency;
    int mMarginFactor;
    WidgetRun mRun;
    List<DependencyNode> mTargets;
    Type mType;
    public boolean readyToSolve;
    public boolean resolved;
    public Dependency updateDelegate;
    public int value;

    static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BASELINE = null;
        public static final Type BOTTOM = null;
        public static final Type HORIZONTAL_DIMENSION = null;
        public static final Type LEFT = null;
        public static final Type RIGHT = null;
        public static final Type TOP = null;
        public static final Type UNKNOWN = null;
        public static final Type VERTICAL_DIMENSION = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{UNKNOWN, HORIZONTAL_DIMENSION, VERTICAL_DIMENSION, LEFT, RIGHT, TOP, BOTTOM, BASELINE};
        }

        static {
            UNKNOWN = new Type("UNKNOWN", 0);
            HORIZONTAL_DIMENSION = new Type("HORIZONTAL_DIMENSION", 1);
            VERTICAL_DIMENSION = new Type("VERTICAL_DIMENSION", 2);
            LEFT = new Type("LEFT", 3);
            RIGHT = new Type("RIGHT", 4);
            TOP = new Type("TOP", 5);
            BOTTOM = new Type("BOTTOM", 6);
            BASELINE = new Type("BASELINE", 7);
            $VALUES = $values();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public DependencyNode(WidgetRun r4) {
        this.updateDelegate = null;
        this.delegateToWidgetRun = false;
        this.readyToSolve = false;
        this.mType = Type.UNKNOWN;
        this.mMarginFactor = 1;
        this.mMarginDependency = null;
        this.resolved = false;
        this.mDependencies = new ArrayList();
        this.mTargets = new ArrayList();
        this.mRun = r4;
    }

    public void addDependency(Dependency r3) {
        this.mDependencies.add(r3);
        if (this.resolved == false) goto L6;
        r3.update(r3);
        return;
    }

    public void clear() {
        this.mTargets.clear();
        this.mDependencies.clear();
        this.resolved = false;
        this.value = 0;
        this.readyToSolve = false;
        this.delegateToWidgetRun = false;
    }

    public String name() {
        String r3 = this.mRun.mWidget.getDebugName();
        Type r4 = this.mType;
        if (r4 != Type.LEFT) goto L5;
    L8:
        String r5 = r3 + "_HORIZONTAL";
    L10:
        return r5 + ":" + this.mType.name();
    L5:
        if (r4 == Type.RIGHT) goto L8;
        r5 = r3 + "_VERTICAL";
        goto L10
    }

    public void resolve(int r3) {
        if (this.resolved == true) goto L9;
        this.resolved = true;
        this.value = r3;
        Iterator<Dependency> r4 = this.mDependencies.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        Dependency r5 = r4.next();
        r5.update(r5);
        goto L7
    L11:
        return;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.mRun.mWidget.getDebugName());
        r3.append(":");
        r3.append(this.mType);
        r3.append("(");
        if (this.resolved == false) goto L5;
        Object r4 = Integer.valueOf(this.value);
    L6:
        r3.append(r4);
        r3.append(") <t=");
        r3.append(this.mTargets.size());
        r3.append(":d=");
        r3.append(this.mDependencies.size());
        r3.append(">");
        return r3.toString();
    L5:
        r4 = "unresolved";
        goto L6
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(Dependency r6) {
        Iterator<DependencyNode> r7 = this.mTargets.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        if (r7.next().resolved == true) goto L4;
        return;
    L8:
        this.readyToSolve = true;
        Dependency r3 = this.updateDelegate;
        if (r3 == null) goto L12;
        r3.update(this);
    L12:
        if (this.delegateToWidgetRun == false) goto L15;
        this.mRun.update(this);
        return;
    L15:
        Iterator<DependencyNode> r4 = this.mTargets.iterator();
        DependencyNode r5 = null;
        int r8 = 0;
    L17:
        if (r4.hasNext() == false) goto L22;
        DependencyNode r9 = r4.next();
        if ((r9 instanceof DimensionDependency) == true) goto L17;
        r8 = r8 + 1;
        r5 = r9;
        goto L17
    L22:
        if (r5 == null) goto L32;
        if (r8 != 1) goto L32;
        if (r5.resolved == false) goto L32;
        DimensionDependency r10 = this.mMarginDependency;
        if (r10 != null) goto L29;
    L31:
        resolve(r5.value + this.mMargin);
        goto L32
    L29:
        if (r10.resolved == false) goto L44;
        this.mMargin = this.mMarginFactor * r10.value;
        goto L31
    L44:
        return;
    L32:
        Dependency r11 = this.updateDelegate;
        if (r11 == null) goto L45;
        r11.update(this);
        return;
    }
}
