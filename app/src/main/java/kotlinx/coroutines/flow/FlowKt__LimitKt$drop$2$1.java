package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__LimitKt$drop$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.IntRef f91930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f91931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91932c;

    FlowKt__LimitKt$drop$2$1(Ref.IntRef r3, int r4, FlowCollector r5) {
        this.f91930a = r3;
        this.f91931b = r4;
        this.f91932c = r5;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r6, Continuation r7) {
        if ((r7 instanceof FlowKt__LimitKt$drop$2$1$emit$1) == false) goto L7;
        FlowKt__LimitKt$drop$2$1$emit$1 r3 = (FlowKt__LimitKt$drop$2$1$emit$1) r7;
        int r4 = r3.f91935v;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91935v = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f91933t;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f91935v;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r8);
    L20:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        Ref.IntRef r10 = this.f91930a;
        int r11 = r10.f86628a;
        if (r11 < this.f91931b) goto L21;
        FlowCollector r12 = this.f91932c;
        r3.f91935v = 1;
        if (r12.emit(r6, r3) != r5) goto L20;
        return r5;
    L21:
        r10.f86628a = r11 + 1;
        return Unit.f86163a;
    L7:
        r3 = new FlowKt__LimitKt$drop$2$1$emit$1(this, r7);
        goto L8
    }
}
