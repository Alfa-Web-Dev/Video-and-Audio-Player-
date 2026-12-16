package com.facebook.ads.redexgen.X;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RM {
    public static String[] A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    static {
        A0M = new String[]{"AsOQHQyPwaOkGB0tHV3DxhddAi8JF3fa", "wn1RdRCWX0uZAFqoX4WMx1dmxjtrW8UK", "UhlBbcyqt8s2tw9sZFeDx3", "CtSzZ5BSuSB4t8c0maUBfXqe0fi1fVnW", "QiMQju9A8GOt9Rvph2vF5Qjs7K4rDFDM", "q8Ff7XK0VCuOlmafXMBGs1qyJ0FPUycz", "w1T3jQ1hC68tYJwirQ3qGfFMsKaa8LMd", "3dmI4Q1C3axFDdKpJJPSnIqtcddzXWU2"};
    }

    public RM(int r3, int r4, float r5, float r6, int r7) {
        this.A0H = r3;
        this.A0G = r4;
        this.A0F = r5;
        this.A0D = r6;
        this.A0E = r3 / r7;
        this.A0K = r3 / 400;
        this.A0I = r3 / 65;
        this.A0J = this.A0I * 2;
        this.A0L = new short[this.A0J];
        this.A0A = new short[this.A0J * r4];
        this.A0B = new short[this.A0J * r4];
        this.A0C = new short[this.A0J * r4];
    }

    private int A00(int r3) {
        int r4 = Math.min(this.A0J, this.A09);
        A0D(this.A0A, r3, r4);
        int frameCount = this.A09;
        this.A09 = frameCount - r4;
        return r4;
    }

    private int A01(short[] r10, int r11) {
        if (this.A0H <= 4000) goto L36;
        int maxP = this.A0H / 4000;
    L6:
        if (this.A0G != 1) goto L17;
        if (maxP != 1) goto L17;
        int skip = A04(r10, r11, this.A0K, this.A0I);
    L9:
        int r4 = this.A02;
        String[] r3 = A0M;
        String r5 = r3[5];
        String r6 = r3[6];
        int r7 = r5.charAt(13);
        int period = r6.charAt(13);
        if (r7 == period) goto L38;
        String[] r8 = A0M;
        r8[1] = "pRdF0XFoVgt2LLbrGWyHpjCDNAIrrS7K";
        r8[4] = "bSZbGRGyCJLrEEPsQKDVeFxYy82r1Kvw";
        int period2 = this.A01;
        if (A0F(r4, period2) == false) goto L16;
        int retPeriod = this.A08;
    L14:
        int period3 = this.A02;
        this.A07 = period3;
        this.A08 = skip;
        return retPeriod;
    L16:
        retPeriod = skip;
        goto L14
    L38:
        throw new RuntimeException();
    L17:
        A0E(r10, r11, maxP);
        short[] r9 = this.A0L;
        int r12 = this.A0K / maxP;
        int r13 = this.A0I / maxP;
        if (A0M[2].length() != 22) goto L20;
        String[] r14 = A0M;
        r14[5] = "INXLClnPP4M6OK2Itq8yZMkYfP8R6IzN";
        r14[6] = "o5zDPpHh7SEUdXaB8CYCtTJxAd9UWR3b";
        skip = A04(r9, 0, r12, r13);
        if (maxP == 1) goto L9;
        int skip2 = skip * maxP;
        int r15 = skip2 - (maxP * 4);
        int maxP2 = (maxP * 4) + skip2;
        if (r15 >= this.A0K) goto L27;
        r15 = this.A0K;
    L27:
        if (maxP2 <= this.A0I) goto L30;
        maxP2 = this.A0I;
    L30:
        if (this.A0G != 1) goto L32;
        skip = A04(r10, r11, r15, maxP2);
        goto L9
    L32:
        A0E(r10, r11, 1);
        short[] r16 = this.A0L;
        String[] r17 = A0M;
        String r18 = r17[5];
        String r19 = r17[6];
        if (r18.charAt(13) == r19.charAt(13)) goto L35;
        String[] r20 = A0M;
        r20[1] = "2PPfl4gsW6s2boZuku44zkWlkI9rtCDb";
        r20[4] = "S3up9flYQJeBpTuEywLxcThkdn4ruowA";
        skip = A04(r16, 0, r15, maxP2);
        goto L9
    L35:
        skip = A04(r16, 0, r15, maxP2);
        goto L9
    L20:
        throw new RuntimeException();
    L36:
        maxP = 1;
        goto L6
    }

    private int A02(short[] r14, int r15, float r16, int r17) {
        if (r16 >= 0.5f) goto L7;
        int r5 = (int) ((r17 * r16) / (1.0f - r16));
    L5:
        int newFrameCount = r17 + r5;
        this.A0B = A0G(this.A0B, this.A05, newFrameCount);
        int r4 = this.A0G * r15;
        short[] r3 = this.A0B;
        int r6 = this.A05;
        int newFrameCount2 = this.A0G;
        int r7 = r6 * newFrameCount2;
        int newFrameCount3 = this.A0G;
        System.arraycopy(r14, r4, r3, r7, newFrameCount3 * r17);
        A0C(r5, this.A0G, this.A0B, this.A05 + r17, r14, r15 + r17, r14, r15);
        int newFrameCount4 = this.A05;
        this.A05 = newFrameCount4 + (r17 + r5);
        return r5;
    L7:
        r5 = r17;
        int newFrameCount5 = (int) ((r17 * ((2.0f * r16) - 1.0f)) / (1.0f - r16));
        this.A09 = newFrameCount5;
        goto L5
    }

    private int A03(short[] r11, int r12, float r13, int r14) {
        if (r13 < 2.0f) goto L7;
        int newFrameCount = (int) (r14 / (r13 - 1.0f));
    L5:
        short[] r3 = this.A0B;
        int newFrameCount2 = this.A05;
        this.A0B = A0G(r3, newFrameCount2, newFrameCount);
        A0C(newFrameCount, this.A0G, this.A0B, this.A05, r11, r12, r11, r12 + r14);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + newFrameCount;
        return newFrameCount;
    L7:
        this.A09 = (int) ((r14 * (2.0f - r13)) / (r13 - 1.0f));
        newFrameCount = r14;
        goto L5
    }

    private int A04(short[] r10, int r11, int r12, int r13) {
        int r8 = 0;
        int r7 = 255;
        int period = 1;
        int maxDiff = 0;
        int bestPeriod = this.A0G;
        int r14 = r11 * bestPeriod;
    L3:
        if (r12 > r13) goto L18;
        int i3 = 0;
        int minDiff = 0;
    L5:
        if (minDiff >= r12) goto L7;
        int bestPeriod2 = r14 + minDiff;
        short r3 = r10[bestPeriod2];
        int bestPeriod3 = r14 + r12;
        int worstPeriod = r3 - r10[bestPeriod3 + minDiff];
        int bestPeriod4 = Math.abs(worstPeriod);
        i3 = i3 + bestPeriod4;
        minDiff = minDiff + 1;
        goto L5
    L7:
        int diff = i3 * r8;
        String[] r4 = A0M;
        String r5 = r4[1];
        String r6 = r4[4];
        int worstPeriod2 = r5.charAt(27);
        int bestPeriod5 = r6.charAt(27);
        if (worstPeriod2 != bestPeriod5) goto L10;
        A0M[3] = "4JfhlNduFCIpqdCXeyGleX4OcuqVOx5J";
        int bestPeriod6 = period * r12;
        if (diff >= bestPeriod6) goto L14;
        period = i3;
        r8 = r12;
    L14:
        int worstPeriod3 = i3 * r7;
        int bestPeriod7 = maxDiff * r12;
        if (worstPeriod3 <= bestPeriod7) goto L17;
        maxDiff = i3;
        r7 = r12;
    L17:
        r12 = r12 + 1;
        goto L3
    L10:
        throw new RuntimeException();
    L18:
        this.A02 = period / r8;
        this.A01 = maxDiff / r7;
        return r8;
    }

    private short A05(short[] r7, int r8, int r9, int r10) {
        short r5 = r7[r8];
        short r4 = r7[this.A0G + r8];
        int leftPosition = this.A03 * r9;
        int r3 = this.A04 * r10;
        int position = (this.A04 + 1) * r10;
        int r6 = position - leftPosition;
        int position2 = position - r3;
        short left = (short) (((r6 * r5) + ((position2 - r6) * r4)) / position2);
        return left;
    }

    private void A06() {
        int r6 = this.A05;
        float r7 = this.A0F / this.A0D;
        float r5 = this.A0E * this.A0D;
        if (r7 <= 1.00001d) goto L5;
    L6:
        A07(r7);
    L8:
        if (r5 == 1.0f) goto L12;
        A08(r5, r6);
        return;
    L12:
        return;
    L5:
        if (r7 < 0.99999d) goto L6;
        A0D(this.A0A, 0, this.A00);
        this.A00 = 0;
        goto L8
    }

    private void A07(float r9) {
        if (this.A00 >= this.A0J) goto L5;
        return;
    L5:
        int r7 = this.A00;
        int r6 = 0;
    L6:
        int frameCount = this.A09;
        if (frameCount <= 0) goto L13;
        int frameCount2 = A00(r6);
        r6 = r6 + frameCount2;
    L9:
        int frameCount3 = this.A0J;
        if ((frameCount3 + r6) <= r7) goto L6;
        A0B(r6);
        return;
    L13:
        int r5 = A01(this.A0A, r6);
        if (r9 <= 1.0d) goto L16;
        int frameCount4 = A03(this.A0A, r6, r9, r5);
        r6 = r6 + (frameCount4 + r5);
        goto L9
    L16:
        int frameCount5 = A02(this.A0A, r6, r9, r5);
        r6 = r6 + frameCount5;
        goto L9
    }

    private void A08(float r10, int r11) {
        if (this.A05 != r11) goto L5;
        return;
    L5:
        float r3 = this.A0H / r10;
        if (A0M[2].length() != 22) goto L8;
        A0M[2] = "UqqkNkLs9COBsOho0ObELq";
        int r5 = (int) r3;
        int r4 = this.A0H;
    L11:
        if (r5 > 16384) goto L13;
        if (r4 > 16384) goto L13;
        A09(r11);
        int r6 = 0;
    L15:
        int newSampleRate = this.A06;
        boolean r7 = true;
        if (r6 >= (newSampleRate - 1)) goto L34;
    L17:
        int oldSampleRate = this.A04;
        int oldSampleRate2 = (oldSampleRate + 1) * r5;
        int newSampleRate2 = this.A03;
        if (oldSampleRate2 <= (newSampleRate2 * r4)) goto L24;
        short[] r8 = this.A0B;
        int newSampleRate3 = this.A05;
        this.A0B = A0G(r8, newSampleRate3, 1);
        int r9 = 0;
    L20:
        int newSampleRate4 = this.A0G;
        if (r9 >= newSampleRate4) goto L23;
        short[] r12 = this.A0B;
        int i3 = this.A05;
        int newSampleRate5 = this.A0G;
        int i4 = (i3 * newSampleRate5) + r9;
        short[] r13 = this.A0C;
        int newSampleRate6 = this.A0G;
        r12[i4] = A05(r13, (newSampleRate6 * r6) + r9, r4, r5);
        r9 = r9 + 1;
        goto L20
    L23:
        int newSampleRate7 = this.A03;
        this.A03 = newSampleRate7 + 1;
        int newSampleRate8 = this.A05;
        this.A05 = newSampleRate8 + 1;
        goto L17
    L24:
        int newSampleRate9 = this.A04;
        this.A04 = newSampleRate9 + 1;
        int newSampleRate10 = this.A04;
        if (newSampleRate10 != r4) goto L31;
        this.A04 = 0;
        int newSampleRate11 = this.A03;
        if (newSampleRate11 != r5) goto L33;
    L28:
        AbstractC1062Ln.A08(r7);
        String[] r14 = A0M;
        String r15 = r14[1];
        String r16 = r14[4];
        int oldSampleRate3 = r15.charAt(27);
        int newSampleRate12 = r16.charAt(27);
        if (oldSampleRate3 == newSampleRate12) goto L32;
        A0M[3] = "gB7A014mzjBv1poy77XOkeUK2nyMBQu5";
        this.A03 = 0;
        goto L31
    L32:
        String[] r17 = A0M;
        r17[5] = "JeVgu8rjAd0OF8OVXMf3KJykNXdfJjPG";
        r17[6] = "thT5nYm22sNq73C1o8CLYl4UHSvFZBs6";
        this.A03 = 0;
        goto L31
    L33:
        r7 = false;
    L31:
        r6 = r6 + 1;
        goto L15
    L34:
        int newSampleRate13 = this.A06;
        A0A(newSampleRate13 - 1);
        return;
    L13:
        r5 = r5 / 2;
        r4 = r4 / 2;
        goto L11
    L8:
        throw new RuntimeException();
    }

    private void A09(int r7) {
        int r5 = this.A05 - r7;
        short[] r3 = this.A0C;
        int frameCount = this.A06;
        this.A0C = A0G(r3, frameCount, r5);
        short[] r4 = this.A0B;
        int r6 = this.A0G * r7;
        short[] r8 = this.A0C;
        int r9 = this.A06;
        int frameCount2 = this.A0G;
        int r10 = r9 * frameCount2;
        int frameCount3 = this.A0G;
        System.arraycopy(r4, r6, r8, r10, frameCount3 * r5);
        this.A05 = r7;
        int frameCount4 = this.A06;
        this.A06 = frameCount4 + r5;
    }

    private void A0A(int r6) {
        if (r6 != 0) goto L4;
        return;
    L4:
        System.arraycopy(this.A0C, this.A0G * r6, this.A0C, 0, (this.A06 - r6) * this.A0G);
        this.A06 -= r6;
    }

    private void A0B(int r7) {
        int r5 = this.A00 - r7;
        System.arraycopy(this.A0A, this.A0G * r7, this.A0A, 0, this.A0G * r5);
        this.A00 = r5;
    }

    public static void A0C(int r10, int r11, short[] r12, int r13, short[] r14, int r15, short[] r16, int r17) {
        int d3 = 0;
    L3:
        if (d3 >= r11) goto L12;
        int r9 = (r13 * r11) + d3;
        int r8 = (r17 * r11) + d3;
        int r7 = (r15 * r11) + d3;
        int u2 = 0;
    L5:
        if (u2 >= r10) goto L9;
        short r4 = r14[r7];
        int r6 = r10 - u2;
        String[] r5 = A0M;
        String r3 = r5[5];
        String r18 = r5[6];
        int o3 = r3.charAt(13);
        int i3 = r18.charAt(13);
        if (o3 == i3) goto L11;
        String[] r19 = A0M;
        r19[1] = "mlyh9fclpAA3xQGQNQNugm7A1eorXIoU";
        r19[4] = "UIasnW6PCxNtbKnkiDP3Xk5iIAJr60Sz";
        int t2 = r4 * r6;
        int i4 = r16[r8] * u2;
        r12[r9] = (short) ((t2 + i4) / r10);
        r9 = r9 + r11;
        r7 = r7 + r11;
        r8 = r8 + r11;
        u2 = u2 + 1;
        goto L5
    L11:
        throw new RuntimeException();
    L9:
        d3 = d3 + 1;
        goto L3
    }

    private void A0D(short[] r5, int r6, int r7) {
        this.A0B = A0G(this.A0B, this.A05, r7);
        System.arraycopy(r5, this.A0G * r6, this.A0B, this.A05 * this.A0G, this.A0G * r7);
        this.A05 += r7;
    }

    private void A0E(short[] r7, int r8, int r9) {
        int r5 = this.A0J / r9;
        int j3 = this.A0G * r9;
        int frameCount = this.A0G;
        int r10 = r8 * frameCount;
        int value = 0;
    L3:
        if (value >= r5) goto L8;
        int i3 = 0;
        int samplesPerValue = 0;
    L5:
        if (samplesPerValue >= j3) goto L7;
        int frameCount2 = value * j3;
        i3 = i3 + r7[(frameCount2 + r10) + samplesPerValue];
        samplesPerValue = samplesPerValue + 1;
        goto L5
    L7:
        this.A0L[value] = (short) (i3 / j3);
        value = value + 1;
        goto L3
    }

    private boolean A0F(int r6, int r7) {
        if (r6 != 0) goto L5;
    L6:
        return false;
    L5:
        if (this.A08 == 0) goto L6;
        int r3 = r6 * 3;
        if (A0M[2].length() != 22) goto L10;
        String[] r4 = A0M;
        r4[1] = "3IzBgwzZAspesLCV3jjb7Dosm9irr8sO";
        r4[4] = "b2WAxAr1tqExmwQ89kWoo3VIQSYrQQMT";
        if (r7 <= r3) goto L15;
        return false;
    L15:
        if ((r6 * 2) > (this.A07 * 3)) goto L17;
        return false;
    L17:
        return true;
    L10:
        throw new RuntimeException();
    }

    private short[] A0G(short[] r5, int r6, int r7) {
        int r3 = r5.length / this.A0G;
        if ((r6 + r7) > r3) goto L5;
        return r5;
    L5:
        int r4 = r3 * 3;
        String[] r8 = A0M;
        String r9 = r8[1];
        String r10 = r8[4];
        int r11 = r9.charAt(27);
        int currentCapacityFrames = r10.charAt(27);
        if (r11 != currentCapacityFrames) goto L8;
        A0M[2] = "8QrvwtFNh8hPD4XoRidnoD";
        int newCapacityFrames = (r4 / 2) + r7;
        int currentCapacityFrames2 = this.A0G;
        return Arrays.copyOf(r5, currentCapacityFrames2 * newCapacityFrames);
    L8:
        throw new RuntimeException();
    }

    public final int A0H() {
        return (this.A05 * this.A0G) * 2;
    }

    public final int A0I() {
        return (this.A00 * this.A0G) * 2;
    }

    public final void A0J() {
        this.A00 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0K() {
        int r5 = this.A00;
        float r3 = this.A0F / this.A0D;
        float r4 = this.A0E * this.A0D;
        int r6 = this.A05;
        float s3 = r5;
        int remainingFrameCount = this.A06;
        int r7 = r6 + ((int) ((((s3 / r3) + remainingFrameCount) / r4) + 0.5f));
        short[] r8 = this.A0A;
        int r9 = this.A00;
        int remainingFrameCount2 = this.A0J;
        this.A0A = A0G(r8, r9, (remainingFrameCount2 * 2) + r5);
        int expectedOutputFrames = 0;
    L3:
        int remainingFrameCount3 = this.A0J;
        int r10 = remainingFrameCount3 * 2;
        int remainingFrameCount4 = this.A0G;
        if (expectedOutputFrames >= (r10 * remainingFrameCount4)) goto L6;
        short[] r11 = this.A0A;
        int remainingFrameCount5 = this.A0G;
        r11[(remainingFrameCount5 * r5) + expectedOutputFrames] = 0;
        expectedOutputFrames = expectedOutputFrames + 1;
        goto L3
    L6:
        int r12 = this.A00;
        int remainingFrameCount6 = this.A0J;
        this.A00 = r12 + (remainingFrameCount6 * 2);
        A06();
        int remainingFrameCount7 = this.A05;
        if (remainingFrameCount7 <= r7) goto L9;
        this.A05 = r7;
    L9:
        this.A00 = 0;
        this.A09 = 0;
        this.A06 = 0;
    }

    public final void A0L(ShortBuffer r7) {
        int r3 = Math.min(r7.remaining() / this.A0G, this.A05);
        short[] r4 = this.A0B;
        int framesToRead = this.A0G;
        r7.put(r4, 0, framesToRead * r3);
        int framesToRead2 = this.A05;
        this.A05 = framesToRead2 - r3;
        short[] r5 = this.A0B;
        int r6 = this.A0G * r3;
        short[] r8 = this.A0B;
        int r9 = this.A05;
        int framesToRead3 = this.A0G;
        System.arraycopy(r5, r6, r8, 0, r9 * framesToRead3);
    }

    public final void A0M(ShortBuffer r6) {
        int r4 = r6.remaining() / this.A0G;
        int framesToWrite = this.A0G;
        int r3 = (framesToWrite * r4) * 2;
        short[] r5 = this.A0A;
        int framesToWrite2 = this.A00;
        this.A0A = A0G(r5, framesToWrite2, r4);
        short[] r7 = this.A0A;
        int bytesToWrite = this.A00;
        int framesToWrite3 = this.A0G;
        int bytesToWrite2 = bytesToWrite * framesToWrite3;
        int framesToWrite4 = r3 / 2;
        r6.get(r7, bytesToWrite2, framesToWrite4);
        int framesToWrite5 = this.A00;
        this.A00 = framesToWrite5 + r4;
        A06();
    }
}
