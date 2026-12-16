package io.ktor.utils.io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a$\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0082\u0010¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0000*\u00020\u0000H\u0080\u0010¢\u0006\u0004\b\f\u0010\u0007\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0011\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rH\u0082\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "", "d", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "a", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "head", "prev", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "c", "", "e", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)J", "n", "f", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;J)J", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BuffersKt {
    public static final ChunkBuffer a(ChunkBuffer r3) {
        Intrinsics.h(r3, "<this>");
        ChunkBuffer r4 = r3.C();
        ChunkBuffer r5 = r3.D();
        if (r5 != null) goto L6;
        return r4;
    L6:
        return b(r5, r4, r4);
    }

    private static final ChunkBuffer b(ChunkBuffer r3, ChunkBuffer r4, ChunkBuffer r5) {
    L2:
        ChunkBuffer r6 = r3.C();
        r5.I(r6);
        r3 = r3.D();
        if (r3 == null) goto L4;
        r5 = r6;
        goto L2
    L4:
        return r4;
    }

    public static final ChunkBuffer c(ChunkBuffer r3) {
        Intrinsics.h(r3, "<this>");
    L3:
        ChunkBuffer r4 = r3.D();
        if (r4 == null) goto L5;
        r3 = r4;
        goto L3
    L5:
        return r3;
    }

    public static final void d(ChunkBuffer r3, ObjectPool r4) {
        Intrinsics.h(r4, "pool");
    L3:
        if (r3 == null) goto L5;
        ChunkBuffer r5 = r3.B();
        r3.G(r4);
        r3 = r5;
        goto L3
    }

    public static final long e(ChunkBuffer r3) {
        Intrinsics.h(r3, "<this>");
        return f(r3, 0);
    }

    private static final long f(ChunkBuffer r3, long r4) {
    L2:
        r4 = r4 + ((long) (r3.k() - r3.i()));
        r3 = r3.D();
        if (r3 != null) goto L2;
        return r4;
    }
}
