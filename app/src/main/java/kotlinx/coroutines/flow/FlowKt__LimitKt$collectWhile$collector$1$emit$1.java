package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", f = "Limit.kt", l = {128}, m = "emit")
public final class FlowKt__LimitKt$collectWhile$collector$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91924t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f91925u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ FlowKt__LimitKt$collectWhile$collector$1 f91926v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f91927w;

    public FlowKt__LimitKt$collectWhile$collector$1$emit$1(FlowKt__LimitKt$collectWhile$collector$1 r3, Continuation r4) {
        this.f91926v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91925u = r3;
        this.f91927w |= Integer.MIN_VALUE;
        return this.f91926v.emit(null, this);
    }
}
