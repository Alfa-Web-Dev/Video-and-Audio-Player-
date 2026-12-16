package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003J#\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00018\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/future/CompletableFutureCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Ljava/util/function/BiFunction;", "", "", "value", "exception", "c1", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "a1", "(Ljava/lang/Object;)V", "cause", "", "handled", "Z0", "(Ljava/lang/Throwable;Z)V", "Ljava/util/concurrent/CompletableFuture;", "d", "Ljava/util/concurrent/CompletableFuture;", "future", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CompletableFutureCoroutine<T> extends AbstractCoroutine<T> implements BiFunction<T, Throwable, Unit> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CompletableFuture f92616d;

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void Z0(Throwable r3, boolean r4) {
        this.f92616d.completeExceptionally(r3);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void a1(Object r3) {
        this.f92616d.complete(r3);
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Unit apply(Object r3, Throwable r4) {
        c1(r3, r4);
        return Unit.f86163a;
    }

    public void c1(Object r3, Throwable r4) {
        Job.DefaultImpls.a(this, null, 1, null);
    }
}
