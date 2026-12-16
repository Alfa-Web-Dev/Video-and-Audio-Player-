package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrameArray {

    public static class CustomArray {
        private static final int EMPTY = 999;
        int mCount;
        int[] mKeys;
        CustomAttribute[] mValues;

        public CustomArray() {
            this.mKeys = new int[101];
            this.mValues = new CustomAttribute[101];
            clear();
        }

        public void append(int r3, CustomAttribute r4) {
            if (this.mValues[r3] == null) goto L5;
            remove(r3);
        L5:
            this.mValues[r3] = r4;
            int[] r5 = this.mKeys;
            int r6 = this.mCount;
            this.mCount = r6 + 1;
            r5[r6] = r3;
            Arrays.sort(r5);
        }

        public void clear() {
            Arrays.fill(this.mKeys, 999);
            Arrays.fill(this.mValues, null);
            this.mCount = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.mKeys, this.mCount)));
            System.out.print("K: [");
            int r3 = 0;
        L4:
            if (r3 >= this.mCount) goto L10;
            PrintStream r4 = System.out;
            StringBuilder r5 = new StringBuilder();
            if (r3 != 0) goto L8;
            String r6 = "";
        L9:
            r5.append(r6);
            r5.append(valueAt(r3));
            r4.print(r5.toString());
            r3 = r3 + 1;
            goto L4
        L8:
            r6 = ", ";
            goto L9
        L10:
            System.out.println("]");
        }

        public int keyAt(int r3) {
            return this.mKeys[r3];
        }

        public void remove(int r5) {
            this.mValues[r5] = null;
            int r3 = 0;
            int r4 = 0;
        L3:
            int r6 = this.mCount;
            if (r3 >= r6) goto L11;
            int[] r7 = this.mKeys;
            if (r5 != r7[r3]) goto L8;
            r7[r3] = 999;
            r4 = r4 + 1;
        L8:
            if (r3 == r4) goto L10;
            r7[r3] = r7[r4];
        L10:
            r4 = r4 + 1;
            r3 = r3 + 1;
            goto L3
        L11:
            this.mCount = r6 - 1;
        }

        public int size() {
            return this.mCount;
        }

        public CustomAttribute valueAt(int r3) {
            return this.mValues[this.mKeys[r3]];
        }
    }

    public static class CustomVar {
        private static final int EMPTY = 999;
        int mCount;
        int[] mKeys;
        CustomVariable[] mValues;

        public CustomVar() {
            this.mKeys = new int[101];
            this.mValues = new CustomVariable[101];
            clear();
        }

        public void append(int r3, CustomVariable r4) {
            if (this.mValues[r3] == null) goto L5;
            remove(r3);
        L5:
            this.mValues[r3] = r4;
            int[] r5 = this.mKeys;
            int r6 = this.mCount;
            this.mCount = r6 + 1;
            r5[r6] = r3;
            Arrays.sort(r5);
        }

        public void clear() {
            Arrays.fill(this.mKeys, 999);
            Arrays.fill(this.mValues, null);
            this.mCount = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.mKeys, this.mCount)));
            System.out.print("K: [");
            int r3 = 0;
        L4:
            if (r3 >= this.mCount) goto L10;
            PrintStream r4 = System.out;
            StringBuilder r5 = new StringBuilder();
            if (r3 != 0) goto L8;
            String r6 = "";
        L9:
            r5.append(r6);
            r5.append(valueAt(r3));
            r4.print(r5.toString());
            r3 = r3 + 1;
            goto L4
        L8:
            r6 = ", ";
            goto L9
        L10:
            System.out.println("]");
        }

        public int keyAt(int r3) {
            return this.mKeys[r3];
        }

        public void remove(int r5) {
            this.mValues[r5] = null;
            int r3 = 0;
            int r4 = 0;
        L3:
            int r6 = this.mCount;
            if (r3 >= r6) goto L11;
            int[] r7 = this.mKeys;
            if (r5 != r7[r3]) goto L8;
            r7[r3] = 999;
            r4 = r4 + 1;
        L8:
            if (r3 == r4) goto L10;
            r7[r3] = r7[r4];
        L10:
            r4 = r4 + 1;
            r3 = r3 + 1;
            goto L3
        L11:
            this.mCount = r6 - 1;
        }

        public int size() {
            return this.mCount;
        }

        public CustomVariable valueAt(int r3) {
            return this.mValues[this.mKeys[r3]];
        }
    }

    static class FloatArray {
        private static final int EMPTY = 999;
        int mCount;
        int[] mKeys;
        float[][] mValues;

        FloatArray() {
            this.mKeys = new int[101];
            this.mValues = new float[101][];
            clear();
        }

        public void append(int r3, float[] r4) {
            if (this.mValues[r3] == null) goto L5;
            remove(r3);
        L5:
            this.mValues[r3] = r4;
            int[] r5 = this.mKeys;
            int r6 = this.mCount;
            this.mCount = r6 + 1;
            r5[r6] = r3;
            Arrays.sort(r5);
        }

        public void clear() {
            Arrays.fill(this.mKeys, 999);
            Arrays.fill(this.mValues, null);
            this.mCount = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.mKeys, this.mCount)));
            System.out.print("K: [");
            int r3 = 0;
        L4:
            if (r3 >= this.mCount) goto L10;
            PrintStream r4 = System.out;
            StringBuilder r5 = new StringBuilder();
            if (r3 != 0) goto L8;
            String r6 = "";
        L9:
            r5.append(r6);
            r5.append(Arrays.toString(valueAt(r3)));
            r4.print(r5.toString());
            r3 = r3 + 1;
            goto L4
        L8:
            r6 = ", ";
            goto L9
        L10:
            System.out.println("]");
        }

        public int keyAt(int r3) {
            return this.mKeys[r3];
        }

        public void remove(int r5) {
            this.mValues[r5] = null;
            int r3 = 0;
            int r4 = 0;
        L3:
            int r6 = this.mCount;
            if (r3 >= r6) goto L11;
            int[] r7 = this.mKeys;
            if (r5 != r7[r3]) goto L8;
            r7[r3] = 999;
            r4 = r4 + 1;
        L8:
            if (r3 == r4) goto L10;
            r7[r3] = r7[r4];
        L10:
            r4 = r4 + 1;
            r3 = r3 + 1;
            goto L3
        L11:
            this.mCount = r6 - 1;
        }

        public int size() {
            return this.mCount;
        }

        public float[] valueAt(int r3) {
            return this.mValues[this.mKeys[r3]];
        }
    }

    public KeyFrameArray() {
    }
}
