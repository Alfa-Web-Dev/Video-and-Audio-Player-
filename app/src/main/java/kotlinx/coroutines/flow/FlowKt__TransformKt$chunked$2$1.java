package kotlinx.coroutines.flow;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
final class FlowKt__TransformKt$chunked$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f92146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f92147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ FlowCollector f92148c;

    FlowKt__TransformKt$chunked$2$1(Ref.ObjectRef r3, int r4, FlowCollector r5) {
        this.f92146a = r3;
        this.f92147b = r4;
        this.f92148c = r5;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof FlowKt__TransformKt$chunked$2$1$emit$1) == false) goto L7;
        FlowKt__TransformKt$chunked$2$1$emit$1 r3 = (FlowKt__TransformKt$chunked$2$1$emit$1) r6;
        int r4 = r3.f92152w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92152w = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f92150u;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f92152w;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        FlowKt__TransformKt$chunked$2$1<T> r10 = (FlowKt__TransformKt$chunked$2$1) r3.f92149t;
        ResultKt.b(r7);
    L23:
        r10.f92146a.f86630a = null;
    L25:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        ArrayList r11 = (ArrayList) this.f92146a.f86630a;
        if (r11 != null) goto L17;
        r11 = new ArrayList(this.f92147b);
        this.f92146a.f86630a = r11;
    L17:
        r11.add(r5);
        if (r11.size() != this.f92147b) goto L25;
        FlowCollector r12 = this.f92148c;
        r3.f92149t = this;
        r3.f92152w = 1;
        if (r12.emit(r11, r3) != r8) goto L22;
        return r8;
    L22:
        r10 = this;
    L7:
        r3 = new FlowKt__TransformKt$chunked$2$1$emit$1(this, r6);
        goto L8
    }
}
