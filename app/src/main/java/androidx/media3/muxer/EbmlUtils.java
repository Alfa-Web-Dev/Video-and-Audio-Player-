package androidx.media3.muxer;

import androidx.annotation.IntRange;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class EbmlUtils {
    private EbmlUtils() {
    }

    public static int calculateMinimumVIntLength(long r4) {
        if (r4 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.d(r3);
        if (r4 > 126) goto L10;
        return 1;
    L10:
        if (r4 > 16382) goto L14;
        return 2;
    L14:
        if (r4 > 2097150) goto L18;
        return 3;
    L18:
        if (r4 > 268435454) goto L22;
        return 4;
    L22:
        if (r4 > 34359738366L) goto L26;
        return 5;
    L26:
        if (r4 > 4398046511102L) goto L30;
        return 6;
    L30:
        if (r4 > 562949953421310L) goto L34;
        return 7;
    L34:
        if (r4 > 72057594037927934L) goto L38;
        return 8;
    L38:
        throw new IllegalArgumentException("Value " + r4 + " is too large for a VINT.");
    L5:
        r3 = false;
        goto L6
    }

    public static ByteBuffer encodeVInt(long r3) {
        return encodeVIntWithWidth(r3, calculateMinimumVIntLength(r3));
    }

    public static ByteBuffer encodeVIntWithWidth(long r6, @IntRange(from = 1, to = 8) int r8) {
        int r3 = 0;
        boolean r4 = true;
        if (r8 < 1) goto L6;
        if (r8 > 8) goto L6;
    L7:
        Preconditions.d(r4);
        byte[] r5 = new byte[r8];
        long r7 = r6 | (1 << (r8 * 7));
    L8:
        if (r3 >= r8) goto L11;
        r5[r3] = (byte) (r7 >>> (((r8 - 1) - r3) * 8));
        r3 = r3 + 1;
        goto L8
    L11:
        return ByteBuffer.wrap(r5);
    L6:
        r4 = false;
        goto L7
    }
}
