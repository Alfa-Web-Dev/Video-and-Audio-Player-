package androidx.constraintlayout.core.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridEngine {
    private static final int DEFAULT_SIZE = 3;
    public static final int HORIZONTAL = 0;
    private static final int MAX_COLUMNS = 50;
    private static final int MAX_ROWS = 50;
    public static final int VERTICAL = 1;
    private int mColumns;
    private int mColumnsSet;
    private int[][] mConstraintMatrix;
    private int mNextAvailableIndex;
    private int mNumWidgets;
    private int mOrientation;
    private boolean[][] mPositionMatrix;
    private int mRows;
    private int mRowsSet;
    private String mStrSkips;
    private String mStrSpans;

    public GridEngine() {
        this.mNextAvailableIndex = 0;
    }

    private void addAllConstraintPositions() {
        int r3 = 0;
    L4:
        if (r3 >= this.mNumWidgets) goto L13;
        if (leftOfWidget(r3) != (-1)) goto L12;
        int r4 = getNextPosition();
        int r5 = getRowByIndex(r4);
        int r6 = getColByIndex(r4);
        if (r4 == (-1)) goto L18;
        addConstraintPosition(r3, r5, r6, 1, 1);
        goto L12
    L18:
        return;
    L12:
        r3 = r3 + 1;
        goto L4
    }

    private void addConstraintPosition(int r3, int r4, int r5, int r6, int r7) {
        int[] r8 = this.mConstraintMatrix[r3];
        r8[0] = r5;
        r8[1] = r4;
        r8[2] = (r5 + r7) - 1;
        r8[3] = (r4 + r6) - 1;
    }

    private void fillConstraintMatrix(boolean r5) {
        if (r5 == false) goto L20;
        int r6 = 0;
    L6:
        if (r6 >= this.mPositionMatrix.length) goto L12;
        int r3 = 0;
    L8:
        boolean[][] r4 = this.mPositionMatrix;
        if (r3 >= r4[0].length) goto L11;
        r4[r6][r3] = true;
        r3 = r3 + 1;
        goto L8
    L11:
        r6 = r6 + 1;
        goto L6
    L12:
        int r7 = 0;
    L14:
        if (r7 >= this.mConstraintMatrix.length) goto L20;
        int r8 = 0;
    L16:
        int[][] r9 = this.mConstraintMatrix;
        if (r8 >= r9[0].length) goto L19;
        r9[r7][r8] = -1;
        r8 = r8 + 1;
        goto L16
    L19:
        r7 = r7 + 1;
    L20:
        this.mNextAvailableIndex = 0;
        String r10 = this.mStrSkips;
        if (r10 != null) goto L23;
    L27:
        String r11 = this.mStrSpans;
        if (r11 != null) goto L30;
    L34:
        addAllConstraintPositions();
        return;
    L30:
        if (r11.trim().isEmpty() == true) goto L34;
        int[][] r12 = parseSpans(this.mStrSpans);
        if (r12 == null) goto L34;
        handleSpans(r12);
        goto L34
    L23:
        if (r10.trim().isEmpty() == true) goto L27;
        int[][] r13 = parseSpans(this.mStrSkips);
        if (r13 == null) goto L27;
        handleSkips(r13);
        goto L27
    }

    private int getColByIndex(int r3) {
        if (this.mOrientation != 1) goto L7;
        return r3 / this.mRows;
    L7:
        return r3 % this.mColumns;
    }

    private int getNextPosition() {
        boolean r3 = false;
        int r4 = 0;
    L3:
        if (r3 == true) goto L12;
        r4 = this.mNextAvailableIndex;
        if (r4 >= (this.mRows * this.mColumns)) goto L6;
        int r5 = getRowByIndex(r4);
        int r6 = getColByIndex(this.mNextAvailableIndex);
        boolean[] r7 = this.mPositionMatrix[r5];
        if (r7[r6] == false) goto L11;
        r7[r6] = false;
        r3 = true;
    L11:
        this.mNextAvailableIndex++;
        goto L3
    L6:
        return -1;
    L12:
        return r4;
    }

    private int getRowByIndex(int r3) {
        if (this.mOrientation != 1) goto L7;
        return r3 % this.mRows;
    L7:
        return r3 / this.mColumns;
    }

    private void handleSkips(int[][] r8) {
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L9;
        int r4 = getRowByIndex(r8[r3][0]);
        int r5 = getColByIndex(r8[r3][0]);
        int[] r6 = r8[r3];
        if (invalidatePositions(r4, r5, r6[1], r6[2]) == false) goto L12;
        r3 = r3 + 1;
        goto L4
    L12:
        return;
    }

    private void handleSpans(int[][] r9) {
        int r3 = 0;
    L4:
        if (r3 >= r9.length) goto L9;
        int r4 = getRowByIndex(r9[r3][0]);
        int r5 = getColByIndex(r9[r3][0]);
        int[] r6 = r9[r3];
        if (invalidatePositions(r4, r5, r6[1], r6[2]) == false) goto L12;
        int[] r7 = r9[r3];
        addConstraintPosition(r3, r4, r5, r7[1], r7[2]);
        r3 = r3 + 1;
        goto L4
    L12:
        return;
    }

    private void initVariables() {
        int r3 = 0;
        boolean[][] r4 = (boolean[][]) Array.newInstance(Boolean.TYPE, new int[]{this.mRows, this.mColumns});
        this.mPositionMatrix = r4;
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        Arrays.fill(r4[r6], true);
        r6 = r6 + 1;
        goto L3
    L5:
        int r7 = this.mNumWidgets;
        if (r7 <= 0) goto L10;
        int[][] r8 = (int[][]) Array.newInstance(Integer.TYPE, new int[]{r7, 4});
        this.mConstraintMatrix = r8;
        int r9 = r8.length;
    L8:
        if (r3 >= r9) goto L13;
        Arrays.fill(r8[r3], -1);
        r3 = r3 + 1;
        goto L8
    L13:
        return;
    }

    private boolean invalidatePositions(int r6, int r7, int r8, int r9) {
        int r3 = r6;
    L4:
        if (r3 >= (r6 + r8)) goto L18;
        int r4 = r7;
    L7:
        if (r4 >= (r7 + r9)) goto L17;
        boolean[][] r5 = this.mPositionMatrix;
        if (r3 >= r5.length) goto L16;
        if (r4 >= r5[0].length) goto L16;
        boolean[] r10 = r5[r3];
        if (r10[r4] == false) goto L16;
        r10[r4] = false;
        r4 = r4 + 1;
    L16:
        return false;
    L17:
        r3 = r3 + 1;
        goto L4
    L18:
        return true;
    }

    private boolean isSpansValid(CharSequence r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        return true;
    }

    private int[][] parseSpans(String r9) {
        if (isSpansValid(r9) == true) goto L6;
        return null;
    L6:
        String[] r10 = r9.split(",");
        int[][] r3 = (int[][]) Array.newInstance(Integer.TYPE, new int[]{r10.length, 3});
        int r4 = 0;
    L8:
        if (r4 >= r10.length) goto L10;
        String[] r5 = r10[r4].trim().split(":");
        String[] r6 = r5[1].split("x");
        r3[r4][0] = Integer.parseInt(r5[0]);
        r3[r4][1] = Integer.parseInt(r6[0]);
        r3[r4][2] = Integer.parseInt(r6[1]);
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    }

    private void updateActualRowsAndColumns() {
        int r3 = this.mRowsSet;
        if (r3 == 0) goto L9;
        int r4 = this.mColumnsSet;
        if (r4 == 0) goto L9;
        this.mRows = r3;
        this.mColumns = r4;
        return;
    L9:
        int r5 = this.mColumnsSet;
        if (r5 <= 0) goto L13;
        this.mColumns = r5;
        this.mRows = ((this.mNumWidgets + r5) - 1) / r5;
        return;
    L13:
        if (r3 <= 0) goto L16;
        this.mRows = r3;
        this.mColumns = ((this.mNumWidgets + r3) - 1) / r3;
        return;
    L16:
        int r6 = (int) (Math.sqrt(this.mNumWidgets) + 1.5d);
        this.mRows = r6;
        this.mColumns = ((this.mNumWidgets + r6) - 1) / r6;
    }

    public int bottomOfWidget(int r3) {
        int[][] r4 = this.mConstraintMatrix;
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r3 < r4.length) goto L8;
        return 0;
    L8:
        return r4[r3][3];
    }

    public int leftOfWidget(int r4) {
        int[][] r3 = this.mConstraintMatrix;
        if (r3 != null) goto L5;
    L9:
        return 0;
    L5:
        if (r4 >= r3.length) goto L9;
        return r3[r4][0];
    }

    public int rightOfWidget(int r3) {
        int[][] r4 = this.mConstraintMatrix;
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r3 < r4.length) goto L8;
        return 0;
    L8:
        return r4[r3][2];
    }

    public void setColumns(int r3) {
        if (r3 <= 50) goto L6;
        return;
    L6:
        if (this.mColumnsSet != r3) goto L8;
        return;
    L8:
        this.mColumnsSet = r3;
        updateActualRowsAndColumns();
    }

    public void setNumWidgets(int r3) {
        if (r3 <= (this.mRows * this.mColumns)) goto L5;
        return;
    L5:
        this.mNumWidgets = r3;
    }

    public void setOrientation(int r3) {
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L7;
        return;
    L7:
        if (this.mOrientation != r3) goto L9;
        return;
    L9:
        this.mOrientation = r3;
    }

    public void setRows(int r3) {
        if (r3 <= 50) goto L6;
        return;
    L6:
        if (this.mRowsSet != r3) goto L8;
        return;
    L8:
        this.mRowsSet = r3;
        updateActualRowsAndColumns();
    }

    public void setSkips(String r3) {
        String r4 = this.mStrSkips;
        if (r4 != null) goto L5;
    L7:
        this.mStrSkips = r3;
        return;
    L5:
        if (r4.equals(r3) == false) goto L7;
    }

    public void setSpans(CharSequence r3) {
        String r4 = this.mStrSpans;
        if (r4 != null) goto L5;
    L7:
        this.mStrSpans = r3.toString();
        return;
    L5:
        if (r4.equals(r3.toString()) == false) goto L7;
    }

    public void setup() {
        int[][] r3 = this.mConstraintMatrix;
        boolean r4 = false;
        if (r3 != null) goto L5;
    L14:
        if (r4 == true) goto L16;
        initVariables();
    L16:
        fillConstraintMatrix(r4);
        return;
    L5:
        if (r3.length != this.mNumWidgets) goto L14;
        boolean[][] r5 = this.mPositionMatrix;
        if (r5 == null) goto L14;
        if (r5.length != this.mRows) goto L14;
        if (r5[0].length != this.mColumns) goto L14;
        r4 = true;
        goto L14
    }

    public int topOfWidget(int r3) {
        int[][] r4 = this.mConstraintMatrix;
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r3 < r4.length) goto L8;
        return 0;
    L8:
        return r4[r3][1];
    }

    public GridEngine(int r3, int r4) {
        this.mNextAvailableIndex = 0;
        this.mRowsSet = r3;
        this.mColumnsSet = r4;
        if (r3 <= 50) goto L5;
        this.mRowsSet = 3;
    L5:
        if (r4 <= 50) goto L7;
        this.mColumnsSet = 3;
    L7:
        updateActualRowsAndColumns();
        initVariables();
    }

    public GridEngine(int r4, int r5, int r6) {
        this.mNextAvailableIndex = 0;
        this.mRowsSet = r4;
        this.mColumnsSet = r5;
        this.mNumWidgets = r6;
        if (r4 <= 50) goto L5;
        this.mRowsSet = 3;
    L5:
        if (r5 <= 50) goto L7;
        this.mColumnsSet = 3;
    L7:
        updateActualRowsAndColumns();
        int r7 = this.mRows;
        int r8 = this.mColumns;
        if (r6 <= (r7 * r8)) goto L10;
    L11:
        this.mNumWidgets = r7 * r8;
    L12:
        initVariables();
        fillConstraintMatrix(false);
        return;
    L10:
        if (r6 >= 1) goto L12;
        goto L11
    }
}
