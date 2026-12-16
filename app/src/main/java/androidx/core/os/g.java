package androidx.core.os;

import android.os.ProfilingManager;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ void a(ProfilingManager r3, Executor r4, Consumer r5) {
        r3.registerForAllProfilingResults(r4, r5);
    }
}
