package androidx.core.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class VelocityTrackerFallback {
    private static final long ASSUME_POINTER_STOPPED_MS = 40;
    private static final int HISTORY_SIZE = 20;
    private static final long RANGE_MS = 100;
    private int mDataPointsBufferLastUsedIndex;
    private int mDataPointsBufferSize;
    private final long[] mEventTimes;
    private float mLastComputedVelocity;
    private final float[] mMovements;

    VelocityTrackerFallback() {
        this.mMovements = new float[20];
        this.mEventTimes = new long[20];
        this.mLastComputedVelocity = 0.0f;
        this.mDataPointsBufferSize = 0;
        this.mDataPointsBufferLastUsedIndex = 0;
    }

    private void clear() {
        this.mDataPointsBufferSize = 0;
        this.mLastComputedVelocity = 0.0f;
    }

    private float getCurrentVelocity() {
        int r3 = this.mDataPointsBufferSize;
        if (r3 >= 2) goto L5;
        return 0.0f;
    L5:
        int r4 = this.mDataPointsBufferLastUsedIndex;
        int r5 = ((r4 + 20) - (r3 - 1)) % 20;
        long r6 = this.mEventTimes[r4];
    L6:
        long[] r7 = this.mEventTimes;
        long r8 = r7[r5];
        if ((r6 - r8) <= RANGE_MS) goto L9;
        this.mDataPointsBufferSize--;
        r5 = (r5 + 1) % 20;
        goto L6
    L9:
        int r9 = this.mDataPointsBufferSize;
        if (r9 >= 2) goto L12;
        return 0.0f;
    L12:
        if (r9 != 2) goto L18;
        int r10 = (r5 + 1) % 20;
        long r11 = r7[r10];
        if (r8 != r11) goto L17;
        return 0.0f;
    L17:
        return this.mMovements[r10] / (r11 - r8);
    L18:
        int r12 = 0;
        float r13 = 0.0f;
        int r14 = 0;
    L20:
        if (r12 >= (this.mDataPointsBufferSize - 1)) goto L29;
        int r15 = r12 + r5;
        long[] r16 = this.mEventTimes;
        long r17 = r16[r15 % 20];
        int r18 = (r15 + 1) % 20;
        if (r16[r18] == r17) goto L27;
        r14 = r14 + 1;
        float r19 = kineticEnergyToVelocity(r13);
        float r20 = this.mMovements[r18] / (this.mEventTimes[r18] - r17);
        r13 = r13 + ((r20 - r19) * Math.abs(r20));
        if (r14 != 1) goto L27;
        r13 = r13 * 0.5f;
    L27:
        r12 = r12 + 1;
        goto L20
    L29:
        return kineticEnergyToVelocity(r13);
    }

    private static float kineticEnergyToVelocity(float r3) {
        if (r3 >= 0.0f) goto L5;
        float r4 = -1.0f;
    L7:
        return r4 * ((float) Math.sqrt(Math.abs(r3) * 2.0f));
    L5:
        r4 = 1.0f;
        goto L7
    }

    void addMovement(@NonNull MotionEvent r7) {
        long r3 = r7.getEventTime();
        if (this.mDataPointsBufferSize != 0) goto L5;
    L7:
        int r4 = (this.mDataPointsBufferLastUsedIndex + 1) % 20;
        this.mDataPointsBufferLastUsedIndex = r4;
        int r5 = this.mDataPointsBufferSize;
        if (r5 == 20) goto L10;
        this.mDataPointsBufferSize = r5 + 1;
    L10:
        this.mMovements[r4] = r7.getAxisValue(26);
        this.mEventTimes[this.mDataPointsBufferLastUsedIndex] = r3;
        return;
    L5:
        if ((r3 - this.mEventTimes[this.mDataPointsBufferLastUsedIndex]) <= ASSUME_POINTER_STOPPED_MS) goto L7;
        clear();
        goto L7
    }

    void computeCurrentVelocity(int r3) {
        computeCurrentVelocity(r3, Float.MAX_VALUE);
    }

    float getAxisVelocity(int r3) {
        if (r3 == 26) goto L7;
        return 0.0f;
    L7:
        return this.mLastComputedVelocity;
    }

    void computeCurrentVelocity(int r3, float r4) {
        float r5 = getCurrentVelocity() * r3;
        this.mLastComputedVelocity = r5;
        if (r5 >= (-Math.abs(r4))) goto L7;
        this.mLastComputedVelocity = -Math.abs(r4);
        return;
    L7:
        if (this.mLastComputedVelocity <= Math.abs(r4)) goto L10;
        this.mLastComputedVelocity = Math.abs(r4);
        return;
    }
}
