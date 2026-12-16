package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.client.BackoffManager;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.pool.ConnPoolControl;
import cz.msebera.android.httpclient.util.Args;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AIMDBackoffManager implements BackoffManager {
    private double backoffFactor;
    private int cap;
    private final Clock clock;
    private final ConnPoolControl<HttpRoute> connPerRoute;
    private long coolDown;
    private final Map<HttpRoute, Long> lastRouteBackoffs;
    private final Map<HttpRoute, Long> lastRouteProbes;

    public AIMDBackoffManager(ConnPoolControl<HttpRoute> r3) {
        this(r3, new SystemClock());
    }

    private int getBackedOffPoolSize(int r5) {
        if (r5 > 1) goto L6;
        return 1;
    L6:
        return (int) Math.floor(this.backoffFactor * ((double) r5));
    }

    private Long getLastUpdate(Map<HttpRoute, Long> r3, HttpRoute r4) {
        Long r5 = r3.get(r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return 0L;
    }

    @Override // cz.msebera.android.httpclient.client.BackoffManager
    public void backOff(HttpRoute r10) {
        ConnPoolControl<HttpRoute> r3 = this.connPerRoute;
        monitor-enter(r3);
        int r4 = this.connPerRoute.getMaxPerRoute(r10);     // Catch: Throwable -> L8
        Long r5 = getLastUpdate(this.lastRouteBackoffs, r10);     // Catch: Throwable -> L8
        long r6 = this.clock.getCurrentTime();     // Catch: Throwable -> L8
        if ((r6 - r5.longValue()) >= this.coolDown) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        this.connPerRoute.setMaxPerRoute(r10, getBackedOffPoolSize(r4));     // Catch: Throwable -> L8
        this.lastRouteBackoffs.put(r10, Long.valueOf(r6));     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.BackoffManager
    public void probe(HttpRoute r11) {
        ConnPoolControl<HttpRoute> r3 = this.connPerRoute;
        monitor-enter(r3);
        int r4 = this.connPerRoute.getMaxPerRoute(r11);     // Catch: Throwable -> L16
        int r5 = this.cap;     // Catch: Throwable -> L16
        if (r4 >= r5) goto L8;
        r5 = r4 + 1;     // Catch: Throwable -> L16
    L8:
        Long r6 = getLastUpdate(this.lastRouteProbes, r11);     // Catch: Throwable -> L16
        Long r7 = getLastUpdate(this.lastRouteBackoffs, r11);     // Catch: Throwable -> L16
        long r8 = this.clock.getCurrentTime();     // Catch: Throwable -> L16
        if ((r8 - r6.longValue()) >= this.coolDown) goto L11;
    L18:
        monitor-exit(r3);     // Catch: Throwable -> L16
        return;
    L11:
        if ((r8 - r7.longValue()) < this.coolDown) goto L18;
        this.connPerRoute.setMaxPerRoute(r11, r5);     // Catch: Throwable -> L16
        this.lastRouteProbes.put(r11, Long.valueOf(r8));     // Catch: Throwable -> L16
        monitor-exit(r3);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void setBackoffFactor(double r3) {
        if (r3 > 0.0d) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Args.check(r4, "Backoff factor must be 0.0 < f < 1.0");
        this.backoffFactor = r3;
        return;
    L5:
        if (r3 >= 1.0d) goto L7;
        r4 = true;
        goto L8
    }

    public void setCooldownMillis(long r4) {
        Args.positive(this.coolDown, "Cool down");
        this.coolDown = r4;
    }

    public void setPerHostConnectionCap(int r3) {
        Args.positive(r3, "Per host connection cap");
        this.cap = r3;
    }

    AIMDBackoffManager(ConnPoolControl<HttpRoute> r3, Clock r4) {
        this.coolDown = 5000;
        this.backoffFactor = 0.5d;
        this.cap = 2;
        this.clock = r4;
        this.connPerRoute = r3;
        this.lastRouteProbes = new HashMap();
        this.lastRouteBackoffs = new HashMap();
    }
}
