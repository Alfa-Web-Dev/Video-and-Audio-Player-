package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
final class SubscriberMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f53236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f53237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f53238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f53239d;

    SubscriberMethod(Method r3, ThreadMode r4, Class<?> r5) {
        this.f53236a = r3;
        this.f53237b = r4;
        this.f53238c = r5;
    }

    private synchronized void a() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f53239d != null) goto L9;
        StringBuilder r3 = new StringBuilder(64);     // Catch: Throwable -> L7
        r3.append(this.f53236a.getDeclaringClass().getName());     // Catch: Throwable -> L7
        r3.append('#');     // Catch: Throwable -> L7
        r3.append(this.f53236a.getName());     // Catch: Throwable -> L7
        r3.append('(');     // Catch: Throwable -> L7
        r3.append(this.f53238c.getName());     // Catch: Throwable -> L7
        this.f53239d = r3.toString();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof SubscriberMethod) == false) goto L6;
        a();
        return this.f53239d.equals(((SubscriberMethod) r3).f53239d);
    L6:
        return false;
    }

    public int hashCode() {
        return this.f53236a.hashCode();
    }
}
