package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    static final int NONE = -1;
    private static float sEpsilon = 0.001f;
    private int[] mArrayIndices;
    private int[] mArrayNextIndices;
    private float[] mArrayValues;
    protected final Cache mCache;
    private SolverVariable mCandidate;
    int mCurrentSize;
    private boolean mDidFillOnce;
    private int mHead;
    private int mLast;
    private final ArrayRow mRow;
    private int mRowSize;

    static {
    }

    ArrayLinkedVariables(ArrayRow r4, Cache r5) {
        this.mCurrentSize = 0;
        this.mRowSize = 8;
        this.mCandidate = null;
        this.mArrayIndices = new int[8];
        this.mArrayNextIndices = new int[8];
        this.mArrayValues = new float[8];
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.mRow = r4;
        this.mCache = r5;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(SolverVariable r9, float r10, boolean r11) {
        float r3 = sEpsilon;
        if (r10 > (-r3)) goto L5;
    L7:
        int r4 = this.mHead;
        if (r4 != (-1)) goto L15;
        this.mHead = 0;
        this.mArrayValues[0] = r10;
        this.mArrayIndices[0] = r9.id;
        this.mArrayNextIndices[0] = -1;
        r9.usageInRowCount++;
        r9.addToRow(this.mRow);
        this.mCurrentSize++;
        if (this.mDidFillOnce == true) goto L81;
        int r12 = this.mLast + 1;
        this.mLast = r12;
        int[] r13 = this.mArrayIndices;
        if (r12 < r13.length) goto L82;
        this.mDidFillOnce = true;
        this.mLast = r13.length - 1;
        return;
    L82:
        return;
    L81:
        return;
    L15:
        int r5 = 0;
        int r6 = -1;
    L16:
        if (r4 == (-1)) goto L42;
        if (r5 >= this.mCurrentSize) goto L42;
        int r7 = this.mArrayIndices[r4];
        int r8 = r9.id;
        if (r7 == r8) goto L21;
        if (r7 >= r8) goto L41;
        r6 = r4;
    L41:
        r4 = this.mArrayNextIndices[r4];
        r5 = r5 + 1;
        goto L16
    L21:
        float[] r14 = this.mArrayValues;
        float r15 = r14[r4] + r10;
        float r16 = sEpsilon;
        if (r15 > (-r16)) goto L24;
    L26:
        r14[r4] = r15;
        if (r15 == 0.0f) goto L29;
        return;
    L29:
        if (r4 != this.mHead) goto L31;
        this.mHead = this.mArrayNextIndices[r4];
    L32:
        if (r11 == false) goto L35;
        r9.removeFromRow(this.mRow);
    L35:
        if (this.mDidFillOnce == false) goto L37;
        this.mLast = r4;
    L37:
        r9.usageInRowCount--;
        this.mCurrentSize--;
        return;
    L31:
        int[] r17 = this.mArrayNextIndices;
        r17[r6] = r17[r4];
        goto L32
    L24:
        if (r15 >= r16) goto L26;
        r15 = 0.0f;
    L42:
        int r18 = this.mLast;
        int r19 = r18 + 1;
        if (this.mDidFillOnce == false) goto L48;
        int[] r20 = this.mArrayIndices;
        if (r20[r18] == (-1)) goto L49;
        r18 = r20.length;
    L49:
        int[] r21 = this.mArrayIndices;
        if (r18 >= r21.length) goto L52;
    L60:
        int[] r22 = this.mArrayIndices;
        if (r18 < r22.length) goto L63;
        r18 = r22.length;
        int r23 = this.mRowSize * 2;
        this.mRowSize = r23;
        this.mDidFillOnce = false;
        this.mLast = r18 - 1;
        this.mArrayValues = Arrays.copyOf(this.mArrayValues, r23);
        this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.mRowSize);
        this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.mRowSize);
    L63:
        this.mArrayIndices[r18] = r9.id;
        this.mArrayValues[r18] = r10;
        if (r6 == (-1)) goto L66;
        int[] r110 = this.mArrayNextIndices;
        r110[r18] = r110[r6];
        r110[r6] = r18;
    L67:
        r9.usageInRowCount++;
        r9.addToRow(this.mRow);
        this.mCurrentSize++;
        if (this.mDidFillOnce == true) goto L70;
        this.mLast++;
    L70:
        int r24 = this.mLast;
        int[] r111 = this.mArrayIndices;
        if (r24 < r111.length) goto L84;
        this.mDidFillOnce = true;
        this.mLast = r111.length - 1;
        return;
    L84:
        return;
    L66:
        this.mArrayNextIndices[r18] = this.mHead;
        this.mHead = r18;
        goto L67
    L52:
        if (this.mCurrentSize >= r21.length) goto L60;
        int r25 = 0;
    L54:
        int[] r26 = this.mArrayIndices;
        if (r25 >= r26.length) goto L60;
        if (r26[r25] == (-1)) goto L58;
        r25 = r25 + 1;
        goto L54
    L58:
        r18 = r25;
        goto L60
    L48:
        r18 = r19;
        goto L49
    L5:
        if (r10 >= r3) goto L7;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void clear() {
        int r3 = this.mHead;
        int r4 = 0;
    L4:
        if (r3 == (-1)) goto L11;
        if (r4 >= this.mCurrentSize) goto L11;
        SolverVariable r5 = this.mCache.mIndexedVariables[this.mArrayIndices[r3]];
        if (r5 == null) goto L10;
        r5.removeFromRow(this.mRow);
    L10:
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
    L11:
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.mCurrentSize = 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(SolverVariable r7) {
        int r3 = this.mHead;
        if (r3 != (-1)) goto L5;
        return false;
    L5:
        int r4 = 0;
    L6:
        if (r3 == (-1)) goto L14;
        if (r4 >= this.mCurrentSize) goto L14;
        if (this.mArrayIndices[r3] == r7.id) goto L11;
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L6
    L11:
        return true;
    L14:
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        int r3 = this.mCurrentSize;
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
    public void divideByAmount(float r5) {
        int r3 = this.mHead;
        int r4 = 0;
    L4:
        if (r3 == (-1)) goto L8;
        if (r4 >= this.mCurrentSize) goto L11;
        float[] r6 = this.mArrayValues;
        r6[r3] = r6[r3] / r5;
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L4
    L11:
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float get(SolverVariable r5) {
        int r3 = this.mHead;
        int r4 = 0;
    L4:
        if (r3 == (-1)) goto L12;
        if (r4 >= this.mCurrentSize) goto L17;
        if (this.mArrayIndices[r3] == r5.id) goto L10;
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L4
    L10:
        return this.mArrayValues[r3];
    L17:
        return 0.0f;
    L12:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        return this.mCurrentSize;
    }

    public int getHead() {
        return this.mHead;
    }

    public final int getId(int r3) {
        return this.mArrayIndices[r3];
    }

    public final int getNextIndice(int r3) {
        return this.mArrayNextIndices[r3];
    }

    SolverVariable getPivotCandidate() {
        SolverVariable r3 = this.mCandidate;
        if (r3 != null) goto L18;
        int r4 = this.mHead;
        int r5 = 0;
        SolverVariable r6 = null;
    L6:
        if (r4 == (-1)) goto L17;
        if (r5 >= this.mCurrentSize) goto L17;
        if (this.mArrayValues[r4] >= 0.0f) goto L16;
        SolverVariable r7 = this.mCache.mIndexedVariables[this.mArrayIndices[r4]];
        if (r6 != null) goto L14;
    L15:
        r6 = r7;
        goto L16
    L14:
        if (r6.strength < r7.strength) goto L15;
    L16:
        r4 = this.mArrayNextIndices[r4];
        r5 = r5 + 1;
    L17:
        return r6;
    L18:
        return r3;
    }

    public final float getValue(int r3) {
        return this.mArrayValues[r3];
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public SolverVariable getVariable(int r4) {
        int r3 = this.mHead;
        int r5 = 0;
    L4:
        if (r3 == (-1)) goto L11;
        if (r5 >= this.mCurrentSize) goto L16;
        if (r5 == r4) goto L9;
        r3 = this.mArrayNextIndices[r3];
        r5 = r5 + 1;
        goto L4
    L9:
        return this.mCache.mIndexedVariables[this.mArrayIndices[r3]];
    L16:
        return null;
    L11:
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int r4) {
        int r3 = this.mHead;
        int r5 = 0;
    L4:
        if (r3 == (-1)) goto L11;
        if (r5 >= this.mCurrentSize) goto L16;
        if (r5 == r4) goto L9;
        r3 = this.mArrayNextIndices[r3];
        r5 = r5 + 1;
        goto L4
    L9:
        return this.mArrayValues[r3];
    L16:
        return 0.0f;
    L11:
        return 0.0f;
    }

    boolean hasAtLeastOnePositiveVariable() {
        int r3 = this.mHead;
        int r4 = 0;
    L4:
        if (r3 == (-1)) goto L12;
        if (r4 >= this.mCurrentSize) goto L12;
        if (this.mArrayValues[r3] > 0.0f) goto L9;
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L4
    L9:
        return true;
    L12:
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(SolverVariable r6) {
        int r3 = this.mHead;
        if (r3 != (-1)) goto L5;
        return -1;
    L5:
        int r4 = 0;
    L6:
        if (r3 == (-1)) goto L13;
        if (r4 >= this.mCurrentSize) goto L13;
        if (this.mArrayIndices[r3] == r6.id) goto L11;
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L6
    L11:
        return r3;
    L13:
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        int r3 = this.mHead;
        int r4 = 0;
    L4:
        if (r3 == (-1)) goto L8;
        if (r4 >= this.mCurrentSize) goto L11;
        float[] r5 = this.mArrayValues;
        r5[r3] = r5[r3] * (-1.0f);
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L4
    L11:
        return;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void put(SolverVariable r9, float r10) {
        if (r10 != 0.0f) goto L6;
        remove(r9, true);
        return;
    L6:
        int r3 = this.mHead;
        if (r3 != (-1)) goto L14;
        this.mHead = 0;
        this.mArrayValues[0] = r10;
        this.mArrayIndices[0] = r9.id;
        this.mArrayNextIndices[0] = -1;
        r9.usageInRowCount++;
        r9.addToRow(this.mRow);
        this.mCurrentSize++;
        if (this.mDidFillOnce == true) goto L67;
        int r11 = this.mLast + 1;
        this.mLast = r11;
        int[] r12 = this.mArrayIndices;
        if (r11 < r12.length) goto L68;
        this.mDidFillOnce = true;
        this.mLast = r12.length - 1;
        return;
    L68:
        return;
    L67:
        return;
    L14:
        int r4 = 0;
        int r5 = -1;
    L15:
        if (r3 == (-1)) goto L25;
        if (r4 >= this.mCurrentSize) goto L25;
        int r6 = this.mArrayIndices[r3];
        int r7 = r9.id;
        if (r6 == r7) goto L20;
        if (r6 >= r7) goto L24;
        r5 = r3;
    L24:
        r3 = this.mArrayNextIndices[r3];
        r4 = r4 + 1;
        goto L15
    L20:
        this.mArrayValues[r3] = r10;
        return;
    L25:
        int r8 = this.mLast;
        int r13 = r8 + 1;
        if (this.mDidFillOnce == false) goto L31;
        int[] r14 = this.mArrayIndices;
        if (r14[r8] == (-1)) goto L32;
        r8 = r14.length;
    L32:
        int[] r15 = this.mArrayIndices;
        if (r8 >= r15.length) goto L35;
    L43:
        int[] r16 = this.mArrayIndices;
        if (r8 < r16.length) goto L46;
        r8 = r16.length;
        int r17 = this.mRowSize * 2;
        this.mRowSize = r17;
        this.mDidFillOnce = false;
        this.mLast = r8 - 1;
        this.mArrayValues = Arrays.copyOf(this.mArrayValues, r17);
        this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.mRowSize);
        this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.mRowSize);
    L46:
        this.mArrayIndices[r8] = r9.id;
        this.mArrayValues[r8] = r10;
        if (r5 == (-1)) goto L49;
        int[] r18 = this.mArrayNextIndices;
        r18[r8] = r18[r5];
        r18[r5] = r8;
    L50:
        r9.usageInRowCount++;
        r9.addToRow(this.mRow);
        int r19 = this.mCurrentSize + 1;
        this.mCurrentSize = r19;
        if (this.mDidFillOnce == true) goto L53;
        this.mLast++;
    L53:
        int[] r110 = this.mArrayIndices;
        if (r19 < r110.length) goto L57;
        this.mDidFillOnce = true;
    L57:
        if (this.mLast < r110.length) goto L69;
        this.mDidFillOnce = true;
        this.mLast = r110.length - 1;
        return;
    L69:
        return;
    L49:
        this.mArrayNextIndices[r8] = this.mHead;
        this.mHead = r8;
        goto L50
    L35:
        if (this.mCurrentSize >= r15.length) goto L43;
        int r20 = 0;
    L37:
        int[] r21 = this.mArrayIndices;
        if (r20 >= r21.length) goto L43;
        if (r21[r20] == (-1)) goto L41;
        r20 = r20 + 1;
        goto L37
    L41:
        r8 = r20;
        goto L43
    L31:
        r8 = r13;
        goto L32
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float remove(SolverVariable r9, boolean r10) {
        if (this.mCandidate != r9) goto L5;
        this.mCandidate = null;
    L5:
        int r3 = this.mHead;
        if (r3 != (-1)) goto L8;
        return 0.0f;
    L8:
        int r4 = 0;
        int r5 = -1;
    L9:
        if (r3 == (-1)) goto L26;
        if (r4 >= this.mCurrentSize) goto L26;
        if (this.mArrayIndices[r3] == r9.id) goto L15;
        r4 = r4 + 1;
        r5 = r3;
        r3 = this.mArrayNextIndices[r3];
        goto L9
    L15:
        if (r3 != this.mHead) goto L17;
        this.mHead = this.mArrayNextIndices[r3];
    L18:
        if (r10 == false) goto L20;
        r9.removeFromRow(this.mRow);
    L20:
        r9.usageInRowCount--;
        this.mCurrentSize--;
        this.mArrayIndices[r3] = -1;
        if (this.mDidFillOnce == false) goto L24;
        this.mLast = r3;
    L24:
        return this.mArrayValues[r3];
    L17:
        int[] r6 = this.mArrayNextIndices;
        r6[r5] = r6[r3];
    L26:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        return (this.mArrayIndices.length * 12) + 36;
    }

    public String toString() {
        int r3 = this.mHead;
        String r4 = "";
        int r5 = 0;
    L4:
        if (r3 == (-1)) goto L8;
        if (r5 >= this.mCurrentSize) goto L8;
        r4 = ((r4 + " -> ") + this.mArrayValues[r3] + " : ") + this.mCache.mIndexedVariables[this.mArrayIndices[r3]];
        r3 = this.mArrayNextIndices[r3];
        r5 = r5 + 1;
    L8:
        return r4;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(ArrayRow r6, boolean r7) {
        float r3 = get(r6.mVariable);
        remove(r6.mVariable, r7);
        ArrayRow.ArrayRowVariables r8 = r6.variables;
        int r4 = r8.getCurrentSize();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        SolverVariable r9 = r8.getVariable(r5);
        add(r9, r8.get(r9) * r3, r7);
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }
}
