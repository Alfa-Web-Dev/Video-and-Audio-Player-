package com.unity3d.services.core.misc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Observable<T> {
    private final List<IObserver<T>> _observers;

    public Observable() {
        this._observers = new ArrayList();
    }

    protected synchronized void notifyObservers(T r3) {
        monitor-enter(this);
        Iterator<IObserver<T>> r4 = this._observers.iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        r4.next().updated(r3);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void registerObserver(IObserver<T> r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this._observers.contains(r3) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this._observers.add(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized void unregisterObserver(IObserver<T> r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this._observers.contains(r3) == false) goto L9;
        this._observers.remove(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }
}
