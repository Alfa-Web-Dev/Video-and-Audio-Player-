package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class CeaUtil {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";
    private static final int USER_DATA_TYPE_CODE = 3;
    private static final int USER_ID_DTG1 = 0;
    private static final int USER_ID_GA94 = 0;

    static {
        USER_ID_GA94 = Util.getIntegerCodeForString("GA94");
        USER_ID_DTG1 = Util.getIntegerCodeForString("DTG1");
    }

    private CeaUtil() {
    }

    public static void consume(long r20, ParsableByteArray r22, TrackOutput[] r23) {
    L4:
        if (r22.bytesLeft() <= 1) goto L43;
        int r3 = readNon255TerminatedValue(r22);
        int r4 = readNon255TerminatedValue(r22);
        int r5 = r22.getPosition() + r4;
        if (r4 != (-1)) goto L8;
    L41:
        Log.w(TAG, "Skipping remainder of malformed SEI NAL unit.");
        r5 = r22.limit();
    L42:
        r22.setPosition(r5);
        goto L4
    L8:
        if (r4 > r22.bytesLeft()) goto L41;
        if (r3 != 4) goto L42;
        if (r4 < 8) goto L42;
        int r6 = r22.readUnsignedByte();
        int r7 = r22.readUnsignedShort();
        int r8 = 0;
        if (r7 != 49) goto L17;
        int r9 = r22.readInt();
    L18:
        int r10 = r22.readUnsignedByte();
        if (r7 != 47) goto L22;
        r22.skipBytes(1);
    L22:
        if (r6 != 181) goto L27;
        if (r7 == 49) goto L25;
        if (r7 != 47) goto L27;
    L25:
        if (r10 != 3) goto L27;
        boolean r11 = true;
    L28:
        if (r7 == 49) goto L30;
    L37:
        if (r11 == false) goto L42;
        int r12 = r22.readUnsignedByte() & 31;
        r22.skipBytes(1);
        int r13 = r12 * 3;
        int r14 = r22.getPosition();
        int r15 = r23.length;
    L39:
        if (r8 >= r15) goto L42;
        TrackOutput r16 = r23[r8];
        r22.setPosition(r14);
        r16.sampleData(r22, r13);
        r16.sampleMetadata(r20, 1, r13, 0, null);
        r8 = r8 + 1;
        goto L39
    L30:
        if (r9 != USER_ID_GA94) goto L32;
    L35:
        boolean r17 = true;
    L36:
        r11 = r11 & r17;
        goto L37
    L32:
        if (r9 == USER_ID_DTG1) goto L35;
        r17 = false;
    L27:
        r11 = false;
        goto L28
    L17:
        r9 = 0;
        goto L18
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
