package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LimitedDispatcherKt;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "", "unconfined", "", "r", "(Z)J", "X", "()J", "a0", "()Z", "h0", "Lkotlinx/coroutines/DispatchedTask;", "task", "", "y", "(Lkotlinx/coroutines/DispatchedTask;)V", "K", "(Z)V", CmcdData.STREAM_TYPE_LIVE, "", "parallelism", "", "name", "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "shutdown", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "useCount", "c", "Z", "shared", "Lkotlin/collections/ArrayDeque;", "d", "Lkotlin/collections/ArrayDeque;", "unconfinedQueue", "B", "nextTime", "U", "isUnconfinedLoopActive", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class EventLoop extends CoroutineDispatcher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f91131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f91132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayDeque f91133d;

    public EventLoop() {
    }

    public static /* synthetic */ void O(EventLoop r3, boolean r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        r3.K(r4);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public static /* synthetic */ void n(EventLoop r3, boolean r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        r3.l(r4);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    private final long r(boolean r3) {
        if (r3 == false) goto L5;
        return IjkMediaMeta.AV_CH_WIDE_RIGHT;
    L5:
        return 1;
    }

    protected long B() {
        ArrayDeque r3 = this.f91133d;
        if (r3 != null) goto L6;
        return Long.MAX_VALUE;
    L6:
        if (r3.isEmpty() == false) goto L8;
        return Long.MAX_VALUE;
    L8:
        return 0;
    }

    public final void K(boolean r5) {
        this.f91131b += r(r5);
        if (r5 == true) goto L6;
        this.f91132c = true;
        return;
    }

    public final boolean U() {
        if (this.f91131b < r(true)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean V() {
        ArrayDeque r3 = this.f91133d;
        if (r3 != null) goto L5;
        return true;
    L5:
        return r3.isEmpty();
    }

    public long X() {
        if (a0() == true) goto L6;
        return Long.MAX_VALUE;
    L6:
        return 0;
    }

    public final boolean a0() {
        ArrayDeque r3 = this.f91133d;
        if (r3 != null) goto L5;
        return false;
    L5:
        DispatchedTask r4 = (DispatchedTask) r3.x();
        if (r4 != null) goto L8;
        return false;
    L8:
        r4.run();
        return true;
    }

    public boolean h0() {
        return false;
    }

    public final void l(boolean r5) {
        long r3 = this.f91131b - r(r5);
        this.f91131b = r3;
        if (r3 <= 0) goto L6;
        return;
    L6:
        if (this.f91132c == false) goto L9;
        shutdown();
        return;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int r3, String r4) {
        LimitedDispatcherKt.a(r3);
        return LimitedDispatcherKt.b(this, r4);
    }

    public void shutdown() {
    }

    public final void y(DispatchedTask r3) {
        ArrayDeque r4 = this.f91133d;
        if (r4 != null) goto L5;
        r4 = new ArrayDeque();
        this.f91133d = r4;
    L5:
        r4.addLast(r3);
    }
}
