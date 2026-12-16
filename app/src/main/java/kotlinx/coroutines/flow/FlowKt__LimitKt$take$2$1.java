package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__LimitKt$take$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.IntRef f91955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f91956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f91958d;

    FlowKt__LimitKt$take$2$1(Ref.IntRef r3, int r4, FlowCollector r5, Object r6) {
        this.f91955a = r3;
        this.f91956b = r4;
        this.f91957c = r5;
        this.f91958d = r6;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r6, Continuation r7) {
        if ((r7 instanceof FlowKt__LimitKt$take$2$1$emit$1) == false) goto L7;
        FlowKt__LimitKt$take$2$1$emit$1 r3 = (FlowKt__LimitKt$take$2$1$emit$1) r7;
        int r4 = r3.f91961v;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91961v = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f91959t;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f91961v;
        if (r9 == 0) goto L16;
        if (r9 == 1) goto L15;
        if (r9 != 2) goto L14;
        ResultKt.b(r8);
    L27:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
    L22:
        return Unit.f86163a;
    L16:
        ResultKt.b(r8);
        Ref.IntRef r10 = this.f91955a;
        int r11 = r10.f86628a + 1;
        r10.f86628a = r11;
        if (r11 >= this.f91956b) goto L23;
        FlowCollector r12 = this.f91957c;
        r3.f91961v = 1;
        if (r12.emit(r6, r3) != r5) goto L22;
    L25:
        return r5;
    L23:
        FlowCollector r13 = this.f91957c;
        Object r14 = this.f91958d;
        r3.f91961v = 2;
        if (FlowKt__LimitKt.a(r13, r6, r14, r3) != r5) goto L27;
    L7:
        r3 = new FlowKt__LimitKt$take$2$1$emit$1(this, r7);
        goto L8
    }
}
