package androidx.core.os;

import android.os.Bundle;
import android.os.ProfilingManager;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ void a(ProfilingManager r3, int r4, Bundle r5, String r6, android.os.CancellationSignal r7, Executor r8, Consumer r9) {
        r3.requestProfiling(r4, r5, r6, r7, r8, r9);
    }
}
