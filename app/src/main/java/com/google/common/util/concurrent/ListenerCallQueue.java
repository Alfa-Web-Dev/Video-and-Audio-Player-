package com.google.common.util.concurrent;

import androidx.core.app.NotificationCompat;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
final class ListenerCallQueue<L> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f38253b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f38254a;

    interface Event<L> {
        void a(Object r3);
    }

    private static final class PerListenerQueue<L> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f38255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f38256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Queue f38257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Queue f38258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f38259e;

        synchronized void a(Event r3, Object r4) {
            monitor-enter(this);
            this.f38257c.add(r3);     // Catch: Throwable -> L6
            this.f38258d.add(r4);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        void b() {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.f38259e == true) goto L8;
            boolean r3 = true;
            this.f38259e = true;     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);     // Catch: Throwable -> L6
            if (r3 == true) goto L25;
            return;
        L25:
            this.f38256b.execute(this);     // Catch: RuntimeException -> L13
            return;
        L13:
            e = move-exception;
            monitor-enter(this);
            this.f38259e = false;     // Catch: Throwable -> L19
            ListenerCallQueue.a().log(Level.SEVERE, "Exception while running callbacks for " + this.f38255a + " on " + this.f38256b, e);
            throw e;
        L19:
            th = move-exception;
            throw th;
        L8:
            r3 = false;
            goto L9
        }

        @Override // java.lang.Runnable
        public void run() {
        L2:
            boolean r3 = true;
            monitor-enter(this);     // Catch: Throwable -> L16
            Preconditions.z(this.f38259e);     // Catch: Throwable -> L11
            Event r4 = (Event) this.f38257c.poll();     // Catch: Throwable -> L11
            Object r5 = this.f38258d.poll();     // Catch: Throwable -> L11
            if (r4 == null) goto L6;
            monitor-exit(this);     // Catch: Throwable -> L11
            r4.a(this.f38255a);     // Catch: Throwable -> L16 RuntimeException -> L18
        L18:
            e = move-exception;
            ListenerCallQueue.a().log(Level.SEVERE, "Exception while executing callback: " + this.f38255a + " " + r5, e);     // Catch: Throwable -> L16
            goto L2
        L6:
            this.f38259e = false;     // Catch: Throwable -> L11
            monitor-exit(this);     // Catch: Throwable -> L9
            return;
        L9:
            Throwable th = th;
            boolean r6 = false;
        L42:
            monitor-exit(this);     // Catch: Throwable -> L25
            throw th;     // Catch: Throwable -> L23
        L23:
            th = move-exception;
            boolean r8 = r6;
            th = th;
            r3 = r8;
        L27:
            if (r3 == false) goto L35;
            monitor-enter(this);
            this.f38259e = false;     // Catch: Throwable -> L32
            monitor-exit(this);     // Catch: Throwable -> L32
        L32:
            th = move-exception;
            throw th;
        L35:
            throw th;
        L25:
            th = th;
        L11:
            th = move-exception;
            r6 = true;
            th = th;
        L16:
            th = th;
            goto L27
        }
    }

    static {
        f38253b = Logger.getLogger(ListenerCallQueue.class.getName());
    }

    static /* synthetic */ Logger a() {
        return f38253b;
    }

    private void d(Event r4, Object r5) {
        Preconditions.u(r4, NotificationCompat.CATEGORY_EVENT);
        Preconditions.u(r5, "label");
        List r3 = this.f38254a;
        monitor-enter(r3);
        Iterator r6 = this.f38254a.iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        ((PerListenerQueue) r6.next()).a(r4, r5);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void b() {
        int r3 = 0;
    L4:
        if (r3 >= this.f38254a.size()) goto L6;
        ((PerListenerQueue) this.f38254a.get(r3)).b();
        r3 = r3 + 1;
        goto L4
    }

    public void c(Event r3) {
        d(r3, r3);
    }
}
