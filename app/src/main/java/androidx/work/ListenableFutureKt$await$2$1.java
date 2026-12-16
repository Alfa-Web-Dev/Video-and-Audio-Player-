package androidx.work;

import androidx.media3.muxer.WebmConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "R", "run"}, k = 3, mv = {1, 8, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class ListenableFutureKt$await$2$1 implements Runnable {
    final /* synthetic */ CancellableContinuation<R> $cancellableContinuation;
    final /* synthetic */ ListenableFuture<R> $this_await;

    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFutureKt$await$2$1(CancellableContinuation<? super R> r3, ListenableFuture<R> r4) {
        this.$cancellableContinuation = r3;
        this.$this_await = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Continuation r3 = this.$cancellableContinuation;     // Catch: Throwable -> L4
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L4
        r3.resumeWith(Result.b(this.$this_await.get()));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Throwable r5 = th.getCause();
        if (r5 != null) goto L9;
        r5 = th;
    L9:
        if ((th instanceof CancellationException) == false) goto L11;
        this.$cancellableContinuation.c(r5);
        return;
    L11:
        Continuation r6 = this.$cancellableContinuation;
        Result.Companion r7 = Result.f86128b;
        r6.resumeWith(Result.b(ResultKt.a(r5)));
    }
}
