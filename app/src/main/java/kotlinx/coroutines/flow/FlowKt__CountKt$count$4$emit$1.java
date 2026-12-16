package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CountKt$count$4", f = "Count.kt", l = {26}, m = "emit")
final class FlowKt__CountKt$count$4$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91776t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f91777u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ FlowKt__CountKt$count$4 f91778v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f91779w;

    FlowKt__CountKt$count$4$emit$1(FlowKt__CountKt$count$4 r3, Continuation r4) {
        this.f91778v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91777u = r3;
        this.f91779w |= Integer.MIN_VALUE;
        return this.f91778v.emit(null, this);
    }
}
