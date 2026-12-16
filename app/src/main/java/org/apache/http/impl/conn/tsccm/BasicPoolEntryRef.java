package org.apache.http.impl.conn.tsccm;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.routing.HttpRoute;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicPoolEntryRef extends WeakReference<BasicPoolEntry> {
    private final HttpRoute route;

    public BasicPoolEntryRef(BasicPoolEntry r3, ReferenceQueue<Object> r4) {
        super(r3, r4);
        if (r3 == null) goto L7;
        this.route = r3.getPlannedRoute();
        return;
    L7:
        throw new IllegalArgumentException("Pool entry must not be null.");
    }

    public final HttpRoute getRoute() {
        return this.route;
    }
}
