package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class QuantizerWsmeans {
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    private static final class Distance implements Comparable<Distance> {
        double distance;
        int index;

        Distance() {
            this.index = -1;
            this.distance = -1.0d;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Distance r3) {
            return compareTo2(r3);
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(Distance r4) {
            return Double.valueOf(this.distance).compareTo(Double.valueOf(r4.distance));
        }
    }

    private QuantizerWsmeans() {
    }

    public static Map<Integer, Integer> quantize(int[] r25, int[] r26, int r27) {
        Random r3 = new Random(272008);
        LinkedHashMap r4 = new LinkedHashMap();
        double[][] r5 = new double[r25.length][];
        int[] r6 = new int[r25.length];
        PointProviderLab r7 = new PointProviderLab();
        int r8 = 0;
        int r9 = 0;
    L3:
        char r11 = 1;
        if (r8 >= r25.length) goto L10;
        int r10 = r25[r8];
        Integer r12 = (Integer) r4.get(Integer.valueOf(r10));
        if (r12 != null) goto L8;
        r5[r9] = r7.fromInt(r10);
        r6[r9] = r10;
        r9 = r9 + 1;
        r4.put(Integer.valueOf(r10), 1);
    L9:
        r8 = r8 + 1;
        goto L3
    L8:
        r4.put(Integer.valueOf(r10), Integer.valueOf(r12.intValue() + 1));
        goto L9
    L10:
        int[] r13 = new int[r9];
        int r14 = 0;
    L11:
        if (r14 >= r9) goto L13;
        r13[r14] = ((Integer) r4.get(Integer.valueOf(r6[r14]))).intValue();
        r14 = r14 + 1;
        goto L11
    L13:
        int r15 = Math.min(r27, r9);
        if (r26.length == 0) goto L16;
        r15 = Math.min(r15, r26.length);
    L16:
        double[][] r16 = new double[r15][];
        int r17 = 0;
        int r18 = 0;
    L18:
        if (r17 >= r26.length) goto L20;
        r16[r17] = r7.fromInt(r26[r17]);
        r18 = r18 + 1;
        r17 = r17 + 1;
        goto L18
    L20:
        int r19 = r15 - r18;
        if (r19 <= 0) goto L25;
        int r20 = 0;
    L23:
        if (r20 >= r19) goto L25;
        r20 = r20 + 1;
    L25:
        int[] r21 = new int[r9];
        int r22 = 0;
    L26:
        if (r22 >= r9) goto L28;
        r21[r22] = r3.nextInt(r15);
        r22 = r22 + 1;
        goto L26
    L28:
        int[][] r23 = new int[r15][];
        int r24 = 0;
    L29:
        if (r24 >= r15) goto L31;
        r23[r24] = new int[r15];
        r24 = r24 + 1;
        goto L29
    L31:
        Distance[][] r28 = new Distance[r15][];
        int r110 = 0;
    L32:
        if (r110 >= r15) goto L37;
        r28[r110] = new Distance[r15];
        int r111 = 0;
    L34:
        if (r111 >= r15) goto L36;
        r28[r110][r111] = new Distance();
        r111 = r111 + 1;
        goto L34
    L36:
        r110 = r110 + 1;
        goto L32
    L37:
        int[] r112 = new int[r15];
        int r113 = 0;
    L39:
        if (r113 >= 10) goto L82;
        int r114 = 0;
    L41:
        if (r114 >= r15) goto L49;
        int r115 = r114 + 1;
        int r116 = r115;
    L43:
        if (r116 >= r15) goto L45;
        int[] r29 = r13;
        double r30 = r7.distance(r16[r114], r16[r116]);
        Distance r31 = r28[r116][r114];
        r31.distance = r30;
        r31.index = r114;
        Distance r32 = r28[r114][r116];
        r32.distance = r30;
        r32.index = r116;
        r116 = r116 + 1;
        r13 = r29;
        r21 = r21;
        r11 = r11;
        goto L43
    L45:
        int[] r210 = r13;
        int[] r211 = r21;
        char r117 = r11;
        Arrays.sort(r28[r114]);
        int r33 = 0;
    L46:
        if (r33 >= r15) goto L48;
        r23[r114][r33] = r28[r114][r33].index;
        r33 = r33 + 1;
        goto L46
    L48:
        r13 = r210;
        r21 = r211;
        r114 = r115;
        r11 = r117;
        goto L41
    L49:
        int[] r212 = r13;
        int[] r213 = r21;
        char r118 = r11;
        int r34 = 0;
        int r35 = 0;
    L50:
        if (r34 >= r9) goto L67;
        double[] r36 = r5[r34];
        int r119 = r213[r34];
        double r120 = r7.distance(r36, r16[r119]);
        int r121 = r34;
        double r122 = r120;
        int r37 = -1;
        int r123 = 0;
    L52:
        if (r123 >= r15) goto L60;
        int r214 = r35;
        int[][] r215 = r23;
        if (r28[r119][r123].distance >= (4.0d * r120)) goto L59;
        double r38 = r7.distance(r36, r16[r123]);
        if (r38 >= r122) goto L59;
        r122 = r38;
        r37 = r123;
    L59:
        r123 = r123 + 1;
        r23 = r215;
        r35 = r214;
        goto L52
    L60:
        int r216 = r35;
        int[][] r217 = r23;
        if (r37 != (-1)) goto L63;
    L65:
        r35 = r216;
    L66:
        r34 = r121 + 1;
        r23 = r217;
        goto L50
    L63:
        if (Math.abs(Math.sqrt(r122) - Math.sqrt(r120)) <= 3.0d) goto L65;
        r35 = r216 + 1;
        r213[r121] = r37;
        goto L66
    L67:
        int[][] r218 = r23;
        if (r35 != 0) goto L71;
        if (r113 != 0) goto L82;
    L71:
        double[] r39 = new double[r15];
        double[] r40 = new double[r15];
        double[] r41 = new double[r15];
        boolean r42 = false;
        Arrays.fill(r112, 0);
        int r124 = 0;
    L72:
        if (r124 >= r9) goto L74;
        int r125 = r213[r124];
        double[] r126 = r5[r124];
        boolean r127 = r42;
        int r43 = r212[r124];
        r112[r125] = r112[r125] + r43;
        double r128 = r43;
        r39[r125] = r39[r125] + (r126[r127 ? 1 : 0] * r128);
        r40[r125] = r40[r125] + (r126[r118] * r128);
        r41[r125] = r41[r125] + (r126[2] * r128);
        r124 = r124 + 1;
        r42 = false;
        goto L72
    L74:
        int r44 = 0;
    L75:
        if (r44 >= r15) goto L81;
        int r129 = r112[r44];
        if (r129 != 0) goto L79;
        r16[r44] = new double[]{0.0d, 0.0d, 0.0d};
        double[] r130 = r40;
    L80:
        r44 = r44 + 1;
        r39 = r39;
        r40 = r130;
        goto L75
    L79:
        double r131 = r39[r44];
        r130 = r40;
        double r45 = r129;
        double r132 = r131 / r45;
        double r133 = r130[r44] / r45;
        double r219 = r41[r44] / r45;
        double[] r46 = r16[r44];
        r46[0] = r132;
        r46[r118] = r133;
        r46[2] = r219;
        goto L80
    L81:
        r113 = r113 + 1;
        r13 = r212;
        r21 = r213;
        r11 = r118;
        r23 = r218;
    L82:
        LinkedHashMap r47 = new LinkedHashMap();
        int r48 = 0;
    L83:
        if (r48 >= r15) goto L92;
        int r49 = r112[r48];
        if (r49 == 0) goto L91;
        int r50 = r7.toInt(r16[r48]);
        if (r47.containsKey(Integer.valueOf(r50)) == true) goto L91;
        r47.put(Integer.valueOf(r50), Integer.valueOf(r49));
    L91:
        r48 = r48 + 1;
        goto L83
    L92:
        return r47;
    }
}
