package kotlinx.coroutines.internal;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006*\f\b\u0000\u0010\t\"\u00020\b2\u00020\b*\u001e\b\u0000\u0010\f\u001a\u0004\b\u0000\u0010\n\"\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\u0012\u0004\u0012\u00028\u00000\u000b¨\u0006\r"}, d2 = {"Ljava/util/concurrent/Executor;", "executor", "", "a", "(Ljava/util/concurrent/Executor;)Z", "Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Method;", "REMOVE_FUTURE_ON_CANCEL", "Ljava/util/concurrent/locks/ReentrantLock;", "ReentrantLock", "T", "Ljava/util/concurrent/atomic/AtomicReference;", "WorkaroundAtomicReference", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConcurrentKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Method f92632a = null;

    static {
        Method r3 = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", new Class[]{Boolean.TYPE});     // Catch: Throwable -> L4
    L5:
        f92632a = r3;
        return;
    L4:
        r3 = null;
        goto L5
    }

    public static final boolean a(Executor r3) {
    L15:
        return false;
    L4:
        if ((r3 instanceof ScheduledThreadPoolExecutor) == false) goto L6;
        ScheduledThreadPoolExecutor r4 = (ScheduledThreadPoolExecutor) r3;     // Catch: Throwable -> L15
    L7:
        if (r4 != null) goto L9;
        return false;
    L9:
        Method r5 = f92632a;     // Catch: Throwable -> L15
        if (r5 != null) goto L12;
        return false;
    L12:
        r5.invoke(r4, new Object[]{Boolean.TRUE});     // Catch: Throwable -> L15
        return true;
    L6:
        r4 = null;
        goto L7
    }
}
