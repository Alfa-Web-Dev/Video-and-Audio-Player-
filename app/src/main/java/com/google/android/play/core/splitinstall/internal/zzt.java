package com.google.android.play.core.splitinstall.internal;

import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Set f34753a;

    public zzt() {
        this.f34753a = new HashSet();
    }

    public final synchronized void a(StateUpdatedListener r3) {
        monitor-enter(this);
        this.f34753a.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void b(StateUpdatedListener r3) {
        monitor-enter(this);
        this.f34753a.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void c(Object r3) {
        monitor-enter(this);
        Iterator r4 = this.f34753a.iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        ((StateUpdatedListener) r4.next()).a(r3);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
