package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TsUtil {
    private TsUtil() {
    }

    public static int findSyncBytePosition(byte[] r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L6;
        if (r3[r4] == 71) goto L6;
        r4 = r4 + 1;
    L6:
        return r4;
    }

    public static boolean isStartOfTsPacket(byte[] r5, int r6, int r7, int r8) {
        int r3 = -4;
        int r4 = 0;
    L4:
        if (r3 > 4) goto L16;
        int r9 = (r3 * TsExtractor.TS_PACKET_SIZE) + r8;
        if (r9 < r6) goto L14;
        if (r9 >= r7) goto L14;
        if (r5[r9] != 71) goto L14;
        r4 = r4 + 1;
        if (r4 != 5) goto L15;
        return true;
    L15:
        r3 = r3 + 1;
    L14:
        r4 = 0;
        goto L15
    L16:
        return false;
    }

    public static long readPcrFromPacket(ParsableByteArray r3, int r4, int r5) {
        r3.setPosition(r4);
        if (r3.bytesLeft() >= 5) goto L5;
        return -9223372036854775807L;
    L5:
        int r6 = r3.readInt();
        if ((8388608 & r6) == 0) goto L9;
        return -9223372036854775807L;
    L9:
        if (((2096896 & r6) >> 8) == r5) goto L12;
        return -9223372036854775807L;
    L12:
        if ((r6 & 32) != 0) goto L14;
    L21:
        return -9223372036854775807L;
    L14:
        if (r3.readUnsignedByte() < 7) goto L21;
        if (r3.bytesLeft() < 7) goto L21;
        if ((r3.readUnsignedByte() & 16) != 16) goto L21;
        byte[] r7 = new byte[6];
        r3.readBytes(r7, 0, 6);
        return readPcrValueFromPcrBytes(r7);
    }

    private static long readPcrValueFromPcrBytes(byte[] r8) {
        return (((((((long) r8[0]) & 255) << 25) | ((((long) r8[1]) & 255) << 17)) | ((((long) r8[2]) & 255) << 9)) | ((((long) r8[3]) & 255) << 1)) | ((255 & ((long) r8[4])) >> 7);
    }
}
