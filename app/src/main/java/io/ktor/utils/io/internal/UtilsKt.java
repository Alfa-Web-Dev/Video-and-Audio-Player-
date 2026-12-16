package io.ktor.utils.io.internal;

import com.facebook.AuthenticationTokenClaims;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\r\u001a\u00020\f*\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"", "name", "", "default", "a", "(Ljava/lang/String;I)I", "Ljava/nio/ByteBuffer;", AuthenticationTokenClaims.JSON_KEY_SUB, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "prefix", "prefixSkip", "", "f", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)Z", "src", "n", "c", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", "limit", "e", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class UtilsKt {
    public static final int a(String r3, int r4) {
        Intrinsics.h(r3, "name");
        String r5 = System.getProperty("io.ktor.utils.io." + r3);     // Catch: SecurityException -> L5
    L6:
        if (r5 == null) goto L13;
        Integer r6 = kotlin.text.StringsKt.y(r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.intValue();
    L13:
        return r4;
    L5:
        r5 = null;
        goto L6
    }

    public static final int b(ByteBuffer r8, ByteBuffer r9) {
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r9, AuthenticationTokenClaims.JSON_KEY_SUB);
        int r3 = r9.position();
        int r4 = r9.remaining();
        byte r5 = r9.get(r3);
        int r6 = r8.limit();
        int r7 = r8.position();
    L3:
        if (r7 >= r6) goto L16;
        if (r8.get(r7) != r5) goto L15;
        int r10 = 1;
    L7:
        if (r10 >= r4) goto L14;
        int r11 = r7 + r10;
        if (r11 == r6) goto L14;
        if (r8.get(r11) != r9.get(r3 + r10)) goto L15;
        r10 = r10 + 1;
    L14:
        return r7 - r8.position();
    L15:
        r7 = r7 + 1;
        goto L3
    L16:
        return -1;
    }

    public static final int c(ByteBuffer r3, ByteBuffer r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "src");
        int r6 = r3.remaining();
        int r7 = r4.remaining();
        if (r7 > r6) goto L7;
        if (r7 > r5) goto L7;
        r3.put(r4);
        return r7;
    L7:
        int r8 = Math.min(r6, Math.min(r7, r5));
        int r9 = 1;
        if (1 > r8) goto L12;
    L9:
        r3.put(r4.get());
        if (r9 == r8) goto L12;
        r9 = r9 + 1;
    L12:
        return r8;
    }

    public static /* synthetic */ int d(ByteBuffer r3, ByteBuffer r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r4.remaining();
    L6:
        return c(r3, r4, r5);
    }

    public static final int e(ByteBuffer r3, ByteBuffer r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "src");
        return c(r3, r4, r5 - r4.position());
    }

    public static final boolean f(ByteBuffer r6, ByteBuffer r7, int r8) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "prefix");
        int r3 = Math.min(r6.remaining(), r7.remaining() - r8);
        if (r3 > 0) goto L5;
        return false;
    L5:
        int r4 = r6.position();
        int r5 = r7.position() + r8;
        int r9 = 0;
    L6:
        if (r9 >= r3) goto L11;
        if (r6.get(r4 + r9) != r7.get(r5 + r9)) goto L9;
        r9 = r9 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }
}
