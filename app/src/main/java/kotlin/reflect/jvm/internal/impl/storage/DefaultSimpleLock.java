package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultSimpleLock implements SimpleLock {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f90165b;

    public DefaultSimpleLock(Lock r3) {
        Intrinsics.h(r3, "lock");
        this.f90165b = r3;
    }

    protected final Lock a() {
        return this.f90165b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void lock() {
        this.f90165b.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void unlock() {
        this.f90165b.unlock();
    }

    public /* synthetic */ DefaultSimpleLock(Lock r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = new ReentrantLock();
    L5:
        this(r3);
    }
}
