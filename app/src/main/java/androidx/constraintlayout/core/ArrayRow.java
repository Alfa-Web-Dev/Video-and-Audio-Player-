package androidx.constraintlayout.core;

import com.facebook.appevents.UserDataStore;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {
    private static final boolean DEBUG = false;
    private static final boolean FULL_NEW_CHECK = false;
    float mConstantValue;
    boolean mIsSimpleDefinition;
    boolean mUsed;
    SolverVariable mVariable;
    ArrayList<SolverVariable> mVariablesToUpdate;
    public ArrayRowVariables variables;

    public interface ArrayRowVariables {
        void add(SolverVariable r3, float r4, boolean r5);

        void clear();

        boolean contains(SolverVariable r3);

        void display();

        void divideByAmount(float r3);

        float get(SolverVariable r3);

        int getCurrentSize();

        SolverVariable getVariable(int r3);

        float getVariableValue(int r3);

        int indexOf(SolverVariable r3);

        void invert();

        void put(SolverVariable r3, float r4);

        float remove(SolverVariable r3, boolean r4);

        int sizeInBytes();

        float use(ArrayRow r3, boolean r4);
    }

    public ArrayRow() {
        this.mVariable = null;
        this.mConstantValue = 0.0f;
        this.mUsed = false;
        this.mVariablesToUpdate = new ArrayList();
        this.mIsSimpleDefinition = false;
    }

    private boolean isNew(SolverVariable r3, LinearSystem r4) {
        if (r3.usageInRowCount > 1) goto L5;
        return true;
    L5:
        return false;
    }

    private SolverVariable pickPivotInVariables(boolean[] r10, SolverVariable r11) {
        int r3 = this.variables.getCurrentSize();
        SolverVariable r4 = null;
        int r5 = 0;
        float r6 = 0.0f;
    L3:
        if (r5 >= r3) goto L19;
        float r7 = this.variables.getVariableValue(r5);
        if (r7 >= 0.0f) goto L18;
        SolverVariable r8 = this.variables.getVariable(r5);
        if (r10 != null) goto L9;
    L10:
        if (r8 == r11) goto L18;
        SolverVariable.Type r9 = r8.mType;
        if (r9 == SolverVariable.Type.SLACK) goto L16;
        if (r9 != SolverVariable.Type.ERROR) goto L18;
    L16:
        if (r7 >= r6) goto L18;
        r6 = r7;
        r4 = r8;
        goto L18
    L9:
        if (r10[r8.id] == false) goto L10;
    L18:
        r5 = r5 + 1;
        goto L3
    L19:
        return r4;
    }

    public ArrayRow addError(LinearSystem r4, int r5) {
        this.variables.put(r4.createErrorVariable(r5, "ep"), 1.0f);
        this.variables.put(r4.createErrorVariable(r5, UserDataStore.EMAIL), -1.0f);
        return this;
    }

    ArrayRow addSingleError(SolverVariable r3, int r4) {
        this.variables.put(r3, r4);
        return this;
    }

    boolean chooseSubject(LinearSystem r3) {
        SolverVariable r4 = chooseSubjectInVariables(r3);
        if (r4 != null) goto L5;
        boolean r5 = true;
    L7:
        if (this.variables.getCurrentSize() != 0) goto L9;
        this.mIsSimpleDefinition = true;
    L9:
        return r5;
    L5:
        pivot(r4);
        r5 = false;
        goto L7
    }

    SolverVariable chooseSubjectInVariables(LinearSystem r15) {
        int r3 = this.variables.getCurrentSize();
        SolverVariable r4 = null;
        float r7 = 0.0f;
        float r8 = 0.0f;
        int r5 = 0;
        boolean r6 = false;
        boolean r9 = false;
        SolverVariable r10 = null;
    L3:
        if (r5 >= r3) goto L30;
        float r11 = this.variables.getVariableValue(r5);
        SolverVariable r12 = this.variables.getVariable(r5);
        if (r12.mType != SolverVariable.Type.UNRESTRICTED) goto L16;
        if (r4 != null) goto L10;
        boolean r13 = isNew(r12, r15);
    L8:
        r6 = r13;
        r7 = r11;
        r4 = r12;
    L29:
        r5 = r5 + 1;
        goto L3
    L10:
        if (r7 <= r11) goto L12;
        r13 = isNew(r12, r15);
        goto L8
    L12:
        if (r6 == true) goto L29;
        if (isNew(r12, r15) == false) goto L29;
        r7 = r11;
        r4 = r12;
        r6 = true;
        goto L29
    L16:
        if (r4 != null) goto L29;
        if (r11 >= 0.0f) goto L29;
        if (r10 != null) goto L23;
        boolean r14 = isNew(r12, r15);
    L21:
        r9 = r14;
        r8 = r11;
        r10 = r12;
        goto L29
    L23:
        if (r8 <= r11) goto L25;
        r14 = isNew(r12, r15);
        goto L21
    L25:
        if (r9 == true) goto L29;
        if (isNew(r12, r15) == false) goto L29;
        r8 = r11;
        r10 = r12;
        r9 = true;
        goto L29
    L30:
        if (r4 == null) goto L32;
        return r4;
    L32:
        return r10;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.variables.clear();
        this.mVariable = null;
        this.mConstantValue = 0.0f;
    }

    ArrayRow createRowCentering(SolverVariable r6, SolverVariable r7, int r8, float r9, SolverVariable r10, SolverVariable r11, int r12) {
        if (r7 != r10) goto L7;
        this.variables.put(r6, 1.0f);
        this.variables.put(r11, 1.0f);
        this.variables.put(r7, -2.0f);
        return this;
    L7:
        if (r9 != 0.5f) goto L14;
        this.variables.put(r6, 1.0f);
        this.variables.put(r7, -1.0f);
        this.variables.put(r10, -1.0f);
        this.variables.put(r11, 1.0f);
        if (r8 > 0) goto L11;
        if (r12 > 0) goto L11;
    L25:
        return this;
    L11:
        this.mConstantValue = (-r8) + r12;
        return this;
    L14:
        if (r9 > 0.0f) goto L18;
        this.variables.put(r6, -1.0f);
        this.variables.put(r7, 1.0f);
        this.mConstantValue = r8;
        return this;
    L18:
        if (r9 < 1.0f) goto L21;
        this.variables.put(r11, -1.0f);
        this.variables.put(r10, 1.0f);
        this.mConstantValue = -r12;
        return this;
    L21:
        float r3 = 1.0f - r9;
        this.variables.put(r6, r3 * 1.0f);
        this.variables.put(r7, r3 * (-1.0f));
        this.variables.put(r10, (-1.0f) * r9);
        this.variables.put(r11, 1.0f * r9);
        if (r8 > 0) goto L26;
        if (r12 <= 0) goto L25;
    L26:
        this.mConstantValue = ((-r8) * r3) + (r12 * r9);
        return this;
    }

    ArrayRow createRowDefinition(SolverVariable r3, int r4) {
        this.mVariable = r3;
        float r5 = r4;
        r3.computedValue = r5;
        this.mConstantValue = r5;
        this.mIsSimpleDefinition = true;
        return this;
    }

    ArrayRow createRowDimensionPercent(SolverVariable r3, SolverVariable r4, float r5) {
        this.variables.put(r3, -1.0f);
        this.variables.put(r4, r5);
        return this;
    }

    public ArrayRow createRowDimensionRatio(SolverVariable r3, SolverVariable r4, SolverVariable r5, SolverVariable r6, float r7) {
        this.variables.put(r3, -1.0f);
        this.variables.put(r4, 1.0f);
        this.variables.put(r5, r7);
        this.variables.put(r6, -r7);
        return this;
    }

    public ArrayRow createRowEqualDimension(float r4, float r5, float r6, SolverVariable r7, int r8, SolverVariable r9, int r10, SolverVariable r11, int r12, SolverVariable r13, int r14) {
        if (r5 != 0.0f) goto L5;
    L9:
        this.mConstantValue = (((-r8) - r10) + r12) + r14;
        this.variables.put(r7, 1.0f);
        this.variables.put(r9, -1.0f);
        this.variables.put(r13, 1.0f);
        this.variables.put(r11, -1.0f);
        return this;
    L5:
        if (r4 == r6) goto L9;
        float r15 = (r4 / r5) / (r6 / r5);
        this.mConstantValue = (((-r8) - r10) + (r12 * r15)) + (r14 * r15);
        this.variables.put(r7, 1.0f);
        this.variables.put(r9, -1.0f);
        this.variables.put(r13, r15);
        this.variables.put(r11, -r15);
        return this;
    }

    public ArrayRow createRowEqualMatchDimensions(float r5, float r6, float r7, SolverVariable r8, SolverVariable r9, SolverVariable r10, SolverVariable r11) {
        this.mConstantValue = 0.0f;
        if (r6 != 0.0f) goto L5;
    L17:
        this.variables.put(r8, 1.0f);
        this.variables.put(r9, -1.0f);
        this.variables.put(r11, 1.0f);
        this.variables.put(r10, -1.0f);
        return this;
    L5:
        if (r5 == r7) goto L17;
        if (r5 != 0.0f) goto L12;
        this.variables.put(r8, 1.0f);
        this.variables.put(r9, -1.0f);
        return this;
    L12:
        if (r7 != 0.0f) goto L15;
        this.variables.put(r10, 1.0f);
        this.variables.put(r11, -1.0f);
        return this;
    L15:
        float r12 = (r5 / r6) / (r7 / r6);
        this.variables.put(r8, 1.0f);
        this.variables.put(r9, -1.0f);
        this.variables.put(r11, r12);
        this.variables.put(r10, -r12);
        return this;
    }

    public ArrayRow createRowEquals(SolverVariable r3, int r4) {
        if (r4 >= 0) goto L5;
        this.mConstantValue = r4 * (-1);
        this.variables.put(r3, 1.0f);
        return this;
    L5:
        this.mConstantValue = r4;
        this.variables.put(r3, -1.0f);
        return this;
    }

    public ArrayRow createRowGreaterThan(SolverVariable r3, SolverVariable r4, SolverVariable r5, int r6) {
        boolean r7 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r7 = true;
    L6:
        this.mConstantValue = r6;
    L8:
        if (r7 == true) goto L11;
        this.variables.put(r3, -1.0f);
        this.variables.put(r4, 1.0f);
        this.variables.put(r5, 1.0f);
        return this;
    L11:
        this.variables.put(r3, 1.0f);
        this.variables.put(r4, -1.0f);
        this.variables.put(r5, -1.0f);
        return this;
    }

    public ArrayRow createRowLowerThan(SolverVariable r3, SolverVariable r4, SolverVariable r5, int r6) {
        boolean r7 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r7 = true;
    L6:
        this.mConstantValue = r6;
    L8:
        if (r7 == true) goto L11;
        this.variables.put(r3, -1.0f);
        this.variables.put(r4, 1.0f);
        this.variables.put(r5, -1.0f);
        return this;
    L11:
        this.variables.put(r3, 1.0f);
        this.variables.put(r4, -1.0f);
        this.variables.put(r5, 1.0f);
        return this;
    }

    public ArrayRow createRowWithAngle(SolverVariable r3, SolverVariable r4, SolverVariable r5, SolverVariable r6, float r7) {
        this.variables.put(r5, 0.5f);
        this.variables.put(r6, 0.5f);
        this.variables.put(r3, -0.5f);
        this.variables.put(r4, -0.5f);
        this.mConstantValue = -r7;
        return this;
    }

    void ensurePositiveConstant() {
        float r3 = this.mConstantValue;
        if (r3 >= 0.0f) goto L6;
        this.mConstantValue = r3 * (-1.0f);
        this.variables.invert();
        return;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getKey() {
        return this.mVariable;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getPivotCandidate(LinearSystem r3, boolean[] r4) {
        return pickPivotInVariables(r4, null);
    }

    boolean hasKeyVariable() {
        SolverVariable r3 = this.mVariable;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.mType != SolverVariable.Type.UNRESTRICTED) goto L7;
        return true;
    L7:
        if (this.mConstantValue < 0.0f) goto L13;
        return true;
    L13:
        return false;
    }

    boolean hasVariable(SolverVariable r3) {
        return this.variables.contains(r3);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void initFromRow(LinearSystem.Row r6) {
        if ((r6 instanceof ArrayRow) == false) goto L8;
        ArrayRow r7 = (ArrayRow) r6;
        this.mVariable = null;
        this.variables.clear();
        int r3 = 0;
    L6:
        if (r3 >= r7.variables.getCurrentSize()) goto L10;
        SolverVariable r4 = r7.variables.getVariable(r3);
        float r5 = r7.variables.getVariableValue(r3);
        this.variables.add(r4, r5, true);
        r3 = r3 + 1;
        goto L6
    L10:
        return;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        if (this.mVariable == null) goto L5;
        return false;
    L5:
        if (this.mConstantValue == 0.0f) goto L7;
        return false;
    L7:
        if (this.variables.getCurrentSize() != 0) goto L13;
        return true;
    L13:
        return false;
    }

    public SolverVariable pickPivot(SolverVariable r3) {
        return pickPivotInVariables(null, r3);
    }

    void pivot(SolverVariable r4) {
        SolverVariable r3 = this.mVariable;
        if (r3 == null) goto L5;
        this.variables.put(r3, -1.0f);
        this.mVariable.mDefinitionId = -1;
        this.mVariable = null;
    L5:
        float r5 = this.variables.remove(r4, true) * (-1.0f);
        this.mVariable = r4;
        if (r5 != 1.0f) goto L8;
        return;
    L8:
        this.mConstantValue /= r5;
        this.variables.divideByAmount(r5);
    }

    public void reset() {
        this.mVariable = null;
        this.variables.clear();
        this.mConstantValue = 0.0f;
        this.mIsSimpleDefinition = false;
    }

    int sizeInBytes() {
        if (this.mVariable == null) goto L5;
        int r3 = 4;
    L7:
        return (r3 + 8) + this.variables.sizeInBytes();
    L5:
        r3 = 0;
        goto L7
    }

    String toReadableString() {
        if (this.mVariable != null) goto L5;
        String r3 = "0";
    L6:
        String r4 = r3 + " = ";
        int r5 = 0;
        if (this.mConstantValue == 0.0f) goto L9;
        r4 = r4 + this.mConstantValue;
        boolean r6 = true;
    L10:
        int r7 = this.variables.getCurrentSize();
    L11:
        if (r5 >= r7) goto L33;
        SolverVariable r8 = this.variables.getVariable(r5);
        if (r8 == null) goto L32;
        float r9 = this.variables.getVariableValue(r5);
        if (r9 == 0.0f) goto L32;
        String r10 = r8.toString();
        if (r6 == false) goto L21;
        if (r9 <= 0.0f) goto L26;
        r4 = r4 + " + ";
    L28:
        if (r9 != 1.0f) goto L30;
        r4 = r4 + r10;
    L31:
        r6 = true;
        goto L32
    L30:
        r4 = r4 + r9 + " " + r10;
        goto L31
    L26:
        r4 = r4 + " - ";
    L23:
        r9 = r9 * (-1.0f);
        goto L28
    L21:
        if (r9 >= 0.0f) goto L28;
        r4 = r4 + "- ";
    L32:
        r5 = r5 + 1;
        goto L11
    L33:
        if (r6 == false) goto L35;
        return r4;
    L35:
        return r4 + "0.0";
    L9:
        r6 = false;
        goto L10
    L5:
        r3 = "" + this.mVariable;
        goto L6
    }

    public String toString() {
        return toReadableString();
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromFinalVariable(LinearSystem r4, SolverVariable r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isFinalValue == false) goto L18;
        this.mConstantValue += r5.computedValue * this.variables.get(r5);
        this.variables.remove(r5, r6);
        if (r6 == false) goto L10;
        r5.removeFromRow(this);
    L10:
        if (LinearSystem.SIMPLIFY_SYNONYMS == true) goto L12;
        return;
    L12:
        if (this.variables.getCurrentSize() != 0) goto L17;
        this.mIsSimpleDefinition = true;
        r4.hasSimpleDefinition = true;
        return;
    L17:
        return;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(LinearSystem r4, ArrayRow r5, boolean r6) {
        this.mConstantValue += r5.mConstantValue * this.variables.use(r5, r6);
        if (r6 == false) goto L6;
        r5.mVariable.removeFromRow(this);
    L6:
        if (LinearSystem.SIMPLIFY_SYNONYMS == true) goto L8;
        return;
    L8:
        if (this.mVariable != null) goto L10;
        return;
    L10:
        if (this.variables.getCurrentSize() != 0) goto L15;
        this.mIsSimpleDefinition = true;
        r4.hasSimpleDefinition = true;
        return;
    }

    public void updateFromSynonymVariable(LinearSystem r4, SolverVariable r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.mIsSynonym == false) goto L18;
        float r3 = this.variables.get(r5);
        this.mConstantValue += r5.mSynonymDelta * r3;
        this.variables.remove(r5, r6);
        if (r6 == false) goto L9;
        r5.removeFromRow(this);
    L9:
        this.variables.add(r4.mCache.mIndexedVariables[r5.mSynonym], r3, r6);
        if (LinearSystem.SIMPLIFY_SYNONYMS == true) goto L12;
        return;
    L12:
        if (this.variables.getCurrentSize() != 0) goto L17;
        this.mIsSimpleDefinition = true;
        r4.hasSimpleDefinition = true;
        return;
    L17:
        return;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromSystem(LinearSystem r9) {
        if (r9.mRows.length == 0) goto L56;
        boolean r3 = false;
    L7:
        if (r3 == true) goto L33;
        int r4 = this.variables.getCurrentSize();
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L18;
        SolverVariable r6 = this.variables.getVariable(r5);
        if (r6.mDefinitionId == (-1)) goto L13;
    L16:
        this.mVariablesToUpdate.add(r6);
    L17:
        r5 = r5 + 1;
        goto L9
    L13:
        if (r6.isFinalValue == true) goto L16;
        if (r6.mIsSynonym == false) goto L17;
    L18:
        int r7 = this.mVariablesToUpdate.size();
        if (r7 > 0) goto L20;
        r3 = true;
        goto L7
    L20:
        int r8 = 0;
    L21:
        if (r8 >= r7) goto L30;
        SolverVariable r10 = this.mVariablesToUpdate.get(r8);
        if (r10.isFinalValue == false) goto L26;
        updateFromFinalVariable(r9, r10, true);
    L29:
        r8 = r8 + 1;
        goto L21
    L26:
        if (r10.mIsSynonym == false) goto L28;
        updateFromSynonymVariable(r9, r10, true);
        goto L29
    L28:
        updateFromRow(r9, r9.mRows[r10.mDefinitionId], true);
        goto L29
    L30:
        this.mVariablesToUpdate.clear();
        goto L7
    L33:
        if (LinearSystem.SIMPLIFY_SYNONYMS == true) goto L35;
        return;
    L35:
        if (this.mVariable != null) goto L37;
        return;
    L37:
        if (this.variables.getCurrentSize() != 0) goto L55;
        this.mIsSimpleDefinition = true;
        r9.hasSimpleDefinition = true;
        return;
    L55:
        return;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void addError(SolverVariable r4) {
        int r3 = r4.strength;
        float r5 = 1.0f;
        if (r3 != 1) goto L6;
    L17:
        this.variables.put(r4, r5);
        return;
    L6:
        if (r3 != 2) goto L9;
        r5 = 1000.0f;
        goto L17
    L9:
        if (r3 != 3) goto L12;
        r5 = 1000000.0f;
        goto L17
    L12:
        if (r3 != 4) goto L15;
        r5 = 1.0E9f;
        goto L17
    L15:
        if (r3 != 5) goto L17;
        r5 = 1.0E12f;
        goto L17
    }

    public ArrayRow createRowEquals(SolverVariable r3, SolverVariable r4, int r5) {
        boolean r6 = false;
        if (r5 == 0) goto L8;
        if (r5 >= 0) goto L6;
        r5 = r5 * (-1);
        r6 = true;
    L6:
        this.mConstantValue = r5;
    L8:
        if (r6 == true) goto L11;
        this.variables.put(r3, -1.0f);
        this.variables.put(r4, 1.0f);
        return this;
    L11:
        this.variables.put(r3, 1.0f);
        this.variables.put(r4, -1.0f);
        return this;
    }

    public ArrayRow(Cache r3) {
        this.mVariable = null;
        this.mConstantValue = 0.0f;
        this.mUsed = false;
        this.mVariablesToUpdate = new ArrayList();
        this.mIsSimpleDefinition = false;
        this.variables = new ArrayLinkedVariables(this, r3);
    }

    public ArrayRow createRowGreaterThan(SolverVariable r3, int r4, SolverVariable r5) {
        this.mConstantValue = r4;
        this.variables.put(r3, -1.0f);
        return this;
    }
}
