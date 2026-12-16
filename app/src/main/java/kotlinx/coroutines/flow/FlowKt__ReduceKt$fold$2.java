package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class FlowKt__ReduceKt$fold$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f92085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function3 f92086b;

    public FlowKt__ReduceKt$fold$2(Ref.ObjectRef r3, Function3 r4) {
        this.f92085a = r3;
        this.f92086b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r7, Continuation r8) {
        if ((r8 instanceof FlowKt__ReduceKt$fold$2$emit$1) == false) goto L7;
        FlowKt__ReduceKt$fold$2$emit$1 r3 = (FlowKt__ReduceKt$fold$2$emit$1) r8;
        int r4 = r3.f92090w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92090w = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f92088u;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f92090w;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Ref.ObjectRef r10 = (Ref.ObjectRef) r3.f92087t;
        ResultKt.b(r9);
    L18:
        r10.f86630a = r9;
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        Ref.ObjectRef r11 = this.f92085a;
        Function3 r12 = this.f92086b;
        Object r13 = r11.f86630a;
        r3.f92087t = r11;
        r3.f92090w = 1;
        Object r14 = r12.invoke(r13, r7, r3);
        if (r14 != r5) goto L17;
        return r5;
    L17:
        r9 = r14;
        r10 = r11;
    L7:
        r3 = new FlowKt__ReduceKt$fold$2$emit$1(this, r8);
        goto L8
    }
}
