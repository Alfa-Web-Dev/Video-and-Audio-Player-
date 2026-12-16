package cz.msebera.android.httpclient.impl.conn.tsccm;

import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.util.Args;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class BasicPoolEntryRef extends WeakReference<BasicPoolEntry> {
    private final HttpRoute route;

    public BasicPoolEntryRef(BasicPoolEntry r3, ReferenceQueue<Object> r4) {
        super(r3, r4);
        Args.notNull(r3, "Pool entry");
        this.route = r3.getPlannedRoute();
    }

    public final HttpRoute getRoute() {
        return this.route;
    }
}
