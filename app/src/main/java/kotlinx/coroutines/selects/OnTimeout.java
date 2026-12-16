package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/selects/OnTimeout;", "", "", "timeMillis", "<init>", "(J)V", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "ignoredParam", "", "d", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "a", "J", "Lkotlinx/coroutines/selects/SelectClause0;", "c", "()Lkotlinx/coroutines/selects/SelectClause0;", "getSelectClause$annotations", "()V", "selectClause", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OnTimeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f92770a;

    public OnTimeout(long r3) {
        this.f92770a = r3;
    }

    public static /* synthetic */ void a(SelectInstance r3, OnTimeout r4) {
        e(r3, r4);
    }

    public static final /* synthetic */ void b(OnTimeout r3, SelectInstance r4, Object r5) {
        r3.d(r4, r5);
    }

    private final void d(final SelectInstance r5, Object r6) {
        if (this.f92770a > 0) goto L6;
        r5.d(Unit.f86163a);
        return;
    L6:
        Runnable r7 = new a(r5, this);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        SelectImplementation r8 = (SelectImplementation) r5;
        CoroutineContext r3 = r8.getContext();
        r8.e(DelayKt.d(r3).e(this.f92770a, r7, r3));
    }

    private static final void e(SelectInstance r3, OnTimeout r4) {
        r3.f(r4, Unit.f86163a);
    }

    public final SelectClause0 c() {
        OnTimeout$selectClause$1 r3 = OnTimeout$selectClause$1.f92771b;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new SelectClause0Impl(this, (Function3) TypeIntrinsics.g(r3, 3), null, 4, null);
    }
}
