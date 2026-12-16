package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final enum DirectExecutor extends Enum<DirectExecutor> implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DirectExecutor f38193a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ DirectExecutor[] f38194b = null;

    static {
        f38193a = new DirectExecutor("INSTANCE", 0);
        f38194b = d();
    }

    private DirectExecutor(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ DirectExecutor[] d() {
        return new DirectExecutor[]{f38193a};
    }

    public static DirectExecutor valueOf(String r3) {
        return (DirectExecutor) Enum.valueOf(DirectExecutor.class, r3);
    }

    public static DirectExecutor[] values() {
        return (DirectExecutor[]) f38194b.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        r3.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
