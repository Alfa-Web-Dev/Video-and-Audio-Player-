package dagger.hilt.android.internal.managers;

import dagger.hilt.internal.GeneratedComponentManager;

/* JADX INFO: loaded from: classes6.dex */
public final class ApplicationComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f81574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f81575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentSupplier f81576c;

    public ApplicationComponentManager(ComponentSupplier r3) {
        this.f81575b = new Object();
        this.f81576c = r3;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public Object g3() {
        if (this.f81574a != null) goto L16;
        Object r3 = this.f81575b;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f81574a != null) goto L11;
        this.f81574a = this.f81576c.get();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return this.f81574a;
    }
}
