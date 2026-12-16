package androidx.media3.extractor;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CeaUtil {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";
    public static final int USER_DATA_IDENTIFIER_GA94 = 1195456820;
    public static final int USER_DATA_TYPE_CODE_MPEG_CC = 3;

    private CeaUtil() {
    }

    public static void consume(long r10, ParsableByteArray r12, TrackOutput[] r13) {
    L2:
        boolean r3 = true;
        if (r12.bytesLeft() <= 1) goto L38;
        int r4 = readNon255TerminatedValue(r12);
        int r5 = readNon255TerminatedValue(r12);
        int r6 = r12.getPosition() + r5;
        if (r5 != (-1)) goto L7;
    L36:
        Log.w(TAG, "Skipping remainder of malformed SEI NAL unit.");
        r6 = r12.limit();
    L37:
        r12.setPosition(r6);
        goto L2
    L7:
        if (r5 > r12.bytesLeft()) goto L36;
        if (r4 != 4) goto L37;
        if (r5 < 8) goto L37;
        int r7 = r12.readUnsignedByte();
        int r8 = r12.readUnsignedShort();
        if (r8 != 49) goto L16;
        int r9 = r12.readInt();
    L17:
        int r11 = r12.readUnsignedByte();
        if (r8 != 47) goto L21;
        r12.skipBytes(1);
    L21:
        if (r7 != 181) goto L27;
        if (r8 == 49) goto L25;
        if (r8 != 47) goto L27;
    L25:
        if (r11 != 3) goto L27;
        boolean r14 = true;
    L28:
        if (r8 == 49) goto L30;
    L34:
        if (r14 == false) goto L37;
        consumeCcData(r10, r12, r13);
        goto L37
    L30:
        if (r9 == 1195456820) goto L33;
        r3 = false;
    L33:
        r14 = r14 & r3;
    L27:
        r14 = false;
        goto L28
    L16:
        r9 = 0;
        goto L17
    }

    public static void consumeCcData(long r12, ParsableByteArray r14, TrackOutput[] r15) {
        int r3 = r14.readUnsignedByte();
        if ((r3 & 64) == 0) goto L11;
        r14.skipBytes(1);
        int r6 = (r3 & 31) * 3;
        int r4 = r14.getPosition();
        int r9 = r15.length;
        int r11 = 0;
    L5:
        if (r11 >= r9) goto L15;
        TrackOutput r5 = r15[r11];
        r14.setPosition(r4);
        r5.sampleData(r14, r6);
        if (r12 == (-9223372036854775807L)) goto L9;
        boolean r7 = true;
    L10:
        Preconditions.z(r7);
        r5.sampleMetadata(r12, 1, r6, 0, null);
        r11 = r11 + 1;
        goto L5
    L9:
        r7 = false;
        goto L10
    L15:
        return;
    }

    private static int readNon255TerminatedValue(ParsableByteArray r3) {
        int r4 = 0;
    L4:
        if (r3.bytesLeft() == 0) goto L5;
        int r5 = r3.readUnsignedByte();
        r4 = r4 + r5;
        if (r5 == 255) goto L4;
        return r4;
    L5:
        return -1;
    }
}
