package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.ExoPlayer;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class ZF {
    public static String[] A00;

    static {
        A00 = new String[]{"ON2lBVWcopFIWEcOBfBC2A6hv0OlZhxY", "HSg4qUVYk3", "BHn8bAeRQi86", "UZhFPzyR8JT8QtiHzFezyAzPaZKjH6V0", "zIM0", "vxkoFT8mRMlMU", "e0LTrN", "adxKEA"};
    }

    public static int A00(ByteBuffer r4) {
        byte r3 = 0;
        byte r5 = r4.get(0);
        if (r4.limit() <= 1) goto L5;
        r3 = r4.get(1);
    L5:
        long packetDurationUs = A03(r5, r3);
        return (int) ((48000 * packetDurationUs) / 1000000);
    }

    public static int A01(byte[] r3) {
        return r3[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public static int A02(byte[] r3) {
        return ((r3[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r3[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public static long A03(byte r5, byte r6) {
        int frames = r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int toc = frames & 3;
        switch(toc) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L19;
            default: goto L4;
        };
    L4:
        int frameDurationUs = r6 & 63;
    L5:
        int length = frames >> 3;
        int config = length & 3;
        if (length < 16) goto L13;
        int frames2 = 2500 << config;
    L8:
        long r4 = frameDurationUs;
        long r3 = frames2;
        String[] r7 = A00;
        String r8 = r7[1];
        String r9 = r7[3];
        int frames3 = r8.length();
        int toc2 = r9.length();
        if (frames3 == toc2) goto L22;
        String[] r10 = A00;
        r10[7] = "vooNty";
        r10[6] = "vt5dMN";
        return r4 * r3;
    L22:
        throw new RuntimeException();
    L13:
        if (length < 12) goto L16;
        int toc3 = config & 1;
        frames2 = 10000 << toc3;
        goto L8
    L16:
        if (config != 3) goto L18;
        frames2 = ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        goto L8
    L18:
        frames2 = 10000 << config;
        goto L8
    L19:
        frameDurationUs = 2;
        goto L5
    L20:
        frameDurationUs = 1;
        goto L5
    }

    public static long A04(long r4) {
        return (1000000000 * r4) / 48000;
    }

    public static long A05(byte[] r4) {
        byte r3 = 0;
        byte r5 = r4[0];
        if (r4.length <= 1) goto L6;
        r3 = r4[1];
    L6:
        return A03(r5, r3);
    }

    public static List<byte[]> A06(byte[] r6) {
        int preSkipSamples = A02(r6);
        long r4 = A04(preSkipSamples);
        long r3 = A04(3840);
        ArrayList r5 = new ArrayList(3);
        r5.add(r6);
        r5.add(A07(r4));
        r5.add(A07(r3));
        return r5;
    }

    public static byte[] A07(long r3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(r3).array();
    }
}
