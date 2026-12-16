package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", l = {59, 61}, m = "emit")
final class FlowKt__LimitKt$take$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    /* synthetic */ Object f91959t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ FlowKt__LimitKt$take$2$1 f91960u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91961v;

    FlowKt__LimitKt$take$2$1$emit$1(FlowKt__LimitKt$take$2$1 r3, Continuation r4) {
        this.f91960u = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91959t = r3;
        this.f91961v |= Integer.MIN_VALUE;
        return this.f91960u.emit(null, this);
    }
}
