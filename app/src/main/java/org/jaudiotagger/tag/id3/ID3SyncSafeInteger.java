package org.jaudiotagger.tag.id3;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ID3SyncSafeInteger {
    public static final int INTEGRAL_SIZE = 4;
    public static final int MAX_SAFE_SIZE = 127;

    public ID3SyncSafeInteger() {
    }

    public static int bufferToValue(byte[] r3) {
        return ((((r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 21) + ((r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 14)) + ((r3[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 7)) + (r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    protected static boolean isBufferEmpty(byte[] r4) {
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (r4[r5] != 0) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    protected static boolean isBufferNotSyncSafe(ByteBuffer r4) {
        int r3 = r4.position();
        int r5 = 0;
    L4:
        if (r5 >= 4) goto L10;
        if ((r4.get(r3 + r5) & 128) > 0) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    protected static byte[] valueToBuffer(int r5) {
        return new byte[]{(byte) ((266338304 & r5) >> 21), (byte) ((2080768 & r5) >> 14), (byte) ((r5 & 16256) >> 7), (byte) (r5 & 127)};
    }

    public static int bufferToValue(ByteBuffer r3) {
        byte[] r4 = new byte[4];
        r3.get(r4, 0, 4);
        return bufferToValue(r4);
    }
}
