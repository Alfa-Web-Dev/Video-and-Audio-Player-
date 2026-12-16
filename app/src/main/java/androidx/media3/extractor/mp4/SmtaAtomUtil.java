package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SmtaAtomUtil {
    private static final int CAMCORDER_FRC_SUPERSLOW_MOTION = 9;
    private static final int CAMCORDER_FRC_SUPERSLOW_MOTION_HEVC = 22;
    private static final int CAMCORDER_NORMAL = 0;
    private static final int CAMCORDER_QFRC_SUPERSLOW_MOTION = 23;
    private static final int CAMCORDER_SINGLE_SUPERSLOW_MOTION = 7;
    private static final int CAMCORDER_SLOW_MOTION_V2 = 12;
    private static final int CAMCORDER_SLOW_MOTION_V2_120 = 13;
    private static final int CAMCORDER_SLOW_MOTION_V2_HEVC = 21;
    private static final int NO_VALUE = -1;

    private SmtaAtomUtil() {
    }

    private static int getCaptureFrameRate(int r3, ParsableByteArray r4, int r5) {
        if (r3 != 12) goto L7;
        return 240;
    L7:
        if (r3 != 13) goto L11;
        return AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
    L11:
        if (r3 == 21) goto L14;
        return C.RATE_UNSET_INT;
    L14:
        if (r4.bytesLeft() >= 8) goto L16;
    L25:
        return C.RATE_UNSET_INT;
    L16:
        if ((r4.getPosition() + 8) > r5) goto L25;
        int r6 = r4.readInt();
        int r7 = r4.readInt();
        if (r6 < 12) goto L25;
        if (r7 != 1936877170) goto L25;
        return r4.readUnsignedFixedPoint1616();
    }

    @Nullable
    public static Metadata parseSmta(ParsableByteArray r8, int r9) {
        r8.skipBytes(12);
    L4:
        if (r8.getPosition() >= r9) goto L25;
        int r3 = r8.getPosition();
        int r4 = r8.readInt();
        if (r8.readInt() == 1935766900) goto L8;
        r8.setPosition(r3 + r4);
        goto L4
    L8:
        if (r4 >= 16) goto L10;
        return null;
    L10:
        r8.skipBytes(4);
        int r5 = -1;
        int r6 = 0;
        int r7 = 0;
    L12:
        if (r6 >= 2) goto L19;
        int r10 = r8.readUnsignedByte();
        int r11 = r8.readUnsignedByte();
        if (r10 != 0) goto L16;
        r5 = r11;
    L18:
        r6 = r6 + 1;
        goto L12
    L16:
        if (r10 != 1) goto L18;
        r7 = r11;
        goto L18
    L19:
        int r12 = getCaptureFrameRate(r5, r8, r9);
        if (r12 != (-2147483647)) goto L23;
        return null;
    L23:
        return new Metadata(new Metadata.Entry[]{new SmtaMetadataEntry(r12, r7)});
    L25:
        return null;
    }
}
