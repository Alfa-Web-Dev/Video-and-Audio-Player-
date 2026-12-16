package cz.msebera.android.httpclient.pool;

import cz.msebera.android.httpclient.pool.PoolEntry;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
abstract class RouteSpecificPool<T, C, E extends PoolEntry<T, C>> {
    private final LinkedList<E> available;
    private final Set<E> leased;
    private final LinkedList<Future<E>> pending;
    private final T route;

    RouteSpecificPool(T r3) {
        this.route = r3;
        this.leased = new HashSet();
        this.available = new LinkedList();
        this.pending = new LinkedList();
    }

    public E add(C r3) {
        E r4 = (E) createEntry(r3);
        this.leased.add(r4);
        return r4;
    }

    protected abstract E createEntry(C r3);

    public void free(E r3, boolean r4) {
        Args.notNull(r3, "Pool entry");
        Asserts.check(this.leased.remove(r3), "Entry %s has not been leased from this pool", r3);
        if (r4 == false) goto L6;
        this.available.addFirst(r3);
        return;
    }

    public int getAllocatedCount() {
        return this.available.size() + this.leased.size();
    }

    public int getAvailableCount() {
        return this.available.size();
    }

    public E getFree(Object r4) {
        if (this.available.isEmpty() == true) goto L19;
        if (r4 == null) goto L12;
        Iterator<E> r3 = this.available.iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        E r5 = r3.next();
        if (r4.equals(r5.getState()) == false) goto L7;
        r3.remove();
        this.leased.add(r5);
        return r5;
    L12:
        Iterator<E> r6 = this.available.iterator();
    L14:
        if (r6.hasNext() == false) goto L27;
        E r7 = r6.next();
        if (r7.getState() != null) goto L14;
        r6.remove();
        this.leased.add(r7);
        return r7;
    L27:
        return null;
    L19:
        return null;
    }

    public E getLastUsed() {
        if (this.available.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.available.getLast();
    }

    public int getLeasedCount() {
        return this.leased.size();
    }

    public int getPendingCount() {
        return this.pending.size();
    }

    public final T getRoute() {
        return this.route;
    }

    public Future<E> nextPending() {
        return this.pending.poll();
    }

    public void queue(Future<E> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.pending.add(r3);
    }

    public boolean remove(E r3) {
        Args.notNull(r3, "Pool entry");
        if (this.available.remove(r3) == false) goto L5;
        return true;
    L5:
        if (this.leased.remove(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public void shutdown() {
        Iterator<Future<E>> r3 = this.pending.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().cancel(true);
        goto L4
    L6:
        this.pending.clear();
        Iterator<E> r4 = this.available.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r4.next().close();
        goto L8
    L10:
        this.available.clear();
        Iterator<E> r5 = this.leased.iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        r5.next().close();
        goto L12
    L14:
        this.leased.clear();
    }

    public String toString() {
        return "[route: " + this.route + "][leased: " + this.leased.size() + "][available: " + this.available.size() + "][pending: " + this.pending.size() + "]";
    }

    public void unqueue(Future<E> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.pending.remove(r3);
    }
}
