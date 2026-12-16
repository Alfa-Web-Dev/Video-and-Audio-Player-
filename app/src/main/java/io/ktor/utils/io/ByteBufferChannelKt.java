package io.ktor.utils.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "cause", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)Ljava/lang/Void;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ByteBufferChannelKt {
    public static final /* synthetic */ Void a(Throwable r3) {
        return b(r3);
    }

    private static final Void b(Throwable r3) {
        Throwable r4 = ExceptionUtilsJvmKt.e(r3, r3);
        if (r4 != null) goto L6;
        throw r3;
    L6:
        throw r4;
    }
}
