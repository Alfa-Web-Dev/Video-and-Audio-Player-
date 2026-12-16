package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = null;
    private static final int SEARCH_LENGTH = 4096;

    static {
        COMPATIBLE_BRANDS = new int[]{Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    }

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int r6) {
        if ((r6 >>> 8) != Util.getIntegerCodeForString("3gp")) goto L5;
        return true;
    L5:
        int[] r3 = COMPATIBLE_BRANDS;
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L11;
        if (r3[r5] == r6) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput r3) throws IOException, InterruptedException {
        return sniffInternal(r3, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean sniffInternal(ExtractorInput r20, boolean r21) throws IOException, InterruptedException {
        long r3 = r20.getLength();
        long r4 = -1;
        if (r3 != (-1)) goto L5;
    L6:
        r3 = 4096;
    L7:
        int r5 = (int) r3;
        ParsableByteArray r6 = new ParsableByteArray(64);
        boolean r7 = false;
        int r8 = 0;
        Object[] r9 = false;
    L9:
        if (r8 >= r5) goto L52;
        r6.reset(8);
        r20.peekFully(r6.data, r7 ? 1 : 0, 8);
        long r10 = r6.readUnsignedInt();
        int r12 = r6.readInt();
        if (r10 != 1) goto L14;
        r20.peekFully(r6.data, 8, 8);
        r6.setLimit(16);
        int r13 = 16;
        r10 = r6.readUnsignedLongToLong();
    L19:
        long r14 = r13;
        if (r10 < r14) goto L21;
        r8 = r8 + r13;
        if (r12 == Atom.TYPE_moov) goto L9;
        if (r12 == Atom.TYPE_moof) goto L51;
        if (r12 == Atom.TYPE_mvex) goto L51;
        long r11 = (((long) r8) + r10) - r14;
        boolean r15 = r7 ? 1 : 0;
        if (r11 >= r5) goto L52;
        int r16 = (int) (r10 - r14);
        r8 = r8 + r16;
        if (r12 != Atom.TYPE_ftyp) goto L48;
        if (r16 < 8) goto L36;
        r6.reset(r16);
        r20.peekFully(r6.data, r15 ? 1 : 0, r16);
        int r17 = r16 / 4;
        int r18 = 0;
    L38:
        if (r18 >= r17) goto L45;
        if (r18 != 1) goto L42;
        r6.skipBytes(4);
    L44:
        r18 = r18 + 1;
        goto L38
    L42:
        if (isCompatibleBrand(r6.readInt()) == false) goto L44;
        r9 = true;
    L45:
        if (r9 == false) goto L46;
    L50:
        r4 = -1;
        r7 = false;
        goto L9
    L46:
        return false;
    L36:
        return r15;
    L48:
        if (r16 == 0) goto L50;
        r20.advancePeekPosition(r16);
    L51:
        boolean r19 = true;
    L53:
        if (r9 == true) goto L55;
        return false;
    L55:
        if (r21 != r19) goto L74;
        return true;
    L74:
        return false;
    L21:
        return r7;
    L14:
        if (r10 != 0) goto L18;
        long r110 = r20.getLength();
        if (r110 == r4) goto L18;
        r10 = ((long) 8) + (r110 - r20.getPosition());
    L18:
        r13 = 8;
    L52:
        r19 = false;
        goto L53
    L5:
        if (r3 <= 4096) goto L7;
        goto L6
    }

    public static boolean sniffUnfragmented(ExtractorInput r3) throws IOException, InterruptedException {
        return sniffInternal(r3, false);
    }
}
