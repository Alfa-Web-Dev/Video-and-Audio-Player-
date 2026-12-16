package androidx.constraintlayout.core;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.cast.MediaError;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariable implements Comparable<SolverVariable> {
    private static final boolean DO_NOT_USE = false;
    private static final boolean INTERNAL_DEBUG = false;
    static final int MAX_STRENGTH = 9;
    public static final int STRENGTH_BARRIER = 6;
    public static final int STRENGTH_CENTERING = 7;
    public static final int STRENGTH_EQUALITY = 5;
    public static final int STRENGTH_FIXED = 8;
    public static final int STRENGTH_HIGH = 3;
    public static final int STRENGTH_HIGHEST = 4;
    public static final int STRENGTH_LOW = 1;
    public static final int STRENGTH_MEDIUM = 2;
    public static final int STRENGTH_NONE = 0;
    private static final boolean VAR_USE_HASH = false;
    private static int sUniqueConstantId = 1;
    private static int sUniqueErrorId = 1;
    private static int sUniqueId = 1;
    private static int sUniqueSlackId = 1;
    private static int sUniqueUnrestrictedId = 1;
    public float computedValue;
    public int id;
    public boolean inGoal;
    public boolean isFinalValue;
    ArrayRow[] mClientEquations;
    int mClientEquationsCount;
    int mDefinitionId;
    float[] mGoalStrengthVector;
    HashSet<ArrayRow> mInRows;
    boolean mIsSynonym;
    private String mName;
    float[] mStrengthVector;
    int mSynonym;
    float mSynonymDelta;
    Type mType;
    public int strength;
    public int usageInRowCount;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type CONSTANT = null;
        public static final Type ERROR = null;
        public static final Type SLACK = null;
        public static final Type UNKNOWN = null;
        public static final Type UNRESTRICTED = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{UNRESTRICTED, CONSTANT, SLACK, ERROR, UNKNOWN};
        }

        static {
            UNRESTRICTED = new Type("UNRESTRICTED", 0);
            CONSTANT = new Type("CONSTANT", 1);
            SLACK = new Type("SLACK", 2);
            ERROR = new Type(MediaError.ERROR_TYPE_ERROR, 3);
            UNKNOWN = new Type("UNKNOWN", 4);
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

    static {
    }

    public SolverVariable(String r5, Type r6) {
        this.id = -1;
        this.mDefinitionId = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.mStrengthVector = new float[9];
        this.mGoalStrengthVector = new float[9];
        this.mClientEquations = new ArrayRow[16];
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.mIsSynonym = false;
        this.mSynonym = -1;
        this.mSynonymDelta = 0.0f;
        this.mInRows = null;
        this.mName = r5;
        this.mType = r6;
    }

    private static String getUniqueName(Type r3, String r4) {
        if (r4 != null) goto L4;
        int r5 = r3.ordinal();
        if (r5 == 0) goto L24;
        if (r5 != 1) goto L9;
        StringBuilder r6 = new StringBuilder();
        r6.append("C");
        int r7 = sUniqueConstantId + 1;
        sUniqueConstantId = r7;
        r6.append(r7);
        return r6.toString();
    L9:
        if (r5 != 2) goto L11;
        StringBuilder r8 = new StringBuilder();
        r8.append(ExifInterface.LATITUDE_SOUTH);
        int r9 = sUniqueSlackId + 1;
        sUniqueSlackId = r9;
        r8.append(r9);
        return r8.toString();
    L11:
        if (r5 != 3) goto L13;
        StringBuilder r10 = new StringBuilder();
        r10.append("e");
        int r11 = sUniqueErrorId + 1;
        sUniqueErrorId = r11;
        r10.append(r11);
        return r10.toString();
    L13:
        if (r5 != 4) goto L17;
        StringBuilder r12 = new StringBuilder();
        r12.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        int r13 = sUniqueId + 1;
        sUniqueId = r13;
        r12.append(r13);
        return r12.toString();
    L17:
        throw new AssertionError(r3.name());
    L24:
        StringBuilder r14 = new StringBuilder();
        r14.append("U");
        int r15 = sUniqueUnrestrictedId + 1;
        sUniqueUnrestrictedId = r15;
        r14.append(r15);
        return r14.toString();
    L4:
        return r4 + sUniqueErrorId;
    }

    static void increaseErrorId() {
        sUniqueErrorId++;
    }

    public final void addToRow(ArrayRow r4) {
        int r3 = 0;
    L3:
        int r5 = this.mClientEquationsCount;
        if (r3 >= r5) goto L9;
        if (this.mClientEquations[r3] == r4) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return;
    L9:
        ArrayRow[] r6 = this.mClientEquations;
        if (r5 < r6.length) goto L12;
        this.mClientEquations = (ArrayRow[]) Arrays.copyOf(r6, r6.length * 2);
    L12:
        ArrayRow[] r7 = this.mClientEquations;
        int r8 = this.mClientEquationsCount;
        r7[r8] = r4;
        this.mClientEquationsCount = r8 + 1;
    }

    void clearStrengths() {
        int r3 = 0;
    L4:
        if (r3 >= 9) goto L6;
        this.mStrengthVector[r3] = 0.0f;
        r3 = r3 + 1;
        goto L4
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(SolverVariable r3) {
        return compareTo2(r3);
    }

    public String getName() {
        return this.mName;
    }

    public final void removeFromRow(ArrayRow r5) {
        int r3 = this.mClientEquationsCount;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        if (this.mClientEquations[r4] == r5) goto L7;
        r4 = r4 + 1;
    L7:
        if (r4 >= (r3 - 1)) goto L9;
        ArrayRow[] r6 = this.mClientEquations;
        int r7 = r4 + 1;
        r6[r4] = r6[r7];
        r4 = r7;
        goto L7
    L9:
        this.mClientEquationsCount--;
        return;
    }

    public void reset() {
        this.mName = null;
        this.mType = Type.UNKNOWN;
        this.strength = 0;
        this.id = -1;
        this.mDefinitionId = -1;
        this.computedValue = 0.0f;
        this.isFinalValue = false;
        this.mIsSynonym = false;
        this.mSynonym = -1;
        this.mSynonymDelta = 0.0f;
        int r3 = this.mClientEquationsCount;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.mClientEquations[r4] = null;
        r4 = r4 + 1;
        goto L3
    L5:
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.inGoal = false;
        Arrays.fill(this.mGoalStrengthVector, 0.0f);
    }

    public void setFinalValue(LinearSystem r4, float r5) {
        this.computedValue = r5;
        this.isFinalValue = true;
        this.mIsSynonym = false;
        this.mSynonym = -1;
        this.mSynonymDelta = 0.0f;
        int r3 = this.mClientEquationsCount;
        this.mDefinitionId = -1;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        this.mClientEquations[r6].updateFromFinalVariable(r4, this, false);
        r6 = r6 + 1;
        goto L3
    L5:
        this.mClientEquationsCount = 0;
    }

    public void setName(String r3) {
        this.mName = r3;
    }

    public void setSynonym(LinearSystem r3, SolverVariable r4, float r5) {
        this.mIsSynonym = true;
        this.mSynonym = r4.id;
        this.mSynonymDelta = r5;
        int r6 = this.mClientEquationsCount;
        this.mDefinitionId = -1;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        this.mClientEquations[r7].updateFromSynonymVariable(r3, this, false);
        r7 = r7 + 1;
        goto L3
    L5:
        this.mClientEquationsCount = 0;
        r3.displayReadableRows();
    }

    public void setType(Type r3, String r4) {
        this.mType = r3;
    }

    String strengthsToString() {
        String r3 = this + "[";
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = true;
    L4:
        if (r4 >= this.mStrengthVector.length) goto L19;
        String r7 = r3 + this.mStrengthVector[r4];
        float[] r8 = this.mStrengthVector;
        float r9 = r8[r4];
        if (r9 <= 0.0f) goto L9;
        r5 = false;
    L12:
        if (r9 == 0.0f) goto L15;
        r6 = false;
    L15:
        if (r4 >= (r8.length - 1)) goto L17;
        r3 = r7 + ", ";
    L18:
        r4 = r4 + 1;
        goto L4
    L17:
        r3 = r7 + "] ";
        goto L18
    L9:
        if (r9 >= 0.0f) goto L12;
        r5 = true;
        goto L12
    L19:
        if (r5 == false) goto L21;
        r3 = r3 + " (-)";
    L21:
        if (r6 == true) goto L23;
        return r3;
    L23:
        return r3 + " (*)";
    }

    public String toString() {
        if (this.mName == null) goto L7;
        return "" + this.mName;
    L7:
        return "" + this.id;
    }

    public final void updateReferencesWithNewDefinition(LinearSystem r5, ArrayRow r6) {
        int r3 = this.mClientEquationsCount;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.mClientEquations[r4].updateFromRow(r5, r6, false);
        r4 = r4 + 1;
        goto L3
    L5:
        this.mClientEquationsCount = 0;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(SolverVariable r3) {
        return this.id - r3.id;
    }

    public SolverVariable(Type r4, String r5) {
        this.id = -1;
        this.mDefinitionId = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.mStrengthVector = new float[9];
        this.mGoalStrengthVector = new float[9];
        this.mClientEquations = new ArrayRow[16];
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.mIsSynonym = false;
        this.mSynonym = -1;
        this.mSynonymDelta = 0.0f;
        this.mInRows = null;
        this.mType = r4;
    }
}
