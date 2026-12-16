package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BufferedChannelKt$createSegmentFunction$1 extends FunctionReferenceImpl implements Function2<Long, ChannelSegment<Object>, ChannelSegment<Object>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BufferedChannelKt$createSegmentFunction$1 f91316b = null;

    static {
        f91316b = new BufferedChannelKt$createSegmentFunction$1();
    }

    BufferedChannelKt$createSegmentFunction$1() {
        super(2, BufferedChannelKt.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    public final ChannelSegment a(long r3, ChannelSegment r4) {
        return BufferedChannelKt.c(r3, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        return a(((Number) r3).longValue(), (ChannelSegment) r4);
    }
}
