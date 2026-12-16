package ads_mobile_sdk;

import com.google.common.util.concurrent.AbstractListeningExecutorService;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f10 extends AbstractListeningExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f4202a;

    public f10(AbstractExecutorService r3) {
        Intrinsics.h(r3, "delegate");
        this.f4202a = r3;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r3, TimeUnit r4) {
        Intrinsics.h(r4, "unit");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        Intrinsics.h(r3, "runnable");
        this.f4202a.execute(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
