package androidx.test.platform.app;

import android.app.Instrumentation;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class InstrumentationRegistry {
    private static final AtomicReference<Bundle> arguments = null;
    private static final AtomicReference<Instrumentation> instrumentationRef = null;

    static {
        instrumentationRef = new AtomicReference(null);
        arguments = new AtomicReference(null);
    }

    private InstrumentationRegistry() {
    }

    public static Bundle getArguments() {
        Bundle r3 = arguments.get();
        if (r3 == null) goto L7;
        return new Bundle(r3);
    L7:
        throw new IllegalStateException("No instrumentation arguments registered! Are you running under an Instrumentation which registers arguments?");
    }

    public static Instrumentation getInstrumentation() {
        Instrumentation r3 = instrumentationRef.get();
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("No instrumentation registered! Must run under a registering instrumentation.");
    }

    public static void registerInstance(Instrumentation r3, Bundle r4) {
        instrumentationRef.set(r3);
        arguments.set(new Bundle(r4));
    }
}
