package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {
    private static final boolean DEBUG = false;
    private static final float EPSILON = 1.0E-4f;
    static final int NOT_FOUND = -1;
    GoalVariableAccessor mAccessor;
    private SolverVariable[] mArrayGoals;
    Cache mCache;
    private int mNumGoals;
    private SolverVariable[] mSortArray;
    private int mTableSize;

    class GoalVariableAccessor {
        PriorityGoalRow mRow;
        SolverVariable mVariable;
        final /* synthetic */ PriorityGoalRow this$0;

        GoalVariableAccessor(PriorityGoalRow r3, PriorityGoalRow r4) {
            this.this$0 = r3;
            this.mRow = r4;
        }

        public void add(SolverVariable r5) {
            int r3 = 0;
        L4:
            if (r3 >= 9) goto L9;
            float[] r4 = this.mVariable.mGoalStrengthVector;
            float r6 = r4[r3] + r5.mGoalStrengthVector[r3];
            r4[r3] = r6;
            if (Math.abs(r6) >= 1.0E-4f) goto L8;
            this.mVariable.mGoalStrengthVector[r3] = 0.0f;
        L8:
            r3 = r3 + 1;
            goto L4
        }

        public boolean addToGoal(SolverVariable r10, float r11) {
            int r4 = 0;
            boolean r5 = true;
            if (this.mVariable.inGoal == false) goto L14;
            int r3 = 0;
        L5:
            if (r3 >= 9) goto L11;
            float[] r6 = this.mVariable.mGoalStrengthVector;
            float r7 = r6[r3] + (r10.mGoalStrengthVector[r3] * r11);
            r6[r3] = r7;
            if (Math.abs(r7) >= 1.0E-4f) goto L9;
            this.mVariable.mGoalStrengthVector[r3] = 0.0f;
        L10:
            r3 = r3 + 1;
            goto L5
        L9:
            r5 = false;
            goto L10
        L11:
            if (r5 == false) goto L13;
            PriorityGoalRow.access$000(this.this$0, this.mVariable);
        L13:
            return false;
        L14:
            if (r4 >= 9) goto L23;
            float r8 = r10.mGoalStrengthVector[r4];
            if (r8 == 0.0f) goto L21;
            float r9 = r8 * r11;
            if (Math.abs(r9) >= 1.0E-4f) goto L20;
            r9 = 0.0f;
        L20:
            this.mVariable.mGoalStrengthVector[r4] = r9;
        L22:
            r4 = r4 + 1;
            goto L14
        L21:
            this.mVariable.mGoalStrengthVector[r4] = 0.0f;
            goto L22
        L23:
            return true;
        }

        public void init(SolverVariable r3) {
            this.mVariable = r3;
        }

        public final boolean isNegative() {
            int r3 = 8;
        L4:
            if (r3 < 0) goto L13;
            float r4 = this.mVariable.mGoalStrengthVector[r3];
            if (r4 > 0.0f) goto L7;
            if (r4 < 0.0f) goto L10;
            r3 = r3 - 1;
            goto L4
        L10:
            return true;
        L7:
            return false;
        L13:
            return false;
        }

        public final boolean isNull() {
            int r3 = 0;
        L4:
            if (r3 >= 9) goto L9;
            if (this.mVariable.mGoalStrengthVector[r3] != 0.0f) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        public final boolean isSmallerThan(SolverVariable r6) {
            int r3 = 8;
        L4:
            if (r3 < 0) goto L12;
            float r4 = r6.mGoalStrengthVector[r3];
            float r5 = this.mVariable.mGoalStrengthVector[r3];
            if (r5 != r4) goto L9;
            r3 = r3 - 1;
            goto L4
        L9:
            if (r5 >= r4) goto L12;
            return true;
        L12:
            return false;
        }

        public void reset() {
            Arrays.fill(this.mVariable.mGoalStrengthVector, 0.0f);
        }

        public String toString() {
            String r3 = "[ ";
            if (this.mVariable == null) goto L9;
            int r4 = 0;
        L6:
            if (r4 >= 9) goto L9;
            r3 = r3 + this.mVariable.mGoalStrengthVector[r4] + " ";
            r4 = r4 + 1;
        L9:
            return r3 + "] " + this.mVariable;
        }
    }

    public PriorityGoalRow(Cache r3) {
        super(r3);
        this.mTableSize = 128;
        this.mArrayGoals = new SolverVariable[128];
        this.mSortArray = new SolverVariable[128];
        this.mNumGoals = 0;
        this.mAccessor = new GoalVariableAccessor(this, this);
        this.mCache = r3;
    }

    static /* synthetic */ void access$000(PriorityGoalRow r3, SolverVariable r4) {
        r3.removeGoal(r4);
    }

    private void addToGoal(SolverVariable r6) {
        int r3 = this.mNumGoals + 1;
        SolverVariable[] r4 = this.mArrayGoals;
        if (r3 <= r4.length) goto L5;
        SolverVariable[] r5 = (SolverVariable[]) Arrays.copyOf(r4, r4.length * 2);
        this.mArrayGoals = r5;
        this.mSortArray = (SolverVariable[]) Arrays.copyOf(r5, r5.length * 2);
    L5:
        SolverVariable[] r7 = this.mArrayGoals;
        int r8 = this.mNumGoals;
        r7[r8] = r6;
        int r9 = r8 + 1;
        this.mNumGoals = r9;
        if (r9 > 1) goto L8;
    L17:
        r6.inGoal = true;
        r6.addToRow(this);
        return;
    L8:
        if (r7[r8].id <= r6.id) goto L17;
        int r10 = 0;
        int r11 = 0;
    L10:
        int r12 = this.mNumGoals;
        if (r11 >= r12) goto L13;
        this.mSortArray[r11] = this.mArrayGoals[r11];
        r11 = r11 + 1;
        goto L10
    L13:
        Arrays.sort(this.mSortArray, 0, r12, new AnonymousClass1(this));
    L15:
        if (r10 >= this.mNumGoals) goto L17;
        this.mArrayGoals[r10] = this.mSortArray[r10];
        r10 = r10 + 1;
        goto L15
    }

    private void removeGoal(SolverVariable r6) {
        int r3 = 0;
    L4:
        if (r3 >= this.mNumGoals) goto L13;
        if (this.mArrayGoals[r3] == r6) goto L7;
        r3 = r3 + 1;
    L7:
        int r4 = this.mNumGoals;
        if (r3 >= (r4 - 1)) goto L10;
        SolverVariable[] r5 = this.mArrayGoals;
        int r7 = r3 + 1;
        r5[r3] = r5[r7];
        r3 = r7;
        goto L7
    L10:
        this.mNumGoals = r4 - 1;
        r6.inGoal = false;
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void addError(SolverVariable r4) {
        this.mAccessor.init(r4);
        this.mAccessor.reset();
        r4.mGoalStrengthVector[r4.strength] = 1.0f;
        addToGoal(r4);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.mNumGoals = 0;
        this.mConstantValue = 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getPivotCandidate(LinearSystem r5, boolean[] r6) {
        int r3 = 0;
        int r4 = -1;
    L4:
        if (r3 >= this.mNumGoals) goto L17;
        SolverVariable r7 = this.mArrayGoals[r3];
        if (r6[r7.id] == true) goto L16;
        this.mAccessor.init(r7);
        if (r4 != (-1)) goto L14;
        if (this.mAccessor.isNegative() == false) goto L16;
    L15:
        r4 = r3;
        goto L16
    L14:
        if (this.mAccessor.isSmallerThan(this.mArrayGoals[r4]) == true) goto L15;
    L16:
        r3 = r3 + 1;
        goto L4
    L17:
        if (r4 != (-1)) goto L21;
        return null;
    L21:
        return this.mArrayGoals[r4];
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        if (this.mNumGoals != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public String toString() {
        String r3 = " goal -> (" + this.mConstantValue + ") : ";
        int r4 = 0;
    L4:
        if (r4 >= this.mNumGoals) goto L6;
        this.mAccessor.init(this.mArrayGoals[r4]);
        r3 = r3 + this.mAccessor + " ";
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(LinearSystem r6, ArrayRow r7, boolean r8) {
        SolverVariable r9 = r7.mVariable;
        if (r9 != null) goto L5;
        return;
    L5:
        ArrayRow.ArrayRowVariables r10 = r7.variables;
        int r3 = r10.getCurrentSize();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        SolverVariable r5 = r10.getVariable(r4);
        float r11 = r10.getVariableValue(r4);
        this.mAccessor.init(r5);
        if (this.mAccessor.addToGoal(r9, r11) == false) goto L10;
        addToGoal(r5);
    L10:
        this.mConstantValue += r7.mConstantValue * r11;
        r4 = r4 + 1;
        goto L6
    L11:
        removeGoal(r9);
    }
}
