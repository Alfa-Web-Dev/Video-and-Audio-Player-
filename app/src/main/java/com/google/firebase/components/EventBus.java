package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
class EventBus implements Subscriber, Publisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f41841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f41842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f41843c;

    EventBus(Executor r3) {
        this.f41841a = new HashMap();
        this.f41842b = new ArrayDeque();
        this.f41843c = r3;
    }

    public static /* synthetic */ void c(Map.Entry r3, Event r4) {
        ((EventHandler) r3.getKey()).a(r4);
    }

    private synchronized Set e(Event r3) {
        monitor-enter(this);
        Map r4 = (Map) this.f41841a.get(r3.b());     // Catch: Throwable -> L6
        if (r4 != null) goto L8;
        Set r5 = Collections.EMPTY_SET;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return r5;
    L8:
        r5 = r4.entrySet();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.events.Subscriber
    public void a(Class r3, EventHandler r4) {
        b(r3, this.f41843c, r4);
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized void b(Class r3, Executor r4, EventHandler r5) {
        monitor-enter(this);
        Preconditions.b(r3);     // Catch: Throwable -> L6
        Preconditions.b(r5);     // Catch: Throwable -> L6
        Preconditions.b(r4);     // Catch: Throwable -> L6
        if (this.f41841a.containsKey(r3) == true) goto L8;
        this.f41841a.put(r3, new ConcurrentHashMap());     // Catch: Throwable -> L6
    L8:
        ((ConcurrentHashMap) this.f41841a.get(r3)).put(r5, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void d() {
        monitor-enter(this);
        Queue r3 = this.f41842b;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        this.f41842b = null;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);     // Catch: Throwable -> L6
        if (r3 == null) goto L15;
        Iterator r4 = r3.iterator();
    L13:
        if (r4.hasNext() == false) goto L21;
        f((Event) r4.next());
        goto L13
    L21:
        return;
    L15:
        return;
    L8:
        r3 = null;
    L6:
        th = move-exception;
        throw th;
    }

    public void f(final Event r5) {
        Preconditions.b(r5);
        monitor-enter(this);
        Queue r3 = this.f41842b;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        r3.add(r5);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L9
        Iterator r4 = e(r5).iterator();
    L14:
        if (r4.hasNext() == false) goto L16;
        final Map.Entry r6 = (Map.Entry) r4.next();
        ((Executor) r6.getValue()).execute(new j(r6, r5));
        goto L14
    L16:
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
