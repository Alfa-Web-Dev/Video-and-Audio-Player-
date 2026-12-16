package com.mbridge.msdk.thrid.okhttp.internal;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f56357a;

    public b(String r3, Object... r4) {
        this.f56357a = c.a(r3, r4);
    }

    protected abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        String r3 = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f56357a);
        b();     // Catch: Throwable -> L6
        Thread.currentThread().setName(r3);
        return;
    L6:
        th = move-exception;
        Thread.currentThread().setName(r3);
        throw th;
    }
}
