package com.mbridge.msdk.foundation.download.core;

/* JADX INFO: loaded from: classes5.dex */
public class ExecutorManager {
    private static ExecutorManager instance;
    private final ExecutorSupplier executorSupplier;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.download.core.ExecutorManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ClassHolder {
        private static final ExecutorManager EXECUTOR_MANAGER = null;

        static {
            EXECUTOR_MANAGER = new ExecutorManager(null);
        }

        private ClassHolder() {
        }

        static /* synthetic */ ExecutorManager access$000() {
            return EXECUTOR_MANAGER;
        }
    }

    static {
    }

    /* synthetic */ ExecutorManager(AnonymousClass1 r3) {
        this();
    }

    public static ExecutorManager getInstance() {
        return ClassHolder.access$000();
    }

    public static void shutDown() {
        if (instance == null) goto L6;
        instance = null;
        return;
    }

    public ExecutorSupplier getExecutorSupplier() {
        return this.executorSupplier;
    }

    private ExecutorManager() {
        this.executorSupplier = new DefaultExecutorSupplier();
    }
}
