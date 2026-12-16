package org.apache.http.impl.conn.tsccm;

import java.io.IOException;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.conn.params.ConnPerRoute;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class RouteSpecificPool {
    protected final ConnPerRoute connPerRoute;
    protected final LinkedList<BasicPoolEntry> freeEntries;
    private final Log log;

    @Deprecated
    protected final int maxEntries;
    protected int numEntries;
    protected final HttpRoute route;
    protected final Queue<WaitingThread> waitingThreads;

    @Deprecated
    public RouteSpecificPool(HttpRoute r3, int r4) {
        this.log = LogFactory.getLog(getClass());
        this.route = r3;
        this.maxEntries = r4;
        this.connPerRoute = new AnonymousClass1(this);
        this.freeEntries = new LinkedList();
        this.waitingThreads = new LinkedList();
        this.numEntries = 0;
    }

    public BasicPoolEntry allocEntry(Object r4) {
        if (this.freeEntries.isEmpty() == true) goto L14;
        LinkedList<BasicPoolEntry> r3 = this.freeEntries;
        ListIterator<BasicPoolEntry> r5 = r3.listIterator(r3.size());
    L6:
        if (r5.hasPrevious() == false) goto L14;
        BasicPoolEntry r6 = r5.previous();
        if (r6.getState() == null) goto L11;
        if (LangUtils.equals(r4, r6.getState()) == false) goto L6;
    L11:
        r5.remove();
        return r6;
    L14:
        if (getCapacity() == 0) goto L16;
        return null;
    L16:
        if (this.freeEntries.isEmpty() == true) goto L31;
        BasicPoolEntry r7 = this.freeEntries.remove();
        r7.shutdownEntry();
        r7.getConnection().close();     // Catch: IOException -> L20
        return r7;
    L20:
        e = move-exception;
        this.log.debug("I/O error closing connection", e);
        return r7;
    L31:
        return null;
    }

    public void createdEntry(BasicPoolEntry r4) {
        if (this.route.equals(r4.getPlannedRoute()) == false) goto L7;
        this.numEntries++;
        return;
    L7:
        throw new IllegalArgumentException("Entry not planned for this pool.\npool: " + this.route + "\nplan: " + r4.getPlannedRoute());
    }

    public boolean deleteEntry(BasicPoolEntry r3) {
        boolean r4 = this.freeEntries.remove(r3);
        if (r4 == false) goto L5;
        this.numEntries--;
    L5:
        return r4;
    }

    public void dropEntry() {
        int r3 = this.numEntries;
        if (r3 < 1) goto L7;
        this.numEntries = r3 - 1;
        return;
    L7:
        throw new IllegalStateException("There is no entry that could be dropped.");
    }

    public void freeEntry(BasicPoolEntry r3) {
        int r4 = this.numEntries;
        if (r4 < 1) goto L11;
        if (r4 <= this.freeEntries.size()) goto L9;
        this.freeEntries.add(r3);
        return;
    L9:
        throw new IllegalStateException("No entry allocated from this pool. " + this.route);
    L11:
        throw new IllegalStateException("No entry created for this pool. " + this.route);
    }

    public int getCapacity() {
        return this.connPerRoute.getMaxForRoute(this.route) - this.numEntries;
    }

    public final int getEntryCount() {
        return this.numEntries;
    }

    public final int getMaxEntries() {
        return this.maxEntries;
    }

    public final HttpRoute getRoute() {
        return this.route;
    }

    public boolean hasThread() {
        return !this.waitingThreads.isEmpty();
    }

    public boolean isUnused() {
        if (this.numEntries < 1) goto L5;
        return false;
    L5:
        if (this.waitingThreads.isEmpty() == false) goto L9;
        return true;
    L9:
        return false;
    }

    public WaitingThread nextThread() {
        return this.waitingThreads.peek();
    }

    public void queueThread(WaitingThread r3) {
        if (r3 == null) goto L6;
        this.waitingThreads.add(r3);
        return;
    L6:
        throw new IllegalArgumentException("Waiting thread must not be null.");
    }

    public void removeThread(WaitingThread r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.waitingThreads.remove(r3);
    }

    public RouteSpecificPool(HttpRoute r3, ConnPerRoute r4) {
        this.log = LogFactory.getLog(getClass());
        this.route = r3;
        this.connPerRoute = r4;
        this.maxEntries = r4.getMaxForRoute(r3);
        this.freeEntries = new LinkedList();
        this.waitingThreads = new LinkedList();
        this.numEntries = 0;
    }
}
