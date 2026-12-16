package io.ktor.utils.io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.bits.Memory;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "other", "", "maxSize", "a", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)I", "c", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;)I", "writeSize", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Buffer;I)V", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BufferAppendKt {
    public static final int a(Buffer r4, Buffer r5, int r6) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "other");
        int r7 = Math.min(r5.k() - r5.i(), r6);
        if ((r4.g() - r4.k()) > r7) goto L5;
        b(r4, r7);
    L5:
        ByteBuffer r3 = r4.h();
        int r8 = r4.k();
        r4.g();
        ByteBuffer r9 = r5.h();
        int r10 = r5.i();
        r5.k();
        Memory.d(r9, r3, r10, r7, r8);
        r5.c(r7);
        r4.a(r7);
        return r7;
    }

    private static final void b(Buffer r3, int r4) {
        if (((r3.g() - r3.k()) + (r3.f() - r3.g())) < r4) goto L9;
        if (((r3.k() + r4) - r3.g()) <= 0) goto L10;
        r3.m();
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException("Can't append buffer: not enough free space at the end");
    }

    public static final int c(Buffer r5, Buffer r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "other");
        int r3 = r6.k() - r6.i();
        int r4 = r5.i();
        if (r4 < r3) goto L7;
        int r7 = r4 - r3;
        Memory.d(r6.h(), r5.h(), r6.i(), r3, r7);
        r6.c(r3);
        r5.o(r7);
        return r3;
    L7:
        throw new IllegalArgumentException("Not enough space in the beginning to prepend bytes");
    }
}
