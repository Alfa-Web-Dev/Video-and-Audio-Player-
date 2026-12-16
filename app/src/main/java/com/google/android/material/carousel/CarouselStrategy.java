package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CarouselStrategy {
    private float smallSizeMax;
    private float smallSizeMin;

    public CarouselStrategy() {
    }

    static int[] doubleCounts(int[] r4) {
        int r3 = r4.length;
        int[] r5 = new int[r3];
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5[r6] = r4[r6] * 2;
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    static float getChildMaskPercentage(float r3, float r4, float r5) {
        return 1.0f - ((r3 - r5) / (r4 - r5));
    }

    public float getSmallItemSizeMax() {
        return this.smallSizeMax;
    }

    public float getSmallItemSizeMin() {
        return this.smallSizeMin;
    }

    void initialize(Context r4) {
        float r3 = this.smallSizeMin;
        if (r3 > 0.0f) goto L6;
        r3 = CarouselStrategyHelper.getSmallSizeMin(r4);
    L6:
        this.smallSizeMin = r3;
        float r5 = this.smallSizeMax;
        if (r5 > 0.0f) goto L10;
        r5 = CarouselStrategyHelper.getSmallSizeMax(r4);
    L10:
        this.smallSizeMax = r5;
    }

    boolean isContained() {
        return true;
    }

    abstract KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel r3, @NonNull View r4);

    public void setSmallItemSizeMax(float r3) {
        this.smallSizeMax = r3;
    }

    public void setSmallItemSizeMin(float r3) {
        this.smallSizeMin = r3;
    }

    boolean shouldRefreshKeylineState(Carousel r3, int r4) {
        return false;
    }
}
