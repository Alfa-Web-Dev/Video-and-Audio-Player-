package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes4.dex */
final class Arrangement {
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    final float cost;
    final int largeCount;
    float largeSize;
    int mediumCount;
    float mediumSize;
    final int priority;
    int smallCount;
    float smallSize;

    Arrangement(int r3, float r4, float r5, float r6, int r7, float r8, int r9, float r10, int r11, float r12) {
        this.priority = r3;
        this.smallSize = MathUtils.clamp(r4, r5, r6);
        this.smallCount = r7;
        this.mediumSize = r8;
        this.mediumCount = r9;
        this.largeSize = r10;
        this.largeCount = r11;
        fit(r12, r5, r6, r10);
        this.cost = cost(r10);
    }

    private float calculateLargeSize(float r3, int r4, float r5, int r6, int r7) {
        if (r4 > 0) goto L5;
        r5 = 0.0f;
    L5:
        float r8 = r6 / 2.0f;
        return (r3 - ((r4 + r8) * r5)) / (r7 + r8);
    }

    private float cost(float r3) {
        if (isValid() == true) goto L7;
        return Float.MAX_VALUE;
    L7:
        return Math.abs(r3 - this.largeSize) * this.priority;
    }

    static Arrangement findLowestCostArrangement(float r22, float r23, float r24, float r25, int[] r26, float r27, int[] r28, float r29, int[] r30) {
        int r3 = r30.length;
        Arrangement r4 = null;
        int r5 = 1;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L19;
        int r17 = r30[r7];
        int r8 = r28.length;
        int r9 = 0;
    L5:
        if (r9 >= r8) goto L18;
        int r15 = r28[r9];
        int r10 = r26.length;
        int r11 = 0;
    L7:
        if (r11 >= r10) goto L17;
        int r12 = r8;
        int r14 = r9;
        int r13 = r5;
        int r20 = r10;
        int r21 = r11;
        Arrangement r16 = new Arrangement(r13, r23, r24, r25, r26[r11], r27, r15, r29, r17, r22);
        if (r4 == null) goto L13;
        if (r16.cost < r4.cost) goto L13;
    L16:
        int r18 = r13 + 1;
        r11 = r21 + 1;
        r9 = r14;
        r5 = r18;
        r8 = r12;
        r10 = r20;
    L13:
        if (r16.cost == 0.0f) goto L14;
        r4 = r16;
        goto L16
    L14:
        return r16;
    L17:
        int r19 = r9;
        r9 = r19 + 1;
        r5 = r5;
        r8 = r8;
        goto L5
    L18:
        r7 = r7 + 1;
        goto L3
    L19:
        return r4;
    }

    private void fit(float r10, float r11, float r12, float r13) {
        float r3 = r10 - getSpace();
        int r4 = this.smallCount;
        if (r4 > 0) goto L5;
    L7:
        if (r4 > 0) goto L9;
    L11:
        int r5 = this.smallCount;
        if (r5 <= 0) goto L14;
        float r6 = this.smallSize;
    L15:
        this.smallSize = r6;
        float r14 = calculateLargeSize(r10, r5, r6, this.mediumCount, this.largeCount);
        this.largeSize = r14;
        float r15 = (this.smallSize + r14) / 2.0f;
        this.mediumSize = r15;
        int r16 = this.mediumCount;
        if (r16 > 0) goto L18;
        return;
    L18:
        if (r14 == r13) goto L26;
        float r17 = (r13 - r14) * this.largeCount;
        float r18 = Math.min(Math.abs(r17), (r15 * 0.1f) * r16);
        if (r17 <= 0.0f) goto L23;
        this.mediumSize -= r18 / this.mediumCount;
        this.largeSize += r18 / this.largeCount;
        return;
    L23:
        this.mediumSize += r18 / this.mediumCount;
        this.largeSize -= r18 / this.largeCount;
        return;
    L26:
        return;
    L14:
        r6 = 0.0f;
        goto L15
    L9:
        if (r3 >= 0.0f) goto L11;
        float r19 = this.smallSize;
        this.smallSize = r19 + Math.max(r3 / r4, r11 - r19);
        goto L11
    L5:
        if (r3 <= 0.0f) goto L7;
        float r110 = this.smallSize;
        this.smallSize = r110 + Math.min(r3 / r4, r12 - r110);
        goto L11
    }

    private float getSpace() {
        return ((this.largeSize * this.largeCount) + (this.mediumSize * this.mediumCount)) + (this.smallSize * this.smallCount);
    }

    private boolean isValid() {
        int r3 = this.largeCount;
        if (r3 > 0) goto L5;
    L14:
        if (r3 > 0) goto L16;
    L21:
        return true;
    L16:
        if (this.smallCount <= 0) goto L21;
        if (this.largeSize <= this.smallSize) goto L20;
        return true;
    L20:
        return false;
    L5:
        if (this.smallCount <= 0) goto L14;
        if (this.mediumCount <= 0) goto L14;
        float r4 = this.largeSize;
        float r5 = this.mediumSize;
        if (r4 > r5) goto L11;
    L13:
        return false;
    L11:
        if (r5 <= this.smallSize) goto L13;
        return true;
    }

    int getItemCount() {
        return (this.smallCount + this.mediumCount) + this.largeCount;
    }

    @NonNull
    public String toString() {
        return "Arrangement [priority=" + this.priority + ", smallCount=" + this.smallCount + ", smallSize=" + this.smallSize + ", mediumCount=" + this.mediumCount + ", mediumSize=" + this.mediumSize + ", largeCount=" + this.largeCount + ", largeSize=" + this.largeSize + ", cost=" + this.cost + "]";
    }
}
