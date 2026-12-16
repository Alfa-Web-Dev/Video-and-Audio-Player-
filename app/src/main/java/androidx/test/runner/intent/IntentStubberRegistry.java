package androidx.test.runner.intent;

import android.os.Looper;
import androidx.test.internal.util.Checks;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class IntentStubberRegistry {
    private static IntentStubber instance;
    private static AtomicBoolean isLoaded;

    static {
        isLoaded = new AtomicBoolean();
    }

    private IntentStubberRegistry() {
    }

    private static void checkMain() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r3 = true;
    L6:
        Checks.checkState(r3, "Must be called on main thread.");
        return;
    L5:
        r3 = false;
        goto L6
    }

    public static IntentStubber getInstance() {
        checkMain();
        if (instance == null) goto L5;
        boolean r3 = true;
    L6:
        Checks.checkState(r3, "No intent monitor registered! Are you running under an Instrumentation which registers intent monitors?");
        return instance;
    L5:
        r3 = false;
        goto L6
    }

    public static boolean isLoaded() {
        return isLoaded.get();
    }

    public static void load(IntentStubber r3) {
        Checks.checkNotNull(r3, "IntentStubber cannot be null!");
        Checks.checkState(!isLoaded.getAndSet(true), "Intent stubber already registered! Multiple stubbers are notallowedAre you running under an ");
        instance = r3;
    }

    public static synchronized void reset() {
        monitor-enter(IntentStubberRegistry.class);
        instance = null;     // Catch: Throwable -> L8
        isLoaded.set(false);     // Catch: Throwable -> L8
        monitor-exit(IntentStubberRegistry.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
