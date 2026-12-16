package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.ObuParser;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
final class Av1ConfigUtil {
    private static final int MAX_AV1_CONFIG_RECORD_SIZE_BYTES = 4;
    private static final int MAX_HEADER_AND_LENGTH_SIZE_BYTES = 9;
    private static final int MAX_LEB128_SIZE_BYTES = 8;
    private static final int OBU_HAS_SIZE_FIELD_BYTES = 2;

    private Av1ConfigUtil() {
    }

    public static byte[] createAv1CodecConfigurationRecord(ByteBuffer r6) {
        ArrayList r3 = new ArrayList();
        Iterator<ObuParser.Obu> r7 = ObuParser.split(r6).iterator();
        ByteBuffer r4 = null;
        ByteBuffer r5 = null;
    L4:
        if (r7.hasNext() == false) goto L12;
        ObuParser.Obu r8 = r7.next();
        int r9 = r8.type;
        if (r9 == 5) goto L7;
        if (r9 != 1) goto L4;
        if (r4 != null) goto L4;
        r4 = getConfigObuWithHeaderAndLength(r8);
        r5 = parseConfigFromSeqHeader(r8);
        goto L4
    L7:
        r3.add(getConfigObuWithHeaderAndLength(r8));
        goto L4
    L12:
        Preconditions.u(r4, "No sequence header available.");
        ByteBuffer r10 = BoxUtils.concatenateBuffers((ByteBuffer[]) r3.toArray(new ByteBuffer[0]));
        if (r10 == null) goto L16;
        r4 = BoxUtils.concatenateBuffers(new ByteBuffer[]{r4, r10});
    L16:
        return BoxUtils.concatenateBuffers(new ByteBuffer[]{(ByteBuffer) Preconditions.u(r5, "csdHeader is null."), r4}).array();
    }

    private static ByteBuffer getConfigObuWithHeaderAndLength(ObuParser.Obu r3) {
        ByteBuffer r4 = ByteBuffer.allocate(r3.payload.remaining() + 9);
        r4.put(obuHeader(r3.type));
        r4.put(lebEncode(r3.payload.remaining()));
        r4.put(r3.payload.duplicate());
        r4.flip();
        return r4;
    }

    private static ByteBuffer lebEncode(int r5) {
        int r3 = 0;
        boolean r4 = true;
        if (r5 <= 0) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.d(r6);
        int r7 = lebSizeInBytes(r5);
        ByteBuffer r8 = ByteBuffer.allocate(r7);
        if (r7 < 8) goto L10;
        r4 = false;
    L10:
        Preconditions.z(r4);
    L11:
        if (r3 >= r7) goto L16;
        int r9 = (byte) (r5 & 127);
        r5 = r5 >> 7;
        if (r5 == 0) goto L15;
        r9 = r9 | 128;
    L15:
        r8.put((byte) r9);
        r3 = r3 + 1;
        goto L11
    L16:
        r8.flip();
        return r8;
    L5:
        r6 = false;
        goto L6
    }

    private static int lebSizeInBytes(int r3) {
        int r4 = 0;
    L3:
        r4 = r4 + 1;
        r3 = r3 >> 7;
        if (r3 != 0) goto L3;
        return r4;
    }

    private static byte obuHeader(int r3) {
        return (byte) ((r3 << 3) | 2);
    }

    private static ByteBuffer parseConfigFromSeqHeader(ObuParser.Obu r6) {
        int r3 = 4;
        ByteBuffer r4 = ByteBuffer.allocate(4);
        r4.put((byte) -127);
        ObuParser.SequenceHeader r7 = ObuParser.SequenceHeader.parse(r6);
        Preconditions.u(r7, "No sequence header available.");
        r4.put((byte) ((r7.seqProfile << 5) | r7.seqLevelIdx0));
        int r5 = 0;
        if (r7.seqTier0 <= 0) goto L5;
        int r8 = 128;
    L7:
        if (r7.highBitdepth == false) goto L9;
        int r9 = 64;
    L10:
        int r10 = r8 | r9;
        if (r7.twelveBit == false) goto L13;
        int r11 = 32;
    L14:
        int r12 = r10 | r11;
        int r13 = 16;
        if (r7.monochrome == false) goto L17;
        int r14 = 16;
    L18:
        int r15 = r12 | r14;
        if (r7.subsamplingX == false) goto L21;
        int r16 = 8;
    L22:
        int r17 = r15 | r16;
        if (r7.subsamplingY == true) goto L26;
        r3 = 0;
    L26:
        r4.put((byte) ((r3 | r17) | r7.chromaSamplePosition));
        boolean r18 = r7.initialDisplayDelayPresentFlag;
        if (r18 == true) goto L30;
        r13 = 0;
    L30:
        if (r18 == false) goto L32;
        r5 = r7.initialDisplayDelayMinus1 & 15;
    L32:
        r4.put((byte) (r13 | r5));
        r4.flip();
        return r4;
    L21:
        r16 = 0;
        goto L22
    L17:
        r14 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r8 = 0;
        goto L7
    }
}
