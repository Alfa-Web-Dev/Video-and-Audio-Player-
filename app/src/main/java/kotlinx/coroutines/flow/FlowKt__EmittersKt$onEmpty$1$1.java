package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__EmittersKt$onEmpty$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.BooleanRef f91857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91858b;

    FlowKt__EmittersKt$onEmpty$1$1(Ref.BooleanRef r3, FlowCollector r4) {
        this.f91857a = r3;
        this.f91858b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__EmittersKt$onEmpty$1$1$emit$1) == false) goto L7;
        FlowKt__EmittersKt$onEmpty$1$1$emit$1 r3 = (FlowKt__EmittersKt$onEmpty$1$1$emit$1) r6;
        int r4 = r3.f91861v;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91861v = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f91859t;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f91861v;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        this.f91857a.f86623a = false;
        FlowCollector r10 = this.f91858b;
        r3.f91861v = 1;
        if (r10.emit(r5, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new FlowKt__EmittersKt$onEmpty$1$1$emit$1(this, r6);
        goto L8
    }
}
