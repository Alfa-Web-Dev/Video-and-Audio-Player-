package androidx.test.runner.intent;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class IntentMonitorRegistry {
    private static final AtomicReference<IntentMonitor> monitorRef = null;

    static {
        monitorRef = new AtomicReference(null);
    }

    private IntentMonitorRegistry() {
    }

    public static IntentMonitor getInstance() {
        IntentMonitor r3 = monitorRef.get();
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("No intent monitor registered! Are you running under an Instrumentation which registers intent monitors?");
    }

    public static void registerInstance(IntentMonitor r3) {
        monitorRef.set(r3);
    }
}
