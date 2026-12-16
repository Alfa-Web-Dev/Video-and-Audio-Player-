package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    private static final boolean HASH = true;
    private static float sEpsilon = 0.001f;
    protected final Cache mCache;
    int mCount;
    private int mHashSize;
    int mHead;
    int[] mKeys;
    int[] mNext;
    int[] mNextKeys;
    private final int mNone;
    int[] mPrevious;
    private final ArrayRow mRow;
    private int mSize;
    float[] mValues;
    int[] mVariables;

    static {
    }

    SolverVariableValues(ArrayRow r4, Cache r5) {
        this.mNone = -1;
        this.mSize = 16;
        this.mHashSize = 16;
        this.mKeys = new int[16];
        this.mNextKeys = new int[16];
        this.mVariables = new int[16];
        this.mValues = new float[16];
        this.mPrevious = new int[16];
        this.mNext = new int[16];
        this.mCount = 0;
        this.mHead = -1;
        this.mRow = r4;
        this.mCache = r5;
        clear();
    }

    private void addToHashMap(SolverVariable r4, int r5) {
        int r6 = r4.id % this.mHashSize;
        int[] r3 = this.mKeys;
        int r7 = r3[r6];
        if (r7 != (-1)) goto L5;
        r3[r6] = r5;
    L9:
        this.mNextKeys[r5] = -1;
        return;
    L5:
        int[] r8 = this.mNextKeys;
        int r9 = r8[r7];
        if (r9 == (-1)) goto L8;
        r7 = r9;
        goto L5
    L8:
        r8[r7] = r5;
        goto L9
    }

    private void addVariable(int r3, SolverVariable r4, float r5) {
        this.mVariables[r3] = r4.id;
        this.mValues[r3] = r5;
        this.mPrevious[r3] = -1;
        this.mNext[r3] = -1;
        r4.addToRow(this.mRow);
        r4.usageInRowCount++;
        this.mCount++;
    }

    private void displayHash() {
        int r3 = 0;
    L4:
        if (r3 >= this.mHashSize) goto L15;
        if (this.mKeys[r3] == (-1)) goto L14;
        String r4 = hashCode() + " hash [" + r3 + "] => ";
        int r5 = this.mKeys[r3];
        boolean r6 = false;
    L8:
        if (r6 == true) goto L13;
        r4 = r4 + " " + this.mVariables[r5];
        int r7 = this.mNextKeys[r5];
        if (r7 != (-1)) goto L11;
        r6 = true;
        goto L8
    L11:
        r5 = r7;
        goto L8
    L13:
        System.out.println(r4);
    L14:
        r3 = r3 + 1;
        goto L4
    }

    private int findEmptySlot() {
        int r3 = 0;
    L4:
        if (r3 >= this.mSize) goto L9;
        if (this.mVariables[r3] == (-1)) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r3;
    L9:
        return -1;
    }

    private void increaseSize() {
        int r3 = this.mSize * 2;
        this.mVariables = Arrays.copyOf(this.mVariables, r3);
        this.mValues = Arrays.copyOf(this.mValues, r3);
        this.mPrevious = Arrays.copyOf(this.mPrevious, r3);
        this.mNext = Arrays.copyOf(this.mNext, r3);
        this.mNextKeys = Arrays.copyOf(this.mNextKeys, r3);
        int r4 = this.mSize;
    L3:
        if (r4 >= r3) goto L5;
        this.mVariables[r4] = -1;
        this.mNextKeys[r4] = -1;
        r4 = r4 + 1;
        goto L3
    L5:
        this.mSize = r3;
    }

    private void insertVariable(int r4, SolverVariable r5, float r6) {
        int r3 = findEmptySlot();
        addVariable(r3, r5, r6);
        if (r4 == (-1)) goto L5;
        this.mPrevious[r3] = r4;
        int[] r7 = this.mNext;
        r7[r3] = r7[r4];
        r7[r4] = r3;
    L9:
        int r8 = this.mNext[r3];
        if (r8 == (-1)) goto L12;
        this.mPrevious[r8] = r3;
    L12:
        addToHashMap(r5, r3);
        return;
    L5:
        this.mPrevious[r3] = -1;
        if (this.mCount <= 0) goto L8;
        this.mNext[r3] = this.mHead;
        this.mHead = r3;
        goto L9
    L8:
        this.mNext[r3] = -1;
        goto L9
    }

    private void removeFromHashMap(SolverVariable r6) {
        int r7 = r6.id;
        int r3 = r7 % this.mHashSize;
        int[] r4 = this.mKeys;
        int r5 = r4[r3];
        if (r5 != (-1)) goto L6;
        return;
    L6:
        if (this.mVariables[r5] != r7) goto L9;
        int[] r8 = this.mNextKeys;
        r4[r3] = r8[r5];
        r8[r5] = -1;
        return;
    L9:
        int[] r9 = this.mNextKeys;
        int r10 = r9[r5];
        if (r10 == (-1)) goto L14;
        if (this.mVariables[r10] == r7) goto L14;
        r5 = r10;
    L14:
        if (r10 != (-1)) goto L16;
        return;
    L16:
        if (this.mVariables[r10] != r7) goto L22;
        r9[r5] = r9[r10];
        r9[r10] = -1;
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(SolverVariable r5, float r6, boolean r7) {
        float r3 = sEpsilon;
        if (r6 > (-r3)) goto L5;
    L7:
        int r4 = indexOf(r5);
        if (r4 != (-1)) goto L11;
        put(r5, r6);
        return;
    L11:
        float[] r8 = this.mValues;
        float r9 = r8[r4] + r6;
        r8[r4] = r9;
        float r10 = sEpsilon;
        if (r9 > (-r10)) goto L14;
        return;
    L14:
        if (r9 >= r10) goto L18;
        r8[r4] = 0.0f;
        remove(r5, r7);
        return;
    L18:
        return;
    L5:
        if (r6 >= r3) goto L7;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int r3 = this.mCount;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        SolverVariable r5 = getVariable(r4);
        if (r5 == null) goto L7;
        r5.removeFromRow(this.mRow);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        int r6 = 0;
    L10:
        if (r6 >= this.mSize) goto L12;
        this.mVariables[r6] = -1;
        this.mNextKeys[r6] = -1;
        r6 = r6 + 1;
        goto L10
    L12:
        int r7 = 0;
    L14:
        if (r7 >= this.mHashSize) goto L16;
        this.mKeys[r7] = -1;
        r7 = r7 + 1;
        goto L14
    L16:
        this.mCount = 0;
        this.mHead = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(SolverVariable r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        int r3 = this.mCount;
        System.out.print("{ ");
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        SolverVariable r5 = getVariable(r4);
        if (r5 == null) goto L8;
        System.out.print(r5 + " = " + getVariableValue(r4) + " ");
    L8:
        r4 = r4 + 1;
        goto L3
    L9:
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void divideByAmount(float r6) {
        int r3 = this.mCount;
        int r4 = this.mHead;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        float[] r7 = this.mValues;
        r7[r4] = r7[r4] / r6;
        r4 = this.mNext[r4];
        if (r4 == (-1)) goto L11;
        r5 = r5 + 1;
        goto L3
    L11:
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float get(SolverVariable r3) {
        int r4 = indexOf(r3);
        if (r4 != (-1)) goto L5;
        return 0.0f;
    L5:
        return this.mValues[r4];
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        return this.mCount;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public SolverVariable getVariable(int r7) {
        int r3 = this.mCount;
        if (r3 != 0) goto L5;
        return null;
    L5:
        int r4 = this.mHead;
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L16;
        if (r5 != r7) goto L12;
        if (r4 == (-1)) goto L12;
        return this.mCache.mIndexedVariables[this.mVariables[r4]];
    L12:
        r4 = this.mNext[r4];
        if (r4 == (-1)) goto L16;
        r5 = r5 + 1;
    L16:
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int r5) {
        int r3 = this.mCount;
        int r4 = this.mHead;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L11;
        if (r6 == r5) goto L6;
        r4 = this.mNext[r4];
        if (r4 == (-1)) goto L16;
        r6 = r6 + 1;
        goto L3
    L16:
        return 0.0f;
    L6:
        return this.mValues[r4];
    L11:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(SolverVariable r4) {
        if (this.mCount == 0) goto L22;
        if (r4 == null) goto L22;
        int r5 = r4.id;
        int r3 = r5 % this.mHashSize;
        int r6 = this.mKeys[r3];
        if (r6 != (-1)) goto L10;
        return -1;
    L10:
        if (this.mVariables[r6] != r5) goto L12;
        return r6;
    L12:
        r6 = this.mNextKeys[r6];
        if (r6 == (-1)) goto L17;
        if (this.mVariables[r6] != r5) goto L12;
    L17:
        if (r6 != (-1)) goto L20;
        return -1;
    L20:
        if (this.mVariables[r6] != r5) goto L22;
        return r6;
    L22:
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        int r3 = this.mCount;
        int r4 = this.mHead;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        float[] r6 = this.mValues;
        r6[r4] = r6[r4] * (-1.0f);
        r4 = this.mNext[r4];
        if (r4 == (-1)) goto L11;
        r5 = r5 + 1;
        goto L3
    L11:
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void put(SolverVariable r8, float r9) {
        float r3 = sEpsilon;
        if (r9 > (-r3)) goto L5;
    L8:
        int r4 = 0;
        if (this.mCount != 0) goto L12;
        addVariable(0, r8, r9);
        addToHashMap(r8, 0);
        this.mHead = 0;
        return;
    L12:
        int r5 = indexOf(r8);
        if (r5 == (-1)) goto L17;
        this.mValues[r5] = r9;
        return;
    L17:
        if ((this.mCount + 1) < this.mSize) goto L19;
        increaseSize();
    L19:
        int r6 = this.mCount;
        int r7 = this.mHead;
        int r10 = -1;
    L20:
        if (r4 >= r6) goto L31;
        int r11 = this.mVariables[r7];
        int r12 = r8.id;
        if (r11 == r12) goto L23;
        if (r11 >= r12) goto L27;
        r10 = r7;
    L27:
        r7 = this.mNext[r7];
        if (r7 == (-1)) goto L31;
        r4 = r4 + 1;
        goto L20
    L23:
        this.mValues[r7] = r9;
        return;
    L31:
        insertVariable(r10, r8, r9);
        return;
    L5:
        if (r9 >= r3) goto L8;
        remove(r8, true);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float remove(SolverVariable r8, boolean r9) {
        int r3 = indexOf(r8);
        if (r3 != (-1)) goto L6;
        return 0.0f;
    L6:
        removeFromHashMap(r8);
        float r4 = this.mValues[r3];
        if (this.mHead != r3) goto L9;
        this.mHead = this.mNext[r3];
    L9:
        this.mVariables[r3] = -1;
        int[] r5 = this.mPrevious;
        int r6 = r5[r3];
        if (r6 == (-1)) goto L12;
        int[] r7 = this.mNext;
        r7[r6] = r7[r3];
    L12:
        int r10 = this.mNext[r3];
        if (r10 == (-1)) goto L15;
        r5[r10] = r5[r3];
    L15:
        this.mCount--;
        r8.usageInRowCount--;
        if (r9 == false) goto L18;
        r8.removeFromRow(this.mRow);
    L18:
        return r4;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        return 0;
    }

    public String toString() {
        String r3 = hashCode() + " { ";
        int r4 = this.mCount;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L18;
        SolverVariable r6 = getVariable(r5);
        if (r6 == null) goto L16;
        String r7 = r3 + r6 + " = " + getVariableValue(r5) + " ";
        int r8 = indexOf(r6);
        String r9 = r7 + "[p: ";
        if (this.mPrevious[r8] == (-1)) goto L10;
        String r10 = r9 + this.mCache.mIndexedVariables[this.mVariables[this.mPrevious[r8]]];
    L11:
        String r11 = r10 + ", n: ";
        if (this.mNext[r8] == (-1)) goto L14;
        String r12 = r11 + this.mCache.mIndexedVariables[this.mVariables[this.mNext[r8]]];
    L15:
        r3 = r12 + "]";
        goto L16
    L14:
        r12 = r11 + "none";
        goto L15
    L10:
        r10 = r9 + "none";
    L16:
        r5 = r5 + 1;
        goto L3
    L18:
        return r3 + " }";
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(ArrayRow r8, boolean r9) {
        float r3 = get(r8.mVariable);
        remove(r8.mVariable, r9);
        SolverVariableValues r10 = (SolverVariableValues) r8.variables;
        int r4 = r10.getCurrentSize();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L8;
        int r7 = r10.mVariables[r6];
        if (r7 == (-1)) goto L7;
        add(this.mCache.mIndexedVariables[r7], r10.mValues[r6] * r3, r9);
        r5 = r5 + 1;
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r3;
    }
}
