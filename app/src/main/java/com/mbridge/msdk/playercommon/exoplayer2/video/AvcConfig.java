package com.mbridge.msdk.playercommon.exoplayer2.video;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class AvcConfig {
    public final int height;
    public final List<byte[]> initializationData;
    public final int nalUnitLengthFieldLength;
    public final float pixelWidthAspectRatio;
    public final int width;

    private AvcConfig(List<byte[]> r3, int r4, int r5, int r6, float r7) {
        this.initializationData = r3;
        this.nalUnitLengthFieldLength = r4;
        this.width = r5;
        this.height = r6;
        this.pixelWidthAspectRatio = r7;
    }

    private static byte[] buildNalUnitForChild(ParsableByteArray r3) {
        int r4 = r3.readUnsignedShort();
        int r5 = r3.getPosition();
        r3.skipBytes(r4);
        return CodecSpecificDataUtil.buildNalUnit(r3.data, r5, r4);
    }

    public static AvcConfig parse(ParsableByteArray r8) throws ParserException {
        r8.skipBytes(4);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r4 = (r8.readUnsignedByte() & 3) + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        if (r4 == 3) goto L18;
        ArrayList r3 = new ArrayList();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r5 = r8.readUnsignedByte() & 31;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        r3.add(buildNalUnitForChild(r8));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L6
    L8:
        int r7 = r8.readUnsignedByte();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r9 = 0;
    L9:
        if (r9 >= r7) goto L11;
        r3.add(buildNalUnitForChild(r8));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r9 = r9 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L9
    L11:
        if (r5 <= 0) goto L14;
        NalUnitUtil.SpsData r10 = NalUnitUtil.parseSpsNalUnit((byte[]) r3.get(0), r4, ((byte[]) r3.get(0)).length);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r11 = r10.width;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r12 = r10.height;     // Catch: ArrayIndexOutOfBoundsException -> L19
        float r13 = r10.pixelWidthAspectRatio;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r14 = r11;
        int r15 = r12;
    L16:
        return new AvcConfig(r3, r4, r14, r15, r13);
    L14:
        r13 = 1.0f;
        r14 = -1;
        r15 = -1;
        goto L16
    L18:
        throw new IllegalStateException();     // Catch: ArrayIndexOutOfBoundsException -> L19
    L19:
        e = move-exception;
        throw new ParserException("Error parsing AVC config", e);
    }
}
