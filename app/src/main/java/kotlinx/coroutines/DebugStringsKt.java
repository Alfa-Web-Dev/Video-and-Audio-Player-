package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "a", "classSimpleName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class DebugStringsKt {
    public static final String a(Object r3) {
        return r3.getClass().getSimpleName();
    }

    public static final String b(Object r3) {
        return Integer.toHexString(System.identityHashCode(r3));
    }

    public static final String c(Continuation r3) {
        if ((r3 instanceof DispatchedContinuation) == false) goto L17;
        return ((DispatchedContinuation) r3).toString();
    L17:
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L9
        Object r5 = Result.b(r3 + '@' + b(r3));     // Catch: Throwable -> L9
    L12:
        if (Result.f(r5) == null) goto L16;
        r5 = r3.getClass().getName() + '@' + b(r3);
    L16:
        return (String) r5;
    L9:
        th = move-exception;
        Result.Companion r6 = Result.f86128b;
        r5 = Result.b(ResultKt.a(th));
        goto L12
    }
}
