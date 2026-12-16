package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", l = {105, 106}, m = "emit")
final class FlowKt__TransformKt$runningFold$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f92240t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Object f92241u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    /* synthetic */ Object f92242v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt$runningFold$1$1 f92243w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f92244x;

    FlowKt__TransformKt$runningFold$1$1$emit$1(FlowKt__TransformKt$runningFold$1$1 r3, Continuation r4) {
        this.f92243w = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f92242v = r3;
        this.f92244x |= Integer.MIN_VALUE;
        return this.f92243w.emit(null, this);
    }
}
