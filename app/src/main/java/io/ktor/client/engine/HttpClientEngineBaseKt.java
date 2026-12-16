package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineDispatcher;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/CoroutineDispatcher;)Lkotlin/Unit;", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpClientEngineBaseKt {
    public static final /* synthetic */ Unit a(CoroutineDispatcher r3) {
        return b(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit b(CoroutineDispatcher r3) {
        if ((r3 instanceof Closeable) == false) goto L5;
        Closeable r4 = (Closeable) r3;     // Catch: Throwable -> L10
    L6:
        if (r4 == null) goto L9;
        r4.close();     // Catch: Throwable -> L10
        return Unit.f86163a;
    L9:
        return null;
    L5:
        r4 = null;
    L11:
        return Unit.f86163a;
    }
}
