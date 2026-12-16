package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class FlowKt__LimitKt$collectWhile$collector$1 implements FlowCollector<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function2 f91923a;

    public FlowKt__LimitKt$collectWhile$collector$1(Function2 r3) {
        this.f91923a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__LimitKt$collectWhile$collector$1$emit$1) == false) goto L7;
        FlowKt__LimitKt$collectWhile$collector$1$emit$1 r3 = (FlowKt__LimitKt$collectWhile$collector$1$emit$1) r6;
        int r4 = r3.f91927w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91927w = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f91925u;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f91927w;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        FlowKt__LimitKt$collectWhile$collector$1 r10 = (FlowKt__LimitKt$collectWhile$collector$1) r3.f91924t;
        ResultKt.b(r7);
    L19:
        if (((Boolean) r7).booleanValue() == false) goto L23;
        return Unit.f86163a;
    L23:
        throw new AbortFlowException(r10);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Function2 r11 = this.f91923a;
        r3.f91924t = this;
        r3.f91927w = 1;
        r7 = r11.invoke(r5, r3);
        if (r7 != r8) goto L17;
        return r8;
    L17:
        r10 = this;
    L7:
        r3 = new FlowKt__LimitKt$collectWhile$collector$1$emit$1(this, r6);
        goto L8
    }
}
