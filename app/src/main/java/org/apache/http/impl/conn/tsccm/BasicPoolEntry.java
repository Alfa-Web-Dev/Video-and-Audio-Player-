package org.apache.http.impl.conn.tsccm;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.TimeUnit;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.impl.conn.AbstractPoolEntry;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicPoolEntry extends AbstractPoolEntry {
    private final long created;
    private long expiry;
    private long updated;
    private long validUntil;

    @Deprecated
    public BasicPoolEntry(ClientConnectionOperator r3, HttpRoute r4, ReferenceQueue<Object> r5) {
        super(r3, r4);
        if (r4 == null) goto L7;
        this.created = System.currentTimeMillis();
        this.validUntil = Long.MAX_VALUE;
        this.expiry = Long.MAX_VALUE;
        return;
    L7:
        throw new IllegalArgumentException("HTTP route may not be null");
    }

    protected final OperatedClientConnection getConnection() {
        return this.connection;
    }

    public long getCreated() {
        return this.created;
    }

    public long getExpiry() {
        return this.expiry;
    }

    protected final HttpRoute getPlannedRoute() {
        return this.route;
    }

    public long getUpdated() {
        return this.updated;
    }

    public long getValidUntil() {
        return this.validUntil;
    }

    @Deprecated
    protected final BasicPoolEntryRef getWeakRef() {
        return null;
    }

    public boolean isExpired(long r3) {
        if (r3 < this.expiry) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.impl.conn.AbstractPoolEntry
    protected void shutdownEntry() {
        super.shutdownEntry();
    }

    public void updateExpiry(long r5, TimeUnit r7) {
        long r3 = System.currentTimeMillis();
        this.updated = r3;
        if (r5 <= 0) goto L5;
        long r4 = r3 + r7.toMillis(r5);
    L6:
        this.expiry = Math.min(this.validUntil, r4);
        return;
    L5:
        r4 = Long.MAX_VALUE;
        goto L6
    }

    public BasicPoolEntry(ClientConnectionOperator r7, HttpRoute r8) {
        this(r7, r8, -1, TimeUnit.MILLISECONDS);
    }

    public BasicPoolEntry(ClientConnectionOperator r3, HttpRoute r4, long r5, TimeUnit r7) {
        super(r3, r4);
        if (r4 == null) goto L11;
        long r6 = System.currentTimeMillis();
        this.created = r6;
        if (r5 <= 0) goto L7;
        this.validUntil = r6 + r7.toMillis(r5);
    L8:
        this.expiry = this.validUntil;
        return;
    L7:
        this.validUntil = Long.MAX_VALUE;
        goto L8
    L11:
        throw new IllegalArgumentException("HTTP route may not be null");
    }
}
