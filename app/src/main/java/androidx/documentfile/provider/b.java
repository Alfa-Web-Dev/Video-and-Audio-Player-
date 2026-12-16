package androidx.documentfile.provider;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ void a(ExecutorService r5) {
        if (r5 == ForkJoinPool.commonPool()) goto L26;
        boolean r3 = r5.isTerminated();
        if (r3 == true) goto L24;
        r5.shutdown();
        boolean r4 = false;
    L8:
        if (r3 == true) goto L13;
        r3 = r5.awaitTermination(1, TimeUnit.DAYS);     // Catch: InterruptedException -> L11
    L11:
        if (r4 == true) goto L8;
        r5.shutdownNow();
        r4 = true;
        goto L8
    L13:
        if (r4 == false) goto L25;
        Thread.currentThread().interrupt();
        return;
    L25:
        return;
    L24:
        return;
    }
}
