package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseExecutors {

    private static final enum DirectExecutor extends Enum<DirectExecutor> implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DirectExecutor f41891a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ DirectExecutor[] f41892b = null;

        static {
            f41891a = new DirectExecutor("INSTANCE", 0);
            f41892b = d();
        }

        private DirectExecutor(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ DirectExecutor[] d() {
            return new DirectExecutor[]{f41891a};
        }

        public static DirectExecutor valueOf(String r3) {
            return (DirectExecutor) Enum.valueOf(DirectExecutor.class, r3);
        }

        public static DirectExecutor[] values() {
            return (DirectExecutor[]) f41892b.clone();
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r3) {
            r3.run();
        }
    }

    public static Executor a() {
        return DirectExecutor.f41891a;
    }

    public static Executor b(Executor r3) {
        return new SequentialExecutor(r3);
    }
}
