package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", l = {67}, m = "emit")
final class FlowKt__TransformKt$withIndex$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    /* synthetic */ Object f92258t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt$withIndex$1$1 f92259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f92260v;

    FlowKt__TransformKt$withIndex$1$1$emit$1(FlowKt__TransformKt$withIndex$1$1 r3, Continuation r4) {
        this.f92259u = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f92258t = r3;
        this.f92260v |= Integer.MIN_VALUE;
        return this.f92259u.emit(null, this);
    }
}
