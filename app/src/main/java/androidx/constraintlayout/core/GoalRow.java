package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes.dex */
public class GoalRow extends ArrayRow {
    public GoalRow(Cache r3) {
        super(r3);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void addError(SolverVariable r3) {
        super.addError(r3);
        r3.usageInRowCount--;
    }
}
