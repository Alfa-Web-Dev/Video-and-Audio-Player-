package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FutureKt$setupCancellation$1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Job f92619a;

    public final void a(Object r3, Throwable r4) {
        Job r5 = this.f92619a;
        CancellationException r6 = null;
        if (r4 != null) goto L5;
    L9:
        r5.cancel(r6);
        return;
    L5:
        if ((r4 instanceof CancellationException) == false) goto L7;
        r6 = (CancellationException) r4;
    L7:
        if (r6 != null) goto L9;
        r6 = ExceptionsKt.a("CompletableFuture was completed exceptionally", r4);
        goto L9
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        a(r3, (Throwable) r4);
        return Unit.f86163a;
    }
}
