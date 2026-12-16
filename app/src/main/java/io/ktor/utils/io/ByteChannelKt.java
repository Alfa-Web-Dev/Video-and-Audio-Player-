package io.ktor.utils.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "autoFlush", "Lio/ktor/utils/io/ByteChannel;", "a", "(Z)Lio/ktor/utils/io/ByteChannel;", "", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "", "offset", "length", "Lio/ktor/utils/io/ByteReadChannel;", "e", "([BII)Lio/ktor/utils/io/ByteReadChannel;", "Lkotlin/Function1;", "", "exceptionMapper", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/ByteChannel;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ByteChannelKt {
    public static final ByteChannel a(boolean r6) {
        ObjectPool r3 = null;
        int r4 = 0;
        return new ByteBufferChannel(r6, r3, r4, 6, null);
    }

    public static final ByteChannel b(final boolean r3, final Function1 r4) {
        Intrinsics.h(r4, "exceptionMapper");
        return new ByteChannelKt$ByteChannel$1(r3, r4);
    }

    public static /* synthetic */ ByteChannel c(boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r3 = false;
    L6:
        return a(r3);
    }

    public static /* synthetic */ ByteChannel d(boolean r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = false;
    L6:
        return b(r3, r4);
    }

    public static final ByteReadChannel e(byte[] r3, int r4, int r5) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        ByteBuffer r6 = ByteBuffer.wrap(r3, r4, r5);
        Intrinsics.g(r6, "wrap(content, offset, length)");
        return new ByteBufferChannel(r6);
    }
}
