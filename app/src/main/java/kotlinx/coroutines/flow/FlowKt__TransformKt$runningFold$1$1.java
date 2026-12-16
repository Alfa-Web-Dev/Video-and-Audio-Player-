package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__TransformKt$runningFold$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f92237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function3 f92238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ FlowCollector f92239c;

    FlowKt__TransformKt$runningFold$1$1(Ref.ObjectRef r3, Function3 r4, FlowCollector r5) {
        this.f92237a = r3;
        this.f92238b = r4;
        this.f92239c = r5;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r7, Continuation r8) {
        if ((r8 instanceof FlowKt__TransformKt$runningFold$1$1$emit$1) == false) goto L7;
        FlowKt__TransformKt$runningFold$1$1$emit$1 r3 = (FlowKt__TransformKt$runningFold$1$1$emit$1) r8;
        int r4 = r3.f92244x;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92244x = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f92242v;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f92244x;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r9);
    L24:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        Ref.ObjectRef r10 = (Ref.ObjectRef) r3.f92241u;
        FlowKt__TransformKt$runningFold$1$1<T> r11 = (FlowKt__TransformKt$runningFold$1$1) r3.f92240t;
        ResultKt.b(r9);
    L20:
        r10.f86630a = r9;
        FlowCollector r12 = r11.f92239c;
        Object r13 = r11.f92237a.f86630a;
        r3.f92240t = null;
        r3.f92241u = null;
        r3.f92244x = 2;
        if (r12.emit(r13, r3) != r5) goto L24;
    L22:
        return r5;
    L16:
        ResultKt.b(r9);
        Ref.ObjectRef r14 = this.f92237a;
        Function3 r15 = this.f92238b;
        Object r16 = r14.f86630a;
        r3.f92240t = this;
        r3.f92241u = r14;
        r3.f92244x = 1;
        Object r17 = r15.invoke(r16, r7, r3);
        if (r17 == r5) goto L22;
        r9 = r17;
        r10 = r14;
        r11 = this;
    L7:
        r3 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, r8);
        goto L8
    }
}
