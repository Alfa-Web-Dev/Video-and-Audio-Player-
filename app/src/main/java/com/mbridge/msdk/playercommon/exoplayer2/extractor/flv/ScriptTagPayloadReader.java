package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {
    private static final int AMF_TYPE_BOOLEAN = 1;
    private static final int AMF_TYPE_DATE = 11;
    private static final int AMF_TYPE_ECMA_ARRAY = 8;
    private static final int AMF_TYPE_END_MARKER = 9;
    private static final int AMF_TYPE_NUMBER = 0;
    private static final int AMF_TYPE_OBJECT = 3;
    private static final int AMF_TYPE_STRICT_ARRAY = 10;
    private static final int AMF_TYPE_STRING = 2;
    private static final String KEY_DURATION = "duration";
    private static final String NAME_METADATA = "onMetaData";
    private long durationUs;

    public ScriptTagPayloadReader() {
        super(null);
        this.durationUs = -9223372036854775807L;
    }

    private static Boolean readAmfBoolean(ParsableByteArray r3) {
        boolean r4 = true;
        if (r3.readUnsignedByte() == 1) goto L7;
        r4 = false;
    L7:
        return Boolean.valueOf(r4);
    }

    private static Object readAmfData(ParsableByteArray r3, int r4) {
        if (r4 == 8) goto L30;
        if (r4 == 10) goto L28;
        if (r4 == 11) goto L26;
        if (r4 == 0) goto L24;
        if (r4 == 1) goto L22;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        return null;
    L18:
        return readAmfObject(r3);
    L20:
        return readAmfString(r3);
    L22:
        return readAmfBoolean(r3);
    L24:
        return readAmfDouble(r3);
    L26:
        return readAmfDate(r3);
    L28:
        return readAmfStrictArray(r3);
    L30:
        return readAmfEcmaArray(r3);
    }

    private static Date readAmfDate(ParsableByteArray r3) {
        Date r4 = new Date((long) readAmfDouble(r3).doubleValue());
        r3.skipBytes(2);
        return r4;
    }

    private static Double readAmfDouble(ParsableByteArray r3) {
        return Double.valueOf(Double.longBitsToDouble(r3.readLong()));
    }

    private static HashMap<String, Object> readAmfEcmaArray(ParsableByteArray r5) {
        int r3 = r5.readUnsignedIntToInt();
        HashMap<String, Object> r4 = new HashMap(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.put(readAmfString(r5), readAmfData(r5, readAmfType(r5)));
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }

    private static HashMap<String, Object> readAmfObject(ParsableByteArray r4) {
        HashMap<String, Object> r3 = new HashMap();
    L3:
        String r5 = readAmfString(r4);
        int r6 = readAmfType(r4);
        if (r6 == 9) goto L5;
        r3.put(r5, readAmfData(r4, r6));
        goto L3
    L5:
        return r3;
    }

    private static ArrayList<Object> readAmfStrictArray(ParsableByteArray r4) {
        int r3 = r4.readUnsignedIntToInt();
        ArrayList<Object> r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5.add(readAmfData(r4, readAmfType(r4)));
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    private static String readAmfString(ParsableByteArray r3) {
        int r4 = r3.readUnsignedShort();
        int r5 = r3.getPosition();
        r3.skipBytes(r4);
        return new String(r3.data, r5, r4);
    }

    private static int readAmfType(ParsableByteArray r3) {
        return r3.readUnsignedByte();
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray r3) {
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray r3, long r4) throws ParserException {
        if (readAmfType(r3) != 2) goto L17;
        if (NAME_METADATA.equals(readAmfString(r3)) == true) goto L8;
        return;
    L8:
        if (readAmfType(r3) != 8) goto L21;
        HashMap<String, Object> r5 = readAmfEcmaArray(r3);
        if (r5.containsKey("duration") == false) goto L18;
        double r6 = ((Double) r5.get("duration")).doubleValue();
        if (r6 <= 0.0d) goto L19;
        this.durationUs = (long) (r6 * 1000000.0d);
        return;
    L19:
        return;
    L18:
        return;
    L21:
        return;
    L17:
        throw new ParserException();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
