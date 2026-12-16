package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
final class FlowKt__TransformKt$withIndex$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FlowCollector f92256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref.IntRef f92257b;

    FlowKt__TransformKt$withIndex$1$1(FlowCollector r3, Ref.IntRef r4) {
        this.f92256a = r3;
        this.f92257b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r8, Continuation r9) {
        if ((r9 instanceof FlowKt__TransformKt$withIndex$1$1$emit$1) == false) goto L7;
        FlowKt__TransformKt$withIndex$1$1$emit$1 r3 = (FlowKt__TransformKt$withIndex$1$1$emit$1) r9;
        int r4 = r3.f92260v;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92260v = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f92258t;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f92260v;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r10);
    L20:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        FlowCollector r11 = this.f92256a;
        Ref.IntRef r7 = this.f92257b;
        int r12 = r7.f86628a;
        r7.f86628a = r12 + 1;
        if (r12 < 0) goto L22;
        IndexedValue r13 = new IndexedValue(r12, r8);
        r3.f92260v = 1;
        if (r11.emit(r13, r3) != r5) goto L20;
        return r5;
    L22:
        throw new ArithmeticException("Index overflow has happened");
    L7:
        r3 = new FlowKt__TransformKt$withIndex$1$1$emit$1(this, r9);
        goto L8
    }
}
