package com.google.android.material.carousel;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.animation.AnimationUtils;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class KeylineState {
    private final int firstFocalKeylineIndex;
    private final float itemSize;
    private final List<Keyline> keylines;
    private final int lastFocalKeylineIndex;

    /* JADX INFO: renamed from: com.google.android.material.carousel.KeylineState$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder {
        private static final int NO_INDEX = -1;
        private static final float UNKNOWN_LOC = Float.MIN_VALUE;
        private final float availableSpace;
        private int firstFocalKeylineIndex;
        private final float itemSize;
        private int lastFocalKeylineIndex;
        private float lastKeylineMaskedSize;
        private int latestAnchorKeylineIndex;
        private Keyline tmpFirstFocalKeyline;
        private final List<Keyline> tmpKeylines;
        private Keyline tmpLastFocalKeyline;

        Builder(float r3, float r4) {
            this.tmpKeylines = new ArrayList();
            this.firstFocalKeylineIndex = -1;
            this.lastFocalKeylineIndex = -1;
            this.lastKeylineMaskedSize = 0.0f;
            this.latestAnchorKeylineIndex = -1;
            this.itemSize = r3;
            this.availableSpace = r4;
        }

        private static float calculateKeylineLocationForItemPosition(float r3, float r4, int r5, int r6) {
            return (r3 - (r5 * r4)) + (r6 * r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addAnchorKeyline(float r7, @FloatRange(from = 0.0d, to = 1.0d) float r8, float r9) {
            return addKeyline(r7, r8, r9, false, true);
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeyline(float r7, @FloatRange(from = 0.0d, to = 1.0d) float r8, float r9, boolean r10) {
            return addKeyline(r7, r8, r9, r10, false);
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeylineRange(float r7, @FloatRange(from = 0.0d, to = 1.0d) float r8, float r9, int r10) {
            return addKeylineRange(r7, r8, r9, r10, false);
        }

        @NonNull
        KeylineState build() {
            if (this.tmpFirstFocalKeyline == null) goto L11;
            ArrayList r3 = new ArrayList();
            int r4 = 0;
        L6:
            if (r4 >= this.tmpKeylines.size()) goto L9;
            Keyline r5 = this.tmpKeylines.get(r4);
            r3.add(new Keyline(calculateKeylineLocationForItemPosition(this.tmpFirstFocalKeyline.locOffset, this.itemSize, this.firstFocalKeylineIndex, r4), r5.locOffset, r5.mask, r5.maskedItemSize, r5.isAnchor, r5.cutoff, r5.leftOrTopPaddingShift, r5.rightOrBottomPaddingShift));
            r4 = r4 + 1;
            goto L6
        L9:
            return new KeylineState(this.itemSize, r3, this.firstFocalKeylineIndex, this.lastFocalKeylineIndex, null);
        L11:
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeyline(float r3, @FloatRange(from = 0.0d, to = 1.0d) float r4, float r5) {
            return addKeyline(r3, r4, r5, false);
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeylineRange(float r3, @FloatRange(from = 0.0d, to = 1.0d) float r4, float r5, int r6, boolean r7) {
            if (r6 > 0) goto L4;
        L9:
            return this;
        L4:
            if (r5 <= 0.0f) goto L9;
            int r8 = 0;
        L7:
            if (r8 >= r6) goto L9;
            addKeyline((r8 * r5) + r3, r4, r5, r7);
            r8 = r8 + 1;
            goto L7
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeyline(float r11, @FloatRange(from = 0.0d, to = 1.0d) float r12, float r13, boolean r14, boolean r15, float r16, float r17, float r18) {
            if (r13 > 0.0f) goto L6;
            return this;
        L6:
            if (r15 == false) goto L17;
            if (r14 == true) goto L16;
            int r3 = this.latestAnchorKeylineIndex;
            if (r3 == (-1)) goto L14;
            if (r3 == 0) goto L14;
            throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
        L14:
            this.latestAnchorKeylineIndex = this.tmpKeylines.size();
            goto L17
        L16:
            throw new IllegalArgumentException("Anchor keylines cannot be focal.");
        L17:
            Keyline r4 = new Keyline(Float.MIN_VALUE, r11, r12, r13, r15, r16, r17, r18);
            if (r14 == false) goto L35;
            if (this.tmpFirstFocalKeyline != null) goto L23;
            this.tmpFirstFocalKeyline = r4;
            this.firstFocalKeylineIndex = this.tmpKeylines.size();
        L23:
            if (this.lastFocalKeylineIndex == (-1)) goto L30;
            if ((this.tmpKeylines.size() - this.lastFocalKeylineIndex) <= 1) goto L30;
            throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
        L30:
            if (r13 != this.tmpFirstFocalKeyline.maskedItemSize) goto L33;
            this.tmpLastFocalKeyline = r4;
            this.lastFocalKeylineIndex = this.tmpKeylines.size();
        L48:
            this.lastKeylineMaskedSize = r4.maskedItemSize;
            this.tmpKeylines.add(r4);
            return this;
        L33:
            throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
        L35:
            if (this.tmpFirstFocalKeyline != null) goto L42;
            if (r4.maskedItemSize >= this.lastKeylineMaskedSize) goto L42;
            throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
        L42:
            if (this.tmpLastFocalKeyline == null) goto L48;
            if (r4.maskedItemSize <= this.lastKeylineMaskedSize) goto L48;
            throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeyline(float r10, @FloatRange(from = 0.0d, to = 1.0d) float r11, float r12, boolean r13, boolean r14, float r15) {
            return addKeyline(r10, r11, r12, r13, r14, r15, 0.0f, 0.0f);
        }

        @NonNull
        @CanIgnoreReturnValue
        Builder addKeyline(float r9, @FloatRange(from = 0.0d, to = 1.0d) float r10, float r11, boolean r12, boolean r13) {
            float r3 = r11 / 2.0f;
            float r4 = r9 - r3;
            float r5 = r3 + r9;
            float r6 = this.availableSpace;
            if (r5 <= r6) goto L6;
            float r7 = Math.abs(r5 - Math.max(r5 - r11, r6));
        L10:
            return addKeyline(r9, r10, r11, r12, r13, r7);
        L6:
            r7 = 0.0f;
            if (r4 >= 0.0f) goto L10;
            r7 = Math.abs(r4 - Math.min(r4 + r11, 0.0f));
            goto L10
        }
    }

    static final class Keyline {
        final float cutoff;
        final boolean isAnchor;
        final float leftOrTopPaddingShift;
        final float loc;
        final float locOffset;
        final float mask;
        final float maskedItemSize;
        final float rightOrBottomPaddingShift;

        Keyline(float r10, float r11, float r12, float r13) {
            this(r10, r11, r12, r13, false, 0.0f, 0.0f, 0.0f);
        }

        static Keyline lerp(Keyline r5, Keyline r6, @FloatRange(from = 0.0d, to = 1.0d) float r7) {
            return new Keyline(AnimationUtils.lerp(r5.loc, r6.loc, r7), AnimationUtils.lerp(r5.locOffset, r6.locOffset, r7), AnimationUtils.lerp(r5.mask, r6.mask, r7), AnimationUtils.lerp(r5.maskedItemSize, r6.maskedItemSize, r7));
        }

        Keyline(float r3, float r4, float r5, float r6, boolean r7, float r8, float r9, float r10) {
            this.loc = r3;
            this.locOffset = r4;
            this.mask = r5;
            this.maskedItemSize = r6;
            this.isAnchor = r7;
            this.cutoff = r8;
            this.leftOrTopPaddingShift = r9;
            this.rightOrBottomPaddingShift = r10;
        }
    }

    /* synthetic */ KeylineState(float r3, List r4, int r5, int r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    static KeylineState lerp(KeylineState r6, KeylineState r7, float r8) {
        if (r6.getItemSize() != r7.getItemSize()) goto L15;
        List<Keyline> r3 = r6.getKeylines();
        List<Keyline> r4 = r7.getKeylines();
        if (r3.size() != r4.size()) goto L13;
        ArrayList r5 = new ArrayList();
        int r9 = 0;
    L8:
        if (r9 >= r6.getKeylines().size()) goto L10;
        r5.add(Keyline.lerp(r3.get(r9), r4.get(r9), r8));
        r9 = r9 + 1;
        goto L8
    L10:
        int r10 = AnimationUtils.lerp(r6.getFirstFocalKeylineIndex(), r7.getFirstFocalKeylineIndex(), r8);
        int r11 = AnimationUtils.lerp(r6.getLastFocalKeylineIndex(), r7.getLastFocalKeylineIndex(), r8);
        return new KeylineState(r6.getItemSize(), r5, r10, r11);
    L13:
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
    L15:
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }

    static KeylineState reverse(KeylineState r10, float r11) {
        Builder r3 = new Builder(r10.getItemSize(), r11);
        float r12 = (r11 - r10.getLastKeyline().locOffset) - (r10.getLastKeyline().maskedItemSize / 2.0f);
        int r8 = r10.getKeylines().size() - 1;
    L3:
        if (r8 < 0) goto L12;
        Keyline r9 = r10.getKeylines().get(r8);
        float r4 = (r9.maskedItemSize / 2.0f) + r12;
        if (r8 >= r10.getFirstFocalKeylineIndex()) goto L7;
    L9:
        boolean r5 = false;
    L10:
        r3.addKeyline(r4, r9.mask, r9.maskedItemSize, r5, r9.isAnchor);
        r12 = r12 + r9.maskedItemSize;
        r8 = r8 - 1;
        goto L3
    L7:
        if (r8 > r10.getLastFocalKeylineIndex()) goto L9;
        r5 = true;
        goto L10
    L12:
        return r3.build();
    }

    Keyline getFirstFocalKeyline() {
        return this.keylines.get(this.firstFocalKeylineIndex);
    }

    int getFirstFocalKeylineIndex() {
        return this.firstFocalKeylineIndex;
    }

    Keyline getFirstKeyline() {
        return this.keylines.get(0);
    }

    @Nullable
    Keyline getFirstNonAnchorKeyline() {
        int r3 = 0;
    L4:
        if (r3 >= this.keylines.size()) goto L9;
        Keyline r4 = this.keylines.get(r3);
        if (r4.isAnchor == false) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return null;
    }

    List<Keyline> getFocalKeylines() {
        return this.keylines.subList(this.firstFocalKeylineIndex, this.lastFocalKeylineIndex + 1);
    }

    float getItemSize() {
        return this.itemSize;
    }

    List<Keyline> getKeylines() {
        return this.keylines;
    }

    Keyline getLastFocalKeyline() {
        return this.keylines.get(this.lastFocalKeylineIndex);
    }

    int getLastFocalKeylineIndex() {
        return this.lastFocalKeylineIndex;
    }

    Keyline getLastKeyline() {
        List<Keyline> r3 = this.keylines;
        return r3.get(r3.size() - 1);
    }

    @Nullable
    Keyline getLastNonAnchorKeyline() {
        int r3 = this.keylines.size() - 1;
    L3:
        if (r3 < 0) goto L8;
        Keyline r4 = this.keylines.get(r3);
        if (r4.isAnchor == false) goto L6;
        r3 = r3 - 1;
        goto L3
    L6:
        return r4;
    L8:
        return null;
    }

    int getNumberOfNonAnchorKeylines() {
        Iterator<Keyline> r3 = this.keylines.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r3.next().isAnchor == false) goto L4;
        r4 = r4 + 1;
        goto L4
    L9:
        return this.keylines.size() - r4;
    }

    private KeylineState(float r3, List<Keyline> r4, int r5, int r6) {
        this.itemSize = r3;
        this.keylines = Collections.unmodifiableList(r4);
        this.firstFocalKeylineIndex = r5;
        this.lastFocalKeylineIndex = r6;
    }
}
