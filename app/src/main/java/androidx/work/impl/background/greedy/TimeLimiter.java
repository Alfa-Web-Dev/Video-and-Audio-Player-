package androidx.work.impl.background.greedy;

import androidx.work.RunnableScheduler;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkLauncher;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/work/impl/background/greedy/TimeLimiter;", "", "runnableScheduler", "Landroidx/work/RunnableScheduler;", "launcher", "Landroidx/work/impl/WorkLauncher;", "timeoutMs", "", "(Landroidx/work/RunnableScheduler;Landroidx/work/impl/WorkLauncher;J)V", "lock", "tracked", "", "Landroidx/work/impl/StartStopToken;", "Ljava/lang/Runnable;", "cancel", "", BidResponsed.KEY_TOKEN, "track", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class TimeLimiter {

    @NotNull
    private final WorkLauncher launcher;

    @NotNull
    private final Object lock;

    @NotNull
    private final RunnableScheduler runnableScheduler;
    private final long timeoutMs;

    @NotNull
    private final Map<StartStopToken, Runnable> tracked;

    @JvmOverloads
    public TimeLimiter(@NotNull RunnableScheduler r9, @NotNull WorkLauncher r10) {
        Intrinsics.h(r9, "runnableScheduler");
        Intrinsics.h(r10, "launcher");
        long r4 = 0;
        this(r9, r10, r4, 4, null);
    }

    public static /* synthetic */ void a(TimeLimiter r3, StartStopToken r4) {
        track$lambda$0(r3, r4);
    }

    private static final void track$lambda$0(TimeLimiter r3, StartStopToken r4) {
        Intrinsics.h(r3, "this$0");
        Intrinsics.h(r4, "$token");
        r3.launcher.stopWork(r4, 3);
    }

    public final void cancel(@NotNull StartStopToken r3) {
        Intrinsics.h(r3, BidResponsed.KEY_TOKEN);
        Object r4 = this.lock;
        monitor-enter(r4);
        Runnable r5 = this.tracked.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(r4);
        if (r5 == null) goto L14;
        this.runnableScheduler.cancel(r5);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void track(@NotNull final StartStopToken r4) {
        Intrinsics.h(r4, BidResponsed.KEY_TOKEN);
        Runnable r3 = new a(this, r4);
        Object r5 = this.lock;
        monitor-enter(r5);
        Runnable r6 = this.tracked.put(r4, r3);     // Catch: Throwable -> L8
        monitor-exit(r5);
        this.runnableScheduler.scheduleWithDelay(this.timeoutMs, r3);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @JvmOverloads
    public TimeLimiter(@NotNull RunnableScheduler r3, @NotNull WorkLauncher r4, long r5) {
        Intrinsics.h(r3, "runnableScheduler");
        Intrinsics.h(r4, "launcher");
        this.runnableScheduler = r3;
        this.launcher = r4;
        this.timeoutMs = r5;
        this.lock = new Object();
        this.tracked = new LinkedHashMap();
    }

    public /* synthetic */ TimeLimiter(RunnableScheduler r3, WorkLauncher r4, long r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = TimeUnit.MINUTES.toMillis(90);
    L5:
        this(r3, r4, r5);
    }
}
