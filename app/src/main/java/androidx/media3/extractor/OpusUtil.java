package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.ExoPlayer;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class OpusUtil {
    private static final int DEFAULT_SEEK_PRE_ROLL_SAMPLES = 3840;
    private static final int FULL_CODEC_INITIALIZATION_DATA_BUFFER_COUNT = 3;
    public static final int MAX_BYTES_PER_SECOND = 63750;
    public static final int SAMPLE_RATE = 48000;

    private OpusUtil() {
    }

    public static List<byte[]> buildInitializationData(byte[] r6) {
        long r3 = sampleCountToNanoseconds(getPreSkipSamples(r6));
        long r4 = sampleCountToNanoseconds(3840);
        ArrayList r5 = new ArrayList(3);
        r5.add(r6);
        r5.add(buildNativeOrderByteArray(r3));
        r5.add(buildNativeOrderByteArray(r4));
        return r5;
    }

    private static byte[] buildNativeOrderByteArray(long r3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(r3).array();
    }

    public static int getChannelCount(byte[] r3) {
        return r3[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private static long getPacketDurationUs(byte r5, byte r6) {
        int r3 = r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r5 & 3;
        if (r7 == 0) goto L8;
        int r4 = 2;
        if (r7 == 1) goto L9;
        if (r7 == 2) goto L9;
        r4 = r6 & 63;
    L9:
        int r8 = r3 >> 3;
        int r9 = r8 & 3;
        if (r8 < 16) goto L13;
        int r10 = 2500 << r9;
    L19:
        return ((long) r4) * ((long) r10);
    L13:
        if (r8 < 12) goto L15;
        r10 = 10000 << (r8 & 1);
        goto L19
    L15:
        if (r9 != 3) goto L17;
        r10 = ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        goto L19
    L17:
        r10 = 10000 << r9;
        goto L19
    L8:
        r4 = 1;
        goto L9
    }

    public static int getPreSkipSamples(byte[] r3) {
        int r4 = (r3[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (r3[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r4;
    }

    public static boolean needToDecodeOpusFrame(long r3, long r4) {
        if ((r3 - r4) > (sampleCountToNanoseconds(3840) / 1000)) goto L6;
        return true;
    L6:
        return false;
    }

    public static int parseOggPacketAudioSampleCount(ByteBuffer r4) {
        int r3 = parseOggPacketForPreAudioSampleByteCount(r4);
        int r5 = (r4.get(r3 + 26) + 27) + r3;
        byte r6 = r4.get(r5);
        if ((r4.limit() - r5) <= 1) goto L5;
        byte r7 = r4.get(r5 + 1);
    L7:
        return (int) ((getPacketDurationUs(r6, r7) * 48000) / 1000000);
    L5:
        r7 = 0;
        goto L7
    }

    public static int parseOggPacketForPreAudioSampleByteCount(ByteBuffer r6) {
        int r3 = 0;
        if ((r6.get(5) & 2) != 0) goto L5;
        return 0;
    L5:
        byte r4 = r6.get(26);
        int r5 = 28;
        int r7 = 0;
        int r8 = 28;
    L6:
        if (r7 >= r4) goto L8;
        r8 = r8 + r6.get(r7 + 27);
        r7 = r7 + 1;
        goto L6
    L8:
        byte r9 = r6.get(r8 + 26);
    L9:
        if (r3 >= r9) goto L12;
        r5 = r5 + r6.get((r8 + 27) + r3);
        r3 = r3 + 1;
        goto L9
    L12:
        return r8 + r5;
    }

    public static int parsePacketAudioSampleCount(ByteBuffer r4) {
        byte r3 = 0;
        byte r5 = r4.get(0);
        if (r4.limit() <= 1) goto L6;
        r3 = r4.get(1);
    L6:
        return (int) ((getPacketDurationUs(r5, r3) * 48000) / 1000000);
    }

    private static long sampleCountToNanoseconds(long r3) {
        return (r3 * 1000000000) / 48000;
    }

    public static long getPacketDurationUs(byte[] r4) {
        byte r3 = 0;
        byte r5 = r4[0];
        if (r4.length <= 1) goto L6;
        r3 = r4[1];
    L6:
        return getPacketDurationUs(r5, r3);
    }
}
