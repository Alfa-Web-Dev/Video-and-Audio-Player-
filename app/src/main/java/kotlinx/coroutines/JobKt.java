package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class JobKt {
    public static final CompletableJob a(Job r3) {
        return JobKt__JobKt.a(r3);
    }

    public static /* synthetic */ CompletableJob b(Job r3, int r4, Object r5) {
        return JobKt__JobKt.b(r3, r4, r5);
    }

    public static final void c(CoroutineContext r3, CancellationException r4) {
        JobKt__JobKt.c(r3, r4);
    }

    public static final void d(Job r3, String r4, Throwable r5) {
        JobKt__JobKt.d(r3, r4, r5);
    }

    public static /* synthetic */ void e(CoroutineContext r3, CancellationException r4, int r5, Object r6) {
        JobKt__JobKt.e(r3, r4, r5, r6);
    }

    public static final Object f(Job r3, Continuation r4) {
        return JobKt__JobKt.f(r3, r4);
    }

    public static final void g(Job r3, CancellationException r4) {
        JobKt__JobKt.g(r3, r4);
    }

    public static /* synthetic */ void h(Job r3, CancellationException r4, int r5, Object r6) {
        JobKt__JobKt.h(r3, r4, r5, r6);
    }

    public static final DisposableHandle i(Job r3, DisposableHandle r4) {
        return JobKt__JobKt.i(r3, r4);
    }

    public static final void j(CoroutineContext r3) {
        JobKt__JobKt.j(r3);
    }

    public static final void k(Job r3) {
        JobKt__JobKt.k(r3);
    }

    public static final Job l(CoroutineContext r3) {
        return JobKt__JobKt.l(r3);
    }

    public static final DisposableHandle m(Job r3, boolean r4, JobNode r5) {
        return JobKt__JobKt.m(r3, r4, r5);
    }

    public static /* synthetic */ DisposableHandle n(Job r3, boolean r4, JobNode r5, int r6, Object r7) {
        return JobKt__JobKt.n(r3, r4, r5, r6, r7);
    }

    public static final boolean o(CoroutineContext r3) {
        return JobKt__JobKt.o(r3);
    }
}
