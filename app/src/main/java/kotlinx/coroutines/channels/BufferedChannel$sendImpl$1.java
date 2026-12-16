package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class BufferedChannel$sendImpl$1 implements Function4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BufferedChannel$sendImpl$1 f91296a = null;

    static {
        f91296a = new BufferedChannel$sendImpl$1();
    }

    public BufferedChannel$sendImpl$1() {
    }

    public final Void a(ChannelSegment r3, int r4, Object r5, long r6) {
        throw new IllegalStateException("unexpected");
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Object r7, Object r8, Object r9, Object r10) {
        return a((ChannelSegment) r7, ((Number) r8).intValue(), r9, ((Number) r10).longValue());
    }
}
