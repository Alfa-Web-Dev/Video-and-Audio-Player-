package cz.msebera.android.httpclient.conn.routing;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import cz.msebera.android.httpclient.util.LangUtils;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
public final class RouteTracker implements RouteInfo, Cloneable {
    private boolean connected;
    private RouteInfo.LayerType layered;
    private final InetAddress localAddress;
    private HttpHost[] proxyChain;
    private boolean secure;
    private final HttpHost targetHost;
    private RouteInfo.TunnelType tunnelled;

    public RouteTracker(HttpHost r3, InetAddress r4) {
        Args.notNull(r3, "Target host");
        this.targetHost = r3;
        this.localAddress = r4;
        this.tunnelled = RouteInfo.TunnelType.PLAIN;
        this.layered = RouteInfo.LayerType.PLAIN;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final void connectProxy(HttpHost r4, boolean r5) {
        Args.notNull(r4, "Proxy host");
        Asserts.check(!this.connected, "Already connected");
        this.connected = true;
        this.proxyChain = new HttpHost[]{r4};
        this.secure = r5;
    }

    public final void connectTarget(boolean r4) {
        Asserts.check(!this.connected, "Already connected");
        this.connected = true;
        this.secure = r4;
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

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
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

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final HttpHost getHopTarget(int r5) {
        Args.notNegative(r5, "Hop index");
        int r3 = getHopCount();
        if (r5 >= r3) goto L5;
        boolean r4 = true;
    L6:
        Args.check(r4, "Hop index exceeds tracked route length");
        if (r5 >= (r3 - 1)) goto L11;
        return this.proxyChain[r5];
    L11:
        return this.targetHost;
    L5:
        r4 = false;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final RouteInfo.LayerType getLayerType() {
        return this.layered;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final InetAddress getLocalAddress() {
        return this.localAddress;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final HttpHost getProxyHost() {
        HttpHost[] r3 = this.proxyChain;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3[0];
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final HttpHost getTargetHost() {
        return this.targetHost;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final RouteInfo.TunnelType getTunnelType() {
        return this.tunnelled;
    }

    public final int hashCode() {
        int r3 = LangUtils.hashCode(LangUtils.hashCode(17, this.targetHost), this.localAddress);
        HttpHost[] r4 = this.proxyChain;
        if (r4 == null) goto L8;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L8;
        r3 = LangUtils.hashCode(r3, r4[r6]);
        r6 = r6 + 1;
    L8:
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(r3, this.connected), this.secure), this.tunnelled), this.layered);
    }

    public final boolean isConnected() {
        return this.connected;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final boolean isLayered() {
        if (this.layered != RouteInfo.LayerType.LAYERED) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final boolean isSecure() {
        return this.secure;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final boolean isTunnelled() {
        if (this.tunnelled != RouteInfo.TunnelType.TUNNELLED) goto L6;
        return true;
    L6:
        return false;
    }

    public final void layerProtocol(boolean r3) {
        Asserts.check(this.connected, "No layered protocol unless connected");
        this.layered = RouteInfo.LayerType.LAYERED;
        this.secure = r3;
    }

    public void reset() {
        this.connected = false;
        this.proxyChain = null;
        this.tunnelled = RouteInfo.TunnelType.PLAIN;
        this.layered = RouteInfo.LayerType.PLAIN;
        this.secure = false;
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
        HttpHost[] r5 = this.proxyChain;
        if (r5 == null) goto L22;
        int r6 = r5.length;
        int r7 = 0;
    L20:
        if (r7 >= r6) goto L22;
        r3.append(r5[r7]);
        r3.append("->");
        r7 = r7 + 1;
    L22:
        r3.append(this.targetHost);
        r3.append(']');
        return r3.toString();
    }

    public final void tunnelProxy(HttpHost r6, boolean r7) {
        Args.notNull(r6, "Proxy host");
        Asserts.check(this.connected, "No tunnel unless connected");
        Asserts.notNull(this.proxyChain, "No tunnel without proxy");
        HttpHost[] r3 = this.proxyChain;
        int r4 = r3.length;
        HttpHost[] r5 = new HttpHost[r4 + 1];
        System.arraycopy(r3, 0, r5, 0, r3.length);
        r5[r4] = r6;
        this.proxyChain = r5;
        this.secure = r7;
    }

    public final void tunnelTarget(boolean r3) {
        Asserts.check(this.connected, "No tunnel unless connected");
        Asserts.notNull(this.proxyChain, "No tunnel without proxy");
        this.tunnelled = RouteInfo.TunnelType.TUNNELLED;
        this.secure = r3;
    }

    public RouteTracker(HttpRoute r3) {
        this(r3.getTargetHost(), r3.getLocalAddress());
    }
}
