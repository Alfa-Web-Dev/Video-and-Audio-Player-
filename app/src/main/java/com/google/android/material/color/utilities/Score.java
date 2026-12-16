package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Score {
    private static final int BLUE_500 = -12417548;
    private static final double CUTOFF_CHROMA = 5.0d;
    private static final double CUTOFF_EXCITED_PROPORTION = 0.01d;
    private static final int MAX_COLOR_COUNT = 4;
    private static final double TARGET_CHROMA = 48.0d;
    private static final double WEIGHT_CHROMA_ABOVE = 0.3d;
    private static final double WEIGHT_CHROMA_BELOW = 0.1d;
    private static final double WEIGHT_PROPORTION = 0.7d;

    private static class ScoredComparator implements Comparator<ScoredHCT> {
        public ScoredComparator() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(ScoredHCT r3, ScoredHCT r4) {
            return compare2(r3, r4);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(ScoredHCT r3, ScoredHCT r4) {
            return Double.compare(r4.score, r3.score);
        }
    }

    private static class ScoredHCT {
        public final Hct hct;
        public final double score;

        public ScoredHCT(Hct r3, double r4) {
            this.hct = r3;
            this.score = r4;
        }
    }

    private Score() {
    }

    public static List<Integer> score(Map<Integer, Integer> r3) {
        return score(r3, 4, BLUE_500, true);
    }

    public static List<Integer> score(Map<Integer, Integer> r3, int r4) {
        return score(r3, r4, BLUE_500, true);
    }

    public static List<Integer> score(Map<Integer, Integer> r3, int r4, int r5) {
        return score(r3, r4, r5, true);
    }

    public static List<Integer> score(Map<Integer, Integer> r12, int r13, int r14, boolean r15) {
        ArrayList r3 = new ArrayList();
        int[] r4 = new int[360];
        Iterator<Map.Entry<Integer, Integer>> r16 = r12.entrySet().iterator();
        double r5 = 0.0d;
    L4:
        if (r16.hasNext() == false) goto L6;
        Map.Entry<Integer, Integer> r6 = r16.next();
        Hct r7 = Hct.fromInt(r6.getKey().intValue());
        r3.add(r7);
        int r8 = (int) Math.floor(r7.getHue());
        int r9 = r6.getValue().intValue();
        r4[r8] = r4[r8] + r9;
        r5 = r5 + ((double) r9);
        goto L4
    L6:
        double[] r17 = new double[360];
        int r10 = 0;
    L7:
        if (r10 >= 360) goto L13;
        double r11 = ((double) r4[r10]) / r5;
        int r18 = r10 - 14;
    L10:
        if (r18 >= (r10 + 16)) goto L12;
        int r19 = MathUtils.sanitizeDegreesInt(r18);
        r17[r19] = r17[r19] + r11;
        r18 = r18 + 1;
        goto L10
    L12:
        r10 = r10 + 1;
        goto L7
    L13:
        ArrayList r20 = new ArrayList();
        Iterator r21 = r3.iterator();
    L15:
        if (r21.hasNext() == false) goto L28;
        Hct r22 = (Hct) r21.next();
        double r23 = r17[MathUtils.sanitizeDegreesInt((int) Math.round(r22.getHue()))];
        if (r15 == false) goto L23;
        if (r22.getChroma() < CUTOFF_CHROMA) goto L15;
        if (r23 <= CUTOFF_EXCITED_PROPORTION) goto L15;
    L23:
        double r24 = (r23 * 100.0d) * WEIGHT_PROPORTION;
        if (r22.getChroma() >= TARGET_CHROMA) goto L26;
        double r25 = 0.1d;
    L27:
        r20.add(new ScoredHCT(r22, r24 + ((r22.getChroma() - TARGET_CHROMA) * r25)));
        goto L15
    L26:
        r25 = WEIGHT_CHROMA_ABOVE;
        goto L27
    L28:
        Collections.sort(r20, new ScoredComparator());
        ArrayList r110 = new ArrayList();
        int r111 = 90;
    L30:
        if (r111 < 15) goto L47;
        r110.clear();
        Iterator r26 = r20.iterator();
    L33:
        if (r26.hasNext() == false) goto L44;
        Hct r27 = ((ScoredHCT) r26.next()).hct;
        Iterator r28 = r110.iterator();
    L36:
        if (r28.hasNext() == false) goto L40;
        if (MathUtils.differenceDegrees(r27.getHue(), ((Hct) r28.next()).getHue()) >= r111) goto L36;
    L42:
        if (r110.size() < r13) goto L33;
    L40:
        r110.add(r27);
    L44:
        if (r110.size() >= r13) goto L47;
        r111 = r111 - 1;
    L47:
        ArrayList r112 = new ArrayList();
        if (r110.isEmpty() == false) goto L51;
        r112.add(Integer.valueOf(r14));
        return r112;
    L51:
        Iterator r113 = r110.iterator();
    L53:
        if (r113.hasNext() == false) goto L55;
        r112.add(Integer.valueOf(((Hct) r113.next()).toInt()));
        goto L53
    L55:
        return r112;
    }
}
