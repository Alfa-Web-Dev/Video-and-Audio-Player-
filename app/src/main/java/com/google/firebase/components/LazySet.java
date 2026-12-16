package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
class LazySet<T> implements Provider<Set<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f41847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set f41848b;

    LazySet(Collection r3) {
        this.f41848b = null;
        this.f41847a = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f41847a.addAll(r3);
    }

    static LazySet b(Collection r3) {
        return new LazySet((Set) r3);
    }

    private synchronized void d() {
        monitor-enter(this);
        Iterator r3 = this.f41847a.iterator();     // Catch: Throwable -> L7
    L5:
        if (r3.hasNext() == false) goto L9;
        Provider r4 = (Provider) r3.next();     // Catch: Throwable -> L7
        this.f41848b.add(r4.get());     // Catch: Throwable -> L7
        goto L5
    L9:
        this.f41847a = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    synchronized void a(Provider r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f41848b != null) goto L8;
        this.f41847a.add(r3);     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return;
    L8:
        this.f41848b.add(r3.get());     // Catch: Throwable -> L6
        goto L9
    }

    public Set c() {
        if (this.f41848b != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (this.f41848b != null) goto L10;
        this.f41848b = Collections.newSetFromMap(new ConcurrentHashMap());     // Catch: Throwable -> L8
        d();     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return Collections.unmodifiableSet(this.f41848b);
    }

    @Override // com.google.firebase.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
