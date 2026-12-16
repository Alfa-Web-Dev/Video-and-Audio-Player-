package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.util.Log;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class NalUnitUtil {
    public static final float[] ASPECT_RATIO_IDC_VALUES = null;
    public static final int EXTENDED_SAR = 255;
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] NAL_START_CODE = null;
    private static final String TAG = "NalUnitUtil";
    private static int[] scratchEscapePositions;
    private static final Object scratchEscapePositionsLock = null;

    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int r3, int r4, boolean r5) {
            this.picParameterSetId = r3;
            this.seqParameterSetId = r4;
            this.bottomFieldPicOrderInFramePresentFlag = r5;
        }
    }

    public static final class SpsData {
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int r3, int r4, int r5, float r6, boolean r7, boolean r8, int r9, int r10, int r11, boolean r12) {
            this.seqParameterSetId = r3;
            this.width = r4;
            this.height = r5;
            this.pixelWidthAspectRatio = r6;
            this.separateColorPlaneFlag = r7;
            this.frameMbsOnlyFlag = r8;
            this.frameNumLength = r9;
            this.picOrderCountType = r10;
            this.picOrderCntLsbLength = r11;
            this.deltaPicOrderAlwaysZeroFlag = r12;
        }
    }

    static {
        NAL_START_CODE = new byte[]{0, 0, 0, 1};
        ASPECT_RATIO_IDC_VALUES = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        scratchEscapePositionsLock = new Object();
        scratchEscapePositions = new int[10];
    }

    private NalUnitUtil() {
    }

    public static void clearPrefixFlags(boolean[] r3) {
        r3[0] = false;
        r3[1] = false;
        r3[2] = false;
    }

    public static void discardToSps(ByteBuffer r9) {
        int r3 = r9.position();
        int r4 = 0;
        int r5 = 0;
    L3:
        int r6 = r4 + 1;
        if (r6 >= r3) goto L18;
        int r7 = r9.get(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r5 == 3) goto L8;
        if (r7 != 0) goto L15;
        r5 = r5 + 1;
    L15:
        if (r7 == 0) goto L17;
        r5 = 0;
    L17:
        r4 = r6;
        goto L3
    L8:
        if (r7 != 1) goto L15;
        if ((r9.get(r6) & 31) != 7) goto L15;
        ByteBuffer r8 = r9.duplicate();
        r8.position(r4 - 3);
        r8.limit(r3);
        r9.position(0);
        r9.put(r8);
        return;
    L18:
        r9.clear();
    }

    public static int findNalUnit(byte[] r8, int r9, int r10, boolean[] r11) {
        int r3 = r10 - r9;
        boolean r4 = false;
        if (r3 < 0) goto L5;
        boolean r5 = true;
    L6:
        Assertions.checkState(r5);
        if (r3 != 0) goto L10;
    L86:
        return r10;
    L10:
        if (r11 != null) goto L12;
    L31:
        int r6 = r10 - 1;
        int r12 = r9 + 2;
    L32:
        if (r12 >= r6) goto L46;
        byte r7 = r8[r12];
        if ((r7 & 254) != 0) goto L45;
        int r13 = r12 - 2;
        if (r8[r13] == 0) goto L39;
    L44:
        r12 = r12 - 2;
        goto L45
    L39:
        if (r8[r12 - 1] != 0) goto L44;
        if (r7 != 1) goto L44;
        if (r11 == null) goto L43;
        clearPrefixFlags(r11);
    L43:
        return r13;
    L45:
        r12 = r12 + 3;
        goto L32
    L46:
        if (r11 == null) goto L86;
        if (r3 > 2) goto L49;
        if (r3 != 2) goto L64;
        if (r11[2] == true) goto L59;
    L68:
        boolean r14 = false;
    L69:
        r11[0] = r14;
        if (r3 <= 1) goto L77;
        if (r8[r10 - 2] == 0) goto L74;
    L81:
        boolean r15 = false;
    L82:
        r11[1] = r15;
        if (r8[r6] != 0) goto L85;
        r4 = true;
    L85:
        r11[2] = r4;
        goto L86
    L74:
        if (r8[r6] != 0) goto L81;
    L80:
        r15 = true;
        goto L82
    L77:
        if (r11[2] == false) goto L81;
        if (r8[r6] != 0) goto L81;
    L59:
        if (r8[r10 - 2] != 0) goto L68;
        if (r8[r6] != 1) goto L68;
    L67:
        r14 = true;
        goto L69
    L64:
        if (r11[1] == false) goto L68;
        if (r8[r6] != 1) goto L68;
    L49:
        if (r8[r10 - 3] != 0) goto L68;
        if (r8[r10 - 2] != 0) goto L68;
        if (r8[r6] != 1) goto L68;
    L12:
        if (r11[0] == false) goto L15;
        clearPrefixFlags(r11);
        return r9 - 3;
    L15:
        if (r3 > 1) goto L17;
    L22:
        if (r3 <= 2) goto L31;
        if (r11[2] == false) goto L31;
        if (r8[r9] != 0) goto L31;
        if (r8[r9 + 1] != 1) goto L31;
        clearPrefixFlags(r11);
        return r9 - 1;
    L17:
        if (r11[1] == false) goto L22;
        if (r8[r9] != 1) goto L22;
        clearPrefixFlags(r11);
        return r9 - 2;
    L5:
        r5 = false;
        goto L6
    }

    private static int findNextUnescapeIndex(byte[] r3, int r4, int r5) {
    L3:
        if (r4 >= (r5 - 2)) goto L12;
        if (r3[r4] != 0) goto L11;
        if (r3[r4 + 1] != 0) goto L11;
        if (r3[r4 + 2] != 3) goto L11;
        return r4;
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        return r5;
    }

    public static int getH265NalUnitType(byte[] r3, int r4) {
        return (r3[r4 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] r3, int r4) {
        return r3[r4 + 3] & 31;
    }

    public static boolean isNalUnitSei(String r3, byte r4) {
        if ("video/avc".equals(r3) == false) goto L7;
        if ((r4 & 31) != 6) goto L7;
    L10:
        return true;
    L7:
        if ("video/hevc".equals(r3) == true) goto L9;
        return false;
    L9:
        if (((r4 & 126) >> 1) == 39) goto L10;
        return false;
    }

    public static PpsData parsePpsNalUnit(byte[] r3, int r4, int r5) {
        ParsableNalUnitBitArray r6 = new ParsableNalUnitBitArray(r3, r4, r5);
        r6.skipBits(8);
        int r7 = r6.readUnsignedExpGolombCodedInt();
        int r8 = r6.readUnsignedExpGolombCodedInt();
        r6.skipBit();
        return new PpsData(r7, r8, r6.readBit());
    }

    public static SpsData parseSpsNalUnit(byte[] r20, int r21, int r22) {
        ParsableNalUnitBitArray r3 = new ParsableNalUnitBitArray(r20, r21, r22);
        r3.skipBits(8);
        int r4 = r3.readBits(8);
        r3.skipBits(16);
        int r5 = r3.readUnsignedExpGolombCodedInt();
        int r7 = 1;
        if (r4 != 100) goto L5;
    L24:
        int r6 = r3.readUnsignedExpGolombCodedInt();
        if (r6 != 3) goto L27;
        boolean r8 = r3.readBit();
    L28:
        r3.readUnsignedExpGolombCodedInt();
        r3.readUnsignedExpGolombCodedInt();
        r3.skipBit();
        if (r3.readBit() == false) goto L43;
        if (r6 == 3) goto L32;
        int r9 = 8;
    L33:
        int r10 = 0;
    L34:
        if (r10 >= r9) goto L43;
        if (r3.readBit() == false) goto L42;
        if (r10 >= 6) goto L40;
        int r11 = 16;
    L41:
        skipScalingList(r3, r11);
        goto L42
    L40:
        r11 = 64;
    L42:
        r10 = r10 + 1;
        goto L34
    L32:
        r9 = 12;
    L43:
        boolean r12 = r8;
    L44:
        int r13 = r3.readUnsignedExpGolombCodedInt() + 4;
        int r14 = r3.readUnsignedExpGolombCodedInt();
        if (r14 != 0) goto L48;
        int r15 = r3.readUnsignedExpGolombCodedInt() + 4;
    L47:
        boolean r16 = false;
    L55:
        r3.readUnsignedExpGolombCodedInt();
        r3.skipBit();
        int r17 = r3.readUnsignedExpGolombCodedInt() + 1;
        int r18 = r3.readUnsignedExpGolombCodedInt() + 1;
        boolean r19 = r3.readBit();
        int r23 = 2 - (r19 ? 1 : 0);
        int r24 = r18 * r23;
        if (r19 == true) goto L58;
        r3.skipBit();
    L58:
        r3.skipBit();
        int r25 = r17 * 16;
        int r26 = r24 * 16;
        if (r3.readBit() == false) goto L71;
        int r110 = r3.readUnsignedExpGolombCodedInt();
        int r111 = r3.readUnsignedExpGolombCodedInt();
        int r112 = r3.readUnsignedExpGolombCodedInt();
        int r113 = r3.readUnsignedExpGolombCodedInt();
        if (r6 != 0) goto L64;
    L70:
        r25 = r25 - ((r110 + r111) * r7);
        r26 = r26 - ((r112 + r113) * r23);
        goto L71
    L64:
        if (r6 != 3) goto L66;
        int r27 = 1;
    L67:
        if (r6 != 1) goto L69;
        r7 = 2;
    L69:
        r23 = r23 * r7;
        r7 = r27;
        goto L70
    L66:
        r27 = 2;
    L71:
        int r28 = r25;
        int r29 = r26;
        if (r3.readBit() == true) goto L74;
    L86:
        float r30 = 1.0f;
    L88:
        return new SpsData(r5, r28, r29, r30, r12, r19, r13, r14, r15, r16);
    L74:
        if (r3.readBit() == false) goto L86;
        int r31 = r3.readBits(8);
        if (r31 != 255) goto L82;
        int r32 = r3.readBits(16);
        int r33 = r3.readBits(16);
        if (r32 == 0) goto L86;
        if (r33 == 0) goto L86;
        r30 = r32 / r33;
        goto L88
    L82:
        float[] r34 = ASPECT_RATIO_IDC_VALUES;
        if (r31 >= r34.length) goto L85;
        r30 = r34[r31];
        goto L88
    L85:
        Log.w(TAG, "Unexpected aspect_ratio_idc value: " + r31);
        goto L86
    L48:
        if (r14 != 1) goto L54;
        boolean r35 = r3.readBit();
        r3.readSignedExpGolombCodedInt();
        r3.readSignedExpGolombCodedInt();
        long r114 = r3.readUnsignedExpGolombCodedInt();
        r12 = r12;
        int r115 = 0;
    L51:
        if (r115 >= r114) goto L53;
        r3.readUnsignedExpGolombCodedInt();
        r115 = r115 + 1;
        goto L51
    L53:
        r16 = r35;
        r15 = 0;
        goto L55
    L54:
        r15 = 0;
        goto L47
    L27:
        r8 = false;
        goto L28
    L5:
        if (r4 == 110) goto L24;
        if (r4 == 122) goto L24;
        if (r4 == 244) goto L24;
        if (r4 == 44) goto L24;
        if (r4 == 83) goto L24;
        if (r4 == 86) goto L24;
        if (r4 == 118) goto L24;
        if (r4 == 128) goto L24;
        if (r4 == 138) goto L24;
        r6 = 1;
        r12 = false;
        goto L44
    }

    private static void skipScalingList(ParsableNalUnitBitArray r3, int r4) {
        int r5 = 8;
        int r6 = 0;
        int r7 = 8;
    L3:
        if (r6 >= r4) goto L10;
        if (r5 == 0) goto L6;
        r5 = ((r3.readSignedExpGolombCodedInt() + r7) + 256) % 256;
    L6:
        if (r5 == 0) goto L9;
        r7 = r5;
    L9:
        r6 = r6 + 1;
        goto L3
    }

    public static int unescapeStream(byte[] r8, int r9) {
        Object r3 = scratchEscapePositionsLock;
        monitor-enter(r3);
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r9) goto L14;
        r4 = findNextUnescapeIndex(r8, r4, r9);     // Catch: Throwable -> L11
        if (r4 >= r9) goto L5;
        int[] r6 = scratchEscapePositions;     // Catch: Throwable -> L11
        if (r6.length > r5) goto L13;
        scratchEscapePositions = Arrays.copyOf(r6, r6.length * 2);     // Catch: Throwable -> L11
    L13:
        scratchEscapePositions[r5] = r4;     // Catch: Throwable -> L11
        r4 = r4 + 3;     // Catch: Throwable -> L11
        r5 = r5 + 1;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        int r10 = r9 - r5;     // Catch: Throwable -> L11
        int r7 = 0;
        int r11 = 0;
        int r12 = 0;
    L15:
        if (r7 >= r5) goto L17;
        int r13 = scratchEscapePositions[r7] - r11;     // Catch: Throwable -> L11
        System.arraycopy(r8, r11, r8, r12, r13);     // Catch: Throwable -> L11
        int r14 = r12 + r13;     // Catch: Throwable -> L11
        int r15 = r14 + 1;     // Catch: Throwable -> L11
        r8[r14] = 0;     // Catch: Throwable -> L11
        r12 = r14 + 2;     // Catch: Throwable -> L11
        r8[r15] = 0;     // Catch: Throwable -> L11
        r11 = r11 + (r13 + 3);     // Catch: Throwable -> L11
        r7 = r7 + 1;     // Catch: Throwable -> L11
        goto L15
    L17:
        System.arraycopy(r8, r11, r8, r12, r10 - r12);     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r10;
    }
}
