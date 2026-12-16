package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FutureKt$await$2$1 implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CompletableFuture f92617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ContinuationHandler f92618b;

    public final void a(Throwable r3) {
        this.f92617a.cancel(false);
        this.f92618b.cont = null;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((Throwable) r3);
        return Unit.f86163a;
    }
}
