package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", f = "Reduce.kt", l = {41}, m = "emit")
public final class FlowKt__ReduceKt$fold$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f92087t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f92088u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ FlowKt__ReduceKt$fold$2 f92089v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f92090w;

    public FlowKt__ReduceKt$fold$2$emit$1(FlowKt__ReduceKt$fold$2 r3, Continuation r4) {
        this.f92089v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f92088u = r3;
        this.f92090w |= Integer.MIN_VALUE;
        return this.f92089v.emit(null, this);
    }
}
