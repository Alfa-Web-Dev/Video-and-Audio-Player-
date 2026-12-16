package org.chromium.net.impl;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes7.dex */
final class zzeb implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f98195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f98196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f98197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f98198d;

    zzeb(Executor r3) {
        this.f98196b = new zzea(this);
        this.f98197c = new ArrayDeque();
        this.f98195a = r3;
    }

    public static /* synthetic */ void a(zzeb r3) {
        r3.b();
    }

    private final void b() {
        ArrayDeque r3 = this.f98197c;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f98198d == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        Runnable r4 = (Runnable) r3.pollFirst();     // Catch: Throwable -> L8
        if (r4 == null) goto L13;
        boolean r5 = true;
    L14:
        this.f98198d = r5;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
    L16:
        if (r4 == null) goto L41;
        r4.run();     // Catch: Throwable -> L29
        monitor-enter(r3);
        r4 = (Runnable) r3.pollFirst();     // Catch: Throwable -> L26
        if (r4 == null) goto L22;
        boolean r6 = true;
    L23:
        this.f98198d = r6;     // Catch: Throwable -> L26
        monitor-exit(r3);     // Catch: Throwable -> L26
        goto L16
    L22:
        r6 = false;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        monitor-enter(this.f98197c);
        this.f98198d = false;     // Catch: Throwable -> L35
        this.f98195a.execute(this.f98196b);     // Catch: Throwable -> L35 RejectedExecutionException -> L44
    L37:
        throw th;
    L35:
        th = move-exception;
        throw th;
    L41:
        return;
    L13:
        r5 = false;
        goto L14
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        ArrayDeque r4 = this.f98197c;
        monitor-enter(r4);
        r4.addLast(r3);     // Catch: Throwable -> L7
        this.f98195a.execute(this.f98196b);     // Catch: Throwable -> L7 RejectedExecutionException -> L9
    L10:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L9:
        this.f98197c.removeLast();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }
}
