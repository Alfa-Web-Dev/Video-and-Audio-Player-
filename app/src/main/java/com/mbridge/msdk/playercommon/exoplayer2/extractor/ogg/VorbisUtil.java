package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class VorbisUtil {
    private static final String TAG = "VorbisUtil";

    public static final class CodeBook {
        public final int dimensions;
        public final int entries;
        public final boolean isOrdered;
        public final long[] lengthMap;
        public final int lookupType;

        public CodeBook(int r3, int r4, long[] r5, int r6, boolean r7) {
            this.dimensions = r3;
            this.entries = r4;
            this.lengthMap = r5;
            this.lookupType = r6;
            this.isOrdered = r7;
        }
    }

    public static final class CommentHeader {
        public final String[] comments;
        public final int length;
        public final String vendor;

        public CommentHeader(String r3, String[] r4, int r5) {
            this.vendor = r3;
            this.comments = r4;
            this.length = r5;
        }
    }

    public static final class Mode {
        public final boolean blockFlag;
        public final int mapping;
        public final int transformType;
        public final int windowType;

        public Mode(boolean r3, int r4, int r5, int r6) {
            this.blockFlag = r3;
            this.windowType = r4;
            this.transformType = r5;
            this.mapping = r6;
        }
    }

    public static final class VorbisIdHeader {
        public final int bitrateMax;
        public final int bitrateMin;
        public final int bitrateNominal;
        public final int blockSize0;
        public final int blockSize1;
        public final int channels;
        public final byte[] data;
        public final boolean framingFlag;
        public final long sampleRate;
        public final long version;

        public VorbisIdHeader(long r3, int r4, long r5, int r6, int r7, int r8, int r9, int r10, boolean r11, byte[] r12) {
            this.version = r3;
            this.channels = r4;
            this.sampleRate = r5;
            this.bitrateMax = r6;
            this.bitrateNominal = r7;
            this.bitrateMin = r8;
            this.blockSize0 = r9;
            this.blockSize1 = r10;
            this.framingFlag = r11;
            this.data = r12;
        }

        public int getApproximateBitrate() {
            int r3 = this.bitrateNominal;
            if (r3 == 0) goto L5;
            return r3;
        L5:
            return (this.bitrateMin + this.bitrateMax) / 2;
        }
    }

    private VorbisUtil() {
    }

    public static int iLog(int r3) {
        int r4 = 0;
    L3:
        if (r3 <= 0) goto L5;
        r4 = r4 + 1;
        r3 = r3 >>> 1;
        goto L3
    L5:
        return r4;
    }

    private static long mapType1QuantValues(long r3, long r4) {
        return (long) Math.floor(Math.pow(r3, 1.0d / r4));
    }

    private static CodeBook readBook(VorbisBitArray r14) throws ParserException {
        if (r14.readBits(24) != 5653314) goto L37;
        int r3 = r14.readBits(16);
        int r4 = r14.readBits(24);
        long[] r5 = new long[r4];
        boolean r7 = r14.readBit();
        long r6 = 0;
        int r8 = 0;
        if (r7 == true) goto L15;
        boolean r9 = r14.readBit();
    L7:
        if (r8 >= r4) goto L22;
        if (r9 == true) goto L10;
        r5[r8] = r14.readBits(5) + 1;
    L14:
        r8 = r8 + 1;
        goto L7
    L10:
        if (r14.readBit() == false) goto L12;
        r5[r8] = r14.readBits(5) + 1;
        goto L14
    L12:
        r5[r8] = 0;
    L22:
        int r10 = r14.readBits(4);
        if (r10 > 2) goto L35;
        if (r10 == 1) goto L26;
        if (r10 == 2) goto L26;
    L33:
        return new CodeBook(r3, r4, r5, r10, r7);
    L26:
        r14.skipBits(32);
        r14.skipBits(32);
        int r11 = r14.readBits(4) + 1;
        r14.skipBits(1);
        if (r10 != 1) goto L30;
        if (r3 == 0) goto L31;
        r6 = mapType1QuantValues(r4, r3);
    L31:
        r14.skipBits((int) (r6 * ((long) r11)));
        goto L33
    L30:
        r6 = ((long) r4) * ((long) r3);
        goto L31
    L35:
        throw new ParserException("lookup type greater than 2 not decodable: " + r10);
    L15:
        int r12 = r14.readBits(5) + 1;
        int r13 = 0;
    L16:
        if (r13 >= r4) goto L22;
        int r15 = r14.readBits(iLog(r4 - r13));
        int r16 = 0;
    L18:
        if (r16 >= r15) goto L21;
        if (r13 >= r4) goto L21;
        r5[r13] = r12;
        r13 = r13 + 1;
        r16 = r16 + 1;
    L21:
        r12 = r12 + 1;
        goto L16
    L37:
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + r14.getPosition());
    }

    private static void readFloors(VorbisBitArray r15) throws ParserException {
        int r3 = r15.readBits(6) + 1;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L36;
        int r6 = r15.readBits(16);
        if (r6 == 0) goto L32;
        if (r6 != 1) goto L31;
        int r5 = r15.readBits(5);
        int[] r7 = new int[r5];
        int r9 = -1;
        int r10 = 0;
    L8:
        if (r10 >= r5) goto L13;
        int r11 = r15.readBits(4);
        r7[r10] = r11;
        if (r11 <= r9) goto L12;
        r9 = r11;
    L12:
        r10 = r10 + 1;
        goto L8
    L13:
        int r12 = r9 + 1;
        int[] r13 = new int[r12];
        int r14 = 0;
    L15:
        if (r14 >= r12) goto L24;
        r13[r14] = r15.readBits(3) + 1;
        int r16 = r15.readBits(2);
        if (r16 <= 0) goto L19;
        r15.skipBits(8);
    L19:
        int r17 = 0;
    L21:
        if (r17 >= (1 << r16)) goto L23;
        r15.skipBits(8);
        r17 = r17 + 1;
        goto L21
    L23:
        r14 = r14 + 1;
        goto L15
    L24:
        r15.skipBits(2);
        int r8 = r15.readBits(4);
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
    L25:
        if (r18 >= r5) goto L35;
        r19 = r19 + r13[r7[r18]];
    L27:
        if (r110 >= r19) goto L29;
        r15.skipBits(r8);
        r110 = r110 + 1;
        goto L27
    L29:
        r18 = r18 + 1;
    L35:
        r4 = r4 + 1;
        goto L3
    L31:
        throw new ParserException("floor type greater than 1 not decodable: " + r6);
    L32:
        r15.skipBits(8);
        r15.skipBits(16);
        r15.skipBits(16);
        r15.skipBits(6);
        r15.skipBits(8);
        int r20 = r15.readBits(4) + 1;
        int r21 = 0;
    L33:
        if (r21 >= r20) goto L35;
        r15.skipBits(8);
        r21 = r21 + 1;
        goto L33
    }

    private static void readMappings(int r11, VorbisBitArray r12) throws ParserException {
        int r3 = r12.readBits(6) + 1;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L28;
        int r5 = r12.readBits(16);
        if (r5 == 0) goto L8;
        Log.e(TAG, "mapping type other than 0 not supported: " + r5);
    L25:
        r4 = r4 + 1;
        goto L3
    L8:
        if (r12.readBit() == false) goto L10;
        int r6 = r12.readBits(4) + 1;
    L12:
        if (r12.readBit() == false) goto L17;
        int r7 = r12.readBits(8) + 1;
        int r8 = 0;
    L14:
        if (r8 >= r7) goto L17;
        int r9 = r11 - 1;
        r12.skipBits(iLog(r9));
        r12.skipBits(iLog(r9));
        r8 = r8 + 1;
    L17:
        if (r12.readBits(2) != 0) goto L27;
        if (r6 <= 1) goto L22;
        int r10 = 0;
    L20:
        if (r10 >= r11) goto L22;
        r12.skipBits(4);
        r10 = r10 + 1;
    L22:
        int r13 = 0;
    L23:
        if (r13 >= r6) goto L25;
        r12.skipBits(8);
        r12.skipBits(8);
        r12.skipBits(8);
        r13 = r13 + 1;
        goto L23
    L27:
        throw new ParserException("to reserved bits must be zero after mapping coupling steps");
    L10:
        r6 = 1;
        goto L12
    }

    private static Mode[] readModes(VorbisBitArray r8) {
        int r3 = r8.readBits(6) + 1;
        Mode[] r4 = new Mode[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = new Mode(r8.readBit(), r8.readBits(16), r8.readBits(16), r8.readBits(8));
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    private static void readResidues(VorbisBitArray r12) throws ParserException {
        int r3 = r12.readBits(6) + 1;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L25;
        if (r12.readBits(16) > 2) goto L24;
        r12.skipBits(24);
        r12.skipBits(24);
        r12.skipBits(24);
        int r5 = r12.readBits(6) + 1;
        r12.skipBits(8);
        int[] r7 = new int[r5];
        int r8 = 0;
    L7:
        if (r8 >= r5) goto L13;
        int r9 = r12.readBits(3);
        if (r12.readBit() == false) goto L11;
        int r10 = r12.readBits(5);
    L12:
        r7[r8] = (r10 * 8) + r9;
        r8 = r8 + 1;
        goto L7
    L11:
        r10 = 0;
        goto L12
    L13:
        int r11 = 0;
    L14:
        if (r11 >= r5) goto L22;
        int r13 = 0;
    L16:
        if (r13 >= 8) goto L21;
        if ((r7[r11] & (1 << r13)) == 0) goto L20;
        r12.skipBits(8);
    L20:
        r13 = r13 + 1;
        goto L16
    L21:
        r11 = r11 + 1;
        goto L14
    L22:
        r4 = r4 + 1;
        goto L3
    L24:
        throw new ParserException("residueType greater than 2 is not decodable");
    }

    public static CommentHeader readVorbisCommentHeader(ParsableByteArray r8) throws ParserException {
        int r3 = 0;
        verifyVorbisHeaderCapturePattern(3, r8, false);
        String r4 = r8.readString((int) r8.readLittleEndianUnsignedInt());
        int r5 = r4.length();
        long r6 = r8.readLittleEndianUnsignedInt();
        String[] r7 = new String[(int) r6];
        int r9 = r5 + 15;
    L4:
        if (r3 >= r6) goto L7;
        String r10 = r8.readString((int) r8.readLittleEndianUnsignedInt());
        r7[r3] = r10;
        r9 = (r9 + 4) + r10.length();
        r3 = r3 + 1;
        goto L4
    L7:
        if ((r8.readUnsignedByte() & 1) == 0) goto L11;
        return new CommentHeader(r4, r7, r9 + 1);
    L11:
        throw new ParserException("framing bit expected to be set");
    }

    public static VorbisIdHeader readVorbisIdentificationHeader(ParsableByteArray r16) throws ParserException {
        verifyVorbisHeaderCapturePattern(1, r16, false);
        long r4 = r16.readLittleEndianUnsignedInt();
        int r6 = r16.readUnsignedByte();
        long r7 = r16.readLittleEndianUnsignedInt();
        int r9 = r16.readLittleEndianInt();
        int r10 = r16.readLittleEndianInt();
        int r11 = r16.readLittleEndianInt();
        int r3 = r16.readUnsignedByte();
        int r12 = (int) Math.pow(2.0d, r3 & 15);
        int r5 = (int) Math.pow(2.0d, (r3 & 240) >> 4);
        if ((r16.readUnsignedByte() & 1) <= 0) goto L5;
        boolean r14 = true;
    L7:
        return new VorbisIdHeader(r4, r6, r7, r9, r10, r11, r12, r5, r14, Arrays.copyOf(r16.data, r16.limit()));
    L5:
        r14 = false;
        goto L7
    }

    public static Mode[] readVorbisModes(ParsableByteArray r4, int r5) throws ParserException {
        int r3 = 0;
        verifyVorbisHeaderCapturePattern(5, r4, false);
        int r6 = r4.readUnsignedByte() + 1;
        VorbisBitArray r7 = new VorbisBitArray(r4.data);
        r7.skipBits(r4.getPosition() * 8);
        int r8 = 0;
    L3:
        if (r8 >= r6) goto L5;
        readBook(r7);
        r8 = r8 + 1;
        goto L3
    L5:
        int r9 = r7.readBits(6) + 1;
    L6:
        if (r3 >= r9) goto L12;
        if (r7.readBits(16) != 0) goto L11;
        r3 = r3 + 1;
        goto L6
    L11:
        throw new ParserException("placeholder of time domain transforms not zeroed out");
    L12:
        readFloors(r7);
        readResidues(r7);
        readMappings(r5, r7);
        Mode[] r10 = readModes(r7);
        if (r7.readBit() == false) goto L16;
        return r10;
    L16:
        throw new ParserException("framing bit after modes not set as expected");
    }

    public static boolean verifyVorbisHeaderCapturePattern(int r3, ParsableByteArray r4, boolean r5) throws ParserException {
        if (r4.bytesLeft() >= 7) goto L9;
        if (r5 == false) goto L7;
        return false;
    L7:
        throw new ParserException("too short header: " + r4.bytesLeft());
    L9:
        if (r4.readUnsignedByte() == r3) goto L15;
        if (r5 == false) goto L13;
        return false;
    L13:
        throw new ParserException("expected header type " + Integer.toHexString(r3));
    L15:
        if (r4.readUnsignedByte() == 118) goto L17;
    L29:
        if (r5 == false) goto L32;
        return false;
    L32:
        throw new ParserException("expected characters 'vorbis'");
    L17:
        if (r4.readUnsignedByte() != 111) goto L29;
        if (r4.readUnsignedByte() != 114) goto L29;
        if (r4.readUnsignedByte() != 98) goto L29;
        if (r4.readUnsignedByte() != 105) goto L29;
        if (r4.readUnsignedByte() != 115) goto L29;
        return true;
    }
}
