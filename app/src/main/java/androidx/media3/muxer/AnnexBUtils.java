package androidx.media3.muxer;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class AnnexBUtils {
    private static final int THREE_BYTE_NAL_START_CODE_SIZE = 3;

    private AnnexBUtils() {
    }

    public static boolean doesSampleContainAnnexBNalUnits(Format r4) {
        String r3 = r4.sampleMimeType;
        Preconditions.t(r3);
        if (r3.equals(MimeTypes.VIDEO_DOLBY_VISION) == false) goto L9;
        if (((Integer) ((Pair) Preconditions.t(Boxes.getDolbyVisionProfileAndLevel(r4))).first).intValue() == 10) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r3.equals("video/avc") == false) goto L11;
    L14:
        return true;
    L11:
        if (r3.equals("video/hevc") == true) goto L14;
        return false;
    }

    private static int findNalEndIndex(ByteBuffer r4, int r5) {
    L3:
        if (r5 > (r4.limit() - 4)) goto L23;
        int r3 = r4.getInt(r5);
        int r6 = r3 & (-256);
        if (r6 == 0) goto L28;
        if (r6 == 256) goto L28;
        int r7 = 16777215 & r3;
        if (r7 == 0) goto L21;
        if (r7 == 1) goto L21;
        if ((65535 & r3) == 0) goto L15;
        if ((r3 & 255) == 0) goto L18;
        r5 = r5 + 4;
        goto L3
    L18:
        r5 = r5 + 3;
        goto L3
    L15:
        r5 = r5 + 2;
    L21:
        return r5 + 1;
    L28:
        return r5;
    L23:
        if (r5 != (r4.limit() - 3)) goto L30;
        short r8 = r4.getShort(r5);
        byte r9 = r4.get(r5 + 2);
        if (r8 != 0) goto L30;
        if (r9 == 0) goto L28;
        if (r9 == 1) goto L28;
    L30:
        return r4.limit();
    }

    public static ImmutableList<ByteBuffer> findNalUnits(ByteBuffer r6) {
        if (r6.remaining() == 0) goto L5;
        ByteBuffer r7 = r6.asReadOnlyBuffer();
        int r3 = skipLeadingZerosAndFindNalStartCodeIndex(r7, r7.position()) + 3;
        ImmutableList.Builder r4 = new ImmutableList.Builder();
        int r5 = r3;
        boolean r8 = true;
    L8:
        if (r3 >= r7.limit()) goto L15;
        if (r8 == true) goto L10;
        int r9 = skipLeadingZerosAndFindNalStartCodeIndex(r7, r3);
        if (r9 == r7.limit()) goto L15;
        r5 = r9 + 3;
        r8 = true;
        r3 = r5;
        goto L8
    L10:
        r3 = findNalEndIndex(r7, r3);
        r4.i(getBytes(r7, r5, r3 - r5));
        r8 = false;
    L15:
        return r4.m();
    L5:
        return ImmutableList.F();
    }

    private static ByteBuffer getBytes(ByteBuffer r3, int r4, int r5) {
        ByteBuffer r6 = r3.duplicate();
        r6.position(r4);
        r6.limit(r4 + r5);
        return r6.slice();
    }

    private static int skipLeadingZerosAndFindNalStartCodeIndex(ByteBuffer r5, int r6) {
    L2:
        boolean r3 = false;
        if (r6 > (r5.limit() - 4)) goto L18;
        int r4 = r5.getInt(r6);
        int r7 = r4 & (-256);
        if (r7 == 256) goto L25;
        if (r7 != 0) goto L9;
        boolean r8 = true;
    L10:
        Preconditions.A(r8, "Invalid Nal units");
        int r9 = r4 & 255;
        if (r9 == 1) goto L13;
        if (r9 != 0) goto L16;
        r3 = true;
    L16:
        Preconditions.A(r3, "Invalid Nal units");
        r6 = r6 + 1;
        goto L2
    L13:
        return r6 + 1;
    L9:
        r8 = false;
    L25:
        return r6;
    L18:
        if (r6 > (r5.limit() - 3)) goto L30;
        if (r5.getShort(r6) != 0) goto L22;
        boolean r10 = true;
    L23:
        Preconditions.A(r10, "Invalid NAL units");
        byte r11 = r5.get(r6 + 2);
        if (r11 == 1) goto L25;
        if (r11 != 0) goto L28;
        r3 = true;
    L28:
        Preconditions.A(r3, "Invalid NAL units");
    L37:
        return r5.limit();
    L22:
        r10 = false;
    L30:
        if (r6 >= r5.limit()) goto L37;
        if (r5.get(r6) != 0) goto L34;
        boolean r12 = true;
    L35:
        Preconditions.A(r12, "Invalid NAL units");
        r6 = r6 + 1;
        goto L30
    L34:
        r12 = false;
        goto L35
    }

    public static ByteBuffer stripEmulationPrevention(ByteBuffer r6) {
        ByteBuffer r3 = ByteBuffer.allocate(r6.limit());
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= r6.limit()) goto L16;
        if (r6.get(r4) == 3) goto L8;
    L10:
        r3.put(r6.get(r4));
    L12:
        if (r6.get(r4) != 0) goto L14;
        r5 = r5 + 1;
    L15:
        r4 = r4 + 1;
        goto L4
    L14:
        r5 = 0;
        goto L15
    L8:
        if (r5 < 2) goto L10;
    L16:
        r3.flip();
        return r3;
    }
}
