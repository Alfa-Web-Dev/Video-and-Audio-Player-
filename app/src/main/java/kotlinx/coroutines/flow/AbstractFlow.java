package kotlinx.coroutines.flow;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/flow/AbstractFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "<init>", "()V", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@ExperimentalCoroutinesApi
public abstract class AbstractFlow<T> implements Flow<T>, CancellableFlow<T> {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.AbstractFlow$collect$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE}, m = "collect")
    static final class AnonymousClass1 extends ContinuationImpl {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f91649t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f91650u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ AbstractFlow f91651v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f91652w;

        AnonymousClass1(AbstractFlow r3, Continuation r4) {
            this.f91651v = r3;
            super(r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object r3) {
            this.f91650u = r3;
            this.f91652w |= Integer.MIN_VALUE;
            return this.f91651v.collect(null, this);
        }
    }

    public AbstractFlow() {
    }

    public abstract Object c(FlowCollector r3, Continuation r4);

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r6, Continuation r7) {
        if ((r7 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r3 = (AnonymousClass1) r7;
        int r4 = r3.f91652w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91652w = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f91650u;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f91652w;
        if (r9 == 0) goto L18;
        if (r9 != 1) goto L17;
        SafeCollector r10 = (SafeCollector) r3.f91649t;
        ResultKt.b(r8);     // Catch: Throwable -> L14
    L23:
        r10.releaseIntercepted();
        return Unit.f86163a;
    L14:
        Throwable th = th;
    L27:
        r10.releaseIntercepted();
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r8);
        SafeCollector r11 = new SafeCollector(r6, r3.getContext());
        r3.f91649t = r11;     // Catch: Throwable -> L25
        r3.f91652w = 1;     // Catch: Throwable -> L25
        if (c(r11, r3) != r5) goto L22;
        return r5;
    L22:
        r10 = r11;
    L25:
        th = move-exception;
        th = th;
        r10 = r11;
    L7:
        r3 = new AnonymousClass1(this, r7);
        goto L8
    }
}
