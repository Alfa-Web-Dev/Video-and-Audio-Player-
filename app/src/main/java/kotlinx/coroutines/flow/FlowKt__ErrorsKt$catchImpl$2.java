package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__ErrorsKt$catchImpl$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f91900b;

    FlowKt__ErrorsKt$catchImpl$2(FlowCollector r3, Ref.ObjectRef r4) {
        this.f91899a = r3;
        this.f91900b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) == false) goto L7;
        FlowKt__ErrorsKt$catchImpl$2$emit$1 r3 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) r6;
        int r4 = r3.f91904w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91904w = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f91902u;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f91904w;
        if (r9 == 0) goto L18;
        if (r9 != 1) goto L17;
        FlowKt__ErrorsKt$catchImpl$2<T> r10 = (FlowKt__ErrorsKt$catchImpl$2) r3.f91901t;
        ResultKt.b(r7);     // Catch: Throwable -> L14
    L23:
        return Unit.f86163a;
    L14:
        th = th;
    L26:
        r10.f91900b.f86630a = th;
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r7);
        FlowCollector r11 = this.f91899a;     // Catch: Throwable -> L24
        r3.f91901t = this;     // Catch: Throwable -> L24
        r3.f91904w = 1;     // Catch: Throwable -> L24
        if (r11.emit(r5, r3) != r8) goto L23;
        return r8;
    L24:
        th = th;
        r10 = this;
    L7:
        r3 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, r6);
        goto L8
    }
}
