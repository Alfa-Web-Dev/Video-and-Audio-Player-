package org.junit.experimental;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.junit.runner.Computer;
import org.junit.runners.model.RunnerScheduler;

/* JADX INFO: loaded from: classes6.dex */
public class ParallelComputer extends Computer {

    /* JADX INFO: renamed from: org.junit.experimental.ParallelComputer$1, reason: invalid class name */
    final class AnonymousClass1 implements RunnerScheduler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f99265a;

        @Override // org.junit.runners.model.RunnerScheduler
        public void a(Runnable r3) {
            this.f99265a.submit(r3);
        }

        @Override // org.junit.runners.model.RunnerScheduler
        public void b() {
            this.f99265a.shutdown();     // Catch: InterruptedException -> L4
            this.f99265a.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);     // Catch: InterruptedException -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace(System.err);
        }
    }
}
