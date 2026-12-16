package kotlinx.coroutines.flow;

import androidx.media3.muxer.WebmConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "I", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class FlowKt__CollectKt$collectIndexed$2 implements FlowCollector<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f91756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function3 f91757b;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object r4, Continuation r5) {
        Function3 r3 = this.f91757b;
        int r6 = this.f91756a;
        this.f91756a = r6 + 1;
        if (r6 < 0) goto L10;
        Object r7 = r3.invoke(Boxing.e(r6), r4, r5);
        if (r7 != IntrinsicsKt.g()) goto L8;
        return r7;
    L8:
        return Unit.f86163a;
    L10:
        throw new ArithmeticException("Index overflow has happened");
    }
}
