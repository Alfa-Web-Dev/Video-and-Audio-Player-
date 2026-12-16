package androidx.room;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/room/TransactionExecutor;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "tasks", "Ljava/util/ArrayDeque;", "Ljava/lang/Runnable;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "syncLock", "", "execute", "", "command", "scheduleNext", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class TransactionExecutor implements Executor {

    @Nullable
    private Runnable active;

    @NotNull
    private final Executor executor;

    @NotNull
    private final Object syncLock;

    @NotNull
    private final ArrayDeque<Runnable> tasks;

    public TransactionExecutor(@NotNull Executor r3) {
        Intrinsics.h(r3, "executor");
        this.executor = r3;
        this.tasks = new ArrayDeque();
        this.syncLock = new Object();
    }

    public static /* synthetic */ void a(Runnable r3, TransactionExecutor r4) {
        execute$lambda$1$lambda$0(r3, r4);
    }

    private static final void execute$lambda$1$lambda$0(Runnable r3, TransactionExecutor r4) {
        r3.run();     // Catch: Throwable -> L5
        r4.scheduleNext();
        return;
    L5:
        th = move-exception;
        r4.scheduleNext();
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull final Runnable r4) {
        Intrinsics.h(r4, "command");
        Object r3 = this.syncLock;
        monitor-enter(r3);
        this.tasks.offer(new s(r4, this));     // Catch: Throwable -> L7
        if (this.active != null) goto L9;
        scheduleNext();     // Catch: Throwable -> L7
    L9:
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void scheduleNext() {
        Object r3 = this.syncLock;
        monitor-enter(r3);
        Runnable r4 = this.tasks.poll();     // Catch: Throwable -> L7
        Runnable r5 = r4;     // Catch: Throwable -> L7
        this.active = r5;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        this.executor.execute(r5);     // Catch: Throwable -> L7
    L9:
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
