package org.apache.http.conn.routing;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public final class RouteTracker implements RouteInfo, Cloneable {
    private boolean connected;
    private RouteInfo.LayerType layered;
    private final InetAddress localAddress;
    private HttpHost[] proxyChain;
    private boolean secure;
    private final HttpHost targetHost;
    private RouteInfo.TunnelType tunnelled;

    public RouteTracker(HttpHost r3, InetAddress r4) {
        if (r3 == null) goto L7;
        this.targetHost = r3;
        this.localAddress = r4;
        this.tunnelled = RouteInfo.TunnelType.PLAIN;
        this.layered = RouteInfo.LayerType.PLAIN;
        return;
    L7:
        throw new IllegalArgumentException("Target host may not be null.");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final void connectProxy(HttpHost r3, boolean r4) {
        if (r3 == null) goto L10;
        if (this.connected == true) goto L8;
        this.connected = true;
        this.proxyChain = new HttpHost[]{r3};
        this.secure = r4;
        return;
    L8:
        throw new IllegalStateException("Already connected.");
    L10:
        throw new IllegalArgumentException("Proxy host may not be null.");
    }

    public final void connectTarget(boolean r3) {
        if (this.connected == true) goto L7;
        this.connected = true;
        this.secure = r3;
        return;
    L7:
        throw new IllegalStateException("Already connected.");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RouteTracker) == true) goto L8;
        return false;
    L8:
        RouteTracker r6 = (RouteTracker) r5;
        if (this.connected == r6.connected) goto L11;
    L23:
        return false;
    L11:
        if (this.secure != r6.secure) goto L23;
        if (this.tunnelled != r6.tunnelled) goto L23;
        if (this.layered != r6.layered) goto L23;
        if (LangUtils.equals(this.targetHost, r6.targetHost) == false) goto L23;
        if (LangUtils.equals(this.localAddress, r6.localAddress) == false) goto L23;
        if (LangUtils.equals(this.proxyChain, r6.proxyChain) == false) goto L23;
        return true;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final int getHopCount() {
        if (this.connected == false) goto L9;
        HttpHost[] r3 = this.proxyChain;
        if (r3 != null) goto L8;
        return 1;
    L8:
        return r3.length + 1;
    L9:
        return 0;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final HttpHost getHopTarget(int r5) {
        if (r5 < 0) goto L14;
        int r3 = getHopCount();
        if (r5 >= r3) goto L12;
        if (r5 >= (r3 - 1)) goto L10;
        return this.proxyChain[r5];
    L10:
        return this.targetHost;
    L12:
        throw new IllegalArgumentException("Hop index " + r5 + " exceeds tracked route length " + r3 + ".");
    L14:
        throw new IllegalArgumentException("Hop index must not be negative: " + r5);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final RouteInfo.LayerType getLayerType() {
        return this.layered;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final InetAddress getLocalAddress() {
        return this.localAddress;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final HttpHost getProxyHost() {
        HttpHost[] r3 = this.proxyChain;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3[0];
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final HttpHost getTargetHost() {
        return this.targetHost;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final RouteInfo.TunnelType getTunnelType() {
        return this.tunnelled;
    }

    public final int hashCode() {
        int r3 = LangUtils.hashCode(LangUtils.hashCode(17, this.targetHost), this.localAddress);
        if (this.proxyChain == null) goto L9;
        int r4 = 0;
    L5:
        HttpHost[] r5 = this.proxyChain;
        if (r4 >= r5.length) goto L9;
        r3 = LangUtils.hashCode(r3, r5[r4]);
        r4 = r4 + 1;
    L9:
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(r3, this.connected), this.secure), this.tunnelled), this.layered);
    }

    public final boolean isConnected() {
        return this.connected;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final boolean isLayered() {
        if (this.layered != RouteInfo.LayerType.LAYERED) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final boolean isSecure() {
        return this.secure;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final boolean isTunnelled() {
        if (this.tunnelled != RouteInfo.TunnelType.TUNNELLED) goto L6;
        return true;
    L6:
        return false;
    }

    public final void layerProtocol(boolean r3) {
        if (this.connected == false) goto L7;
        this.layered = RouteInfo.LayerType.LAYERED;
        this.secure = r3;
        return;
    L7:
        throw new IllegalStateException("No layered protocol unless connected.");
    }

    public final HttpRoute toRoute() {
        if (this.connected == true) goto L7;
        return null;
    L7:
        return new HttpRoute(this.targetHost, this.localAddress, this.proxyChain, this.secure, this.tunnelled, this.layered);
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder((getHopCount() * 30) + 50);
        r3.append("RouteTracker[");
        InetAddress r4 = this.localAddress;
        if (r4 == null) goto L5;
        r3.append(r4);
        r3.append("->");
    L5:
        r3.append('{');
        if (this.connected == false) goto L9;
        r3.append('c');
    L9:
        if (this.tunnelled != RouteInfo.TunnelType.TUNNELLED) goto L12;
        r3.append('t');
    L12:
        if (this.layered != RouteInfo.LayerType.LAYERED) goto L15;
        r3.append('l');
    L15:
        if (this.secure == false) goto L17;
        r3.append('s');
    L17:
        r3.append("}->");
        if (this.proxyChain == null) goto L23;
        int r5 = 0;
    L20:
        HttpHost[] r6 = this.proxyChain;
        if (r5 >= r6.length) goto L23;
        r3.append(r6[r5]);
        r3.append("->");
        r5 = r5 + 1;
    L23:
        r3.append(this.targetHost);
        r3.append(']');
        return r3.toString();
    }

    public final void tunnelProxy(HttpHost r6, boolean r7) {
        if (r6 == null) goto L14;
        if (this.connected == false) goto L12;
        HttpHost[] r3 = this.proxyChain;
        if (r3 == null) goto L10;
        int r4 = r3.length;
        HttpHost[] r5 = new HttpHost[r4 + 1];
        System.arraycopy(r3, 0, r5, 0, r3.length);
        r5[r4] = r6;
        this.proxyChain = r5;
        this.secure = r7;
        return;
    L10:
        throw new IllegalStateException("No proxy tunnel without proxy.");
    L12:
        throw new IllegalStateException("No tunnel unless connected.");
    L14:
        throw new IllegalArgumentException("Proxy host may not be null.");
    }

    public final void tunnelTarget(boolean r3) {
        if (this.connected == false) goto L11;
        if (this.proxyChain == null) goto L9;
        this.tunnelled = RouteInfo.TunnelType.TUNNELLED;
        this.secure = r3;
        return;
    L9:
        throw new IllegalStateException("No tunnel without proxy.");
    L11:
        throw new IllegalStateException("No tunnel unless connected.");
    }

    public RouteTracker(HttpRoute r3) {
        this(r3.getTargetHost(), r3.getLocalAddress());
    }
}
