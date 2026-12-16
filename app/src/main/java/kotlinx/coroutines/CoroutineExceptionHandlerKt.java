package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.CoroutineExceptionHandlerImpl_commonKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "a", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "originalException", "thrownException", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CoroutineExceptionHandlerKt {
    public static final void a(CoroutineContext r3, Throwable r4) {
        if ((r4 instanceof DispatchException) == false) goto L15;
        r4 = ((DispatchException) r4).getCause();
    L15:
        CoroutineExceptionHandler r5 = (CoroutineExceptionHandler) r3.get(CoroutineExceptionHandler.qp);     // Catch: Throwable -> L9
        if (r5 == null) goto L11;
        r5.handleException(r3, r4);     // Catch: Throwable -> L9
        return;
    L11:
        CoroutineExceptionHandlerImpl_commonKt.a(r3, r4);
        return;
    L9:
        th = move-exception;
        CoroutineExceptionHandlerImpl_commonKt.a(r3, b(r4, th));
    }

    public static final Throwable b(Throwable r3, Throwable r4) {
        if (r3 != r4) goto L4;
        return r3;
    L4:
        RuntimeException r5 = new RuntimeException("Exception while trying to handle coroutine exception", r4);
        kotlin.ExceptionsKt.a(r5, r3);
        return r5;
    }
}
