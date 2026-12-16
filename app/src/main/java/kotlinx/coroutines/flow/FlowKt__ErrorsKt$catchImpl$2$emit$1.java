package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {WebmConstants.MkvEbmlElement.FLAG_INTERLACED}, m = "emit")
final class FlowKt__ErrorsKt$catchImpl$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f91902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ FlowKt__ErrorsKt$catchImpl$2 f91903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f91904w;

    FlowKt__ErrorsKt$catchImpl$2$emit$1(FlowKt__ErrorsKt$catchImpl$2 r3, Continuation r4) {
        this.f91903v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91902u = r3;
        this.f91904w |= Integer.MIN_VALUE;
        return this.f91903v.emit(null, this);
    }
}
