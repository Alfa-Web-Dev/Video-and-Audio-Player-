package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AudioMixingUtil {
    private static final float FLOAT_PCM_MAX_VALUE = 1.0f;
    private static final float FLOAT_PCM_MIN_VALUE = -1.0f;

    private AudioMixingUtil() {
    }

    public static boolean canMix(AudioProcessor.AudioFormat r3) {
        if (r3.sampleRate != (-1)) goto L6;
        return false;
    L6:
        if (r3.channelCount != (-1)) goto L8;
        return false;
    L8:
        int r4 = r3.encoding;
        if (r4 != 2) goto L11;
        return true;
    L11:
        if (r4 == 4) goto L16;
        return false;
    L16:
        return true;
    }

    private static float floatSampleToInt16Pcm(float r3) {
        if (r3 >= 0.0f) goto L5;
        int r4 = 32768;
    L7:
        return Util.constrainValue(r3 * r4, -32768.0f, 32767.0f);
    L5:
        r4 = 32767;
        goto L7
    }

    private static float getPcmSample(ByteBuffer r3, boolean r4, boolean r5) {
        if (r5 == false) goto L8;
        if (r4 == false) goto L7;
        return r3.getShort();
    L7:
        return floatSampleToInt16Pcm(r3.getFloat());
    L8:
        if (r4 == false) goto L12;
        return int16SampleToFloatPcm(r3.getShort());
    L12:
        return r3.getFloat();
    }

    private static float int16SampleToFloatPcm(short r3) {
        float r4 = r3;
        if (r3 >= 0) goto L5;
        int r5 = 32768;
    L7:
        return r4 / r5;
    L5:
        r5 = 32767;
        goto L7
    }

    public static ByteBuffer mix(ByteBuffer r17, AudioProcessor.AudioFormat r18, ByteBuffer r19, AudioProcessor.AudioFormat r20, ChannelMixingMatrix r21, int r22, boolean r23, boolean r24) {
        boolean r3 = true;
        if (r18.encoding != 2) goto L6;
        boolean r5 = true;
    L8:
        if (r20.encoding == 2) goto L11;
        r3 = false;
    L11:
        int r4 = r21.getInputChannelCount();
        int r6 = r21.getOutputChannelCount();
        float[] r7 = new float[r4];
        float[] r8 = new float[r6];
        int r9 = 0;
    L12:
        if (r9 >= r22) goto L35;
        if (r23 == false) goto L18;
        int r10 = r19.position();
        int r11 = 0;
    L15:
        if (r11 >= r6) goto L17;
        r8[r11] = getPcmSample(r19, r3, r3);
        r11 = r11 + 1;
        goto L15
    L17:
        r19.position(r10);
    L18:
        int r12 = 0;
    L19:
        if (r12 >= r4) goto L21;
        r7[r12] = getPcmSample(r17, r5, r3);
        r12 = r12 + 1;
        goto L19
    L21:
        int r13 = 0;
    L22:
        if (r13 >= r6) goto L34;
        int r14 = 0;
    L24:
        if (r14 >= r4) goto L27;
        r8[r13] = r8[r13] + (r7[r14] * r21.getMixingCoefficient(r14, r13));
        r14 = r14 + 1;
        goto L24
    L27:
        if (r3 == false) goto L29;
        r19.putShort((short) Util.constrainValue(r8[r13], -32768.0f, 32767.0f));
    L33:
        r8[r13] = 0.0f;
        r13 = r13 + 1;
        goto L22
    L29:
        if (r24 == false) goto L31;
        float r15 = Util.constrainValue(r8[r13], FLOAT_PCM_MIN_VALUE, 1.0f);
    L32:
        r19.putFloat(r15);
        goto L33
    L31:
        r15 = r8[r13];
        goto L32
    L34:
        r9 = r9 + 1;
        goto L12
    L35:
        return r19;
    L6:
        r5 = false;
        goto L8
    }

    public static boolean canMix(AudioProcessor.AudioFormat r3, AudioProcessor.AudioFormat r4) {
        if (r3.sampleRate == r4.sampleRate) goto L6;
        return false;
    L6:
        if (canMix(r3) == true) goto L9;
        return false;
    L9:
        if (canMix(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
