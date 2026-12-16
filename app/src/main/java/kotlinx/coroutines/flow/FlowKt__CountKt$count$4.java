package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FlowKt__CountKt$count$4<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function2 f91774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref.IntRef f91775b;

    FlowKt__CountKt$count$4(Function2 r3, Ref.IntRef r4) {
        this.f91774a = r3;
        this.f91775b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__CountKt$count$4$emit$1) == false) goto L7;
        FlowKt__CountKt$count$4$emit$1 r3 = (FlowKt__CountKt$count$4$emit$1) r6;
        int r4 = r3.f91779w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91779w = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f91777u;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f91779w;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        FlowKt__CountKt$count$4<T> r10 = (FlowKt__CountKt$count$4) r3.f91776t;
        ResultKt.b(r7);
    L19:
        if (((Boolean) r7).booleanValue() == false) goto L22;
        r10.f91775b.f86628a++;
    L22:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Function2 r11 = this.f91774a;
        r3.f91776t = this;
        r3.f91779w = 1;
        r7 = r11.invoke(r5, r3);
        if (r7 != r8) goto L17;
        return r8;
    L17:
        r10 = this;
    L7:
        r3 = new FlowKt__CountKt$count$4$emit$1(this, r6);
        goto L8
    }
}
