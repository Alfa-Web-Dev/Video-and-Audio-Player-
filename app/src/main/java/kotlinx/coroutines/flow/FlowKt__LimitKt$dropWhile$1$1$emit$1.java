package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
final class FlowKt__LimitKt$dropWhile$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91941t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Object f91942u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    /* synthetic */ Object f91943v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ FlowKt__LimitKt$dropWhile$1$1 f91944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f91945x;

    FlowKt__LimitKt$dropWhile$1$1$emit$1(FlowKt__LimitKt$dropWhile$1$1 r3, Continuation r4) {
        this.f91944w = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91943v = r3;
        this.f91945x |= Integer.MIN_VALUE;
        return this.f91944w.emit(null, this);
    }
}
