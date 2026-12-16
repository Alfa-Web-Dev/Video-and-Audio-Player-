package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class FlowKt__CollectKt$collectIndexed$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    /* synthetic */ Object f91758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ FlowKt__CollectKt$collectIndexed$2 f91759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91760v;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91758t = r3;
        this.f91760v |= Integer.MIN_VALUE;
        return this.f91759u.emit(null, this);
    }
}
