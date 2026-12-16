package cz.msebera.android.httpclient.impl.conn.tsccm;

import cz.msebera.android.httpclient.conn.ClientConnectionOperator;
import cz.msebera.android.httpclient.conn.OperatedClientConnection;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.impl.conn.AbstractPoolEntry;
import cz.msebera.android.httpclient.util.Args;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class BasicPoolEntry extends AbstractPoolEntry {
    private final long created;
    private long expiry;
    private long updated;
    private final long validUntil;

    public BasicPoolEntry(ClientConnectionOperator r3, HttpRoute r4, ReferenceQueue<Object> r5) {
        super(r3, r4);
        Args.notNull(r4, "HTTP route");
        this.created = System.currentTimeMillis();
        this.validUntil = Long.MAX_VALUE;
        this.expiry = Long.MAX_VALUE;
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

    protected final BasicPoolEntryRef getWeakRef() {
        return null;
    }

    public boolean isExpired(long r3) {
        if (r3 < this.expiry) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.impl.conn.AbstractPoolEntry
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
        Args.notNull(r4, "HTTP route");
        long r6 = System.currentTimeMillis();
        this.created = r6;
        if (r5 <= 0) goto L5;
        this.validUntil = r6 + r7.toMillis(r5);
    L6:
        this.expiry = this.validUntil;
        return;
    L5:
        this.validUntil = Long.MAX_VALUE;
        goto L6
    }
}
