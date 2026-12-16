package androidx.media3.common.audio;

import com.google.common.base.Preconditions;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private static final float MINIMUM_SLOWDOWN_RATE = 0.99999f;
    private static final float MINIMUM_SPEEDUP_RATE = 1.00001f;
    private double accumulatedSpeedAdjustmentError;
    private final int channelCount;
    private final SonicImpl<?> impl;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private int outputFrameCount;
    private final float pitch;
    private int pitchFrameCount;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    private final class SonicFloatImpl implements SonicImpl<float[]> {
        private final float[] downSampleBuffer;
        private float[] inputBuffer;
        private double maxDiff;
        private double minDiff;
        private float[] outputBuffer;
        private float[] pitchBuffer;
        private double prevMinDiff;
        final /* synthetic */ Sonic this$0;

        SonicFloatImpl(Sonic r3) {
            this.this$0 = r3;
            this.downSampleBuffer = new float[Sonic.access$000(r3)];
            this.inputBuffer = new float[Sonic.access$000(r3) * Sonic.access$100(r3)];
            this.outputBuffer = new float[Sonic.access$000(r3) * Sonic.access$100(r3)];
            this.pitchBuffer = new float[Sonic.access$000(r3) * Sonic.access$100(r3)];
        }

        private float[] ensureSpaceForAdditionalFrames(float[] r3, int r4, int r5) {
            int r6 = r3.length / Sonic.access$100(this.this$0);
            if ((r4 + r5) > r6) goto L6;
            return r3;
        L6:
            return Arrays.copyOf(r3, (((r6 * 3) / 2) + r5) * Sonic.access$100(this.this$0));
        }

        private int findPitchPeriodInRange(float[] r21, int r22, int r23, int r24) {
            int r3 = Sonic.access$100(this.this$0) * r22;
            double r8 = 1.0d;
            int r10 = 0;
            double r11 = 0.0d;
            int r4 = 255;
            int r5 = r23;
        L3:
            if (r5 > r24) goto L14;
            int r13 = 0;
            double r14 = 0.0d;
        L5:
            if (r13 >= r5) goto L7;
            r14 = r14 + ((double) Math.abs(r21[r3 + r13] - r21[(r3 + r5) + r13]));
            r13 = r13 + 1;
            goto L5
        L7:
            int r15 = r3;
            double r6 = r5;
            if ((((double) r10) * r14) >= (r8 * r6)) goto L11;
            r10 = r5;
            r8 = r14;
        L11:
            if ((((double) r4) * r14) <= (r6 * r11)) goto L13;
            r4 = r5;
            r11 = r14;
        L13:
            r5 = r5 + 1;
            r3 = r15;
            goto L3
        L14:
            this.minDiff = r8 / ((double) r10);
            this.maxDiff = r11 / ((double) r4);
            return r10;
        }

        private float interpolate(float[] r6, int r7, long r8, long r10) {
            float r3 = r6[r7];
            float r9 = r6[r7 + Sonic.access$100(this.this$0)];
            long r4 = ((long) Sonic.access$600(this.this$0)) * r8;
            long r11 = ((long) Sonic.access$700(this.this$0)) * r10;
            long r5 = ((long) (Sonic.access$700(this.this$0) + 1)) * r10;
            long r12 = r5 - r4;
            long r13 = r5 - r11;
            return ((r12 * r3) + ((r13 - r12) * r9)) / r13;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int bytesPerSample() {
            return 4;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyBufferToInputBuffer(ByteBuffer r5, int r6) {
            r5.asFloatBuffer().get(this.inputBuffer, Sonic.access$400(this.this$0) * Sonic.access$100(this.this$0), r6 / bytesPerSample());
            r5.position(r5.position() + r6);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyOutputToByteBuffer(ByteBuffer r5, int r6) {
            r5.asFloatBuffer().put(this.outputBuffer, 0, Sonic.access$100(this.this$0) * r6);
            r5.position(r5.position() + ((r6 * bytesPerSample()) * Sonic.access$100(this.this$0)));
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void downSampleInput(int r9, int r10) {
            int r3 = Sonic.access$000(this.this$0) / r10;
            int r4 = Sonic.access$100(this.this$0) * r10;
            int r11 = r9 * Sonic.access$100(this.this$0);
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            double r6 = 0.0d;
            int r7 = 0;
        L5:
            if (r7 >= r4) goto L7;
            r6 = r6 + ((double) this.inputBuffer[((r5 * r4) + r11) + r7]);
            r7 = r7 + 1;
            goto L5
        L7:
            this.downSampleBuffer[r5] = (float) (r6 / ((double) r4));
            r5 = r5 + 1;
            goto L3
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInInputBuffer(int r3) {
            this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, Sonic.access$400(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInOutputBuffer(int r3) {
            this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, Sonic.access$200(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInPitchBuffer(int r3) {
            this.pitchBuffer = ensureSpaceForAdditionalFrames(this.pitchBuffer, Sonic.access$500(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithDownsampleBuffer(int r3, int r4, int r5) {
            return findPitchPeriodInRange(this.downSampleBuffer, r3, r4, r5);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithInputBuffer(int r3, int r4, int r5) {
            return findPitchPeriodInRange(this.inputBuffer, r3, r4, r5);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void flush() {
            this.prevMinDiff = 0.0d;
            this.minDiff = 0.0d;
            this.maxDiff = 0.0d;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ float[] getInputBuffer() {
            return getInputBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ float[] getOutputBuffer() {
            return getOutputBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ float[] getPitchBuffer() {
            return getPitchBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void interpolateFrame(int r11, long r12, long r14) {
            int r3 = 0;
        L4:
            if (r3 >= Sonic.access$100(this.this$0)) goto L6;
            long r6 = r12;
            this.outputBuffer[(Sonic.access$200(this.this$0) * Sonic.access$100(this.this$0)) + r3] = interpolate(this.pitchBuffer, (Sonic.access$100(this.this$0) * r11) + r3, r6, r14);
            r3 = r3 + 1;
            r12 = r6;
            goto L4
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public boolean isPreviousPeriodBetter() {
            if (this.minDiff != 0.0d) goto L5;
        L15:
            return false;
        L5:
            if (Sonic.access$300(this.this$0) == 0) goto L15;
            double r3 = this.maxDiff;
            double r4 = this.minDiff;
            if (r3 <= (r4 * 3.0d)) goto L11;
            return false;
        L11:
            if ((r4 * 2.0d) > (this.prevMinDiff * 3.0d)) goto L13;
            return false;
        L13:
            return true;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void overlapAdd(int r10, int r11, int r12, int r13, int r14) {
            float[] r3 = this.outputBuffer;
            float[] r5 = this.inputBuffer;
            overlapAdd(r10, r11, r3, r12, r5, r13, r5, r14);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void updatePreviousMinDiff() {
            this.prevMinDiff = this.minDiff;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void zeroInputBuffer(int r5, int r6) {
            int r3 = 0;
        L4:
            if (r3 >= (Sonic.access$100(this.this$0) * r6)) goto L6;
            this.inputBuffer[r5 + r3] = 0.0f;
            r3 = r3 + 1;
            goto L4
        }

        private void overlapAdd(int r10, int r11, float[] r12, int r13, float[] r14, int r15, float[] r16, int r17) {
            int r3 = 0;
        L3:
            if (r3 >= r11) goto L8;
            int r4 = (r13 * r11) + r3;
            int r5 = (r17 * r11) + r3;
            int r6 = (r15 * r11) + r3;
            int r7 = 0;
        L5:
            if (r7 >= r10) goto L7;
            r12[r4] = ((r14[r6] * (r10 - r7)) + (r16[r5] * r7)) / r10;
            r4 = r4 + r11;
            r6 = r6 + r11;
            r5 = r5 + r11;
            r7 = r7 + 1;
            goto L5
        L7:
            r3 = r3 + 1;
            goto L3
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getInputBuffer, reason: avoid collision after fix types in other method */
        public float[] getInputBuffer2() {
            return this.inputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getOutputBuffer, reason: avoid collision after fix types in other method */
        public float[] getOutputBuffer2() {
            return this.outputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getPitchBuffer, reason: avoid collision after fix types in other method */
        public float[] getPitchBuffer2() {
            return this.pitchBuffer;
        }
    }

    private interface SonicImpl<T> {
        int bytesPerSample();

        void copyBufferToInputBuffer(ByteBuffer r3, int r4);

        void copyOutputToByteBuffer(ByteBuffer r3, int r4);

        void downSampleInput(int r3, int r4);

        void ensureAdditionalFramesInInputBuffer(int r3);

        void ensureAdditionalFramesInOutputBuffer(int r3);

        void ensureAdditionalFramesInPitchBuffer(int r3);

        int findPitchPeriodInRangeWithDownsampleBuffer(int r3, int r4, int r5);

        int findPitchPeriodInRangeWithInputBuffer(int r3, int r4, int r5);

        void flush();

        T getInputBuffer();

        T getOutputBuffer();

        T getPitchBuffer();

        void interpolateFrame(int r3, long r4, long r5);

        boolean isPreviousPeriodBetter();

        void overlapAdd(int r3, int r4, int r5, int r6, int r7);

        void updatePreviousMinDiff();

        void zeroInputBuffer(int r3, int r4);
    }

    private final class SonicShortImpl implements SonicImpl<short[]> {
        private final short[] downSampleBuffer;
        private short[] inputBuffer;
        private int maxDiff;
        private int minDiff;
        private short[] outputBuffer;
        private short[] pitchBuffer;
        private int prevMinDiff;
        final /* synthetic */ Sonic this$0;

        SonicShortImpl(Sonic r3) {
            this.this$0 = r3;
            this.downSampleBuffer = new short[Sonic.access$000(r3)];
            this.inputBuffer = new short[Sonic.access$000(r3) * Sonic.access$100(r3)];
            this.outputBuffer = new short[Sonic.access$000(r3) * Sonic.access$100(r3)];
            this.pitchBuffer = new short[Sonic.access$000(r3) * Sonic.access$100(r3)];
        }

        private short[] ensureSpaceForAdditionalFrames(short[] r3, int r4, int r5) {
            int r6 = r3.length / Sonic.access$100(this.this$0);
            if ((r4 + r5) > r6) goto L6;
            return r3;
        L6:
            return Arrays.copyOf(r3, (((r6 * 3) / 2) + r5) * Sonic.access$100(this.this$0));
        }

        private int findPitchPeriodInRange(short[] r10, int r11, int r12, int r13) {
            int r14 = r11 * Sonic.access$100(this.this$0);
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

        private short interpolate(short[] r6, int r7, long r8, long r10) {
            short r3 = r6[r7];
            short r9 = r6[r7 + Sonic.access$100(this.this$0)];
            long r4 = ((long) Sonic.access$600(this.this$0)) * r8;
            long r11 = ((long) Sonic.access$700(this.this$0)) * r10;
            long r5 = ((long) (Sonic.access$700(this.this$0) + 1)) * r10;
            long r12 = r5 - r4;
            long r13 = r5 - r11;
            return (short) (((((long) r3) * r12) + ((r13 - r12) * ((long) r9))) / r13);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int bytesPerSample() {
            return 2;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyBufferToInputBuffer(ByteBuffer r5, int r6) {
            r5.asShortBuffer().get(this.inputBuffer, Sonic.access$400(this.this$0) * Sonic.access$100(this.this$0), r6 / 2);
            r5.position(r5.position() + r6);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyOutputToByteBuffer(ByteBuffer r5, int r6) {
            r5.asShortBuffer().put(this.outputBuffer, 0, Sonic.access$100(this.this$0) * r6);
            r5.position(r5.position() + ((r6 * bytesPerSample()) * Sonic.access$100(this.this$0)));
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void downSampleInput(int r8, int r9) {
            short[] r3 = this.inputBuffer;
            int r4 = Sonic.access$000(this.this$0) / r9;
            int r5 = Sonic.access$100(this.this$0) * r9;
            int r10 = r8 * Sonic.access$100(this.this$0);
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L8;
            int r7 = 0;
            int r11 = 0;
        L5:
            if (r7 >= r5) goto L7;
            r11 = r11 + r3[((r6 * r5) + r10) + r7];
            r7 = r7 + 1;
            goto L5
        L7:
            this.downSampleBuffer[r6] = (short) (r11 / r5);
            r6 = r6 + 1;
            goto L3
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInInputBuffer(int r3) {
            this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, Sonic.access$400(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInOutputBuffer(int r3) {
            this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, Sonic.access$200(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInPitchBuffer(int r3) {
            this.pitchBuffer = ensureSpaceForAdditionalFrames(this.pitchBuffer, Sonic.access$500(this.this$0), r3);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithDownsampleBuffer(int r3, int r4, int r5) {
            return findPitchPeriodInRange(this.downSampleBuffer, r3, r4, r5);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithInputBuffer(int r3, int r4, int r5) {
            return findPitchPeriodInRange(this.inputBuffer, r3, r4, r5);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void flush() {
            this.prevMinDiff = 0;
            this.minDiff = 0;
            this.maxDiff = 0;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ short[] getInputBuffer() {
            return getInputBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ short[] getOutputBuffer() {
            return getOutputBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public /* bridge */ /* synthetic */ short[] getPitchBuffer() {
            return getPitchBuffer2();
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void interpolateFrame(int r11, long r12, long r14) {
            int r3 = 0;
        L4:
            if (r3 >= Sonic.access$100(this.this$0)) goto L6;
            long r6 = r12;
            this.outputBuffer[(Sonic.access$200(this.this$0) * Sonic.access$100(this.this$0)) + r3] = interpolate(this.pitchBuffer, (Sonic.access$100(this.this$0) * r11) + r3, r6, r14);
            r3 = r3 + 1;
            r12 = r6;
            goto L4
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public boolean isPreviousPeriodBetter() {
            if (this.minDiff != 0) goto L5;
        L15:
            return false;
        L5:
            if (Sonic.access$300(this.this$0) == 0) goto L15;
            int r3 = this.maxDiff;
            int r4 = this.minDiff;
            if (r3 <= (r4 * 3)) goto L11;
            return false;
        L11:
            if ((r4 * 2) > (this.prevMinDiff * 3)) goto L13;
            return false;
        L13:
            return true;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void overlapAdd(int r10, int r11, int r12, int r13, int r14) {
            short[] r3 = this.outputBuffer;
            short[] r5 = this.inputBuffer;
            overlapAdd(r10, r11, r3, r12, r5, r13, r5, r14);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void updatePreviousMinDiff() {
            this.prevMinDiff = this.minDiff;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void zeroInputBuffer(int r5, int r6) {
            int r3 = 0;
        L4:
            if (r3 >= (Sonic.access$100(this.this$0) * r6)) goto L6;
            this.inputBuffer[r5 + r3] = 0;
            r3 = r3 + 1;
            goto L4
        }

        private void overlapAdd(int r9, int r10, short[] r11, int r12, short[] r13, int r14, short[] r15, int r16) {
            int r3 = 0;
        L3:
            if (r3 >= r10) goto L8;
            int r4 = (r12 * r10) + r3;
            int r5 = (r16 * r10) + r3;
            int r6 = (r14 * r10) + r3;
            int r7 = 0;
        L5:
            if (r7 >= r9) goto L7;
            r11[r4] = (short) (((r13[r6] * (r9 - r7)) + (r15[r5] * r7)) / r9);
            r4 = r4 + r10;
            r6 = r6 + r10;
            r5 = r5 + r10;
            r7 = r7 + 1;
            goto L5
        L7:
            r3 = r3 + 1;
            goto L3
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getInputBuffer, reason: avoid collision after fix types in other method */
        public short[] getInputBuffer2() {
            return this.inputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getOutputBuffer, reason: avoid collision after fix types in other method */
        public short[] getOutputBuffer2() {
            return this.outputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        /* JADX INFO: renamed from: getPitchBuffer, reason: avoid collision after fix types in other method */
        public short[] getPitchBuffer2() {
            return this.pitchBuffer;
        }
    }

    public Sonic(int r3, int r4, float r5, float r6, int r7, boolean r8) {
        this.inputSampleRateHz = r3;
        this.channelCount = r4;
        this.speed = r5;
        this.pitch = r6;
        this.rate = r3 / r7;
        this.minPeriod = r3 / 400;
        int r9 = r3 / 65;
        this.maxPeriod = r9;
        this.maxRequiredFrameCount = r9 * 2;
        if (r8 == false) goto L5;
        SonicImpl<?> r10 = new SonicFloatImpl(this);
    L6:
        this.impl = r10;
        return;
    L5:
        r10 = new SonicShortImpl(this);
        goto L6
    }

    static /* synthetic */ int access$000(Sonic r3) {
        return r3.maxRequiredFrameCount;
    }

    static /* synthetic */ int access$100(Sonic r3) {
        return r3.channelCount;
    }

    static /* synthetic */ int access$200(Sonic r3) {
        return r3.outputFrameCount;
    }

    static /* synthetic */ int access$300(Sonic r3) {
        return r3.prevPeriod;
    }

    static /* synthetic */ int access$400(Sonic r3) {
        return r3.inputFrameCount;
    }

    static /* synthetic */ int access$500(Sonic r3) {
        return r3.pitchFrameCount;
    }

    static /* synthetic */ int access$600(Sonic r3) {
        return r3.newRatePosition;
    }

    static /* synthetic */ int access$700(Sonic r3) {
        return r3.oldRatePosition;
    }

    private void adjustRate(float r12, int r13) {
        if (this.outputFrameCount != r13) goto L5;
        return;
    L5:
        int r3 = this.inputSampleRateHz;
        long r9 = (long) (r3 / r12);
        long r7 = r3;
    L7:
        if (r9 == 0) goto L15;
        if (r7 == 0) goto L15;
        if ((r9 % 2) != 0) goto L15;
        if ((r7 % 2) != 0) goto L15;
        r9 = r9 / 2;
        r7 = r7 / 2;
    L15:
        moveNewSamplesToPitchBuffer(r13);
        int r6 = 0;
    L16:
        int r14 = this.pitchFrameCount;
        boolean r4 = true;
        if (r6 >= (r14 - 1)) goto L29;
    L18:
        int r15 = this.oldRatePosition;
        long r5 = ((long) (r15 + 1)) * r9;
        int r8 = this.newRatePosition;
        if (r5 <= (((long) r8) * r7)) goto L21;
        this.impl.ensureAdditionalFramesInOutputBuffer(1);
        this.impl.interpolateFrame(r6, r7, r9);
        this.newRatePosition++;
        this.outputFrameCount++;
        goto L18
    L21:
        int r16 = r15 + 1;
        this.oldRatePosition = r16;
        if (r16 != r7) goto L28;
        this.oldRatePosition = 0;
        if (r8 == r9) goto L27;
        r4 = false;
    L27:
        Preconditions.z(r4);
        this.newRatePosition = 0;
    L28:
        r6 = r6 + 1;
        goto L16
    L29:
        removePitchFrames(r14 - 1);
    }

    static long calculateAccumulatedTruncationErrorForResampling(BigDecimal r3, BigDecimal r4, BigDecimal r5) {
        RoundingMode r6 = RoundingMode.HALF_EVEN;
        BigDecimal r7 = r3.divide(r4, 20, r6);
        BigDecimal r8 = r4.divide(r5, 20, r6);
        RoundingMode r9 = RoundingMode.FLOOR;
        return r7.multiply(r8.subtract(r8.setScale(0, r9))).setScale(0, r9).longValueExact();
    }

    private void changeSpeed(double r6) {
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
        int r7 = findPitchPeriod(r4);
        if (r6 <= 1.0d) goto L13;
        r5 = r7 + skipPitchPeriod(r4, r6, r7);
        goto L9
    L13:
        r5 = insertPitchPeriod(r4, r6, r7);
        goto L9
    }

    private int copyInputToOutput(int r3) {
        int r4 = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(r3, r4);
        this.remainingInputToCopyFrameCount -= r4;
        return r4;
    }

    private void copyToOutput(int r5, int r6) {
        this.impl.ensureAdditionalFramesInOutputBuffer(r6);
        Object r3 = this.impl.getInputBuffer();
        int r7 = r5 * this.channelCount;
        Object r4 = this.impl.getOutputBuffer();
        int r8 = this.outputFrameCount;
        int r9 = this.channelCount;
        System.arraycopy(r3, r7, r4, r8 * r9, r9 * r6);
        this.outputFrameCount += r6;
    }

    private int findPitchPeriod(int r7) {
        int r3 = this.inputSampleRateHz;
        if (r3 <= 4000) goto L5;
        int r4 = r3 / 4000;
    L7:
        if (this.channelCount != 1) goto L10;
        if (r4 != 1) goto L10;
        int r8 = this.impl.findPitchPeriodInRangeWithInputBuffer(r7, this.minPeriod, this.maxPeriod);
    L24:
        if (this.impl.isPreviousPeriodBetter() == false) goto L26;
        int r5 = this.prevPeriod;
    L27:
        this.impl.updatePreviousMinDiff();
        this.prevPeriod = r8;
        return r5;
    L26:
        r5 = r8;
    L10:
        this.impl.downSampleInput(r7, r4);
        int r6 = this.impl.findPitchPeriodInRangeWithDownsampleBuffer(0, this.minPeriod / r4, this.maxPeriod / r4);
        if (r4 == 1) goto L22;
        int r9 = r6 * r4;
        int r10 = r4 * 4;
        int r11 = r9 - r10;
        int r12 = r9 + r10;
        int r13 = this.minPeriod;
        if (r11 >= r13) goto L15;
        r11 = r13;
    L15:
        int r14 = this.maxPeriod;
        if (r12 <= r14) goto L19;
        r12 = r14;
    L19:
        if (this.channelCount != 1) goto L21;
        r8 = this.impl.findPitchPeriodInRangeWithInputBuffer(r7, r11, r12);
        goto L24
    L21:
        this.impl.downSampleInput(r7, 1);
        r8 = this.impl.findPitchPeriodInRangeWithDownsampleBuffer(0, r11, r12);
        goto L24
    L22:
        r8 = r6;
        goto L24
    L5:
        r4 = 1;
        goto L7
    }

    public static long getExpectedFrameCountAfterProcessorApplied(int r3, int r4, float r5, float r6, long r7) {
        float r8 = (r3 / r4) * r6;
        double r9 = r5 / r6;
        BigDecimal r10 = new BigDecimal(String.valueOf(r8));
        BigDecimal r11 = BigDecimal.valueOf(r7);
        if (r9 <= 1.0000100135803223d) goto L5;
    L6:
        r11 = r11.divide(BigDecimal.valueOf(r9), RoundingMode.HALF_EVEN);
    L8:
        if (r8 != 1.0f) goto L12;
        return r11.longValueExact();
    L12:
        return r11.divide(r10, RoundingMode.HALF_EVEN).longValueExact() - calculateAccumulatedTruncationErrorForResampling(r11, BigDecimal.valueOf(r3), r10);
    L5:
        if (r9 >= 0.9999899864196777d) goto L8;
        goto L6
    }

    static long getExpectedInputFrameCountForOutputFrameCount(int r3, int r4, float r5, float r6, long r7) {
        long r8 = getFrameCountBeforeResamplingForOutputCount(BigDecimal.valueOf(r3), new BigDecimal(String.valueOf((r3 / r4) * r6)), BigDecimal.valueOf(r7));
        double r9 = r5 / r6;
        if (r9 > 1.0000100135803223d) goto L9;
        if (r9 < 0.9999899864196777d) goto L9;
        return r8;
    L9:
        return BigDecimal.valueOf(r8).multiply(BigDecimal.valueOf(r9)).setScale(0, RoundingMode.FLOOR).longValueExact();
    }

    private static long getFrameCountBeforeResamplingForOutputCount(BigDecimal r3, BigDecimal r4, BigDecimal r5) {
        RoundingMode r6 = RoundingMode.FLOOR;
        BigDecimal r7 = r3.divide(r4, 0, r6);
        return r3.multiply(r5).divide(r7, 0, r6).longValueExact();
    }

    private int insertPitchPeriod(int r12, double r13, int r15) {
        if (r13 >= 0.5d) goto L5;
        double r3 = ((((double) r15) * r13) / (1.0d - r13)) + this.accumulatedSpeedAdjustmentError;
        int r14 = (int) Math.round(r3);
        this.accumulatedSpeedAdjustmentError = r3 - ((double) r14);
        int r6 = r14;
    L6:
        int r16 = r15 + r6;
        this.impl.ensureAdditionalFramesInOutputBuffer(r16);
        Object r17 = this.impl.getInputBuffer();
        int r4 = this.channelCount * r12;
        Object r5 = this.impl.getOutputBuffer();
        int r7 = this.outputFrameCount;
        int r8 = this.channelCount;
        System.arraycopy(r17, r4, r5, r7 * r8, r8 * r15);
        this.impl.overlapAdd(r6, this.channelCount, this.outputFrameCount + r15, r12 + r15, r12);
        this.outputFrameCount += r16;
        return r6;
    L5:
        double r9 = ((((double) r15) * ((2.0d * r13) - 1.0d)) / (1.0d - r13)) + this.accumulatedSpeedAdjustmentError;
        int r18 = (int) Math.round(r9);
        this.remainingInputToCopyFrameCount = r18;
        this.accumulatedSpeedAdjustmentError = r9 - ((double) r18);
        r6 = r15;
        goto L6
    }

    private void moveNewSamplesToPitchBuffer(int r7) {
        int r3 = this.outputFrameCount - r7;
        this.impl.ensureAdditionalFramesInPitchBuffer(r3);
        Object r4 = this.impl.getOutputBuffer();
        int r5 = this.channelCount * r7;
        Object r6 = this.impl.getPitchBuffer();
        int r8 = this.pitchFrameCount;
        int r9 = this.channelCount;
        System.arraycopy(r4, r5, r6, r8 * r9, r9 * r3);
        this.outputFrameCount = r7;
        this.pitchFrameCount += r3;
    }

    private void processStreamInput() {
        int r3 = this.outputFrameCount;
        float r4 = this.speed;
        float r5 = this.pitch;
        double r6 = r4 / r5;
        float r7 = this.rate * r5;
        if (r6 <= 1.0000100135803223d) goto L5;
    L8:
        changeSpeed(r6);
    L10:
        if (r7 == 1.0f) goto L13;
        adjustRate(r7, r3);
        return;
    L13:
        return;
    L5:
        if (r6 < 0.9999899864196777d) goto L8;
        copyToOutput(0, this.inputFrameCount);
        this.inputFrameCount = 0;
        goto L10
    }

    private void removePitchFrames(int r6) {
        if (r6 != 0) goto L4;
        return;
    L4:
        System.arraycopy(this.impl.getPitchBuffer(), this.channelCount * r6, this.impl.getPitchBuffer(), 0, (this.pitchFrameCount - r6) * this.channelCount);
        this.pitchFrameCount -= r6;
    }

    private void removeProcessedInputFrames(int r6) {
        int r3 = this.inputFrameCount - r6;
        System.arraycopy(this.impl.getInputBuffer(), r6 * this.channelCount, this.impl.getInputBuffer(), 0, this.channelCount * r3);
        this.inputFrameCount = r3;
    }

    private int skipPitchPeriod(int r9, double r10, int r12) {
        if (r10 < 2.0d) goto L5;
        double r3 = (((double) r12) / (r10 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
        int r4 = (int) Math.round(r3);
        this.accumulatedSpeedAdjustmentError = r3 - ((double) r4);
        int r5 = r4;
    L6:
        this.impl.ensureAdditionalFramesInOutputBuffer(r5);
        this.impl.overlapAdd(r5, this.channelCount, this.outputFrameCount, r9, r9 + r12);
        this.outputFrameCount += r5;
        return r5;
    L5:
        double r6 = ((((double) r12) * (2.0d - r10)) / (r10 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
        int r7 = (int) Math.round(r6);
        this.remainingInputToCopyFrameCount = r7;
        this.accumulatedSpeedAdjustmentError = r6 - ((double) r7);
        r5 = r12;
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
        this.accumulatedSpeedAdjustmentError = 0.0d;
        this.impl.flush();
    }

    public void getOutput(ByteBuffer r6) {
        if (this.outputFrameCount < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        int r4 = Math.min(r6.remaining() / (this.channelCount * this.impl.bytesPerSample()), this.outputFrameCount);
        this.impl.copyOutputToByteBuffer(r6, r4);
        this.outputFrameCount -= r4;
        System.arraycopy(this.impl.getOutputBuffer(), r4 * this.channelCount, this.impl.getOutputBuffer(), 0, this.outputFrameCount * this.channelCount);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public int getOutputSize() {
        if (this.outputFrameCount < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        return (this.outputFrameCount * this.channelCount) * this.impl.bytesPerSample();
    L5:
        r3 = false;
        goto L6
    }

    public int getPendingInputBytes() {
        return (this.inputFrameCount * this.channelCount) * this.impl.bytesPerSample();
    }

    public void queueEndOfStream() {
        int r3 = this.inputFrameCount;
        float r4 = this.speed;
        float r5 = this.pitch;
        double r6 = r4 / r5;
        double r7 = this.rate * r5;
        int r8 = this.remainingInputToCopyFrameCount;
        int r9 = this.outputFrameCount + ((int) ((((((((double) (r3 - r8)) / r6) + ((double) r8)) + this.accumulatedSpeedAdjustmentError) + ((double) this.pitchFrameCount)) / r7) + 0.5d));
        this.accumulatedSpeedAdjustmentError = 0.0d;
        this.impl.ensureAdditionalFramesInInputBuffer((this.maxRequiredFrameCount * 2) + r3);
        this.impl.zeroInputBuffer(r3 * this.channelCount, this.maxRequiredFrameCount * 2);
        this.inputFrameCount += this.maxRequiredFrameCount * 2;
        processStreamInput();
        if (this.outputFrameCount <= r9) goto L5;
        this.outputFrameCount = Math.max(r9, 0);
    L5:
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ByteBuffer r4) {
        int r3 = r4.remaining();
        int r5 = r3 / (this.channelCount * this.impl.bytesPerSample());
        this.impl.ensureAdditionalFramesInInputBuffer(r5);
        this.impl.copyBufferToInputBuffer(r4, r3);
        this.inputFrameCount += r5;
        processStreamInput();
    }
}
