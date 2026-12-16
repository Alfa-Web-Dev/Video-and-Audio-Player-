package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ObuParser {
    public static final int OBU_FRAME = 6;
    public static final int OBU_FRAME_HEADER = 3;
    public static final int OBU_METADATA = 5;
    public static final int OBU_PADDING = 15;
    public static final int OBU_SEQUENCE_HEADER = 1;
    public static final int OBU_TEMPORAL_DELIMITER = 2;

    /* JADX INFO: renamed from: androidx.media3.container.ObuParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class FrameHeader {
        private static final int FRAME_TYPE_INTRA_ONLY_FRAME = 2;
        private static final int FRAME_TYPE_KEY_FRAME = 0;
        private static final int FRAME_TYPE_SWITCH_FRAME = 3;
        private static final int PROBE_BYTES = 4;
        private final boolean isDependedOn;

        private FrameHeader(SequenceHeader r8, Obu r9) throws NotYetImplementedException {
            int r3 = r9.type;
            boolean r4 = false;
            if (r3 == 6) goto L7;
            if (r3 == 3) goto L7;
            boolean r5 = false;
        L8:
            Preconditions.d(r5);
            byte[] r6 = new byte[Math.min(4, r9.payload.remaining())];
            r9.payload.asReadOnlyBuffer().get(r6);
            ParsableBitArray r10 = new ParsableBitArray(r6);
            ObuParser.access$200(r8.reducedStillPictureHeader);
            if (r10.readBit() == false) goto L12;
            this.isDependedOn = false;
            return;
        L12:
            int r7 = r10.readBits(2);
            boolean r11 = r10.readBit();
            ObuParser.access$200(r8.decoderModelInfoPresentFlag);
            if (r11 == true) goto L16;
            this.isDependedOn = true;
            return;
        L16:
            if (r7 == 3) goto L20;
            if (r7 == 0) goto L20;
            boolean r12 = r10.readBit();
        L21:
            r10.skipBit();
            ObuParser.access$200(!r8.seqForceScreenContentTools);
            if (r10.readBit() == false) goto L24;
            ObuParser.access$200(!r8.seqForceIntegerMv);
            r10.skipBit();
        L24:
            ObuParser.access$200(r8.frameIdNumbersPresentFlag);
            if (r7 == 3) goto L27;
            r10.skipBit();
        L27:
            r10.skipBits(r8.orderHintBits);
            if (r7 == 2) goto L32;
            if (r7 == 0) goto L32;
            if (r12 == true) goto L32;
            r10.skipBits(3);
        L32:
            if (r7 == 3) goto L36;
            if (r7 == 0) goto L36;
            int r13 = r10.readBits(8);
        L37:
            if (r13 == 0) goto L39;
            r4 = true;
        L39:
            this.isDependedOn = r4;
            return;
        L36:
            r13 = 255;
        L20:
            r12 = true;
        L7:
            r5 = true;
            goto L8
        }

        @Nullable
        public static FrameHeader parse(SequenceHeader r3, Obu r4) {
            return new FrameHeader(r3, r4);
        L4:
            return null;
        }

        public boolean isDependedOn() {
            return this.isDependedOn;
        }
    }

    private static class NotYetImplementedException extends Exception {
        private NotYetImplementedException() {
        }

        /* synthetic */ NotYetImplementedException(AnonymousClass1 r3) {
            this();
        }
    }

    public static final class Obu {
        public final ByteBuffer payload;
        public final int type;

        /* synthetic */ Obu(int r3, ByteBuffer r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private Obu(int r3, ByteBuffer r4) {
            this.type = r3;
            this.payload = r4;
        }
    }

    public static final class SequenceHeader {
        public final int chromaSamplePosition;
        public final byte colorPrimaries;
        public final boolean decoderModelInfoPresentFlag;
        public final boolean frameIdNumbersPresentFlag;
        public final boolean highBitdepth;
        public final int initialDisplayDelayMinus1;
        public final boolean initialDisplayDelayPresentFlag;
        public final byte matrixCoefficients;
        public final boolean monochrome;
        public final int orderHintBits;
        public final boolean reducedStillPictureHeader;
        public final boolean seqForceIntegerMv;
        public final boolean seqForceScreenContentTools;
        public final int seqLevelIdx0;
        public final int seqProfile;
        public final int seqTier0;
        public final boolean subsamplingX;
        public final boolean subsamplingY;
        public final byte transferCharacteristics;
        public final boolean twelveBit;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private SequenceHeader(Obu r13) throws NotYetImplementedException {
            if (r13.type != 1) goto L5;
            boolean r3 = true;
        L6:
            Preconditions.d(r3);
            byte[] r4 = new byte[r13.payload.remaining()];
            r13.payload.asReadOnlyBuffer().get(r4);
            ParsableBitArray r14 = new ParsableBitArray(r4);
            this.seqProfile = r14.readBits(3);
            r14.skipBit();
            boolean r5 = r14.readBit();
            this.reducedStillPictureHeader = r5;
            if (r5 == false) goto L10;
            int r6 = r14.readBits(5);
            this.decoderModelInfoPresentFlag = false;
            this.initialDisplayDelayPresentFlag = false;
            ?? r8 = 0;
            int r9 = 0;
        L37:
            int r7 = r14.readBits(4);
            int r10 = r14.readBits(4);
            r14.skipBits(r7 + 1);
            r14.skipBits(r10 + 1);
            if (this.reducedStillPictureHeader == true) goto L40;
            this.frameIdNumbersPresentFlag = r14.readBit();
        L42:
            if (this.frameIdNumbersPresentFlag == false) goto L44;
            r14.skipBits(4);
            r14.skipBits(3);
        L44:
            r14.skipBits(3);
            if (this.reducedStillPictureHeader == false) goto L47;
            this.seqForceIntegerMv = true;
            this.seqForceScreenContentTools = true;
            this.orderHintBits = 0;
        L64:
            this.seqLevelIdx0 = r6;
            this.seqTier0 = r8;
            this.initialDisplayDelayMinus1 = r9;
            r14.skipBits(3);
            boolean r11 = r14.readBit();
            this.highBitdepth = r11;
            if (this.seqProfile != 2) goto L68;
            if (r11 == false) goto L68;
            this.twelveBit = r14.readBit();
        L70:
            if (this.seqProfile == 1) goto L72;
            this.monochrome = r14.readBit();
        L74:
            if (r14.readBit() == false) goto L76;
            this.colorPrimaries = (byte) r14.readBits(8);
            this.transferCharacteristics = (byte) r14.readBits(8);
            this.matrixCoefficients = (byte) r14.readBits(8);
        L78:
            if (this.monochrome == false) goto L81;
            r14.skipBit();
            this.subsamplingX = false;
            this.subsamplingY = false;
            this.chromaSamplePosition = 0;
        L105:
            r14.skipBit();
            return;
        L81:
            if (this.colorPrimaries == 1) goto L83;
        L87:
            r14.skipBit();
            int r12 = this.seqProfile;
            if (r12 != 0) goto L90;
            this.subsamplingX = true;
            this.subsamplingY = true;
        L100:
            if (this.subsamplingX == true) goto L102;
        L104:
            this.chromaSamplePosition = 0;
            goto L105
        L102:
            if (this.subsamplingY == false) goto L104;
            this.chromaSamplePosition = r14.readBits(2);
            goto L105
        L90:
            if (r12 != 1) goto L93;
            this.subsamplingX = false;
            this.subsamplingY = false;
            goto L100
        L93:
            if (this.twelveBit == false) goto L98;
            boolean r15 = r14.readBit();
            this.subsamplingX = r15;
            if (r15 == false) goto L97;
            this.subsamplingY = r14.readBit();
            goto L100
        L97:
            this.subsamplingY = false;
            goto L100
        L98:
            this.subsamplingX = true;
            this.subsamplingY = false;
            goto L100
        L83:
            if (this.transferCharacteristics != 13) goto L87;
            if (this.matrixCoefficients != 0) goto L87;
            this.subsamplingX = false;
            this.subsamplingY = false;
            this.chromaSamplePosition = 0;
            goto L105
        L76:
            this.colorPrimaries = 0;
            this.transferCharacteristics = 0;
            this.matrixCoefficients = 0;
            goto L78
        L72:
            this.monochrome = false;
        L68:
            this.twelveBit = false;
            goto L70
        L47:
            r14.skipBits(4);
            boolean r16 = r14.readBit();
            if (r16 == false) goto L51;
            r14.skipBits(2);
        L51:
            if (r14.readBit() == false) goto L53;
            this.seqForceScreenContentTools = true;
        L55:
            if (this.seqForceScreenContentTools == true) goto L57;
            this.seqForceIntegerMv = true;
        L61:
            if (r16 == false) goto L63;
            this.orderHintBits = r14.readBits(3) + 1;
            goto L64
        L63:
            this.orderHintBits = 0;
            goto L64
        L57:
            if (r14.readBit() == false) goto L59;
            this.seqForceIntegerMv = true;
            goto L61
        L59:
            this.seqForceIntegerMv = r14.readBit();
            goto L61
        L53:
            this.seqForceScreenContentTools = r14.readBit();
            goto L55
        L40:
            this.frameIdNumbersPresentFlag = false;
            goto L42
        L10:
            if (r14.readBit() == false) goto L14;
            skipTimingInfo(r14);
            boolean r17 = r14.readBit();
            this.decoderModelInfoPresentFlag = r17;
            if (r17 == false) goto L15;
            r14.skipBits(47);
        L15:
            this.initialDisplayDelayPresentFlag = r14.readBit();
            int r18 = r14.readBits(5);
            int r19 = 0;
            int r20 = 0;
            boolean r21 = false;
            r9 = 0;
        L16:
            if (r20 > r18) goto L36;
            r14.skipBits(12);
            if (r20 != 0) goto L22;
            r19 = r14.readBits(5);
            boolean r22 = r21;
            if (r19 <= 7) goto L26;
            r22 = r14.readBit();
        L26:
            if (this.decoderModelInfoPresentFlag == false) goto L29;
            r14.skipBit();
        L29:
            if (this.initialDisplayDelayPresentFlag == false) goto L35;
            if (r14.readBit() == false) goto L35;
            if (r20 != 0) goto L34;
            r9 = r14.readBits(4);
            goto L35
        L34:
            r14.skipBits(4);
        L35:
            r20 = r20 + 1;
            r21 = r22;
            goto L16
        L22:
            r22 = r21;
            if (r14.readBits(5) <= 7) goto L26;
            r14.skipBit();
            r22 = r21;
            goto L26
        L36:
            r6 = r19;
            r8 = r21;
            goto L37
        L14:
            this.decoderModelInfoPresentFlag = false;
            goto L15
        L5:
            r3 = false;
            goto L6
        }

        @Nullable
        public static SequenceHeader parse(Obu r3) {
            return new SequenceHeader(r3);
        L4:
            return null;
        }

        private static void skipTimingInfo(ParsableBitArray r3) {
            r3.skipBits(64);
            if (r3.readBit() == false) goto L6;
            ObuParser.access$100(r3);
            return;
        }
    }

    private ObuParser() {
    }

    static /* synthetic */ void access$100(ParsableBitArray r3) {
        skipUvlc(r3);
    }

    static /* synthetic */ void access$200(boolean r3) throws NotYetImplementedException {
        throwWhenFeatureRequired(r3);
    }

    private static int leb128(ByteBuffer r5) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= 8) goto L9;
        byte r6 = r5.get();
        r4 = r4 | ((r6 & 127) << (r3 * 7));
        if ((r6 & 128) == 0) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return r4;
    }

    private static void skipUvlc(ParsableBitArray r3) {
        int r4 = 0;
    L4:
        if (r3.readBit() == true) goto L6;
        r4 = r4 + 1;
        goto L4
    L6:
        if (r4 >= 32) goto L11;
        r3.skipBits(r4);
        return;
    }

    public static List<Obu> split(ByteBuffer r6) {
        ByteBuffer r7 = r6.asReadOnlyBuffer();
        ArrayList r3 = new ArrayList();
    L4:
        if (r7.hasRemaining() == false) goto L16;
        byte r4 = r7.get();     // Catch: BufferUnderflowException -> L17
        int r5 = (r4 >> 3) & 15;     // Catch: BufferUnderflowException -> L17
        if (((r4 >> 2) & 1) == 0) goto L9;
        r7.get();     // Catch: BufferUnderflowException -> L17
    L9:
        if (((r4 >> 1) & 1) == 0) goto L11;
        int r8 = leb128(r7);     // Catch: BufferUnderflowException -> L17
    L13:
        if ((r7.position() + r8) > r7.limit()) goto L16;
        ByteBuffer r9 = r7.duplicate();
        r9.limit(r7.position() + r8);
        r3.add(new Obu(r5, r9, null));
        r7.position(r7.position() + r8);
        goto L4
    L11:
        r8 = r7.remaining();     // Catch: BufferUnderflowException -> L17
    L16:
        return r3;
    }

    private static void throwWhenFeatureRequired(boolean r3) throws NotYetImplementedException {
        if (r3 == true) goto L5;
        return;
    L5:
        throw new NotYetImplementedException(null);
    }
}
