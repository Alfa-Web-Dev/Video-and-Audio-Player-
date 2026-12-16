package kotlinx.coroutines.flow.internal;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class SafeCollector_commonKt$unsafeFlow$1$collect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    /* synthetic */ Object f92602t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ SafeCollector_commonKt$unsafeFlow$1 f92603u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f92604v;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f92602t = r3;
        this.f92604v |= Integer.MIN_VALUE;
        return this.f92603u.collect(null, this);
    }
}
