package androidx.transition;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class VelocityTracker1D {
    private static final int ASSUME_POINTER_MOVE_STOPPED_MILLIS = 40;
    private static final int HISTORY_SIZE = 20;
    private static final int HORIZON_MILLIS = 100;
    private float[] mDataSamples;
    private int mIndex;
    private long[] mTimeSamples;

    VelocityTracker1D() {
        long[] r3 = new long[20];
        this.mTimeSamples = r3;
        this.mDataSamples = new float[20];
        this.mIndex = 0;
        Arrays.fill(r3, Long.MIN_VALUE);
    }

    private float kineticEnergyToVelocity(float r5) {
        return (float) (((double) Math.signum(r5)) * Math.sqrt(Math.abs(r5) * 2.0f));
    }

    public void addDataPoint(long r3, float r5) {
        int r4 = (this.mIndex + 1) % 20;
        this.mIndex = r4;
        this.mTimeSamples[r4] = r3;
        this.mDataSamples[r4] = r5;
    }

    float calculateVelocity() {
        int r3 = this.mIndex;
        if (r3 == 0) goto L5;
    L7:
        long r5 = this.mTimeSamples[r3];
        int r4 = 0;
        long r7 = r5;
    L8:
        long r10 = this.mTimeSamples[r3];
        if (r10 == Long.MIN_VALUE) goto L23;
        float r9 = r5 - r10;
        float r8 = Math.abs(r10 - r7);
        if (r9 > 100.0f) goto L23;
        if (r8 > 40.0f) goto L23;
        if (r3 != 0) goto L18;
        r3 = 20;
    L18:
        r3 = r3 - 1;
        r4 = r4 + 1;
        if (r4 >= 20) goto L23;
        r7 = r10;
    L23:
        if (r4 >= 2) goto L26;
        return 0.0f;
    L26:
        if (r4 != 2) goto L37;
        int r6 = this.mIndex;
        if (r6 != 0) goto L30;
        int r11 = 19;
    L31:
        long[] r12 = this.mTimeSamples;
        float r13 = r12[r6] - r12[r11];
        if (r13 != 0.0f) goto L34;
        return 0.0f;
    L34:
        float[] r14 = this.mDataSamples;
        float r15 = (r14[r6] - r14[r11]) / r13;
    L36:
        return r15 * 1000.0f;
    L30:
        r11 = r6 - 1;
        goto L31
    L37:
        int r16 = this.mIndex;
        int r17 = ((r16 - r4) + 21) % 20;
        int r18 = (r16 + 21) % 20;
        long r19 = this.mTimeSamples[r17];
        float r20 = this.mDataSamples[r17];
        int r21 = r17 + 1;
        int r22 = r21 % 20;
        float r23 = 0.0f;
    L38:
        if (r22 == r18) goto L47;
        long r110 = this.mTimeSamples[r22];
        float r24 = r110 - r19;
        if (r24 == 0.0f) goto L46;
        float r25 = this.mDataSamples[r22];
        float r26 = (r25 - r20) / r24;
        r23 = r23 + ((r26 - kineticEnergyToVelocity(r23)) * Math.abs(r26));
        if (r22 != r21) goto L45;
        r23 = r23 * 0.5f;
    L45:
        r20 = r25;
        r19 = r110;
    L46:
        r22 = (r22 + 1) % 20;
        goto L38
    L47:
        r15 = kineticEnergyToVelocity(r23);
        goto L36
    L5:
        if (this.mTimeSamples[r3] != Long.MIN_VALUE) goto L7;
        return 0.0f;
    }

    public void resetTracking() {
        this.mIndex = 0;
        Arrays.fill(this.mTimeSamples, Long.MIN_VALUE);
        Arrays.fill(this.mDataSamples, 0.0f);
    }
}
