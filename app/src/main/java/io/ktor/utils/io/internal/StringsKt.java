package io.ktor.utils.io.internal;

import androidx.media3.muxer.MuxerUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.charsets.UTFKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\b\u001a+\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Ljava/nio/ByteBuffer;", "", "out", "", "offset", "length", "", "a", "(Ljava/nio/ByteBuffer;[CII)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class StringsKt {
    public static final long a(ByteBuffer r3, char[] r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "out");
        if (r3.hasArray() == false) goto L7;
        return b(r3, r4, r5, r6);
    L7:
        return c(r3, r4, r5, r6);
    }

    private static final long b(ByteBuffer r11, char[] r12, int r13, int r14) {
        int r15 = r14 + r13;
        byte[] r3 = r11.array();
        int r4 = r11.arrayOffset() + r11.position();
        int r5 = r11.remaining() + r4;
        if (r15 <= r12.length) goto L5;
    L26:
        int r8 = r13;
        boolean r6 = false;
    L27:
        long r16 = UTFKt.d(r8 - r13, 0);
    L29:
        if (((int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r16)) != (-1)) goto L40;
        int r7 = (int) (r16 >> 32);
        if (r6 == true) goto L33;
        r11.position(r11.position() + 1);
        if (r7 <= 0) goto L43;
        int r9 = r7 - 1;
        if (r12[r9] != '\r') goto L43;
        return UTFKt.d(r9, -1);
    L43:
        return r16;
    L33:
        return UTFKt.d(r7 - 1, -1);
    L40:
        if (r6 == false) goto L43;
        int r17 = (int) (r16 >> 32);
        r11.position(r11.position() - 1);
        return UTFKt.d(r17 - 1, 2);
    L5:
        if (r5 > r3.length) goto L26;
        r8 = r13;
        r6 = false;
    L7:
        if (r4 >= r5) goto L25;
        byte r10 = r3[r4];
        if (r10 < 0) goto L25;
        char r18 = (char) r10;
        if (r18 != '\r') goto L15;
        r6 = true;
    L13:
        boolean r19 = r6;
    L20:
        if (r19 == false) goto L21;
        if (r8 >= r15) goto L25;
        r12[r8] = r18;
        r8 = r8 + 1;
        r4 = r4 + 1;
        goto L7
    L21:
        r11.position(r4 - r11.arrayOffset());
        r16 = UTFKt.d(r8 - r13, -1);
        goto L29
    L15:
        if (r18 != '\n') goto L17;
        r6 = false;
        goto L13
    L17:
        if (r6 == false) goto L19;
        r19 = false;
        goto L20
    L19:
        r19 = true;
    L25:
        r11.position(r4 - r11.arrayOffset());
        goto L27
    }

    private static final long c(ByteBuffer r7, char[] r8, int r9, int r10) {
        int r11 = r10 + r9;
        int r3 = 0;
        int r4 = r9;
        if (r11 > r8.length) goto L27;
        boolean r5 = false;
    L6:
        if (r7.hasRemaining() == false) goto L26;
        byte r6 = r7.get();
        if (r6 < 0) goto L9;
        char r12 = (char) r6;
        if (r12 != '\r') goto L15;
        r5 = true;
    L13:
        boolean r13 = r5;
    L20:
        if (r13 == false) goto L21;
        if (r4 >= r11) goto L9;
        r8[r4] = r12;
        r4 = r4 + 1;
        goto L6
    L21:
        boolean r14 = true;
    L22:
        boolean r15 = r14;
    L28:
        if (r14 == false) goto L30;
        r7.position(r7.position() - 1);
    L30:
        int r16 = r4 - r9;
        if (r15 == false) goto L33;
        r3 = -1;
    L33:
        long r17 = UTFKt.d(r16, r3);
        if (((int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r17)) != (-1)) goto L45;
        int r18 = (int) (r17 >> 32);
        if (r5 == true) goto L38;
        r7.position(r7.position() + 1);
        if (r18 <= 0) goto L48;
        int r19 = r18 - 1;
        if (r8[r19] != '\r') goto L48;
        return UTFKt.d(r19, -1);
    L48:
        return r17;
    L38:
        return UTFKt.d(r18 - 1, -1);
    L45:
        if (r5 == false) goto L48;
        r7.position(r7.position() - 1);
        return UTFKt.d(((int) (r17 >> 32)) - 1, 2);
    L15:
        if (r12 != '\n') goto L17;
        r5 = false;
        goto L13
    L17:
        if (r5 == false) goto L19;
        r13 = false;
        goto L20
    L19:
        r13 = true;
    L9:
        r14 = true;
        r15 = false;
        goto L28
    L26:
        r14 = false;
        goto L22
    L27:
        r14 = false;
        r5 = false;
        r15 = false;
        goto L28
    }
}
