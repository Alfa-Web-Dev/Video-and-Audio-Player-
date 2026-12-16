package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class BufferedChannel$receiveImpl$1 implements Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BufferedChannel$receiveImpl$1 f91295a = null;

    static {
        f91295a = new BufferedChannel$receiveImpl$1();
    }

    public BufferedChannel$receiveImpl$1() {
    }

    public final Void a(ChannelSegment r3, int r4, long r5) {
        throw new IllegalStateException("unexpected");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4, Object r5) {
        return a((ChannelSegment) r3, ((Number) r4).intValue(), ((Number) r5).longValue());
    }
}
