package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", l = {1092}, m = "next")
final class ChannelIterator$next0$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91320t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f91321u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91322v;

    ChannelIterator$next0$1(Continuation r3) {
        super(r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f91321u = r3;
        this.f91322v |= Integer.MIN_VALUE;
        return ChannelIterator.DefaultImpls.a(null, this);
    }
}
