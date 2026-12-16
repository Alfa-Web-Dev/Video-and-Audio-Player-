package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class FlowKt__EmittersKt$unsafeTransform$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function3 f91884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91885b;

    public FlowKt__EmittersKt$unsafeTransform$1$1(Function3 r3, FlowCollector r4) {
        this.f91884a = r3;
        this.f91885b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) == false) goto L7;
        FlowKt__EmittersKt$unsafeTransform$1$1$emit$1 r3 = (FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) r6;
        int r4 = r3.f91888v;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91888v = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f91886t;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f91888v;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Function3 r10 = this.f91884a;
        FlowCollector r11 = this.f91885b;
        r3.f91888v = 1;
        if (r10.invoke(r11, r5, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(this, r6);
        goto L8
    }
}
