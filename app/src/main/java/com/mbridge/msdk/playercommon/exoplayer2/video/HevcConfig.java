package com.mbridge.msdk.playercommon.exoplayer2.video;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class HevcConfig {
    public final List<byte[]> initializationData;
    public final int nalUnitLengthFieldLength;

    private HevcConfig(List<byte[]> r3, int r4) {
        this.initializationData = r3;
        this.nalUnitLengthFieldLength = r4;
    }

    public static HevcConfig parse(ParsableByteArray r13) throws ParserException {
        r13.skipBytes(21);     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r3 = r13.readUnsignedByte() & 3;     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r4 = r13.readUnsignedByte();     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r5 = r13.getPosition();     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r6 >= r4) goto L10;
        r13.skipBytes(1);     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r8 = r13.readUnsignedShort();     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L9;
        int r10 = r13.readUnsignedShort();     // Catch: ArrayIndexOutOfBoundsException -> L21
        r7 = r7 + (r10 + 4);     // Catch: ArrayIndexOutOfBoundsException -> L21
        r13.skipBytes(r10);     // Catch: ArrayIndexOutOfBoundsException -> L21
        r9 = r9 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L21
        goto L7
    L9:
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L21
        goto L5
    L10:
        r13.setPosition(r5);     // Catch: ArrayIndexOutOfBoundsException -> L21
        byte[] r11 = new byte[r7];     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r12 = 0;
        int r14 = 0;
    L11:
        if (r12 >= r4) goto L16;
        r13.skipBytes(1);     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r15 = r13.readUnsignedShort();     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r16 = 0;
    L13:
        if (r16 >= r15) goto L15;
        int r17 = r13.readUnsignedShort();     // Catch: ArrayIndexOutOfBoundsException -> L21
        byte[] r18 = NalUnitUtil.NAL_START_CODE;     // Catch: ArrayIndexOutOfBoundsException -> L21
        System.arraycopy(r18, 0, r11, r14, r18.length);     // Catch: ArrayIndexOutOfBoundsException -> L21
        int r19 = r14 + r18.length;     // Catch: ArrayIndexOutOfBoundsException -> L21
        System.arraycopy(r13.data, r13.getPosition(), r11, r19, r17);     // Catch: ArrayIndexOutOfBoundsException -> L21
        r14 = r19 + r17;     // Catch: ArrayIndexOutOfBoundsException -> L21
        r13.skipBytes(r17);     // Catch: ArrayIndexOutOfBoundsException -> L21
        r16 = r16 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L21
        goto L13
    L15:
        r12 = r12 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L21
        goto L11
    L16:
        if (r7 != 0) goto L18;
        List r110 = null;
    L19:
        return new HevcConfig(r110, r3 + 1);
    L18:
        r110 = Collections.singletonList(r11);     // Catch: ArrayIndexOutOfBoundsException -> L21
    L21:
        e = move-exception;
        throw new ParserException("Error parsing HEVC config", e);
    }
}
