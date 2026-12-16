package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class CancellableSimpleLock extends DefaultSimpleLock {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f90163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f90164d;

    public CancellableSimpleLock(Lock r3, Runnable r4, Function1 r5) {
        Intrinsics.h(r3, "lock");
        Intrinsics.h(r4, "checkCancelled");
        Intrinsics.h(r5, "interruptedExceptionHandler");
        super(r3);
        this.f90163c = r4;
        this.f90164d = r5;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.DefaultSimpleLock, kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void lock() {
    L11:
    L6:
        e = move-exception;
        this.f90164d.invoke(e);
        return;
    L3:
        if (a().tryLock(50, TimeUnit.MILLISECONDS) == true) goto L8;
        this.f90163c.run();     // Catch: InterruptedException -> L6
        goto L11
    }

    public CancellableSimpleLock(Runnable r3, Function1 r4) {
        Intrinsics.h(r3, "checkCancelled");
        Intrinsics.h(r4, "interruptedExceptionHandler");
        this(new ReentrantLock(), r3, r4);
    }
}
