package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ExtractorUtil {
    private ExtractorUtil() {
    }

    @Pure
    public static void checkContainerInput(boolean r3, @Nullable String r4) throws ParserException {
        if (r3 == false) goto L5;
        return;
    L5:
        throw ParserException.createForMalformedContainer(r4, null);
    }

    public static int getMaximumEncodedRateBytesPerSecond(int r3) {
        if (r3 != 20) goto L5;
        return OpusUtil.MAX_BYTES_PER_SECOND;
    L5:
        if (r3 == 30) goto L32;
        switch(r3) {
            case 5: goto L30;
            case 6: goto L28;
            case 7: goto L26;
            case 8: goto L37;
            case 9: goto L24;
            case 10: goto L22;
            case 11: goto L20;
            case 12: goto L18;
            default: goto L7;
        };
    L7:
        switch(r3) {
            case 14: goto L16;
            case 15: goto L14;
            case 16: goto L12;
            case 17: goto L10;
            case 18: goto L36;
            default: goto L8;
        };
    L8:
        return C.RATE_UNSET_INT;
    L10:
        return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
    L12:
        return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
    L14:
        return 8000;
    L16:
        return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
    L36:
        return 768000;
    L18:
        return 7000;
    L20:
        return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
    L22:
        return 100000;
    L24:
        return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
    L26:
        return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
    L28:
        return 768000;
    L30:
        return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
    L37:
        return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
    L32:
        return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
    }

    public static boolean peekFullyQuietly(ExtractorInput r3, byte[] r4, int r5, int r6, boolean r7) throws IOException {
        return r3.peekFully(r4, r5, r6, r7);
    L4:
        e = move-exception;
        if (r7 == false) goto L8;
        return false;
    L8:
        throw e;
    }

    public static int peekToLength(ExtractorInput r3, byte[] r4, int r5, int r6) throws IOException {
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L8;
        int r8 = r3.peek(r4, r5 + r7, r6 - r7);
        if (r8 == (-1)) goto L8;
        r7 = r7 + r8;
    L8:
        return r7;
    }

    public static boolean readFullyQuietly(ExtractorInput r3, byte[] r4, int r5, int r6) throws IOException {
        r3.readFully(r4, r5, r6);     // Catch: EOFException -> L5
        return true;
    L5:
        return false;
    }

    public static boolean skipFullyQuietly(ExtractorInput r3, int r4) throws IOException {
        r3.skipFully(r4);     // Catch: EOFException -> L5
        return true;
    L5:
        return false;
    }
}
