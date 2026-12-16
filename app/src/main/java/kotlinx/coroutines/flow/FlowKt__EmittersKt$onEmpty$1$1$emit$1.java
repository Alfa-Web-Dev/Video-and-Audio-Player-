package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", l = {WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY}, m = "emit")
final class FlowKt__EmittersKt$onEmpty$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    /* synthetic */ Object f91859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ FlowKt__EmittersKt$onEmpty$1$1 f91860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91861v;

    FlowKt__EmittersKt$onEmpty$1$1$emit$1(FlowKt__EmittersKt$onEmpty$1$1 r3, Continuation r4) {
        this.f91860u = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91859t = r3;
        this.f91861v |= Integer.MIN_VALUE;
        return this.f91860u.emit(null, this);
    }
}
