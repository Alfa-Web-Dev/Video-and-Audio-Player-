package androidx.media3.common.audio;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ChannelMixingMatrix {
    private final float[] coefficients;
    private final int inputChannelCount;
    private final boolean isDiagonal;
    private final boolean isIdentity;
    private final boolean isZero;
    private final int outputChannelCount;

    public ChannelMixingMatrix(int r10, int r11, float[] r12) {
        boolean r3 = false;
        if (r10 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.e(r4, "Input channel count must be positive.");
        if (r11 <= 0) goto L9;
        boolean r5 = true;
    L10:
        Preconditions.e(r5, "Output channel count must be positive.");
        if (r12.length != (r10 * r11)) goto L13;
        boolean r6 = true;
    L14:
        Preconditions.e(r6, "Coefficient array length is invalid.");
        this.inputChannelCount = r10;
        this.outputChannelCount = r11;
        this.coefficients = checkCoefficientsValid(r12);
        int r13 = 0;
        boolean r7 = true;
        boolean r8 = true;
        boolean r9 = true;
    L15:
        if (r13 >= r10) goto L33;
        int r14 = 0;
    L17:
        if (r14 >= r11) goto L32;
        float r15 = getMixingCoefficient(r13, r14);
        if (r13 != r14) goto L21;
        boolean r16 = true;
    L23:
        if (r15 == 1.0f) goto L27;
        if (r16 == false) goto L27;
        r9 = false;
    L27:
        if (r15 == 0.0f) goto L31;
        r7 = false;
        if (r16 == true) goto L31;
        r8 = false;
    L31:
        r14 = r14 + 1;
        goto L17
    L21:
        r16 = false;
        goto L23
    L32:
        r13 = r13 + 1;
        goto L15
    L33:
        this.isZero = r7;
        if (isSquare() == false) goto L37;
        if (r8 == false) goto L37;
        boolean r17 = true;
    L38:
        this.isDiagonal = r17;
        if (r17 == false) goto L42;
        if (r9 == false) goto L42;
        r3 = true;
    L42:
        this.isIdentity = r3;
        return;
    L37:
        r17 = false;
        goto L38
    L13:
        r6 = false;
        goto L14
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    @CanIgnoreReturnValue
    private static float[] checkCoefficientsValid(float[] r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L10;
        if (r3[r4] < 0.0f) goto L9;
        r4 = r4 + 1;
        goto L4
    L9:
        throw new IllegalArgumentException("Coefficient at index " + r4 + " is negative.");
    L10:
        return r3;
    }

    @Deprecated
    public static ChannelMixingMatrix create(@IntRange(from = 1, to = 2) int r3, @IntRange(from = 1, to = 2) int r4) {
        return createForConstantGain(r3, r4);
    }

    private static float[] createConstantGainMixingCoefficients(int r3, int r4) {
        if (r3 != r4) goto L6;
        return initializeIdentityMatrix(r4);
    L6:
        if (r3 != 1) goto L10;
        if (r4 != 2) goto L10;
        return new float[]{1.0f, 1.0f};
    L10:
        if (r3 != 2) goto L15;
        if (r4 != 1) goto L15;
        return new float[]{0.5f, 0.5f};
    L15:
        throw new UnsupportedOperationException("Default channel mixing coefficients for " + r3 + "->" + r4 + " are not yet implemented.");
    }

    private static float[] createConstantPowerMixingCoefficients(int r3, int r4) {
        if (r4 != 1) goto L7;
        return getConstantPowerCoefficientsToMono(r3);
    L7:
        if (r4 == 2) goto L9;
        if (r3 != r4) goto L14;
        return initializeIdentityMatrix(r4);
    L14:
        throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + r3 + "->" + r4 + " are not implemented.");
    L9:
        return getConstantPowerCoefficientsToStereo(r3);
    }

    public static ChannelMixingMatrix createForConstantGain(@IntRange(from = 1, to = 2) int r3, @IntRange(from = 1, to = 2) int r4) {
        return new ChannelMixingMatrix(r3, r4, createConstantGainMixingCoefficients(r3, r4));
    }

    public static ChannelMixingMatrix createForConstantPower(@IntRange(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int r3, @IntRange(from = 1, to = 2) int r4) {
        return new ChannelMixingMatrix(r3, r4, createConstantPowerMixingCoefficients(r3, r4));
    }

    private static float[] getConstantPowerCoefficientsToMono(int r3) {
        switch(r3) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + r3 + "->1 are not implemented.");
    L6:
        return new float[]{0.7071f, 0.7071f, 1.0f, 0.7071f, 0.5f, 0.5f};
    L8:
        return new float[]{0.7071f, 0.7071f, 1.0f, 0.5f, 0.5f};
    L10:
        return new float[]{0.7071f, 0.7071f, 0.5f, 0.5f};
    L12:
        return new float[]{0.7071f, 0.7071f, 1.0f};
    L14:
        return new float[]{0.7071f, 0.7071f};
    L16:
        return new float[]{1.0f};
    }

    private static float[] getConstantPowerCoefficientsToStereo(int r3) {
        switch(r3) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + r3 + "->2 are not implemented.");
    L6:
        return new float[]{1.0f, 0.0f, 0.7071f, 0.5f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.5f, 0.0f, 0.7071f};
    L8:
        return new float[]{1.0f, 0.0f, 0.7071f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.0f, 0.7071f};
    L10:
        return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.0f, 0.7071f};
    L12:
        return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 1.0f, 0.7071f};
    L14:
        return new float[]{1.0f, 0.0f, 0.0f, 1.0f};
    L16:
        return new float[]{0.7071f, 0.7071f};
    }

    private static float[] initializeIdentityMatrix(int r4) {
        float[] r3 = new float[r4 * r4];
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3[(r4 * r5) + r5] = 1.0f;
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }

    public int getInputChannelCount() {
        return this.inputChannelCount;
    }

    public float getMixingCoefficient(int r3, int r4) {
        return this.coefficients[(r3 * this.outputChannelCount) + r4];
    }

    public int getOutputChannelCount() {
        return this.outputChannelCount;
    }

    public boolean isDiagonal() {
        return this.isDiagonal;
    }

    public boolean isIdentity() {
        return this.isIdentity;
    }

    public boolean isSquare() {
        if (this.inputChannelCount != this.outputChannelCount) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isZero() {
        return this.isZero;
    }

    public ChannelMixingMatrix scaleBy(float r5) {
        float[] r3 = new float[this.coefficients.length];
        int r4 = 0;
    L3:
        float[] r6 = this.coefficients;
        if (r4 >= r6.length) goto L7;
        r3[r4] = r6[r4] * r5;
        r4 = r4 + 1;
        goto L3
    L7:
        return new ChannelMixingMatrix(this.inputChannelCount, this.outputChannelCount, r3);
    }
}
