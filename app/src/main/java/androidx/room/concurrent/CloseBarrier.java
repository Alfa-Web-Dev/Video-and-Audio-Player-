package androidx.room.concurrent;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\f\u001a\u00060\rj\u0002`\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0019"}, d2 = {"Landroidx/room/concurrent/CloseBarrier;", "", "Landroidx/room/concurrent/SynchronizedObject;", "closeAction", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "blockers", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "closeInitiated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isClosed", "", "()Z", "block", "block$room_runtime_release", "unblock", "unblock$room_runtime_release", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "close$room_runtime_release", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class CloseBarrier {

    @NotNull
    private final AtomicInteger blockers;

    @NotNull
    private final Function0<Unit> closeAction;

    @NotNull
    private final AtomicBoolean closeInitiated;

    public CloseBarrier(@NotNull Function0<Unit> r3) {
        Intrinsics.h(r3, "closeAction");
        this.closeAction = r3;
        this.blockers = new AtomicInteger(0);
        this.closeInitiated = new AtomicBoolean(false);
    }

    private final boolean isClosed() {
        return this.closeInitiated.get();
    }

    public final boolean block$room_runtime_release() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (isClosed() == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        this.blockers.incrementAndGet();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }

    public final void close$room_runtime_release() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.closeInitiated.compareAndSet(false, true) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Unit r3 = Unit.f86163a;     // Catch: Throwable -> L14
        monitor-exit(this);
        AtomicInteger r4 = this.blockers;
    L11:
        if (r4.get() != 0) goto L11;
        this.closeAction.invoke();
    }

    public final void unblock$room_runtime_release() {
        monitor-enter(this);
        this.blockers.decrementAndGet();     // Catch: Throwable -> L8
        if (this.blockers.get() < 0) goto L11;
        Unit r3 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Unbalanced call to unblock() detected.");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
