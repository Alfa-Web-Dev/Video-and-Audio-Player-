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
final class FlowKt__LimitKt$dropWhile$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.BooleanRef f91938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ FlowCollector f91939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Function2 f91940c;

    FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef r3, FlowCollector r4, Function2 r5) {
        this.f91938a = r3;
        this.f91939b = r4;
        this.f91940c = r5;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r7, Continuation r8) {
        if ((r8 instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) == false) goto L7;
        FlowKt__LimitKt$dropWhile$1$1$emit$1 r3 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) r8;
        int r4 = r3.f91945x;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f91945x = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f91943v;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f91945x;
        if (r6 == 0) goto L18;
        if (r6 == 1) goto L17;
        if (r6 == 2) goto L16;
        if (r6 != 3) goto L15;
        ResultKt.b(r9);
    L35:
        return Unit.f86163a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r7 = r3.f91942u;
        FlowKt__LimitKt$dropWhile$1$1<T> r10 = (FlowKt__LimitKt$dropWhile$1$1) r3.f91941t;
        ResultKt.b(r9);
    L30:
        if (((Boolean) r9).booleanValue() == true) goto L37;
        r10.f91938a.f86623a = true;
        FlowCollector r11 = r10.f91939b;
        r3.f91941t = null;
        r3.f91942u = null;
        r3.f91945x = 3;
        if (r11.emit(r7, r3) != r5) goto L35;
    L33:
        return r5;
    L37:
        return Unit.f86163a;
    L17:
        ResultKt.b(r9);
    L24:
        return Unit.f86163a;
    L18:
        ResultKt.b(r9);
        if (this.f91938a.f86623a == false) goto L25;
        FlowCollector r12 = this.f91939b;
        r3.f91945x = 1;
        if (r12.emit(r7, r3) != r5) goto L24;
    L25:
        Function2 r13 = this.f91940c;
        r3.f91941t = this;
        r3.f91942u = r7;
        r3.f91945x = 2;
        r9 = r13.invoke(r7, r3);
        if (r9 == r5) goto L33;
        r10 = this;
    L7:
        r3 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, r8);
        goto L8
    }
}
