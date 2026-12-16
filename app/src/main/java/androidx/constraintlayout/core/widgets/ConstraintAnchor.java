package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {
    private static final boolean ALLOW_BINARY = false;
    private static final int UNSET_GONE_MARGIN = Integer.MIN_VALUE;
    private HashSet<ConstraintAnchor> mDependents;
    private int mFinalValue;
    int mGoneMargin;
    private boolean mHasFinalValue;
    public int mMargin;
    public final ConstraintWidget mOwner;
    SolverVariable mSolverVariable;
    public ConstraintAnchor mTarget;
    public final Type mType;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BASELINE = null;
        public static final Type BOTTOM = null;
        public static final Type CENTER = null;
        public static final Type CENTER_X = null;
        public static final Type CENTER_Y = null;
        public static final Type LEFT = null;
        public static final Type NONE = null;
        public static final Type RIGHT = null;
        public static final Type TOP = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{NONE, LEFT, TOP, RIGHT, BOTTOM, BASELINE, CENTER, CENTER_X, CENTER_Y};
        }

        static {
            NONE = new Type(ListAdTypeShortCode.NONE, 0);
            LEFT = new Type("LEFT", 1);
            TOP = new Type("TOP", 2);
            RIGHT = new Type("RIGHT", 3);
            BOTTOM = new Type("BOTTOM", 4);
            BASELINE = new Type("BASELINE", 5);
            CENTER = new Type("CENTER", 6);
            CENTER_X = new Type("CENTER_X", 7);
            CENTER_Y = new Type("CENTER_Y", 8);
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

    public ConstraintAnchor(ConstraintWidget r3, Type r4) {
        this.mDependents = null;
        this.mMargin = 0;
        this.mGoneMargin = Integer.MIN_VALUE;
        this.mOwner = r3;
        this.mType = r4;
    }

    private boolean isConnectionToMe(ConstraintWidget r7, HashSet<ConstraintWidget> r8) {
        if (r8.contains(r7) == false) goto L5;
        return false;
    L5:
        r8.add(r7);
        if (r7 != getOwner()) goto L8;
        return true;
    L8:
        ArrayList<ConstraintAnchor> r9 = r7.getAnchors();
        int r3 = r9.size();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L18;
        ConstraintAnchor r5 = r9.get(r4);
        if (r5.isSimilarDimensionConnection(this) == false) goto L17;
        if (r5.isConnected() == false) goto L17;
        if (isConnectionToMe(r5.getTarget().getOwner(), r8) == false) goto L17;
        return true;
    L17:
        r4 = r4 + 1;
        goto L9
    L18:
        return false;
    }

    public boolean connect(ConstraintAnchor r3, int r4, int r5, boolean r6) {
        if (r3 != null) goto L6;
        reset();
        return true;
    L6:
        if (r6 == false) goto L8;
    L11:
        this.mTarget = r3;
        if (r3.mDependents != null) goto L14;
        r3.mDependents = new HashSet();
    L14:
        HashSet<ConstraintAnchor> r7 = this.mTarget.mDependents;
        if (r7 == null) goto L17;
        r7.add(this);
    L17:
        this.mMargin = r4;
        this.mGoneMargin = r5;
        return true;
    L8:
        if (isValidConnection(r3) == true) goto L11;
        return false;
    }

    public void copyFrom(ConstraintAnchor r3, HashMap<ConstraintWidget, ConstraintWidget> r4) {
        ConstraintAnchor r5 = this.mTarget;
        if (r5 == null) goto L7;
        HashSet<ConstraintAnchor> r6 = r5.mDependents;
        if (r6 == null) goto L7;
        r6.remove(this);
    L7:
        ConstraintAnchor r7 = r3.mTarget;
        if (r7 == null) goto L10;
        Type r8 = r7.getType();
        this.mTarget = r4.get(r3.mTarget.mOwner).getAnchor(r8);
    L11:
        ConstraintAnchor r9 = this.mTarget;
        if (r9 != null) goto L14;
    L17:
        this.mMargin = r3.mMargin;
        this.mGoneMargin = r3.mGoneMargin;
        return;
    L14:
        if (r9.mDependents != null) goto L16;
        r9.mDependents = new HashSet();
    L16:
        this.mTarget.mDependents.add(this);
        goto L17
    L10:
        this.mTarget = null;
        goto L11
    }

    public void findDependents(int r3, ArrayList<WidgetGroup> r4, WidgetGroup r5) {
        HashSet<ConstraintAnchor> r6 = this.mDependents;
        if (r6 == null) goto L8;
        Iterator<ConstraintAnchor> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        Grouping.findDependents(r7.next().mOwner, r3, r4, r5);
        goto L6
    L10:
        return;
    }

    public HashSet<ConstraintAnchor> getDependents() {
        return this.mDependents;
    }

    public int getFinalValue() {
        if (this.mHasFinalValue == true) goto L7;
        return 0;
    L7:
        return this.mFinalValue;
    }

    public int getMargin() {
        if (this.mOwner.getVisibility() != 8) goto L7;
        return 0;
    L7:
        if (this.mGoneMargin == Integer.MIN_VALUE) goto L15;
        ConstraintAnchor r3 = this.mTarget;
        if (r3 == null) goto L15;
        if (r3.mOwner.getVisibility() != 8) goto L15;
        return this.mGoneMargin;
    L15:
        return this.mMargin;
    }

    public final ConstraintAnchor getOpposite() {
        switch(this.mType.ordinal()) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L14;
            case 6: goto L14;
            case 7: goto L14;
            case 8: goto L14;
            default: goto L5;
        };
    L14:
        return null;
    L5:
        throw new AssertionError(this.mType.name());
    L7:
        return this.mOwner.mTop;
    L9:
        return this.mOwner.mLeft;
    L11:
        return this.mOwner.mBottom;
    L13:
        return this.mOwner.mRight;
    }

    public ConstraintWidget getOwner() {
        return this.mOwner;
    }

    public SolverVariable getSolverVariable() {
        return this.mSolverVariable;
    }

    public ConstraintAnchor getTarget() {
        return this.mTarget;
    }

    public Type getType() {
        return this.mType;
    }

    public boolean hasCenteredDependents() {
        HashSet<ConstraintAnchor> r3 = this.mDependents;
        if (r3 != null) goto L5;
        return false;
    L5:
        Iterator<ConstraintAnchor> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        if (r4.next().getOpposite().isConnected() == false) goto L7;
        return true;
    L12:
        return false;
    }

    public boolean hasDependents() {
        HashSet<ConstraintAnchor> r3 = this.mDependents;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.size() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean hasFinalValue() {
        return this.mHasFinalValue;
    }

    public boolean isConnected() {
        if (this.mTarget == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isConnectionAllowed(ConstraintWidget r3, ConstraintAnchor r4) {
        return isConnectionAllowed(r3);
    }

    public boolean isSideAnchor() {
        switch(this.mType.ordinal()) {
            case 0: goto L8;
            case 1: goto L6;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L8;
            case 8: goto L8;
            default: goto L5;
        };
    L6:
        return true;
    L8:
        return false;
    L5:
        throw new AssertionError(this.mType.name());
    }

    public boolean isSimilarDimensionConnection(ConstraintAnchor r4) {
        Type r5 = r4.getType();
        Type r3 = this.mType;
        if (r5 != r3) goto L6;
        return true;
    L6:
        switch(r3.ordinal()) {
            case 0: goto L33;
            case 1: goto L25;
            case 2: goto L14;
            case 3: goto L25;
            case 4: goto L14;
            case 5: goto L14;
            case 6: goto L10;
            case 7: goto L25;
            case 8: goto L14;
            default: goto L8;
        };
    L33:
        return false;
    L8:
        throw new AssertionError(this.mType.name());
    L10:
        if (r5 == Type.BASELINE) goto L12;
        return true;
    L12:
        return false;
    L14:
        if (r5 != Type.TOP) goto L16;
    L23:
        return true;
    L16:
        if (r5 == Type.BOTTOM) goto L23;
        if (r5 == Type.CENTER_Y) goto L23;
        if (r5 == Type.BASELINE) goto L23;
        return false;
    L25:
        if (r5 != Type.LEFT) goto L27;
    L32:
        return true;
    L27:
        if (r5 == Type.RIGHT) goto L32;
        if (r5 == Type.CENTER_X) goto L32;
        return false;
    }

    public boolean isValidConnection(ConstraintAnchor r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Type r3 = r5.getType();
        Type r4 = this.mType;
        if (r3 != r4) goto L16;
        if (r4 == Type.BASELINE) goto L10;
    L14:
        return true;
    L10:
        if (r5.getOwner().hasBaseline() == true) goto L12;
    L13:
        return false;
    L12:
        if (getOwner().hasBaseline() == true) goto L14;
    L16:
        switch(r4.ordinal()) {
            case 0: goto L66;
            case 1: goto L51;
            case 2: goto L35;
            case 3: goto L51;
            case 4: goto L35;
            case 5: goto L28;
            case 6: goto L20;
            case 7: goto L66;
            case 8: goto L66;
            default: goto L18;
        };
    L66:
        return false;
    L18:
        throw new AssertionError(this.mType.name());
    L20:
        if (r3 != Type.BASELINE) goto L22;
    L26:
        return false;
    L22:
        if (r3 == Type.CENTER_X) goto L26;
        if (r3 == Type.CENTER_Y) goto L26;
        return true;
    L28:
        if (r3 != Type.LEFT) goto L30;
    L33:
        return false;
    L30:
        if (r3 == Type.RIGHT) goto L33;
        return true;
    L35:
        if (r3 != Type.TOP) goto L37;
    L40:
        boolean r6 = true;
    L42:
        if ((r5.getOwner() instanceof Guideline) == false) goto L49;
        if (r6 == false) goto L45;
    L48:
        return true;
    L45:
        if (r3 == Type.CENTER_Y) goto L48;
        return false;
    L49:
        return r6;
    L37:
        if (r3 == Type.BOTTOM) goto L40;
        r6 = false;
        goto L42
    L51:
        if (r3 != Type.LEFT) goto L53;
    L56:
        boolean r7 = true;
    L58:
        if ((r5.getOwner() instanceof Guideline) == false) goto L65;
        if (r7 == false) goto L61;
    L64:
        return true;
    L61:
        if (r3 == Type.CENTER_X) goto L64;
        return false;
    L65:
        return r7;
    L53:
        if (r3 == Type.RIGHT) goto L56;
        r7 = false;
        goto L58
    }

    public boolean isVerticalAnchor() {
        switch(this.mType.ordinal()) {
            case 0: goto L8;
            case 1: goto L6;
            case 2: goto L8;
            case 3: goto L6;
            case 4: goto L8;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L8;
            default: goto L5;
        };
    L6:
        return false;
    L8:
        return true;
    L5:
        throw new AssertionError(this.mType.name());
    }

    public void reset() {
        ConstraintAnchor r3 = this.mTarget;
        if (r3 == null) goto L9;
        HashSet<ConstraintAnchor> r4 = r3.mDependents;
        if (r4 == null) goto L9;
        r4.remove(this);
        if (this.mTarget.mDependents.size() != 0) goto L9;
        this.mTarget.mDependents = null;
    L9:
        this.mDependents = null;
        this.mTarget = null;
        this.mMargin = 0;
        this.mGoneMargin = Integer.MIN_VALUE;
        this.mHasFinalValue = false;
        this.mFinalValue = 0;
    }

    public void resetFinalResolution() {
        this.mHasFinalValue = false;
        this.mFinalValue = 0;
    }

    public void resetSolverVariable(Cache r3) {
        SolverVariable r4 = this.mSolverVariable;
        if (r4 != null) goto L6;
        this.mSolverVariable = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        return;
    L6:
        r4.reset();
    }

    public void setFinalValue(int r3) {
        this.mFinalValue = r3;
        this.mHasFinalValue = true;
    }

    public void setGoneMargin(int r3) {
        if (isConnected() == false) goto L6;
        this.mGoneMargin = r3;
        return;
    }

    public void setMargin(int r3) {
        if (isConnected() == false) goto L6;
        this.mMargin = r3;
        return;
    }

    public String toString() {
        return this.mOwner.getDebugName() + ":" + this.mType.toString();
    }

    public boolean isConnectionAllowed(ConstraintWidget r4) {
        if (isConnectionToMe(r4, new HashSet()) == false) goto L5;
        return false;
    L5:
        ConstraintWidget r3 = getOwner().getParent();
        if (r3 != r4) goto L9;
        return true;
    L9:
        if (r4.getParent() != r3) goto L11;
        return true;
    L11:
        return false;
    }

    public boolean connect(ConstraintAnchor r3, int r4) {
        return connect(r3, r4, Integer.MIN_VALUE, false);
    }
}
