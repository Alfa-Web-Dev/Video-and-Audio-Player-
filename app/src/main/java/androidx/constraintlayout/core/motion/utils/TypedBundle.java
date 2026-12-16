package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class TypedBundle {
    private static final int INITIAL_BOOLEAN = 4;
    private static final int INITIAL_FLOAT = 10;
    private static final int INITIAL_INT = 10;
    private static final int INITIAL_STRING = 5;
    int mCountBoolean;
    int mCountFloat;
    int mCountInt;
    int mCountString;
    int[] mTypeBoolean;
    int[] mTypeFloat;
    int[] mTypeInt;
    int[] mTypeString;
    boolean[] mValueBoolean;
    float[] mValueFloat;
    int[] mValueInt;
    String[] mValueString;

    public TypedBundle() {
        this.mTypeInt = new int[10];
        this.mValueInt = new int[10];
        this.mCountInt = 0;
        this.mTypeFloat = new int[10];
        this.mValueFloat = new float[10];
        this.mCountFloat = 0;
        this.mTypeString = new int[5];
        this.mValueString = new String[5];
        this.mCountString = 0;
        this.mTypeBoolean = new int[4];
        this.mValueBoolean = new boolean[4];
        this.mCountBoolean = 0;
    }

    public void add(int r4, int r5) {
        int r3 = this.mCountInt;
        int[] r6 = this.mTypeInt;
        if (r3 < r6.length) goto L5;
        this.mTypeInt = Arrays.copyOf(r6, r6.length * 2);
        int[] r7 = this.mValueInt;
        this.mValueInt = Arrays.copyOf(r7, r7.length * 2);
    L5:
        int[] r8 = this.mTypeInt;
        int r9 = this.mCountInt;
        r8[r9] = r4;
        int[] r10 = this.mValueInt;
        this.mCountInt = r9 + 1;
        r10[r9] = r5;
    }

    public void addIfNotNull(int r3, String r4) {
        if (r4 == null) goto L5;
        add(r3, r4);
        return;
    }

    public void applyDelta(TypedValues r5) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= this.mCountInt) goto L6;
        r5.setValue(this.mTypeInt[r4], this.mValueInt[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        int r6 = 0;
    L8:
        if (r6 >= this.mCountFloat) goto L10;
        r5.setValue(this.mTypeFloat[r6], this.mValueFloat[r6]);
        r6 = r6 + 1;
        goto L8
    L10:
        int r7 = 0;
    L12:
        if (r7 >= this.mCountString) goto L15;
        r5.setValue(this.mTypeString[r7], this.mValueString[r7]);
        r7 = r7 + 1;
    L15:
        if (r3 >= this.mCountBoolean) goto L17;
        r5.setValue(this.mTypeBoolean[r3], this.mValueBoolean[r3]);
        r3 = r3 + 1;
        goto L15
    }

    public void clear() {
        this.mCountBoolean = 0;
        this.mCountString = 0;
        this.mCountFloat = 0;
        this.mCountInt = 0;
    }

    public int getInteger(int r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.mCountInt) goto L10;
        if (this.mTypeInt[r4] == r3) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return this.mValueInt[r4];
    L10:
        return -1;
    }

    public String toString() {
        return "TypedBundle{mCountInt=" + this.mCountInt + ", mCountFloat=" + this.mCountFloat + ", mCountString=" + this.mCountString + ", mCountBoolean=" + this.mCountBoolean + '}';
    }

    public void add(int r4, float r5) {
        int r3 = this.mCountFloat;
        int[] r6 = this.mTypeFloat;
        if (r3 < r6.length) goto L5;
        this.mTypeFloat = Arrays.copyOf(r6, r6.length * 2);
        float[] r7 = this.mValueFloat;
        this.mValueFloat = Arrays.copyOf(r7, r7.length * 2);
    L5:
        int[] r8 = this.mTypeFloat;
        int r9 = this.mCountFloat;
        r8[r9] = r4;
        float[] r10 = this.mValueFloat;
        this.mCountFloat = r9 + 1;
        r10[r9] = r5;
    }

    public void applyDelta(TypedBundle r5) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= this.mCountInt) goto L6;
        r5.add(this.mTypeInt[r4], this.mValueInt[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        int r6 = 0;
    L8:
        if (r6 >= this.mCountFloat) goto L10;
        r5.add(this.mTypeFloat[r6], this.mValueFloat[r6]);
        r6 = r6 + 1;
        goto L8
    L10:
        int r7 = 0;
    L12:
        if (r7 >= this.mCountString) goto L15;
        r5.add(this.mTypeString[r7], this.mValueString[r7]);
        r7 = r7 + 1;
    L15:
        if (r3 >= this.mCountBoolean) goto L17;
        r5.add(this.mTypeBoolean[r3], this.mValueBoolean[r3]);
        r3 = r3 + 1;
        goto L15
    }

    public void add(int r4, String r5) {
        int r3 = this.mCountString;
        int[] r6 = this.mTypeString;
        if (r3 < r6.length) goto L5;
        this.mTypeString = Arrays.copyOf(r6, r6.length * 2);
        String[] r7 = this.mValueString;
        this.mValueString = (String[]) Arrays.copyOf(r7, r7.length * 2);
    L5:
        int[] r8 = this.mTypeString;
        int r9 = this.mCountString;
        r8[r9] = r4;
        String[] r10 = this.mValueString;
        this.mCountString = r9 + 1;
        r10[r9] = r5;
    }

    public void add(int r4, boolean r5) {
        int r3 = this.mCountBoolean;
        int[] r6 = this.mTypeBoolean;
        if (r3 < r6.length) goto L5;
        this.mTypeBoolean = Arrays.copyOf(r6, r6.length * 2);
        boolean[] r7 = this.mValueBoolean;
        this.mValueBoolean = Arrays.copyOf(r7, r7.length * 2);
    L5:
        int[] r8 = this.mTypeBoolean;
        int r9 = this.mCountBoolean;
        r8[r9] = r4;
        boolean[] r10 = this.mValueBoolean;
        this.mCountBoolean = r9 + 1;
        r10[r9] = r5;
    }
}
