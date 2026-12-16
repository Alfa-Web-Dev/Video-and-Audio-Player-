package io.ktor.utils.io.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0003*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u001b\u0010\u0014\u001a\u00020\u000e*\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"", "count", "readRemaining", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Ljava/lang/Void;", "writeRemaining", "a", "Lio/ktor/utils/io/core/Buffer;", "startGap", CmcdData.STREAMING_FORMAT_HLS, "(Lio/ktor/utils/io/core/Buffer;I)Ljava/lang/Void;", "g", "endGap", "", "c", "(Lio/ktor/utils/io/core/Buffer;I)V", "e", "d", "size", "f", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BufferKt {
    public static final Void a(int r3, int r4) {
        throw new EOFException("Unable to discard " + r3 + " bytes: only " + r4 + " available for writing");
    }

    public static final Void b(int r3, int r4) {
        throw new EOFException("Unable to discard " + r3 + " bytes: only " + r4 + " available for reading");
    }

    public static final void c(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        throw new IllegalArgumentException("End gap " + r4 + " is too big: capacity is " + r3.f());
    }

    public static final void d(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        throw new IllegalArgumentException("Unable to reserve end gap " + r4 + ": there are already " + (r3.k() - r3.i()) + " content bytes at offset " + r3.i());
    }

    public static final void e(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        throw new IllegalArgumentException("End gap " + r4 + " is too big: there are already " + r3.j() + " bytes reserved in the beginning");
    }

    public static final void f(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        r3.o(r3.i() - r4);
    }

    public static final Void g(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        throw new IllegalStateException("Unable to reserve " + r4 + " start gap: there are already " + (r3.k() - r3.i()) + " content bytes starting at offset " + r3.i());
    }

    public static final Void h(Buffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 <= r3.f()) goto L7;
        throw new IllegalArgumentException("Start gap " + r4 + " is bigger than the capacity " + r3.f());
    L7:
        throw new IllegalStateException("Unable to reserve " + r4 + " start gap: there are already " + (r3.f() - r3.g()) + " bytes reserved in the end");
    }
}
