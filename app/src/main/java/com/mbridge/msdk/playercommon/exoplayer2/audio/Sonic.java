package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int r3, int r4, float r5, float r6, int r7) {
        this.inputSampleRateHz = r3;
        this.channelCount = r4;
        this.speed = r5;
        this.pitch = r6;
        this.rate = r3 / r7;
        this.minPeriod = r3 / 400;
        int r8 = r3 / 65;
        this.maxPeriod = r8;
        int r9 = r8 * 2;
        this.maxRequiredFrameCount = r9;
        this.downSampleBuffer = new short[r9];
        int r10 = r9 * r4;
        this.inputBuffer = new short[r10];
        this.outputBuffer = new short[r10];
        this.pitchBuffer = new short[r10];
    }

    private void adjustRate(float r9, int r10) {
        if (this.outputFrameCount != r10) goto L5;
        return;
    L5:
        int r3 = this.inputSampleRateHz;
        int r11 = (int) (r3 / r9);
    L7:
        if (r11 > 16384) goto L30;
        if (r3 > 16384) goto L30;
        moveNewSamplesToPitchBuffer(r10);
        int r4 = 0;
    L11:
        boolean r5 = true;
        int r6 = this.pitchFrameCount - 1;
        if (r4 >= r6) goto L28;
    L13:
        int r7 = this.oldRatePosition + 1;
        int r8 = r7 * r11;
        int r12 = this.newRatePosition;
        if (r8 <= (r12 * r3)) goto L20;
        this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
        int r13 = 0;
    L16:
        int r14 = this.channelCount;
        if (r13 >= r14) goto L19;
        this.outputBuffer[(this.outputFrameCount * r14) + r13] = interpolate(this.pitchBuffer, (r14 * r4) + r13, r3, r11);
        r13 = r13 + 1;
        goto L16
    L19:
        this.newRatePosition++;
        this.outputFrameCount++;
        goto L13
    L20:
        this.oldRatePosition = r7;
        if (r7 != r3) goto L27;
        this.oldRatePosition = 0;
        if (r12 == r11) goto L26;
        r5 = false;
    L26:
        Assertions.checkState(r5);
        this.newRatePosition = 0;
    L27:
        r4 = r4 + 1;
        goto L11
    L28:
        removePitchFrames(r6);
        return;
    L30:
        r11 = r11 / 2;
        r3 = r3 / 2;
        goto L7
    }

    private void changeSpeed(float r8) {
        int r3 = this.inputFrameCount;
        if (r3 >= this.maxRequiredFrameCount) goto L5;
        return;
    L5:
        int r4 = 0;
    L7:
        if (this.remainingInputToCopyFrameCount <= 0) goto L10;
        int r5 = copyInputToOutput(r4);
    L9:
        r4 = r4 + r5;
        if ((this.maxRequiredFrameCount + r4) <= r3) goto L7;
        removeProcessedInputFrames(r4);
        return;
    L10:
        int r6 = findPitchPeriod(this.inputBuffer, r4);
        if (r8 <= 1.0d) goto L13;
        r5 = r6 + skipPitchPeriod(this.inputBuffer, r4, r8, r6);
        goto L9
    L13:
        r5 = insertPitchPeriod(this.inputBuffer, r4, r8, r6);
        goto L9
    }

    private int copyInputToOutput(int r3) {
        int r4 = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, r3, r4);
        this.remainingInputToCopyFrameCount -= r4;
        return r4;
    }

    private void copyToOutput(short[] r4, int r5, int r6) {
        short[] r3 = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, r6);
        this.outputBuffer = r3;
        int r7 = this.channelCount;
        System.arraycopy(r4, r5 * r7, r3, this.outputFrameCount * r7, r7 * r6);
        this.outputFrameCount += r6;
    }

    private void downSampleInput(short[] r7, int r8, int r9) {
        int r3 = this.maxRequiredFrameCount / r9;
        int r4 = this.channelCount;
        int r10 = r9 * r4;
        int r11 = r8 * r4;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        int r6 = 0;
        int r12 = 0;
    L5:
        if (r6 >= r10) goto L7;
        r12 = r12 + r7[((r5 * r10) + r11) + r6];
        r6 = r6 + 1;
        goto L5
    L7:
        this.downSampleBuffer[r5] = (short) (r12 / r10);
        r5 = r5 + 1;
        goto L3
    }

    private short[] ensureSpaceForAdditionalFrames(short[] r3, int r4, int r5) {
        int r6 = r3.length;
        int r7 = this.channelCount;
        int r8 = r6 / r7;
        if ((r4 + r5) > r8) goto L6;
        return r3;
    L6:
        return Arrays.copyOf(r3, (((r8 * 3) / 2) + r5) * r7);
    }

    private int findPitchPeriod(short[] r7, int r8) {
        int r3 = this.inputSampleRateHz;
        if (r3 <= 4000) goto L5;
        int r4 = r3 / 4000;
    L7:
        if (this.channelCount != 1) goto L10;
        if (r4 != 1) goto L10;
        int r9 = findPitchPeriodInRange(r7, r8, this.minPeriod, this.maxPeriod);
    L24:
        if (previousPeriodBetter(this.minDiff, this.maxDiff) == false) goto L26;
        int r10 = this.prevPeriod;
    L27:
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = r9;
        return r10;
    L26:
        r10 = r9;
    L10:
        downSampleInput(r7, r8, r4);
        int r5 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / r4, this.maxPeriod / r4);
        if (r4 == 1) goto L22;
        int r6 = r5 * r4;
        int r11 = r4 * 4;
        int r12 = r6 - r11;
        int r13 = r6 + r11;
        int r14 = this.minPeriod;
        if (r12 >= r14) goto L15;
        r12 = r14;
    L15:
        int r15 = this.maxPeriod;
        if (r13 <= r15) goto L19;
        r13 = r15;
    L19:
        if (this.channelCount != 1) goto L21;
        r9 = findPitchPeriodInRange(r7, r8, r12, r13);
        goto L24
    L21:
        downSampleInput(r7, r8, 1);
        r9 = findPitchPeriodInRange(this.downSampleBuffer, 0, r12, r13);
        goto L24
    L22:
        r9 = r5;
        goto L24
    L5:
        r4 = 1;
        goto L7
    }

    private int findPitchPeriodInRange(short[] r10, int r11, int r12, int r13) {
        int r14 = r11 * this.channelCount;
        int r3 = 255;
        int r4 = 1;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r12 > r13) goto L14;
        int r7 = 0;
        int r8 = 0;
    L5:
        if (r7 >= r12) goto L8;
        r8 = r8 + Math.abs(r10[r14 + r7] - r10[(r14 + r12) + r7]);
        r7 = r7 + 1;
        goto L5
    L8:
        if ((r8 * r5) >= (r4 * r12)) goto L11;
        r5 = r12;
        r4 = r8;
    L11:
        if ((r8 * r3) <= (r6 * r12)) goto L13;
        r3 = r12;
        r6 = r8;
    L13:
        r12 = r12 + 1;
        goto L3
    L14:
        this.minDiff = r4 / r5;
        this.maxDiff = r6 / r3;
        return r5;
    }

    private int insertPitchPeriod(short[] r10, int r11, float r12, int r13) {
        if (r12 >= 0.5f) goto L5;
        int r3 = (int) ((r13 * r12) / (1.0f - r12));
    L6:
        int r8 = r13 + r3;
        short[] r14 = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, r8);
        this.outputBuffer = r14;
        int r4 = this.channelCount;
        System.arraycopy(r10, r11 * r4, r14, this.outputFrameCount * r4, r4 * r13);
        overlapAdd(r3, this.channelCount, this.outputBuffer, this.outputFrameCount + r13, r10, r11 + r13, r10, r11);
        this.outputFrameCount += r8;
        return r3;
    L5:
        this.remainingInputToCopyFrameCount = (int) ((r13 * ((2.0f * r12) - 1.0f)) / (1.0f - r12));
        r3 = r13;
        goto L6
    }

    private short interpolate(short[] r3, int r4, int r5, int r6) {
        short r7 = r3[r4];
        short r8 = r3[r4 + this.channelCount];
        int r9 = this.newRatePosition * r5;
        int r10 = this.oldRatePosition;
        int r11 = r10 * r6;
        int r12 = (r10 + 1) * r6;
        int r13 = r12 - r9;
        int r14 = r12 - r11;
        return (short) (((r7 * r13) + ((r14 - r13) * r8)) / r14);
    }

    private void moveNewSamplesToPitchBuffer(int r7) {
        int r3 = this.outputFrameCount - r7;
        short[] r4 = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, r3);
        this.pitchBuffer = r4;
        short[] r5 = this.outputBuffer;
        int r6 = this.channelCount;
        System.arraycopy(r5, r7 * r6, r4, this.pitchFrameCount * r6, r6 * r3);
        this.outputFrameCount = r7;
        this.pitchFrameCount += r3;
    }

    private static void overlapAdd(int r8, int r9, short[] r10, int r11, short[] r12, int r13, short[] r14, int r15) {
        int r3 = 0;
    L3:
        if (r3 >= r9) goto L8;
        int r4 = (r11 * r9) + r3;
        int r5 = (r15 * r9) + r3;
        int r6 = (r13 * r9) + r3;
        int r7 = 0;
    L5:
        if (r7 >= r8) goto L7;
        r10[r4] = (short) (((r12[r6] * (r8 - r7)) + (r14[r5] * r7)) / r8);
        r4 = r4 + r9;
        r6 = r6 + r9;
        r5 = r5 + r9;
        r7 = r7 + 1;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    }

    private boolean previousPeriodBetter(int r3, int r4) {
        if (r3 != 0) goto L5;
    L15:
        return false;
    L5:
        if (this.prevPeriod == 0) goto L15;
        if (r4 <= (r3 * 3)) goto L11;
        return false;
    L11:
        if ((r3 * 2) > (this.prevMinDiff * 3)) goto L13;
        return false;
    L13:
        return true;
    }

    private void processStreamInput() {
        int r3 = this.outputFrameCount;
        float r4 = this.speed;
        float r5 = this.pitch;
        float r6 = r4 / r5;
        float r7 = this.rate * r5;
        double r8 = r6;
        if (r8 <= 1.00001d) goto L5;
    L8:
        changeSpeed(r6);
    L10:
        if (r7 == 1.0f) goto L13;
        adjustRate(r7, r3);
        return;
    L13:
        return;
    L5:
        if (r8 < 0.99999d) goto L8;
        copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
        this.inputFrameCount = 0;
        goto L10
    }

    private void removePitchFrames(int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        short[] r3 = this.pitchBuffer;
        int r4 = this.channelCount;
        System.arraycopy(r3, r5 * r4, r3, 0, (this.pitchFrameCount - r5) * r4);
        this.pitchFrameCount -= r5;
    }

    private void removeProcessedInputFrames(int r5) {
        int r3 = this.inputFrameCount - r5;
        short[] r4 = this.inputBuffer;
        int r6 = this.channelCount;
        System.arraycopy(r4, r5 * r6, r4, 0, r6 * r3);
        this.inputFrameCount = r3;
    }

    private int skipPitchPeriod(short[] r9, int r10, float r11, int r12) {
        if (r11 < 2.0f) goto L5;
        int r3 = (int) (r12 / (r11 - 1.0f));
    L6:
        short[] r4 = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, r3);
        this.outputBuffer = r4;
        overlapAdd(r3, this.channelCount, r4, this.outputFrameCount, r9, r10, r9, r10 + r12);
        this.outputFrameCount += r3;
        return r3;
    L5:
        this.remainingInputToCopyFrameCount = (int) ((r12 * (2.0f - r11)) / (r11 - 1.0f));
        r3 = r12;
        goto L6
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public int getFramesAvailable() {
        return this.outputFrameCount;
    }

    public void getOutput(ShortBuffer r5) {
        int r3 = Math.min(r5.remaining() / this.channelCount, this.outputFrameCount);
        r5.put(this.outputBuffer, 0, this.channelCount * r3);
        int r6 = this.outputFrameCount - r3;
        this.outputFrameCount = r6;
        short[] r4 = this.outputBuffer;
        int r7 = this.channelCount;
        System.arraycopy(r4, r3 * r7, r4, 0, r6 * r7);
    }

    public void queueEndOfStream() {
        int r3 = this.inputFrameCount;
        float r4 = this.speed;
        float r5 = this.pitch;
        float r6 = this.rate * r5;
        int r7 = this.outputFrameCount + ((int) ((((r3 / (r4 / r5)) + this.pitchFrameCount) / r6) + 0.5f));
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, r3, (this.maxRequiredFrameCount * 2) + r3);
        int r8 = 0;
    L3:
        int r9 = this.maxRequiredFrameCount * 2;
        int r10 = this.channelCount;
        if (r8 >= (r9 * r10)) goto L6;
        this.inputBuffer[(r10 * r3) + r8] = 0;
        r8 = r8 + 1;
        goto L3
    L6:
        this.inputFrameCount += r9;
        processStreamInput();
        if (this.outputFrameCount <= r7) goto L9;
        this.outputFrameCount = r7;
    L9:
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ShortBuffer r6) {
        int r3 = r6.remaining();
        int r4 = this.channelCount;
        int r5 = r3 / r4;
        short[] r7 = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, r5);
        this.inputBuffer = r7;
        r6.get(r7, this.inputFrameCount * this.channelCount, ((r4 * r5) * 2) / 2);
        this.inputFrameCount += r5;
        processStreamInput();
    }
}
