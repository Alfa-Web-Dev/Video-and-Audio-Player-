package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class KeylineStateList {
    private static final int NO_INDEX = -1;
    private final KeylineState defaultState;
    private final float endShiftRange;
    private final List<KeylineState> endStateSteps;
    private final float[] endStateStepsInterpolationPoints;
    private final float startShiftRange;
    private final List<KeylineState> startStateSteps;
    private final float[] startStateStepsInterpolationPoints;

    private KeylineStateList(@NonNull KeylineState r4, List<KeylineState> r5, List<KeylineState> r6) {
        this.defaultState = r4;
        this.startStateSteps = Collections.unmodifiableList(r5);
        this.endStateSteps = Collections.unmodifiableList(r6);
        float r3 = r5.get(r5.size() - 1).getFirstKeyline().loc - r4.getFirstKeyline().loc;
        this.startShiftRange = r3;
        float r7 = r4.getLastKeyline().loc - r6.get(r6.size() - 1).getLastKeyline().loc;
        this.endShiftRange = r7;
        this.startStateStepsInterpolationPoints = getStateStepInterpolationPoints(r3, r5, true);
        this.endStateStepsInterpolationPoints = getStateStepInterpolationPoints(r7, r6, false);
    }

    private KeylineState closestStateStepFromInterpolation(List<KeylineState> r3, float r4, float[] r5) {
        float[] r6 = getStateStepsRange(r3, r4, r5);
        if (r6[0] < 0.5f) goto L7;
        return r3.get((int) r6[2]);
    L7:
        return r3.get((int) r6[1]);
    }

    private static int findFirstIndexAfterLastFocalKeylineWithMask(KeylineState r3, float r4) {
        int r5 = r3.getLastFocalKeylineIndex();
    L4:
        if (r5 >= r3.getKeylines().size()) goto L10;
        if (r4 == r3.getKeylines().get(r5).mask) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L10:
        return r3.getKeylines().size() - 1;
    }

    private static int findFirstNonAnchorKeylineIndex(KeylineState r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.getKeylines().size()) goto L9;
        if (r3.getKeylines().get(r4).isAnchor == false) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }

    private static int findLastIndexBeforeFirstFocalKeylineWithMask(KeylineState r3, float r4) {
        int r5 = r3.getFirstFocalKeylineIndex() - 1;
    L3:
        if (r5 < 0) goto L8;
        if (r4 == r3.getKeylines().get(r5).mask) goto L6;
        r5 = r5 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return 0;
    }

    private static int findLastNonAnchorKeylineIndex(KeylineState r3) {
        int r4 = r3.getKeylines().size() - 1;
    L3:
        if (r4 < 0) goto L8;
        if (r3.getKeylines().get(r4).isAnchor == false) goto L6;
        r4 = r4 - 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    static KeylineStateList from(Carousel r3, KeylineState r4, float r5, float r6, float r7) {
        return new KeylineStateList(r4, getStateStepsStart(r3, r4, r5, r6), getStateStepsEnd(r3, r4, r5, r7));
    }

    private static float[] getStateStepInterpolationPoints(float r6, List<KeylineState> r7, boolean r8) {
        int r3 = r7.size();
        float[] r4 = new float[r3];
        int r5 = 1;
    L3:
        if (r5 >= r3) goto L13;
        int r9 = r5 - 1;
        KeylineState r10 = r7.get(r9);
        KeylineState r11 = r7.get(r5);
        if (r8 == false) goto L7;
        float r12 = r11.getFirstKeyline().loc - r10.getFirstKeyline().loc;
    L8:
        float r13 = r12 / r6;
        if (r5 != (r3 - 1)) goto L11;
        float r14 = 1.0f;
    L12:
        r4[r5] = r14;
        r5 = r5 + 1;
        goto L3
    L11:
        r14 = r4[r9] + r13;
        goto L12
    L7:
        r12 = r10.getLastKeyline().loc - r11.getLastKeyline().loc;
        goto L8
    L13:
        return r4;
    }

    private static List<KeylineState> getStateStepsEnd(Carousel r18, KeylineState r19, float r20, float r21) {
        ArrayList r3 = new ArrayList();
        r3.add(r19);
        int r5 = findLastNonAnchorKeylineIndex(r19);
        if (r18.isHorizontal() == false) goto L6;
        int r4 = r18.getContainerWidth();
    L5:
        float r6 = r4;
        if (isLastFocalItemVisibleAtRightOfContainer(r18, r19) == true) goto L31;
        if (r5 == (-1)) goto L31;
        int r13 = r5 - r19.getLastFocalKeylineIndex();
        float r14 = r19.getFirstKeyline().locOffset - (r19.getFirstKeyline().maskedItemSize / 2.0f);
        if (r13 <= 0) goto L15;
    L18:
        int r15 = 0;
        float r7 = 0.0f;
    L19:
        if (r15 >= r13) goto L33;
        KeylineState r8 = (KeylineState) r3.get(r3.size() - 1);
        int r9 = r5 - r15;
        float r16 = r7 + r19.getKeylines().get(r9).cutoff;
        int r10 = r9 + 1;
        if (r10 >= r19.getKeylines().size()) goto L23;
        int r11 = findLastIndexBeforeFirstFocalKeylineWithMask(r8, r19.getKeylines().get(r10).mask) + 1;
    L24:
        int r12 = r11;
        KeylineState r17 = moveKeylineAndCreateKeylineState(r8, r5, r12, r14 - r16, (r19.getFirstFocalKeylineIndex() + r15) + 1, (r19.getLastFocalKeylineIndex() + r15) + 1, r6);
        if (r15 != (r13 - 1)) goto L29;
        if (r21 <= 0.0f) goto L29;
        r17 = shiftKeylineStateForPadding(r17, r21, r6, false, r20);
    L29:
        r3.add(r17);
        r15 = r15 + 1;
        r7 = r16;
        goto L19
    L23:
        r11 = 0;
    L33:
        return r3;
    L15:
        if (r19.getLastFocalKeyline().cutoff <= 0.0f) goto L18;
        r3.add(shiftKeylinesAndCreateKeylineState(r19, r14 - r19.getLastFocalKeyline().cutoff, r6));
        return r3;
    L31:
        if (r21 <= 0.0f) goto L33;
        r3.add(shiftKeylineStateForPadding(r19, r21, r6, false, r20));
        goto L33
    L6:
        r4 = r18.getContainerHeight();
        goto L5
    }

    private static float[] getStateStepsRange(List<KeylineState> r7, float r8, float[] r9) {
        int r10 = r7.size();
        float r3 = r9[0];
        int r4 = 1;
    L4:
        if (r4 >= r10) goto L11;
        float r5 = r9[r4];
        if (r8 <= r5) goto L8;
        r4 = r4 + 1;
        r3 = r5;
        goto L4
    L8:
        return new float[]{AnimationUtils.lerp(0.0f, 1.0f, r3, r5, r8), r4 - 1, r4};
    L11:
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List<KeylineState> getStateStepsStart(Carousel r18, KeylineState r19, float r20, float r21) {
        ArrayList r3 = new ArrayList();
        r3.add(r19);
        int r5 = findFirstNonAnchorKeylineIndex(r19);
        if (r18.isHorizontal() == false) goto L6;
        int r4 = r18.getContainerWidth();
    L5:
        float r6 = r4;
        if (isFirstFocalItemAtLeftOfContainer(r19) == true) goto L30;
        if (r5 == (-1)) goto L30;
        int r13 = r19.getFirstFocalKeylineIndex() - r5;
        float r14 = r19.getFirstKeyline().locOffset - (r19.getFirstKeyline().maskedItemSize / 2.0f);
        if (r13 <= 0) goto L15;
    L18:
        int r15 = 0;
        float r7 = 0.0f;
    L19:
        if (r15 >= r13) goto L32;
        KeylineState r8 = (KeylineState) r3.get(r3.size() - 1);
        int r9 = r5 + r15;
        int r10 = r19.getKeylines().size() - 1;
        float r16 = r7 + r19.getKeylines().get(r9).cutoff;
        int r11 = r9 - 1;
        if (r11 < 0) goto L23;
        r10 = findFirstIndexAfterLastFocalKeylineWithMask(r8, r19.getKeylines().get(r11).mask) - 1;
    L23:
        int r17 = r10;
        KeylineState r12 = moveKeylineAndCreateKeylineState(r8, r5, r17, r14 + r16, (r19.getFirstFocalKeylineIndex() - r15) - 1, (r19.getLastFocalKeylineIndex() - r15) - 1, r6);
        if (r15 != (r13 - 1)) goto L28;
        if (r21 <= 0.0f) goto L28;
        r12 = shiftKeylineStateForPadding(r12, r21, r6, true, r20);
    L28:
        r3.add(r12);
        r15 = r15 + 1;
        r7 = r16;
    L32:
        return r3;
    L15:
        if (r19.getFirstFocalKeyline().cutoff <= 0.0f) goto L18;
        r3.add(shiftKeylinesAndCreateKeylineState(r19, r14 + r19.getFirstFocalKeyline().cutoff, r6));
        return r3;
    L30:
        if (r21 <= 0.0f) goto L32;
        r3.add(shiftKeylineStateForPadding(r19, r21, r6, true, r20));
        goto L32
    L6:
        r4 = r18.getContainerHeight();
        goto L5
    }

    private static boolean isFirstFocalItemAtLeftOfContainer(KeylineState r3) {
        if ((r3.getFirstFocalKeyline().locOffset - (r3.getFirstFocalKeyline().maskedItemSize / 2.0f)) >= 0.0f) goto L5;
        return false;
    L5:
        if (r3.getFirstFocalKeyline() != r3.getFirstNonAnchorKeyline()) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean isLastFocalItemVisibleAtRightOfContainer(Carousel r3, KeylineState r4) {
        int r5 = r3.getContainerHeight();
        if (r3.isHorizontal() == false) goto L6;
        r5 = r3.getContainerWidth();
    L6:
        if ((r4.getLastFocalKeyline().locOffset + (r4.getLastFocalKeyline().maskedItemSize / 2.0f)) <= r5) goto L8;
        return false;
    L8:
        if (r4.getLastFocalKeyline() != r4.getLastNonAnchorKeyline()) goto L13;
        return true;
    L13:
        return false;
    }

    private static KeylineState lerp(List<KeylineState> r3, float r4, float[] r5) {
        float[] r6 = getStateStepsRange(r3, r4, r5);
        return KeylineState.lerp(r3.get((int) r6[1]), r3.get((int) r6[2]), r6[0]);
    }

    private static KeylineState moveKeylineAndCreateKeylineState(KeylineState r8, int r9, int r10, float r11, int r12, int r13, float r14) {
        ArrayList r3 = new ArrayList(r8.getKeylines());
        r3.add(r10, (KeylineState.Keyline) r3.remove(r9));
        KeylineState.Builder r4 = new KeylineState.Builder(r8.getItemSize(), r14);
        int r15 = 0;
    L4:
        if (r15 >= r3.size()) goto L12;
        KeylineState.Keyline r16 = (KeylineState.Keyline) r3.get(r15);
        float r5 = r16.maskedItemSize;
        float r6 = r11 + (r5 / 2.0f);
        if (r15 < r12) goto L9;
        if (r15 > r13) goto L9;
        boolean r7 = true;
    L10:
        r4.addKeyline(r6, r16.mask, r5, r7, r16.isAnchor, r16.cutoff);
        r11 = r11 + r16.maskedItemSize;
        r15 = r15 + 1;
    L9:
        r7 = false;
        goto L10
    L12:
        return r4.build();
    }

    private static KeylineState shiftKeylineStateForPadding(KeylineState r16, float r17, float r18, boolean r19, float r20) {
        ArrayList r3 = new ArrayList(r16.getKeylines());
        KeylineState.Builder r4 = new KeylineState.Builder(r16.getItemSize(), r18);
        float r5 = r17 / r16.getNumberOfNonAnchorKeylines();
        if (r19 == false) goto L5;
        float r6 = r17;
    L6:
        float r13 = r6;
        int r14 = 0;
    L8:
        if (r14 >= r3.size()) goto L29;
        KeylineState.Keyline r7 = (KeylineState.Keyline) r3.get(r14);
        if (r7.isAnchor == false) goto L13;
        r4.addKeyline(r7.locOffset, r7.mask, r7.maskedItemSize, false, true, r7.cutoff);
    L27:
        r14 = r14 + 1;
        goto L8
    L13:
        if (r14 >= r16.getFirstFocalKeylineIndex()) goto L15;
    L17:
        boolean r8 = false;
    L18:
        float r9 = r7.maskedItemSize - r5;
        float r10 = CarouselStrategy.getChildMaskPercentage(r9, r16.getItemSize(), r20);
        float r11 = (r9 / 2.0f) + r13;
        float r12 = r11 - r7.locOffset;
        float r15 = r7.cutoff;
        if (r19 == false) goto L21;
        float r21 = r12;
    L22:
        if (r19 == false) goto L25;
        float r110 = 0.0f;
    L26:
        r4.addKeyline(r11, r10, r9, r8, false, r15, r21, r110);
        r13 = r13 + r9;
        goto L27
    L25:
        r110 = r12;
        goto L26
    L21:
        r21 = 0.0f;
        goto L22
    L15:
        if (r14 > r16.getLastFocalKeylineIndex()) goto L17;
        r8 = true;
        goto L18
    L29:
        return r4.build();
    L5:
        r6 = 0.0f;
        goto L6
    }

    private static KeylineState shiftKeylinesAndCreateKeylineState(KeylineState r7, float r8, float r9) {
        return moveKeylineAndCreateKeylineState(r7, 0, 0, r8, r7.getFirstFocalKeylineIndex(), r7.getLastFocalKeylineIndex(), r9);
    }

    KeylineState getDefaultState() {
        return this.defaultState;
    }

    KeylineState getEndState() {
        List<KeylineState> r3 = this.endStateSteps;
        return r3.get(r3.size() - 1);
    }

    Map<Integer, KeylineState> getKeylineStateForPositionMap(int r11, int r12, int r13, boolean r14) {
        float r3 = this.defaultState.getItemSize();
        HashMap r4 = new HashMap();
        int r5 = 0;
        int r6 = 0;
    L3:
        int r7 = -1;
        if (r5 >= r11) goto L18;
        if (r14 == false) goto L7;
        int r8 = (r11 - r5) - 1;
    L8:
        float r9 = r8 * r3;
        if (r14 == true) goto L13;
        r7 = 1;
    L13:
        if ((r9 * r7) <= (r13 - this.endShiftRange)) goto L15;
    L16:
        Integer r10 = Integer.valueOf(r8);
        List<KeylineState> r15 = this.endStateSteps;
        r4.put(r10, r15.get(MathUtils.clamp(r6, 0, r15.size() - 1)));
        r6 = r6 + 1;
    L17:
        r5 = r5 + 1;
        goto L3
    L15:
        if (r5 < (r11 - this.endStateSteps.size())) goto L17;
    L7:
        r8 = r5;
        goto L8
    L18:
        int r16 = r11 - 1;
        int r17 = 0;
    L19:
        if (r16 < 0) goto L33;
        if (r14 == false) goto L22;
        int r18 = (r11 - r16) - 1;
    L23:
        float r19 = r18 * r3;
        if (r14 == false) goto L26;
        int r20 = -1;
    L28:
        if ((r19 * r20) >= (r12 + this.startShiftRange)) goto L30;
    L31:
        Integer r21 = Integer.valueOf(r18);
        List<KeylineState> r22 = this.startStateSteps;
        r4.put(r21, r22.get(MathUtils.clamp(r17, 0, r22.size() - 1)));
        r17 = r17 + 1;
    L32:
        r16 = r16 - 1;
        goto L19
    L30:
        if (r16 >= this.startStateSteps.size()) goto L32;
    L26:
        r20 = 1;
        goto L28
    L22:
        r18 = r16;
        goto L23
    L33:
        return r4;
    }

    public KeylineState getShiftedState(float r3, float r4, float r5) {
        return getShiftedState(r3, r4, r5, false);
    }

    KeylineState getStartState() {
        List<KeylineState> r3 = this.startStateSteps;
        return r3.get(r3.size() - 1);
    }

    KeylineState getShiftedState(float r6, float r7, float r8, boolean r9) {
        float r3 = this.startShiftRange + r7;
        float r4 = r8 - this.endShiftRange;
        float r5 = getStartState().getFirstFocalKeyline().leftOrTopPaddingShift;
        float r10 = getEndState().getLastFocalKeyline().rightOrBottomPaddingShift;
        if (this.startShiftRange != r5) goto L6;
        r3 = r3 + r5;
    L6:
        if (this.endShiftRange != r10) goto L9;
        r4 = r4 - r10;
    L9:
        if (r6 >= r3) goto L12;
        float r11 = AnimationUtils.lerp(1.0f, 0.0f, r7, r3, r6);
        List<KeylineState> r12 = this.startStateSteps;
        float[] r13 = this.startStateStepsInterpolationPoints;
    L14:
        if (r9 == false) goto L18;
        return closestStateStepFromInterpolation(r12, r11, r13);
    L18:
        return lerp(r12, r11, r13);
    L12:
        if (r6 <= r4) goto L20;
        r11 = AnimationUtils.lerp(0.0f, 1.0f, r4, r8, r6);
        r12 = this.endStateSteps;
        r13 = this.endStateStepsInterpolationPoints;
        goto L14
    L20:
        return this.defaultState;
    }
}
