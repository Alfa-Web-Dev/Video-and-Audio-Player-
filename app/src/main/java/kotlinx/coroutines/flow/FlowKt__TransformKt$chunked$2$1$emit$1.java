package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1", f = "Transform.kt", l = {WebmConstants.MkvEbmlElement.CHANNELS}, m = "emit")
final class FlowKt__TransformKt$chunked$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f92149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f92150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt$chunked$2$1 f92151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f92152w;

    FlowKt__TransformKt$chunked$2$1$emit$1(FlowKt__TransformKt$chunked$2$1 r3, Continuation r4) {
        this.f92151v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f92150u = r3;
        this.f92152w |= Integer.MIN_VALUE;
        return this.f92151v.emit(null, this);
    }
}
