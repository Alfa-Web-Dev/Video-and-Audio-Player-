package androidx.core.os;

import android.os.ProfilingManager;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ void a(ProfilingManager r3, Consumer r4) {
        r3.unregisterForAllProfilingResults(r4);
    }
}
