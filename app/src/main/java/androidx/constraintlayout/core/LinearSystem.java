package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearSystem {
    public static long ARRAY_ROW_CREATION = 0;
    public static final boolean DEBUG = false;
    private static final boolean DEBUG_CONSTRAINTS = false;
    private static final boolean DO_NOT_USE = false;
    public static final boolean FULL_DEBUG = false;
    public static long OPTIMIZED_ARRAY_ROW_CREATION = 0;
    public static boolean OPTIMIZED_ENGINE = false;
    public static boolean SIMPLIFY_SYNONYMS = true;
    public static boolean SKIP_COLUMNS = true;
    public static boolean USE_BASIC_SYNONYMS = true;
    public static boolean USE_DEPENDENCY_ORDERING = false;
    public static boolean USE_SYNONYMS = true;
    public static Metrics sMetrics;
    public boolean graphOptimizer;
    public boolean hasSimpleDefinition;
    private boolean[] mAlreadyTestedCandidates;
    final Cache mCache;
    private Row mGoal;
    private int mMaxColumns;
    private int mMaxRows;
    int mNumColumns;
    int mNumRows;
    private int mPoolSize;
    private SolverVariable[] mPoolVariables;
    private int mPoolVariablesCount;
    ArrayRow[] mRows;
    private int mTableSize;
    private Row mTempGoal;
    private HashMap<String, SolverVariable> mVariables;
    int mVariablesID;
    public boolean newgraphOptimizer;

    interface Row {
        void addError(SolverVariable r3);

        void clear();

        SolverVariable getKey();

        SolverVariable getPivotCandidate(LinearSystem r3, boolean[] r4);

        void initFromRow(Row r3);

        boolean isEmpty();

        void updateFromFinalVariable(LinearSystem r3, SolverVariable r4, boolean r5);

        void updateFromRow(LinearSystem r3, ArrayRow r4, boolean r5);

        void updateFromSystem(LinearSystem r3);
    }

    static class ValuesRow extends ArrayRow {
        ValuesRow(Cache r3) {
            this.variables = new SolverVariableValues(this, r3);
        }
    }

    static {
    }

    public LinearSystem() {
        this.mPoolSize = 1000;
        this.hasSimpleDefinition = false;
        this.mVariablesID = 0;
        this.mVariables = null;
        this.mTableSize = 32;
        this.mMaxColumns = 32;
        this.graphOptimizer = false;
        this.newgraphOptimizer = false;
        this.mAlreadyTestedCandidates = new boolean[32];
        this.mNumColumns = 1;
        this.mNumRows = 0;
        this.mMaxRows = 32;
        this.mPoolVariables = new SolverVariable[1000];
        this.mPoolVariablesCount = 0;
        this.mRows = new ArrayRow[32];
        releaseRows();
        Cache r3 = new Cache();
        this.mCache = r3;
        this.mGoal = new PriorityGoalRow(r3);
        if (OPTIMIZED_ENGINE == false) goto L6;
        this.mTempGoal = new ValuesRow(r3);
        return;
    L6:
        this.mTempGoal = new ArrayRow(r3);
    }

    private SolverVariable acquireSolverVariable(SolverVariable.Type r3, String r4) {
        SolverVariable r5 = this.mCache.mSolverVariablePool.acquire();
        if (r5 != null) goto L5;
        r5 = new SolverVariable(r3, r4);
        r5.setType(r3, r4);
    L6:
        int r6 = this.mPoolVariablesCount;
        int r7 = this.mPoolSize;
        if (r6 < r7) goto L9;
        int r8 = r7 * 2;
        this.mPoolSize = r8;
        this.mPoolVariables = (SolverVariable[]) Arrays.copyOf(this.mPoolVariables, r8);
    L9:
        SolverVariable[] r9 = this.mPoolVariables;
        int r10 = this.mPoolVariablesCount;
        this.mPoolVariablesCount = r10 + 1;
        r9[r10] = r5;
        return r5;
    L5:
        r5.reset();
        r5.setType(r3, r4);
        goto L6
    }

    private void addRow(ArrayRow r8) {
        if (SIMPLIFY_SYNONYMS == true) goto L5;
    L7:
        ArrayRow[] r3 = this.mRows;
        int r4 = this.mNumRows;
        r3[r4] = r8;
        SolverVariable r5 = r8.mVariable;
        r5.mDefinitionId = r4;
        this.mNumRows = r4 + 1;
        r5.updateReferencesWithNewDefinition(this, r8);
    L9:
        if (SIMPLIFY_SYNONYMS == true) goto L11;
        return;
    L11:
        if (this.hasSimpleDefinition == false) goto L47;
        int r6 = 0;
    L14:
        if (r6 >= this.mNumRows) goto L37;
        if (this.mRows[r6] != null) goto L18;
        System.out.println("WTF");
    L18:
        ArrayRow r7 = this.mRows[r6];
        if (r7 == null) goto L36;
        if (r7.mIsSimpleDefinition == false) goto L36;
        r7.mVariable.setFinalValue(this, r7.mConstantValue);
        if (OPTIMIZED_ENGINE == false) goto L25;
        this.mCache.mOptimizedArrayRowPool.release(r7);
    L26:
        this.mRows[r6] = null;
        int r9 = r6 + 1;
        int r10 = r9;
    L27:
        int r11 = this.mNumRows;
        if (r9 >= r11) goto L33;
        ArrayRow[] r12 = this.mRows;
        int r13 = r9 - 1;
        ArrayRow r14 = r12[r9];
        r12[r13] = r14;
        SolverVariable r15 = r14.mVariable;
        if (r15.mDefinitionId != r9) goto L32;
        r15.mDefinitionId = r13;
    L32:
        r10 = r9;
        r9 = r9 + 1;
        goto L27
    L33:
        if (r10 >= r11) goto L35;
        this.mRows[r10] = null;
    L35:
        this.mNumRows = r11 - 1;
        r6 = r6 - 1;
        goto L36
    L25:
        this.mCache.mArrayRowPool.release(r7);
    L36:
        r6 = r6 + 1;
        goto L14
    L37:
        this.hasSimpleDefinition = false;
        return;
    L47:
        return;
    L5:
        if (r8.mIsSimpleDefinition == false) goto L7;
        r8.mVariable.setFinalValue(this, r8.mConstantValue);
        goto L9
    }

    private void computeValues() {
        int r3 = 0;
    L4:
        if (r3 >= this.mNumRows) goto L6;
        ArrayRow r4 = this.mRows[r3];
        SolverVariable r5 = r4.mVariable;
        r5.computedValue = r4.mConstantValue;
        r3 = r3 + 1;
        goto L4
    }

    public static ArrayRow createRowDimensionPercent(LinearSystem r3, SolverVariable r4, SolverVariable r5, float r6) {
        return r3.createRow().createRowDimensionPercent(r4, r5, r6);
    }

    private SolverVariable createVariable(String r6, SolverVariable.Type r7) {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.variables++;
    L6:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L8;
        increaseTableSize();
    L8:
        SolverVariable r8 = acquireSolverVariable(r7, null);
        r8.setName(r6);
        int r4 = this.mVariablesID + 1;
        this.mVariablesID = r4;
        this.mNumColumns++;
        r8.id = r4;
        if (this.mVariables != null) goto L11;
        this.mVariables = new HashMap();
    L11:
        this.mVariables.put(r6, r8);
        this.mCache.mIndexedVariables[this.mVariablesID] = r8;
        return r8;
    }

    private void displayRows() {
        displaySolverVariables();
        String r3 = "";
        int r4 = 0;
    L4:
        if (r4 >= this.mNumRows) goto L6;
        r3 = (r3 + this.mRows[r4]) + "\n";
        r4 = r4 + 1;
        goto L4
    L6:
        System.out.println(r3 + this.mGoal + "\n");
    }

    private void displaySolverVariables() {
        System.out.println("Display Rows (" + this.mNumRows + "x" + this.mNumColumns + ")\n");
    }

    private int enforceBFS(Row r21) throws Exception {
        int r3 = 0;
    L4:
        if (r3 >= this.mNumRows) goto L72;
        ArrayRow r4 = this.mRows[r3];
        if (r4.mVariable.mType == SolverVariable.Type.UNRESTRICTED) goto L71;
        float r5 = 0.0f;
        if (r4.mConstantValue >= 0.0f) goto L71;
        boolean r6 = false;
        int r7 = 0;
    L11:
        if (r6 == true) goto L70;
        Metrics r8 = sMetrics;
        long r9 = 1;
        if (r8 == null) goto L15;
        r8.bfs++;
    L15:
        r7 = r7 + 1;
        float r10 = Float.MAX_VALUE;
        int r11 = 0;
        int r12 = -1;
        int r13 = -1;
        int r14 = 0;
    L16:
        int r15 = 1;
        if (r11 >= this.mNumRows) goto L59;
        ArrayRow r16 = this.mRows[r11];
        if (r16.mVariable.mType != SolverVariable.Type.UNRESTRICTED) goto L22;
    L42:
        float r17 = r5;
        long r18 = r9;
    L58:
        r11 = r11 + 1;
        r5 = r17;
        r9 = r18;
        goto L16
    L22:
        if (r16.mIsSimpleDefinition == true) goto L42;
        if (r16.mConstantValue >= r5) goto L42;
        if (SKIP_COLUMNS == false) goto L43;
        int r19 = r16.variables.getCurrentSize();
        int r110 = 0;
    L29:
        if (r110 >= r19) goto L42;
        float r111 = r5;
        SolverVariable r20 = r16.variables.getVariable(r110);
        long r112 = r9;
        float r22 = r16.variables.get(r20);
        if (r22 <= r111) goto L41;
        int r23 = 0;
    L34:
        if (r23 >= 9) goto L41;
        float r24 = r20.mStrengthVector[r23] / r22;
        if (r24 >= r10) goto L38;
        if (r23 != r14) goto L38;
    L39:
        r14 = r23;
        r13 = r20.id;
        r12 = r11;
        r10 = r24;
    L40:
        r23 = r23 + 1;
    L38:
        if (r23 <= r14) goto L40;
    L41:
        r110 = r110 + 1;
        r5 = r111;
        r9 = r112;
        goto L29
    L43:
        r17 = r5;
        r18 = r9;
    L45:
        if (r15 >= this.mNumColumns) goto L58;
        SolverVariable r25 = this.mCache.mIndexedVariables[r15];
        float r26 = r16.variables.get(r25);
        if (r26 <= r17) goto L57;
        int r27 = 0;
    L50:
        if (r27 >= 9) goto L57;
        float r28 = r25.mStrengthVector[r27] / r26;
        if (r28 >= r10) goto L54;
        if (r27 != r14) goto L54;
    L55:
        r14 = r27;
        r10 = r28;
        r12 = r11;
        r13 = r15;
    L56:
        r27 = r27 + 1;
    L54:
        if (r27 <= r14) goto L56;
    L57:
        r15 = r15 + 1;
        goto L45
    L59:
        float r113 = r5;
        long r114 = r9;
        if (r12 == (-1)) goto L65;
        ArrayRow r29 = this.mRows[r12];
        r29.mVariable.mDefinitionId = -1;
        Metrics r30 = sMetrics;
        if (r30 == null) goto L64;
        r30.pivots += r114;
    L64:
        r29.pivot(this.mCache.mIndexedVariables[r13]);
        SolverVariable r31 = r29.mVariable;
        r31.mDefinitionId = r12;
        r31.updateReferencesWithNewDefinition(this, r29);
    L67:
        if (r7 <= (this.mNumColumns / 2)) goto L69;
        r6 = true;
    L69:
        r5 = r113;
        goto L11
    L65:
        r6 = true;
        goto L67
    L70:
        return r7;
    L71:
        r3 = r3 + 1;
        goto L4
    L72:
        return 0;
    }

    private String getDisplaySize(int r4) {
        int r5 = r4 * 4;
        int r3 = r5 / 1024;
        int r6 = r3 / 1024;
        if (r6 > 0) goto L5;
        if (r3 <= 0) goto L10;
        return "" + r3 + " Kb";
    L10:
        return "" + r5 + " bytes";
    L5:
        return "" + r6 + " Mb";
    }

    private String getDisplayStrength(int r3) {
        if (r3 != 1) goto L7;
        return "LOW";
    L7:
        if (r3 != 2) goto L11;
        return "MEDIUM";
    L11:
        if (r3 != 3) goto L15;
        return "HIGH";
    L15:
        if (r3 != 4) goto L19;
        return "HIGHEST";
    L19:
        if (r3 != 5) goto L23;
        return "EQUALITY";
    L23:
        if (r3 != 8) goto L27;
        return "FIXED";
    L27:
        if (r3 != 6) goto L30;
        return "BARRIER";
    L30:
        return ListAdTypeShortCode.NONE;
    }

    public static Metrics getMetrics() {
        return sMetrics;
    }

    private void increaseTableSize() {
        int r3 = this.mTableSize * 2;
        this.mTableSize = r3;
        this.mRows = (ArrayRow[]) Arrays.copyOf(this.mRows, r3);
        Cache r4 = this.mCache;
        r4.mIndexedVariables = (SolverVariable[]) Arrays.copyOf(r4.mIndexedVariables, this.mTableSize);
        int r5 = this.mTableSize;
        this.mAlreadyTestedCandidates = new boolean[r5];
        this.mMaxColumns = r5;
        this.mMaxRows = r5;
        Metrics r6 = sMetrics;
        if (r6 == null) goto L6;
        r6.tableSizeIncrease++;
        r6.maxTableSize = Math.max(r6.maxTableSize, r5);
        Metrics r7 = sMetrics;
        r7.lastTableSize = r7.maxTableSize;
        return;
    }

    private int optimize(Row r13, boolean r14) {
        Metrics r15 = sMetrics;
        if (r15 == null) goto L5;
        r15.optimize++;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.mNumColumns) goto L9;
        this.mAlreadyTestedCandidates[r3] = false;
        r3 = r3 + 1;
        goto L7
    L9:
        boolean r4 = false;
        int r5 = 0;
    L10:
        if (r4 == true) goto L50;
        Metrics r6 = sMetrics;
        if (r6 == null) goto L14;
        r6.iterations++;
    L14:
        r5 = r5 + 1;
        if (r5 >= (this.mNumColumns * 2)) goto L24;
        if (r13.getKey() == null) goto L20;
        this.mAlreadyTestedCandidates[r13.getKey().id] = true;
    L20:
        SolverVariable r7 = r13.getPivotCandidate(this, this.mAlreadyTestedCandidates);
        if (r7 == null) goto L26;
        boolean[] r8 = this.mAlreadyTestedCandidates;
        int r9 = r7.id;
        if (r8[r9] == true) goto L24;
        r8[r9] = true;
    L26:
        if (r7 != null) goto L27;
        r4 = true;
        goto L10
    L27:
        float r10 = Float.MAX_VALUE;
        int r11 = 0;
        int r12 = -1;
    L29:
        if (r11 >= this.mNumRows) goto L44;
        ArrayRow r16 = this.mRows[r11];
        if (r16.mVariable.mType == SolverVariable.Type.UNRESTRICTED) goto L43;
        if (r16.mIsSimpleDefinition == true) goto L43;
        if (r16.hasVariable(r7) == false) goto L43;
        float r17 = r16.variables.get(r7);
        if (r17 >= 0.0f) goto L43;
        float r18 = (-r16.mConstantValue) / r17;
        if (r18 >= r10) goto L43;
        r12 = r11;
        r10 = r18;
    L43:
        r11 = r11 + 1;
        goto L29
    L44:
        if (r12 <= (-1)) goto L10;
        ArrayRow r19 = this.mRows[r12];
        r19.mVariable.mDefinitionId = -1;
        Metrics r20 = sMetrics;
        if (r20 == null) goto L48;
        r20.pivots++;
    L48:
        r19.pivot(r7);
        SolverVariable r21 = r19.mVariable;
        r21.mDefinitionId = r12;
        r21.updateReferencesWithNewDefinition(this, r19);
    L24:
        return r5;
    L50:
        return r5;
    }

    private void releaseRows() {
        int r3 = 0;
        if (OPTIMIZED_ENGINE == false) goto L11;
    L5:
        if (r3 >= this.mNumRows) goto L16;
        ArrayRow r4 = this.mRows[r3];
        if (r4 == null) goto L9;
        this.mCache.mOptimizedArrayRowPool.release(r4);
    L9:
        this.mRows[r3] = null;
        r3 = r3 + 1;
        goto L5
    L16:
        return;
    L11:
        if (r3 >= this.mNumRows) goto L23;
        ArrayRow r5 = this.mRows[r3];
        if (r5 == null) goto L15;
        this.mCache.mArrayRowPool.release(r5);
    L15:
        this.mRows[r3] = null;
        r3 = r3 + 1;
        goto L11
    }

    public void addCenterPoint(ConstraintWidget r17, ConstraintWidget r18, float r19, int r20) {
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.LEFT;
        SolverVariable r6 = createObjectVariable(r17.getAnchor(r3));
        ConstraintAnchor.Type r4 = ConstraintAnchor.Type.TOP;
        SolverVariable r8 = createObjectVariable(r17.getAnchor(r4));
        ConstraintAnchor.Type r5 = ConstraintAnchor.Type.RIGHT;
        SolverVariable r13 = createObjectVariable(r17.getAnchor(r5));
        ConstraintAnchor.Type r7 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable r9 = createObjectVariable(r17.getAnchor(r7));
        SolverVariable r10 = createObjectVariable(r18.getAnchor(r3));
        SolverVariable r11 = createObjectVariable(r18.getAnchor(r4));
        SolverVariable r12 = createObjectVariable(r18.getAnchor(r5));
        SolverVariable r14 = createObjectVariable(r18.getAnchor(r7));
        ArrayRow r15 = createRow();
        double r16 = r19;
        double r21 = r20;
        r15.createRowWithAngle(r8, r9, r11, r14, (float) (Math.sin(r16) * r21));
        addConstraint(r15);
        ArrayRow r22 = createRow();
        r22.createRowWithAngle(r6, r13, r10, r12, (float) (Math.cos(r16) * r21));
        addConstraint(r22);
    }

    public void addCentering(SolverVariable r10, SolverVariable r11, int r12, float r13, SolverVariable r14, SolverVariable r15, int r16, int r17) {
        ArrayRow r3 = createRow();
        r3.createRowCentering(r10, r11, r12, r13, r14, r15, r16);
        if (r17 == 8) goto L5;
        r3.addError(this, r17);
    L5:
        addConstraint(r3);
    }

    public void addConstraint(ArrayRow r8) {
        if (r8 == null) goto L50;
        Metrics r3 = sMetrics;
        if (r3 == null) goto L9;
        r3.constraints++;
        if (r8.mIsSimpleDefinition == false) goto L9;
        r3.simpleconstraints++;
    L9:
        boolean r4 = true;
        if ((this.mNumRows + 1) < this.mMaxRows) goto L12;
    L13:
        increaseTableSize();
    L14:
        boolean r5 = false;
        if (r8.mIsSimpleDefinition == true) goto L46;
        r8.updateFromSystem(this);
        if (r8.isEmpty() == true) goto L51;
        r8.ensurePositiveConstant();
        if (r8.chooseSubject(this) == false) goto L41;
        SolverVariable r6 = createExtraVariable();
        r8.mVariable = r6;
        int r7 = this.mNumRows;
        addRow(r8);
        if (this.mNumRows != (r7 + 1)) goto L41;
        this.mTempGoal.initFromRow(r8);
        optimize(this.mTempGoal, true);
        if (r6.mDefinitionId != (-1)) goto L43;
        if (r8.mVariable != r6) goto L34;
        SolverVariable r9 = r8.pickPivot(r6);
        if (r9 == null) goto L34;
        Metrics r10 = sMetrics;
        if (r10 == null) goto L32;
        r10.pivots++;
    L32:
        r8.pivot(r9);
    L34:
        if (r8.mIsSimpleDefinition == true) goto L37;
        r8.mVariable.updateReferencesWithNewDefinition(this, r8);
    L37:
        if (OPTIMIZED_ENGINE == false) goto L39;
        this.mCache.mOptimizedArrayRowPool.release(r8);
    L40:
        this.mNumRows--;
        goto L43
    L39:
        this.mCache.mArrayRowPool.release(r8);
    L43:
        if (r8.hasKeyVariable() == false) goto L52;
        r5 = r4;
        goto L46
    L52:
        return;
    L41:
        r4 = false;
        goto L43
    L51:
        return;
    L46:
        if (r5 == true) goto L49;
        addRow(r8);
        return;
    L49:
        return;
    L12:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L14;
    }

    public ArrayRow addEquality(SolverVariable r6, SolverVariable r7, int r8, int r9) {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.mSimpleEquations++;
    L6:
        if (USE_BASIC_SYNONYMS == false) goto L14;
        if (r9 != 8) goto L14;
        if (r7.isFinalValue == false) goto L14;
        if (r6.mDefinitionId != (-1)) goto L14;
        r6.setFinalValue(this, r7.computedValue + r8);
        return null;
    L14:
        ArrayRow r4 = createRow();
        r4.createRowEquals(r6, r7, r8);
        if (r9 == 8) goto L17;
        r4.addError(this, r9);
    L17:
        addConstraint(r4);
        return r4;
    }

    public void addGreaterBarrier(SolverVariable r3, SolverVariable r4, int r5, boolean r6) {
        ArrayRow r7 = createRow();
        SolverVariable r8 = createSlackVariable();
        r8.strength = 0;
        r7.createRowGreaterThan(r3, r4, r8, r5);
        addConstraint(r7);
    }

    public void addGreaterThan(SolverVariable r4, SolverVariable r5, int r6, int r7) {
        ArrayRow r3 = createRow();
        SolverVariable r8 = createSlackVariable();
        r8.strength = 0;
        r3.createRowGreaterThan(r4, r5, r8, r6);
        if (r7 == 8) goto L5;
        addSingleError(r3, (int) (r3.variables.get(r8) * (-1.0f)), r7);
    L5:
        addConstraint(r3);
    }

    public void addLowerBarrier(SolverVariable r3, SolverVariable r4, int r5, boolean r6) {
        ArrayRow r7 = createRow();
        SolverVariable r8 = createSlackVariable();
        r8.strength = 0;
        r7.createRowLowerThan(r3, r4, r8, r5);
        addConstraint(r7);
    }

    public void addLowerThan(SolverVariable r4, SolverVariable r5, int r6, int r7) {
        ArrayRow r3 = createRow();
        SolverVariable r8 = createSlackVariable();
        r8.strength = 0;
        r3.createRowLowerThan(r4, r5, r8, r6);
        if (r7 == 8) goto L5;
        addSingleError(r3, (int) (r3.variables.get(r8) * (-1.0f)), r7);
    L5:
        addConstraint(r3);
    }

    public void addRatio(SolverVariable r7, SolverVariable r8, SolverVariable r9, SolverVariable r10, float r11, int r12) {
        ArrayRow r3 = createRow();
        r3.createRowDimensionRatio(r7, r8, r9, r10, r11);
        if (r12 == 8) goto L5;
        r3.addError(this, r12);
    L5:
        addConstraint(r3);
    }

    void addSingleError(ArrayRow r3, int r4, int r5) {
        r3.addSingleError(createErrorVariable(r5, null), r4);
    }

    public void addSynonym(SolverVariable r3, SolverVariable r4, int r5) {
        if (r3.mDefinitionId != (-1)) goto L14;
        if (r5 != 0) goto L14;
        if (r4.mIsSynonym == false) goto L9;
        r4 = this.mCache.mIndexedVariables[r4.mSynonym];
    L9:
        if (r3.mIsSynonym == false) goto L12;
        SolverVariable r6 = this.mCache.mIndexedVariables[r3.mSynonym];
        return;
    L12:
        r3.setSynonym(this, r4, 0.0f);
        return;
    L14:
        addEquality(r3, r4, r5, 8);
    }

    final void cleanupRows() {
        int r3 = 0;
    L4:
        if (r3 >= this.mNumRows) goto L19;
        ArrayRow r4 = this.mRows[r3];
        if (r4.variables.getCurrentSize() != 0) goto L9;
        r4.mIsSimpleDefinition = true;
    L9:
        if (r4.mIsSimpleDefinition == false) goto L18;
        SolverVariable r5 = r4.mVariable;
        r5.computedValue = r4.mConstantValue;
        r5.removeFromRow(r4);
        int r6 = r3;
    L11:
        int r7 = this.mNumRows;
        if (r6 >= (r7 - 1)) goto L14;
        ArrayRow[] r8 = this.mRows;
        int r9 = r6 + 1;
        r8[r6] = r8[r9];
        r6 = r9;
        goto L11
    L14:
        this.mRows[r7 - 1] = null;
        this.mNumRows = r7 - 1;
        r3 = r3 - 1;
        if (OPTIMIZED_ENGINE == false) goto L17;
        this.mCache.mOptimizedArrayRowPool.release(r4);
        goto L18
    L17:
        this.mCache.mArrayRowPool.release(r4);
    L18:
        r3 = r3 + 1;
        goto L4
    }

    public SolverVariable createErrorVariable(int r6, String r7) {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.errors++;
    L6:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L8;
        increaseTableSize();
    L8:
        SolverVariable r8 = acquireSolverVariable(SolverVariable.Type.ERROR, r7);
        int r4 = this.mVariablesID + 1;
        this.mVariablesID = r4;
        this.mNumColumns++;
        r8.id = r4;
        r8.strength = r6;
        this.mCache.mIndexedVariables[r4] = r8;
        this.mGoal.addError(r8);
        return r8;
    }

    public SolverVariable createExtraVariable() {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.extravariables++;
    L6:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L8;
        increaseTableSize();
    L8:
        SolverVariable r4 = acquireSolverVariable(SolverVariable.Type.SLACK, null);
        int r5 = this.mVariablesID + 1;
        this.mVariablesID = r5;
        this.mNumColumns++;
        r4.id = r5;
        this.mCache.mIndexedVariables[r5] = r4;
        return r4;
    }

    public SolverVariable createObjectVariable(Object r4) {
        SolverVariable r3 = null;
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L9;
        increaseTableSize();
    L9:
        if ((r4 instanceof ConstraintAnchor) == false) goto L24;
        ConstraintAnchor r5 = (ConstraintAnchor) r4;
        r3 = r5.getSolverVariable();
        if (r3 != null) goto L13;
        r5.resetSolverVariable(this.mCache);
        r3 = r5.getSolverVariable();
    L13:
        int r6 = r3.id;
        if (r6 != (-1)) goto L16;
    L21:
        if (r6 == (-1)) goto L23;
        r3.reset();
    L23:
        int r7 = this.mVariablesID + 1;
        this.mVariablesID = r7;
        this.mNumColumns++;
        r3.id = r7;
        r3.mType = SolverVariable.Type.UNRESTRICTED;
        this.mCache.mIndexedVariables[r7] = r3;
        goto L24
    L16:
        if (r6 > this.mVariablesID) goto L21;
        if (this.mCache.mIndexedVariables[r6] == null) goto L21;
        return r3;
    L24:
        return r3;
    }

    public ArrayRow createRow() {
        if (OPTIMIZED_ENGINE == false) goto L8;
        ArrayRow r3 = this.mCache.mOptimizedArrayRowPool.acquire();
        if (r3 != null) goto L7;
        r3 = new ValuesRow(this.mCache);
        OPTIMIZED_ARRAY_ROW_CREATION++;
    L12:
        SolverVariable.increaseErrorId();
        return r3;
    L7:
        r3.reset();
        goto L12
    L8:
        r3 = this.mCache.mArrayRowPool.acquire();
        if (r3 != null) goto L11;
        r3 = new ArrayRow(this.mCache);
        ARRAY_ROW_CREATION++;
        goto L12
    L11:
        r3.reset();
        goto L12
    }

    public SolverVariable createSlackVariable() {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.slackvariables++;
    L6:
        if ((this.mNumColumns + 1) < this.mMaxColumns) goto L8;
        increaseTableSize();
    L8:
        SolverVariable r4 = acquireSolverVariable(SolverVariable.Type.SLACK, null);
        int r5 = this.mVariablesID + 1;
        this.mVariablesID = r5;
        this.mNumColumns++;
        r4.id = r5;
        this.mCache.mIndexedVariables[r5] = r4;
        return r4;
    }

    public void displayReadableRows() {
        displaySolverVariables();
        String r3 = " num vars " + this.mVariablesID + "\n";
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= (this.mVariablesID + 1)) goto L11;
        SolverVariable r6 = this.mCache.mIndexedVariables[r5];
        if (r6 == null) goto L10;
        if (r6.isFinalValue == false) goto L10;
        r3 = r3 + " $[" + r5 + "] => " + r6 + " = " + r6.computedValue + "\n";
    L10:
        r5 = r5 + 1;
        goto L4
    L11:
        String r7 = r3 + "\n";
        int r8 = 0;
    L13:
        if (r8 >= (this.mVariablesID + 1)) goto L20;
        SolverVariable[] r9 = this.mCache.mIndexedVariables;
        SolverVariable r10 = r9[r8];
        if (r10 == null) goto L19;
        if (r10.mIsSynonym == false) goto L19;
        r7 = r7 + " ~[" + r8 + "] => " + r10 + " = " + r9[r10.mSynonym] + " + " + r10.mSynonymDelta + "\n";
    L19:
        r8 = r8 + 1;
        goto L13
    L20:
        String r11 = r7 + "\n\n #  ";
    L22:
        if (r4 >= this.mNumRows) goto L25;
        r11 = (r11 + this.mRows[r4].toReadableString()) + "\n #  ";
        r4 = r4 + 1;
        goto L22
    L25:
        if (this.mGoal == null) goto L27;
        r11 = r11 + "Goal: " + this.mGoal + "\n";
    L27:
        System.out.println(r11);
    }

    void displaySystemInformation() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.mTableSize) goto L9;
        ArrayRow r5 = this.mRows[r3];
        if (r5 == null) goto L8;
        r4 = r4 + r5.sizeInBytes();
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        int r6 = 0;
        int r7 = 0;
    L11:
        if (r6 >= this.mNumRows) goto L16;
        ArrayRow r8 = this.mRows[r6];
        if (r8 == null) goto L15;
        r7 = r7 + r8.sizeInBytes();
    L15:
        r6 = r6 + 1;
        goto L11
    L16:
        PrintStream r9 = System.out;
        StringBuilder r10 = new StringBuilder();
        r10.append("Linear System -> Table size: ");
        r10.append(this.mTableSize);
        r10.append(" (");
        int r11 = this.mTableSize;
        r10.append(getDisplaySize(r11 * r11));
        r10.append(") -- row sizes: ");
        r10.append(getDisplaySize(r4));
        r10.append(", actual size: ");
        r10.append(getDisplaySize(r7));
        r10.append(" rows: ");
        r10.append(this.mNumRows);
        r10.append("/");
        r10.append(this.mMaxRows);
        r10.append(" cols: ");
        r10.append(this.mNumColumns);
        r10.append("/");
        r10.append(this.mMaxColumns);
        r10.append(" ");
        r10.append(0);
        r10.append(" occupied cells, ");
        r10.append(getDisplaySize(0));
        r9.println(r10.toString());
    }

    public void displayVariablesReadableRows() {
        displaySolverVariables();
        String r3 = "";
        int r4 = 0;
    L4:
        if (r4 >= this.mNumRows) goto L9;
        if (this.mRows[r4].mVariable.mType != SolverVariable.Type.UNRESTRICTED) goto L8;
        r3 = (r3 + this.mRows[r4].toReadableString()) + "\n";
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        System.out.println(r3 + this.mGoal + "\n");
    }

    public void fillMetrics(Metrics r3) {
        sMetrics = r3;
    }

    public Cache getCache() {
        return this.mCache;
    }

    Row getGoal() {
        return this.mGoal;
    }

    public int getMemoryUsed() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.mNumRows) goto L9;
        ArrayRow r5 = this.mRows[r3];
        if (r5 == null) goto L8;
        r4 = r4 + r5.sizeInBytes();
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        return r4;
    }

    public int getNumEquations() {
        return this.mNumRows;
    }

    public int getNumVariables() {
        return this.mVariablesID;
    }

    public int getObjectVariableValue(Object r3) {
        SolverVariable r4 = ((ConstraintAnchor) r3).getSolverVariable();
        if (r4 != null) goto L5;
        return 0;
    L5:
        return (int) (r4.computedValue + 0.5f);
    }

    ArrayRow getRow(int r3) {
        return this.mRows[r3];
    }

    float getValueFor(String r3) {
        SolverVariable r4 = getVariable(r3, SolverVariable.Type.UNRESTRICTED);
        if (r4 != null) goto L7;
        return 0.0f;
    L7:
        return r4.computedValue;
    }

    SolverVariable getVariable(String r3, SolverVariable.Type r4) {
        if (this.mVariables != null) goto L5;
        this.mVariables = new HashMap();
    L5:
        SolverVariable r5 = this.mVariables.get(r3);
        if (r5 == null) goto L8;
        return r5;
    L8:
        return createVariable(r3, r4);
    }

    public void minimize() throws Exception {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.minimize++;
    L6:
        if (this.mGoal.isEmpty() == false) goto L10;
        computeValues();
        return;
    L10:
        if (this.graphOptimizer == false) goto L12;
    L16:
        Metrics r4 = sMetrics;
        if (r4 == null) goto L19;
        r4.graphOptimizer++;
    L19:
        int r5 = 0;
    L21:
        if (r5 >= this.mNumRows) goto L27;
        if (this.mRows[r5].mIsSimpleDefinition == false) goto L24;
        r5 = r5 + 1;
        goto L21
    L24:
        minimizeGoal(this.mGoal);
        return;
    L27:
        Metrics r6 = sMetrics;
        if (r6 == null) goto L30;
        r6.fullySolved++;
    L30:
        computeValues();
        return;
    L12:
        if (this.newgraphOptimizer == true) goto L16;
        minimizeGoal(this.mGoal);
    }

    void minimizeGoal(Row r6) throws Exception {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L5;
        r3.minimizeGoal++;
        r3.maxVariables = Math.max(r3.maxVariables, this.mNumColumns);
        Metrics r4 = sMetrics;
        r4.maxRows = Math.max(r4.maxRows, this.mNumRows);
    L5:
        enforceBFS(r6);
        optimize(r6, false);
        computeValues();
    }

    public void removeRow(ArrayRow r7) {
        if (r7.mIsSimpleDefinition == false) goto L27;
        SolverVariable r3 = r7.mVariable;
        if (r3 == null) goto L28;
        int r4 = r3.mDefinitionId;
        if (r4 == (-1)) goto L15;
    L8:
        int r5 = this.mNumRows;
        if (r4 >= (r5 - 1)) goto L14;
        ArrayRow[] r6 = this.mRows;
        int r8 = r4 + 1;
        ArrayRow r9 = r6[r8];
        SolverVariable r10 = r9.mVariable;
        if (r10.mDefinitionId != r8) goto L13;
        r10.mDefinitionId = r4;
    L13:
        r6[r4] = r9;
        r4 = r8;
        goto L8
    L14:
        this.mNumRows = r5 - 1;
    L15:
        SolverVariable r11 = r7.mVariable;
        if (r11.isFinalValue == true) goto L19;
        r11.setFinalValue(this, r7.mConstantValue);
    L19:
        if (OPTIMIZED_ENGINE == false) goto L22;
        this.mCache.mOptimizedArrayRowPool.release(r7);
        return;
    L22:
        this.mCache.mArrayRowPool.release(r7);
        return;
    L28:
        return;
    }

    public void reset() {
        int r3 = 0;
    L3:
        Cache r4 = this.mCache;
        SolverVariable[] r5 = r4.mIndexedVariables;
        if (r3 >= r5.length) goto L9;
        SolverVariable r6 = r5[r3];
        if (r6 == null) goto L8;
        r6.reset();
    L8:
        r3 = r3 + 1;
        goto L3
    L9:
        r4.mSolverVariablePool.releaseAll(this.mPoolVariables, this.mPoolVariablesCount);
        this.mPoolVariablesCount = 0;
        Arrays.fill(this.mCache.mIndexedVariables, null);
        HashMap<String, SolverVariable> r7 = this.mVariables;
        if (r7 == null) goto L12;
        r7.clear();
    L12:
        this.mVariablesID = 0;
        this.mGoal.clear();
        this.mNumColumns = 1;
        int r8 = 0;
    L14:
        if (r8 >= this.mNumRows) goto L19;
        ArrayRow r9 = this.mRows[r8];
        if (r9 == null) goto L18;
        r9.mUsed = false;
    L18:
        r8 = r8 + 1;
        goto L14
    L19:
        releaseRows();
        this.mNumRows = 0;
        if (OPTIMIZED_ENGINE == false) goto L23;
        this.mTempGoal = new ValuesRow(this.mCache);
        return;
    L23:
        this.mTempGoal = new ArrayRow(this.mCache);
    }

    public void addEquality(SolverVariable r6, int r7) {
        Metrics r3 = sMetrics;
        if (r3 == null) goto L6;
        r3.mSimpleEquations++;
    L6:
        if (USE_BASIC_SYNONYMS == true) goto L8;
    L21:
        int r4 = r6.mDefinitionId;
        if (r4 == (-1)) goto L33;
        ArrayRow r5 = this.mRows[r4];
        if (r5.mIsSimpleDefinition == false) goto L28;
        r5.mConstantValue = r7;
        return;
    L28:
        if (r5.variables.getCurrentSize() != 0) goto L31;
        r5.mIsSimpleDefinition = true;
        r5.mConstantValue = r7;
        return;
    L31:
        ArrayRow r8 = createRow();
        r8.createRowEquals(r6, r7);
        addConstraint(r8);
        return;
    L33:
        ArrayRow r9 = createRow();
        r9.createRowDefinition(r6, r7);
        addConstraint(r9);
        return;
    L8:
        if (r6.mDefinitionId != (-1)) goto L21;
        float r10 = r7;
        r6.setFinalValue(this, r10);
        int r11 = 0;
    L11:
        if (r11 >= (this.mVariablesID + 1)) goto L20;
        SolverVariable r12 = this.mCache.mIndexedVariables[r11];
        if (r12 == null) goto L19;
        if (r12.mIsSynonym == false) goto L19;
        if (r12.mSynonym != r6.id) goto L19;
        r12.setFinalValue(this, r12.mSynonymDelta + r10);
    L19:
        r11 = r11 + 1;
        goto L11
    }
}
