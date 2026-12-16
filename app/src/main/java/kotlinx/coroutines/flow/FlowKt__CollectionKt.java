package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\u0005\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0004\u001a\u00028\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "", "C", "Lkotlinx/coroutines/flow/Flow;", "destination", "a", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__CollectionKt {
    public static final Object a(Flow r4, final Collection r5, Continuation r6) {
        if ((r6 instanceof FlowKt__CollectionKt$toCollection$1) == false) goto L7;
        FlowKt__CollectionKt$toCollection$1 r3 = (FlowKt__CollectionKt$toCollection$1) r6;
        int r7 = r3.f91765v;
        if ((r7 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91765v = r7 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f91764u;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f91765v;
        if (r10 == 0) goto L15;
        if (r10 != 1) goto L14;
        Collection r11 = (Collection) r3.f91763t;
        ResultKt.b(r8);
        return r11;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
        FlowCollector r12 = new FlowKt__CollectionKt$toCollection$2(r5);
        r3.f91763t = r5;
        r3.f91765v = 1;
        if (r4.collect(r12, r3) != r9) goto L18;
        return r9;
    L18:
        return r5;
    L7:
        r3 = new FlowKt__CollectionKt$toCollection$1(r6);
        goto L8
    }
}
