package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class AbstractPoolEntry {
    protected final ClientConnectionOperator connOperator;
    protected final OperatedClientConnection connection;
    protected volatile HttpRoute route;
    protected volatile Object state;
    protected volatile RouteTracker tracker;

    protected AbstractPoolEntry(ClientConnectionOperator r3, HttpRoute r4) {
        if (r3 == null) goto L7;
        this.connOperator = r3;
        this.connection = r3.createConnection();
        this.route = r4;
        this.tracker = null;
        return;
    L7:
        throw new IllegalArgumentException("Connection operator may not be null");
    }

    public Object getState() {
        return this.state;
    }

    public void layerProtocol(HttpContext r4, HttpParams r5) throws IOException {
        if (r5 == null) goto L20;
        if (this.tracker == null) goto L18;
        if (this.tracker.isConnected() == false) goto L18;
        if (this.tracker.isTunnelled() == false) goto L16;
        if (this.tracker.isLayered() == true) goto L14;
        HttpHost r3 = this.tracker.getTargetHost();
        this.connOperator.updateSecureConnection(this.connection, r3, r4, r5);
        this.tracker.layerProtocol(this.connection.isSecure());
        return;
    L14:
        throw new IllegalStateException("Multiple protocol layering not supported.");
    L16:
        throw new IllegalStateException("Protocol layering without a tunnel not supported.");
    L18:
        throw new IllegalStateException("Connection not open.");
    L20:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public void open(HttpRoute r8, HttpContext r9, HttpParams r10) throws IOException {
        if (r8 == null) goto L27;
        if (r10 == null) goto L25;
        if (this.tracker != null) goto L7;
    L11:
        this.tracker = new RouteTracker(r8);
        HttpHost r3 = r8.getProxyHost();
        ClientConnectionOperator r4 = this.connOperator;
        OperatedClientConnection r5 = this.connection;
        if (r3 == null) goto L14;
        HttpHost r6 = r3;
    L15:
        r4.openConnection(r5, r6, r8.getLocalAddress(), r9, r10);
        RouteTracker r11 = this.tracker;
        if (r11 == null) goto L23;
        if (r3 != null) goto L20;
        r11.connectTarget(this.connection.isSecure());
        return;
    L20:
        r11.connectProxy(r3, this.connection.isSecure());
        return;
    L23:
        throw new IOException("Request aborted");
    L14:
        r6 = r8.getTargetHost();
        goto L15
    L7:
        if (this.tracker.isConnected() == false) goto L11;
        throw new IllegalStateException("Connection already open.");
    L25:
        throw new IllegalArgumentException("Parameters must not be null.");
    L27:
        throw new IllegalArgumentException("Route must not be null.");
    }

    public void setState(Object r3) {
        this.state = r3;
    }

    protected void shutdownEntry() {
        this.tracker = null;
        this.state = null;
    }

    public void tunnelProxy(HttpHost r3, boolean r4, HttpParams r5) throws IOException {
        if (r3 == null) goto L15;
        if (r5 == null) goto L13;
        if (this.tracker == null) goto L11;
        if (this.tracker.isConnected() == false) goto L11;
        this.connection.update(null, r3, r4, r5);
        this.tracker.tunnelProxy(r3, r4);
        return;
    L11:
        throw new IllegalStateException("Connection not open.");
    L13:
        throw new IllegalArgumentException("Parameters must not be null.");
    L15:
        throw new IllegalArgumentException("Next proxy must not be null.");
    }

    public void tunnelTarget(boolean r4, HttpParams r5) throws IOException {
        if (r5 == null) goto L16;
        if (this.tracker == null) goto L14;
        if (this.tracker.isConnected() == false) goto L14;
        if (this.tracker.isTunnelled() == true) goto L12;
        this.connection.update(null, this.tracker.getTargetHost(), r4, r5);
        this.tracker.tunnelTarget(r4);
        return;
    L12:
        throw new IllegalStateException("Connection is already tunnelled.");
    L14:
        throw new IllegalStateException("Connection not open.");
    L16:
        throw new IllegalArgumentException("Parameters must not be null.");
    }
}
