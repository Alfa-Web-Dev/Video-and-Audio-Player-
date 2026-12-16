package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class QuantizerWu implements Quantizer {
    private static final int INDEX_BITS = 5;
    private static final int INDEX_COUNT = 33;
    private static final int TOTAL_SIZE = 35937;
    Box[] cubes;
    double[] moments;
    int[] momentsB;
    int[] momentsG;
    int[] momentsR;
    int[] weights;

    /* JADX INFO: renamed from: com.google.android.material.color.utilities.QuantizerWu$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction = null;

        static {
            int[] r3 = new int[Direction.values().length];
            $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction = r3;
            r3[Direction.RED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[Direction.GREEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[Direction.BLUE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static final class Box {

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        int f34044b0;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        int f34045b1;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f34046g0;

        /* JADX INFO: renamed from: g1, reason: collision with root package name */
        int f34047g1;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        int f34048r0;

        /* JADX INFO: renamed from: r1, reason: collision with root package name */
        int f34049r1;
        int vol;

        private Box() {
            this.f34048r0 = 0;
            this.f34049r1 = 0;
            this.f34046g0 = 0;
            this.f34047g1 = 0;
            this.f34044b0 = 0;
            this.f34045b1 = 0;
            this.vol = 0;
        }

        /* synthetic */ Box(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class CreateBoxesResult {
        int resultCount;

        CreateBoxesResult(int r3, int r4) {
            this.resultCount = r4;
        }
    }

    private static final enum Direction extends Enum<Direction> {
        private static final /* synthetic */ Direction[] $VALUES = null;
        public static final Direction BLUE = null;
        public static final Direction GREEN = null;
        public static final Direction RED = null;

        static {
            Direction r3 = new Direction("RED", 0);
            RED = r3;
            Direction r4 = new Direction("GREEN", 1);
            GREEN = r4;
            Direction r5 = new Direction("BLUE", 2);
            BLUE = r5;
            $VALUES = new Direction[]{r3, r4, r5};
        }

        private Direction(String r3, int r4) {
            super(r3, r4);
        }

        public static Direction valueOf(String r3) {
            return (Direction) Enum.valueOf(Direction.class, r3);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    private static final class MaximizeResult {
        int cutLocation;
        double maximum;

        MaximizeResult(int r3, double r4) {
            this.cutLocation = r3;
            this.maximum = r4;
        }
    }

    public QuantizerWu() {
    }

    static int bottom(Box r3, Direction r4, int[] r5) {
        int r6 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[r4.ordinal()];
        if (r6 != 1) goto L5;
        int r7 = ((-r5[getIndex(r3.f34048r0, r3.f34047g1, r3.f34045b1)]) + r5[getIndex(r3.f34048r0, r3.f34047g1, r3.f34044b0)]) + r5[getIndex(r3.f34048r0, r3.f34046g0, r3.f34045b1)];
        int r8 = r5[getIndex(r3.f34048r0, r3.f34046g0, r3.f34044b0)];
    L10:
        return r7 - r8;
    L5:
        if (r6 != 2) goto L7;
        r7 = ((-r5[getIndex(r3.f34049r1, r3.f34046g0, r3.f34045b1)]) + r5[getIndex(r3.f34049r1, r3.f34046g0, r3.f34044b0)]) + r5[getIndex(r3.f34048r0, r3.f34046g0, r3.f34045b1)];
        r8 = r5[getIndex(r3.f34048r0, r3.f34046g0, r3.f34044b0)];
        goto L10
    L7:
        if (r6 != 3) goto L12;
        r7 = ((-r5[getIndex(r3.f34049r1, r3.f34047g1, r3.f34044b0)]) + r5[getIndex(r3.f34049r1, r3.f34046g0, r3.f34044b0)]) + r5[getIndex(r3.f34048r0, r3.f34047g1, r3.f34044b0)];
        r8 = r5[getIndex(r3.f34048r0, r3.f34046g0, r3.f34044b0)];
        goto L10
    L12:
        throw new IllegalArgumentException("unexpected direction " + r4);
    }

    static int getIndex(int r3, int r4, int r5) {
        return (((((r3 << 10) + (r3 << 6)) + r3) + (r4 << 5)) + r4) + r5;
    }

    static int top(Box r3, Direction r4, int r5, int[] r6) {
        int r7 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[r4.ordinal()];
        if (r7 != 1) goto L5;
        int r8 = (r6[getIndex(r5, r3.f34047g1, r3.f34045b1)] - r6[getIndex(r5, r3.f34047g1, r3.f34044b0)]) - r6[getIndex(r5, r3.f34046g0, r3.f34045b1)];
        int r9 = r6[getIndex(r5, r3.f34046g0, r3.f34044b0)];
    L10:
        return r8 + r9;
    L5:
        if (r7 != 2) goto L7;
        r8 = (r6[getIndex(r3.f34049r1, r5, r3.f34045b1)] - r6[getIndex(r3.f34049r1, r5, r3.f34044b0)]) - r6[getIndex(r3.f34048r0, r5, r3.f34045b1)];
        r9 = r6[getIndex(r3.f34048r0, r5, r3.f34044b0)];
        goto L10
    L7:
        if (r7 != 3) goto L12;
        r8 = (r6[getIndex(r3.f34049r1, r3.f34047g1, r5)] - r6[getIndex(r3.f34049r1, r3.f34046g0, r5)]) - r6[getIndex(r3.f34048r0, r3.f34047g1, r5)];
        r9 = r6[getIndex(r3.f34048r0, r3.f34046g0, r5)];
        goto L10
    L12:
        throw new IllegalArgumentException("unexpected direction " + r4);
    }

    static int volume(Box r4, int[] r5) {
        return ((((((r5[getIndex(r4.f34049r1, r4.f34047g1, r4.f34045b1)] - r5[getIndex(r4.f34049r1, r4.f34047g1, r4.f34044b0)]) - r5[getIndex(r4.f34049r1, r4.f34046g0, r4.f34045b1)]) + r5[getIndex(r4.f34049r1, r4.f34046g0, r4.f34044b0)]) - r5[getIndex(r4.f34048r0, r4.f34047g1, r4.f34045b1)]) + r5[getIndex(r4.f34048r0, r4.f34047g1, r4.f34044b0)]) + r5[getIndex(r4.f34048r0, r4.f34046g0, r4.f34045b1)]) - r5[getIndex(r4.f34048r0, r4.f34046g0, r4.f34044b0)];
    }

    void constructHistogram(Map<Integer, Integer> r9) {
        this.weights = new int[TOTAL_SIZE];
        this.momentsR = new int[TOTAL_SIZE];
        this.momentsG = new int[TOTAL_SIZE];
        this.momentsB = new int[TOTAL_SIZE];
        this.moments = new double[TOTAL_SIZE];
        Iterator<Map.Entry<Integer, Integer>> r10 = r9.entrySet().iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Map.Entry<Integer, Integer> r3 = r10.next();
        int r4 = r3.getKey().intValue();
        int r5 = r3.getValue().intValue();
        int r6 = ColorUtils.redFromArgb(r4);
        int r7 = ColorUtils.greenFromArgb(r4);
        int r8 = ColorUtils.blueFromArgb(r4);
        int r11 = getIndex((r6 >> 3) + 1, (r7 >> 3) + 1, (r8 >> 3) + 1);
        int[] r12 = this.weights;
        r12[r11] = r12[r11] + r5;
        int[] r13 = this.momentsR;
        r13[r11] = r13[r11] + (r6 * r5);
        int[] r14 = this.momentsG;
        r14[r11] = r14[r11] + (r7 * r5);
        int[] r15 = this.momentsB;
        r15[r11] = r15[r11] + (r8 * r5);
        double[] r16 = this.moments;
        r16[r11] = r16[r11] + ((double) (r5 * (((r6 * r6) + (r7 * r7)) + (r8 * r8))));
        goto L4
    }

    CreateBoxesResult createBoxes(int r14) {
        this.cubes = new Box[r14];
        int r3 = 0;
    L3:
        if (r3 >= r14) goto L5;
        this.cubes[r3] = new Box(null);
        r3 = r3 + 1;
        goto L3
    L5:
        double[] r4 = new double[r14];
        Box r5 = this.cubes[0];
        r5.f34049r1 = 32;
        r5.f34047g1 = 32;
        r5.f34045b1 = 32;
        int r6 = 0;
        int r7 = 1;
    L6:
        if (r7 >= r14) goto L29;
        Box[] r8 = this.cubes;
        if (cut(r8[r6], r8[r7]).booleanValue() == false) goto L18;
        Box r9 = this.cubes[r6];
        if (r9.vol <= 1) goto L12;
        double r10 = variance(r9);
    L13:
        r4[r6] = r10;
        Box r11 = this.cubes[r7];
        if (r11.vol <= 1) goto L16;
        double r12 = variance(r11);
    L17:
        r4[r7] = r12;
    L19:
        double r13 = r4[0];
        int r15 = 0;
        int r16 = 1;
    L20:
        if (r16 > r7) goto L26;
        double r17 = r4[r16];
        if (r17 <= r13) goto L24;
        r15 = r16;
        r13 = r17;
    L24:
        r16 = r16 + 1;
        goto L20
    L26:
        if (r13 <= 0.0d) goto L27;
        r7 = r7 + 1;
        r6 = r15;
        goto L6
    L27:
        int r18 = r7 + 1;
    L31:
        return new CreateBoxesResult(r14, r18);
    L16:
        r12 = 0.0d;
        goto L17
    L12:
        r10 = 0.0d;
        goto L13
    L18:
        r4[r6] = 0.0d;
        r7 = r7 - 1;
        goto L19
    L29:
        r18 = r14;
        goto L31
    }

    void createMoments() {
        int r3 = 1;
    L3:
        int r4 = 33;
        if (r3 >= 33) goto L12;
        int[] r5 = new int[33];
        int[] r6 = new int[33];
        int[] r7 = new int[33];
        int[] r8 = new int[33];
        double[] r9 = new double[33];
        int r10 = 1;
    L6:
        if (r10 >= r4) goto L11;
        int r11 = 0;
        int r13 = 0;
        double r14 = 0.0d;
        int r12 = 1;
        int r15 = 0;
        int r16 = 0;
    L8:
        if (r12 >= r4) goto L10;
        int r17 = getIndex(r3, r10, r12);
        r11 = r11 + this.weights[r17];
        r15 = r15 + this.momentsR[r17];
        r16 = r16 + this.momentsG[r17];
        r13 = r13 + this.momentsB[r17];
        r14 = r14 + this.moments[r17];
        r5[r12] = r5[r12] + r11;
        r6[r12] = r6[r12] + r15;
        r7[r12] = r7[r12] + r16;
        r8[r12] = r8[r12] + r13;
        r9[r12] = r9[r12] + r14;
        int r18 = getIndex(r3 - 1, r10, r12);
        int r19 = r12;
        int[] r20 = this.weights;
        r20[r17] = r20[r18] + r5[r19];
        int[] r21 = this.momentsR;
        r21[r17] = r21[r18] + r6[r19];
        int[] r22 = this.momentsG;
        r22[r17] = r22[r18] + r7[r19];
        int[] r23 = this.momentsB;
        r23[r17] = r23[r18] + r8[r19];
        double[] r24 = this.moments;
        r24[r17] = r24[r18] + r9[r19];
        r12 = r19 + 1;
        r4 = 33;
        goto L8
    L10:
        r10 = r10 + 1;
        r4 = 33;
        goto L6
    L11:
        r3 = r3 + 1;
        goto L3
    }

    List<Integer> createResult(int r8) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L8;
        Box r5 = this.cubes[r4];
        int r6 = volume(r5, this.weights);
        if (r6 <= 0) goto L7;
        int r7 = volume(r5, this.momentsR) / r6;
        int r9 = volume(r5, this.momentsG) / r6;
        int r10 = volume(r5, this.momentsB) / r6;
        int r11 = r10 & 255;
        r3.add(Integer.valueOf(r11 | ((((r7 & 255) << 16) | ViewCompat.MEASURED_STATE_MASK) | ((r9 & 255) << 8))));
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        return r3;
    }

    Boolean cut(Box r17, Box r18) {
        int r5 = volume(r17, this.momentsR);
        int r6 = volume(r17, this.momentsG);
        int r7 = volume(r17, this.momentsB);
        int r8 = volume(r17, this.weights);
        Direction r3 = Direction.RED;
        MaximizeResult r11 = maximize(r17, r3, r17.f34048r0 + 1, r17.f34049r1, r5, r6, r7, r8);
        Direction r4 = Direction.GREEN;
        MaximizeResult r13 = maximize(r17, r4, r17.f34046g0 + 1, r17.f34047g1, r5, r6, r7, r8);
        Direction r9 = Direction.BLUE;
        MaximizeResult r10 = maximize(r17, r9, r17.f34044b0 + 1, r17.f34045b1, r5, r6, r7, r8);
        double r12 = r11.maximum;
        double r14 = r13.maximum;
        double r15 = r10.maximum;
        if (r12 < r14) goto L12;
        if (r12 < r15) goto L12;
        if (r11.cutLocation < 0) goto L9;
        r9 = r3;
    L16:
        r18.f34049r1 = r17.f34049r1;
        r18.f34047g1 = r17.f34047g1;
        r18.f34045b1 = r17.f34045b1;
        int r16 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[r9.ordinal()];
        if (r16 != 1) goto L19;
        int r19 = r11.cutLocation;
        r17.f34049r1 = r19;
        r18.f34048r0 = r19;
        r18.f34046g0 = r17.f34046g0;
        r18.f34044b0 = r17.f34044b0;
    L26:
        r17.vol = ((r17.f34049r1 - r17.f34048r0) * (r17.f34047g1 - r17.f34046g0)) * (r17.f34045b1 - r17.f34044b0);
        r18.vol = ((r18.f34049r1 - r18.f34048r0) * (r18.f34047g1 - r18.f34046g0)) * (r18.f34045b1 - r18.f34044b0);
        return Boolean.TRUE;
    L19:
        if (r16 != 2) goto L21;
        int r20 = r13.cutLocation;
        r17.f34047g1 = r20;
        r18.f34048r0 = r17.f34048r0;
        r18.f34046g0 = r20;
        r18.f34044b0 = r17.f34044b0;
        goto L26
    L21:
        if (r16 != 3) goto L26;
        int r21 = r10.cutLocation;
        r17.f34045b1 = r21;
        r18.f34048r0 = r17.f34048r0;
        r18.f34046g0 = r17.f34046g0;
        r18.f34044b0 = r21;
        goto L26
    L9:
        return Boolean.FALSE;
    L12:
        if (r14 < r12) goto L16;
        if (r14 < r15) goto L16;
        r9 = r4;
        goto L16
    }

    MaximizeResult maximize(Box r19, Direction r20, int r21, int r22, int r23, int r24, int r25, int r26) {
        QuantizerWu r3 = this;
        Box r4 = r19;
        int r5 = bottom(r4, r20, r3.momentsR);
        int r6 = bottom(r4, r20, r3.momentsG);
        int r7 = bottom(r4, r20, r3.momentsB);
        int r8 = bottom(r4, r20, r3.weights);
        int r10 = -1;
        double r9 = 0.0d;
        int r11 = r21;
    L3:
        if (r11 >= r22) goto L15;
        int r12 = top(r4, r20, r11, r3.momentsR) + r5;
        int r13 = top(r4, r20, r11, r3.momentsG) + r6;
        int r14 = top(r4, r20, r11, r3.momentsB) + r7;
        int r15 = top(r4, r20, r11, r3.weights) + r8;
        if (r15 == 0) goto L13;
        double r16 = ((double) (((r12 * r12) + (r13 * r13)) + (r14 * r14))) / ((double) r15);
        int r17 = r23 - r12;
        int r18 = r24 - r13;
        int r110 = r25 - r14;
        int r111 = r26 - r15;
        if (r111 == 0) goto L13;
        double r27 = r16 + (((double) (((r17 * r17) + (r18 * r18)) + (r110 * r110))) / ((double) r111));
        if (r27 <= r9) goto L13;
        r9 = r27;
        r10 = r11;
    L13:
        r11 = r11 + 1;
        r3 = this;
        r4 = r19;
        goto L3
    L15:
        return new MaximizeResult(r10, r9);
    }

    @Override // com.google.android.material.color.utilities.Quantizer
    public QuantizerResult quantize(int[] r3, int r4) {
        constructHistogram(new QuantizerMap().quantize(r3, r4).colorToCount);
        createMoments();
        List<Integer> r5 = createResult(createBoxes(r4).resultCount);
        LinkedHashMap r6 = new LinkedHashMap();
        Iterator<Integer> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        Integer r8 = r7.next();
        r8.intValue();
        r6.put(r8, 0);
        goto L4
    L7:
        return new QuantizerResult(r6);
    }

    double variance(Box r10) {
        int r3 = volume(r10, this.momentsR);
        int r4 = volume(r10, this.momentsG);
        int r5 = volume(r10, this.momentsB);
        int r6 = ((r3 * r3) + (r4 * r4)) + (r5 * r5);
        return (((((((this.moments[getIndex(r10.f34049r1, r10.f34047g1, r10.f34045b1)] - this.moments[getIndex(r10.f34049r1, r10.f34047g1, r10.f34044b0)]) - this.moments[getIndex(r10.f34049r1, r10.f34046g0, r10.f34045b1)]) + this.moments[getIndex(r10.f34049r1, r10.f34046g0, r10.f34044b0)]) - this.moments[getIndex(r10.f34048r0, r10.f34047g1, r10.f34045b1)]) + this.moments[getIndex(r10.f34048r0, r10.f34047g1, r10.f34044b0)]) + this.moments[getIndex(r10.f34048r0, r10.f34046g0, r10.f34045b1)]) - this.moments[getIndex(r10.f34048r0, r10.f34046g0, r10.f34044b0)]) - (((double) r6) / ((double) volume(r10, this.weights)));
    }
}
