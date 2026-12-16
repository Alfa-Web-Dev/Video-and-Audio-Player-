package io.ktor.utils.io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/nio/ByteOrder;", "nioOrder", "Lio/ktor/utils/io/core/ByteOrder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteOrder;)Lio/ktor/utils/io/core/ByteOrder;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ByteOrderJVMKt {
    public static final /* synthetic */ ByteOrder a(java.nio.ByteOrder r3) {
        return b(r3);
    }

    private static final ByteOrder b(java.nio.ByteOrder r3) {
        if (r3 != java.nio.ByteOrder.BIG_ENDIAN) goto L7;
        return ByteOrder.f84787d;
    L7:
        return ByteOrder.f84788e;
    }
}
