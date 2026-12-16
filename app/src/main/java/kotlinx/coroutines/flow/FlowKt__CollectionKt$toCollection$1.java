package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", l = {22}, m = "toCollection")
final class FlowKt__CollectionKt$toCollection$1<T, C extends Collection<? super T>> extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91763t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f91764u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91765v;

    FlowKt__CollectionKt$toCollection$1(Continuation r3) {
        super(r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91764u = r3;
        this.f91765v |= Integer.MIN_VALUE;
        return FlowKt.Z(null, null, this);
    }
}
