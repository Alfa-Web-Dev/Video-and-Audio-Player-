package androidx.media3.extractor.flv;

import androidx.annotation.Nullable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DiscardingTrackOutput;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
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
    private static final String KEY_FILE_POSITIONS = "filepositions";
    private static final String KEY_KEY_FRAMES = "keyframes";
    private static final String KEY_TIMES = "times";
    private static final String NAME_METADATA = "onMetaData";
    private long durationUs;
    private long[] keyFrameTagPositions;
    private long[] keyFrameTimesUs;

    public ScriptTagPayloadReader() {
        super(new DiscardingTrackOutput());
        this.durationUs = -9223372036854775807L;
        this.keyFrameTimesUs = new long[0];
        this.keyFrameTagPositions = new long[0];
    }

    private static Boolean readAmfBoolean(ParsableByteArray r3) {
        boolean r4 = true;
        if (r3.readUnsignedByte() == 1) goto L7;
        r4 = false;
    L7:
        return Boolean.valueOf(r4);
    }

    @Nullable
    private static Object readAmfData(ParsableByteArray r3, int r4) {
        if (r4 == 0) goto L30;
        if (r4 == 1) goto L28;
        if (r4 == 2) goto L26;
        if (r4 == 3) goto L24;
        if (r4 == 8) goto L22;
        if (r4 == 10) goto L20;
        if (r4 == 11) goto L18;
        return null;
    L18:
        return readAmfDate(r3);
    L20:
        return readAmfStrictArray(r3);
    L22:
        return readAmfEcmaArray(r3);
    L24:
        return readAmfObject(r3);
    L26:
        return readAmfString(r3);
    L28:
        return readAmfBoolean(r3);
    L30:
        return readAmfDouble(r3);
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
        if (r6 >= r3) goto L8;
        String r7 = readAmfString(r5);
        Object r8 = readAmfData(r5, readAmfType(r5));
        if (r8 == null) goto L7;
        r4.put(r7, r8);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r4;
    }

    private static HashMap<String, Object> readAmfObject(ParsableByteArray r4) {
        HashMap<String, Object> r3 = new HashMap();
    L3:
        String r5 = readAmfString(r4);
        int r6 = readAmfType(r4);
        if (r6 == 9) goto L5;
        Object r7 = readAmfData(r4, r6);
        if (r7 == null) goto L3;
        r3.put(r5, r7);
        goto L3
    L5:
        return r3;
    }

    private static ArrayList<Object> readAmfStrictArray(ParsableByteArray r4) {
        int r3 = r4.readUnsignedIntToInt();
        ArrayList<Object> r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        Object r7 = readAmfData(r4, readAmfType(r4));
        if (r7 == null) goto L7;
        r5.add(r7);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r5;
    }

    private static String readAmfString(ParsableByteArray r3) {
        int r4 = r3.readUnsignedShort();
        int r5 = r3.getPosition();
        r3.skipBytes(r4);
        return new String(r3.getData(), r5, r4);
    }

    private static int readAmfType(ParsableByteArray r3) {
        return r3.readUnsignedByte();
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public long[] getKeyFrameTagPositions() {
        return this.keyFrameTagPositions;
    }

    public long[] getKeyFrameTimesUs() {
        return this.keyFrameTimesUs;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray r3) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean parsePayload(ParsableByteArray r10, long r11) {
        if (readAmfType(r10) == 2) goto L6;
        return false;
    L6:
        if (NAME_METADATA.equals(readAmfString(r10)) == true) goto L9;
        return false;
    L9:
        if (r10.bytesLeft() != 0) goto L12;
        return false;
    L12:
        if (readAmfType(r10) == 8) goto L14;
        return false;
    L14:
        HashMap<String, Object> r12 = readAmfEcmaArray(r10);
        Object r13 = r12.get("duration");
        if ((r13 instanceof Double) == false) goto L19;
        double r14 = ((Double) r13).doubleValue();
        if (r14 <= 0.0d) goto L19;
        this.durationUs = (long) (r14 * 1000000.0d);
    L19:
        Object r15 = r12.get(KEY_KEY_FRAMES);
        if ((r15 instanceof Map) == false) goto L33;
        Map r16 = (Map) r15;
        Object r17 = r16.get(KEY_FILE_POSITIONS);
        Object r18 = r16.get(KEY_TIMES);
        if ((r17 instanceof List) == false) goto L33;
        if ((r18 instanceof List) == false) goto L33;
        List r19 = (List) r17;
        List r110 = (List) r18;
        int r111 = r110.size();
        this.keyFrameTimesUs = new long[r111];
        this.keyFrameTagPositions = new long[r111];
        int r3 = 0;
    L26:
        if (r3 >= r111) goto L33;
        Object r4 = r19.get(r3);
        Object r5 = r110.get(r3);
        if ((r5 instanceof Double) == false) goto L32;
        if ((r4 instanceof Double) == false) goto L32;
        this.keyFrameTimesUs[r3] = (long) (((Double) r5).doubleValue() * 1000000.0d);
        this.keyFrameTagPositions[r3] = ((Double) r4).longValue();
        r3 = r3 + 1;
    L32:
        this.keyFrameTimesUs = new long[0];
        this.keyFrameTagPositions = new long[0];
    L33:
        return false;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
