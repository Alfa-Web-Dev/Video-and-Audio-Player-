package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001ax\u0010\u0017\u001a\u00020\u0016\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002O\b\u0002\u0010\u0015\u001aI\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#\"\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010,\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)\"\u0014\u00100\u001a\u00020-8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u0014\u00106\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/\"\u0014\u00108\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/\"\u0014\u0010:\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010/\"\u0014\u0010<\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010/\"\u0014\u0010>\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010/\"\u001a\u0010B\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010A\"\u0014\u0010D\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010/\"\u0014\u0010F\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010/\"\u0014\u0010H\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010/\"\u0014\u0010J\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010/\"\u0014\u0010L\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010/\"\u0014\u0010N\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010/\"\u0014\u0010P\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010/¨\u0006Q"}, d2 = {ExifInterface.LONGITUDE_EAST, "Lkotlin/reflect/KFunction2;", "", "Lkotlinx/coroutines/channels/ChannelSegment;", "y", "()Lkotlin/reflect/KFunction;", "id", "prev", "x", "(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", "T", "Lkotlinx/coroutines/CancellableContinuation;", "value", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "", "B", "(Lkotlinx/coroutines/CancellableContinuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Z", "", "capacity", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(I)J", "counter", "closeStatus", "w", "(JI)J", "pauseEB", "v", "(JZ)J", "", "a", "Lkotlinx/coroutines/channels/ChannelSegment;", "NULL_SEGMENT", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "SEGMENT_SIZE", "c", "EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS", "Lkotlinx/coroutines/internal/Symbol;", "d", "Lkotlinx/coroutines/internal/Symbol;", "BUFFERED", "e", "IN_BUFFER", "f", "RESUMING_BY_RCV", "g", "RESUMING_BY_EB", CmcdData.STREAMING_FORMAT_HLS, "POISONED", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "DONE_RCV", "j", "INTERRUPTED_SEND", CampaignEx.JSON_KEY_AD_K, "INTERRUPTED_RCV", CmcdData.STREAM_TYPE_LIVE, "z", "()Lkotlinx/coroutines/internal/Symbol;", "CHANNEL_CLOSED", CmcdData.OBJECT_TYPE_MANIFEST, "SUSPEND", "n", "SUSPEND_NO_WAITER", "o", "FAILED", "p", "NO_RECEIVE_RESULT", CampaignEx.JSON_KEY_AD_Q, "CLOSE_HANDLER_CLOSED", "r", "CLOSE_HANDLER_INVOKED", CmcdData.STREAMING_FORMAT_SS, "NO_CLOSE_CAUSE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BufferedChannelKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ChannelSegment f91297a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f91298b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f91299c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Symbol f91300d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Symbol f91301e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Symbol f91302f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Symbol f91303g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Symbol f91304h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Symbol f91305i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Symbol f91306j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Symbol f91307k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Symbol f91308l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Symbol f91309m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Symbol f91310n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Symbol f91311o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Symbol f91312p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Symbol f91313q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Symbol f91314r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Symbol f91315s = null;

    static {
        f91297a = new ChannelSegment(-1, null, null, 0);
        f91298b = SystemPropsKt.g("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        f91299c = SystemPropsKt.g("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
        f91300d = new Symbol("BUFFERED");
        f91301e = new Symbol("SHOULD_BUFFER");
        f91302f = new Symbol("S_RESUMING_BY_RCV");
        f91303g = new Symbol("RESUMING_BY_EB");
        f91304h = new Symbol("POISONED");
        f91305i = new Symbol("DONE_RCV");
        f91306j = new Symbol("INTERRUPTED_SEND");
        f91307k = new Symbol("INTERRUPTED_RCV");
        f91308l = new Symbol("CHANNEL_CLOSED");
        f91309m = new Symbol("SUSPEND");
        f91310n = new Symbol("SUSPEND_NO_WAITER");
        f91311o = new Symbol("FAILED");
        f91312p = new Symbol("NO_RECEIVE_RESULT");
        f91313q = new Symbol("CLOSE_HANDLER_CLOSED");
        f91314r = new Symbol("CLOSE_HANDLER_INVOKED");
        f91315s = new Symbol("NO_CLOSE_CAUSE");
    }

    private static final long A(int r3) {
        if (r3 != 0) goto L4;
        return 0;
    L4:
        if (r3 != Integer.MAX_VALUE) goto L6;
        return Long.MAX_VALUE;
    L6:
        return r3;
    }

    private static final boolean B(CancellableContinuation r3, Object r4, Function3 r5) {
        Object r6 = r3.x(r4, null, r5);
        if (r6 == null) goto L6;
        r3.r(r6);
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean C(CancellableContinuation r3, Object r4, Function3 r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = null;
    L6:
        return B(r3, r4, r5);
    }

    public static final /* synthetic */ long a(long r3, boolean r4) {
        return v(r3, r4);
    }

    public static final /* synthetic */ long b(long r3, int r4) {
        return w(r3, r4);
    }

    public static final /* synthetic */ ChannelSegment c(long r3, ChannelSegment r4) {
        return x(r3, r4);
    }

    public static final /* synthetic */ Symbol d() {
        return f91313q;
    }

    public static final /* synthetic */ Symbol e() {
        return f91314r;
    }

    public static final /* synthetic */ Symbol f() {
        return f91305i;
    }

    public static final /* synthetic */ int g() {
        return f91299c;
    }

    public static final /* synthetic */ Symbol h() {
        return f91311o;
    }

    public static final /* synthetic */ Symbol i() {
        return f91307k;
    }

    public static final /* synthetic */ Symbol j() {
        return f91306j;
    }

    public static final /* synthetic */ Symbol k() {
        return f91301e;
    }

    public static final /* synthetic */ Symbol l() {
        return f91315s;
    }

    public static final /* synthetic */ Symbol m() {
        return f91312p;
    }

    public static final /* synthetic */ ChannelSegment n() {
        return f91297a;
    }

    public static final /* synthetic */ Symbol o() {
        return f91304h;
    }

    public static final /* synthetic */ Symbol p() {
        return f91303g;
    }

    public static final /* synthetic */ Symbol q() {
        return f91302f;
    }

    public static final /* synthetic */ Symbol r() {
        return f91309m;
    }

    public static final /* synthetic */ Symbol s() {
        return f91310n;
    }

    public static final /* synthetic */ long t(int r3) {
        return A(r3);
    }

    public static final /* synthetic */ boolean u(CancellableContinuation r3, Object r4, Function3 r5) {
        return B(r3, r4, r5);
    }

    private static final long v(long r3, boolean r4) {
        if (r4 == false) goto L4;
        long r5 = 4611686018427387904L;
    L6:
        return r5 + r3;
    L4:
        r5 = 0;
        goto L6
    }

    private static final long w(long r3, int r4) {
        return (((long) r4) << 60) + r3;
    }

    private static final ChannelSegment x(long r6, ChannelSegment r8) {
        return new ChannelSegment(r6, r8, r8.y(), 0);
    }

    public static final KFunction y() {
        return BufferedChannelKt$createSegmentFunction$1.f91316b;
    }

    public static final Symbol z() {
        return f91308l;
    }
}
