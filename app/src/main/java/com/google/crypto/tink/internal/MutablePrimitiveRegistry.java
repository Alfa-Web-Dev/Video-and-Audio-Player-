package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeysetHandleInterface;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MutablePrimitiveRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static MutablePrimitiveRegistry f39143b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f39144a;

    static {
        f39143b = new MutablePrimitiveRegistry();
    }

    MutablePrimitiveRegistry() {
        this.f39144a = new AtomicReference(PrimitiveRegistry.d().d());
    }

    public static MutablePrimitiveRegistry b() {
        return f39143b;
    }

    public Object a(Key r3, Class r4) {
        return ((PrimitiveRegistry) this.f39144a.get()).f(r3, r4);
    }

    public synchronized void c(PrimitiveConstructor r3) {
        monitor-enter(this);
        PrimitiveRegistry r4 = PrimitiveRegistry.e((PrimitiveRegistry) this.f39144a.get()).e(r3).d();     // Catch: Throwable -> L6
        this.f39144a.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void d(PrimitiveWrapper r3) {
        monitor-enter(this);
        PrimitiveRegistry r4 = PrimitiveRegistry.e((PrimitiveRegistry) this.f39144a.get()).f(r3).d();     // Catch: Throwable -> L6
        this.f39144a.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public Object e(KeysetHandleInterface r3, Class r4) {
        return ((PrimitiveRegistry) this.f39144a.get()).h(r3, r4);
    }
}
