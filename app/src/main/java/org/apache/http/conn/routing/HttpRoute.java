package org.apache.http.conn.routing;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class HttpRoute implements RouteInfo, Cloneable {
    private static final HttpHost[] EMPTY_HTTP_HOST_ARRAY = null;
    private final RouteInfo.LayerType layered;
    private final InetAddress localAddress;
    private final HttpHost[] proxyChain;
    private final boolean secure;
    private final HttpHost targetHost;
    private final RouteInfo.TunnelType tunnelled;

    static {
        EMPTY_HTTP_HOST_ARRAY = new HttpHost[0];
    }

    private HttpRoute(InetAddress r3, HttpHost r4, HttpHost[] r5, boolean r6, RouteInfo.TunnelType r7, RouteInfo.LayerType r8) {
        if (r4 == null) goto L21;
        if (r5 == null) goto L19;
        if (r7 == RouteInfo.TunnelType.TUNNELLED) goto L8;
    L12:
        if (r7 != null) goto L14;
        r7 = RouteInfo.TunnelType.PLAIN;
    L14:
        if (r8 != null) goto L16;
        r8 = RouteInfo.LayerType.PLAIN;
    L16:
        this.targetHost = r4;
        this.localAddress = r3;
        this.proxyChain = r5;
        this.secure = r6;
        this.tunnelled = r7;
        this.layered = r8;
        return;
    L8:
        if (r5.length != 0) goto L12;
        throw new IllegalArgumentException("Proxy required if tunnelled.");
    L19:
        throw new IllegalArgumentException("Proxies may not be null.");
    L21:
        throw new IllegalArgumentException("Target host may not be null.");
    }

    private static HttpHost[] toChain(HttpHost r3) {
        if (r3 != null) goto L6;
        return EMPTY_HTTP_HOST_ARRAY;
    L6:
        return new HttpHost[]{r3};
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpRoute) == false) goto L20;
        HttpRoute r6 = (HttpRoute) r5;
        if (this.secure != r6.secure) goto L20;
        if (this.tunnelled != r6.tunnelled) goto L20;
        if (this.layered != r6.layered) goto L20;
        if (LangUtils.equals(this.targetHost, r6.targetHost) == false) goto L20;
        if (LangUtils.equals(this.localAddress, r6.localAddress) == false) goto L20;
        if (LangUtils.equals(this.proxyChain, r6.proxyChain) == false) goto L20;
        return true;
    L20:
        return false;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final int getHopCount() {
        return this.proxyChain.length + 1;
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
        throw new IllegalArgumentException("Hop index " + r5 + " exceeds route length " + r3);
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
        if (r3.length != 0) goto L7;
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
        int r4 = 0;
    L3:
        HttpHost[] r5 = this.proxyChain;
        if (r4 >= r5.length) goto L7;
        r3 = LangUtils.hashCode(r3, r5[r4]);
        r4 = r4 + 1;
        goto L3
    L7:
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(r3, this.secure), this.tunnelled), this.layered);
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

    public final String toString() {
        StringBuilder r3 = new StringBuilder((getHopCount() * 30) + 50);
        r3.append("HttpRoute[");
        InetAddress r4 = this.localAddress;
        if (r4 == null) goto L5;
        r3.append(r4);
        r3.append("->");
    L5:
        r3.append('{');
        if (this.tunnelled != RouteInfo.TunnelType.TUNNELLED) goto L9;
        r3.append('t');
    L9:
        if (this.layered != RouteInfo.LayerType.LAYERED) goto L12;
        r3.append('l');
    L12:
        if (this.secure == false) goto L14;
        r3.append('s');
    L14:
        r3.append("}->");
        HttpHost[] r5 = this.proxyChain;
        int r6 = r5.length;
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L17;
        r3.append(r5[r7]);
        r3.append("->");
        r7 = r7 + 1;
        goto L15
    L17:
        r3.append(this.targetHost);
        r3.append(']');
        return r3.toString();
    }

    private static HttpHost[] toChain(HttpHost[] r4) {
        if (r4 == null) goto L16;
        if (r4.length < 1) goto L16;
        int r3 = r4.length;
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L13;
        if (r4[r5] == null) goto L12;
        r5 = r5 + 1;
        goto L7
    L12:
        throw new IllegalArgumentException("Proxy chain may not contain null elements.");
    L13:
        HttpHost[] r6 = new HttpHost[r4.length];
        System.arraycopy(r4, 0, r6, 0, r4.length);
        return r6;
    L16:
        return EMPTY_HTTP_HOST_ARRAY;
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost[] r10, boolean r11, RouteInfo.TunnelType r12, RouteInfo.LayerType r13) {
        this(r9, r8, toChain(r10), r11, r12, r13);
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost r10, boolean r11, RouteInfo.TunnelType r12, RouteInfo.LayerType r13) {
        this(r9, r8, toChain(r10), r11, r12, r13);
    }

    public HttpRoute(HttpHost r8, InetAddress r9, boolean r10) {
        this(r9, r8, EMPTY_HTTP_HOST_ARRAY, r10, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public HttpRoute(HttpHost r8) {
        this(null, r8, EMPTY_HTTP_HOST_ARRAY, false, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost r10, boolean r11) {
        HttpHost[] r3 = toChain(r10);
        if (r11 == false) goto L6;
        RouteInfo.TunnelType r4 = RouteInfo.TunnelType.TUNNELLED;
    L5:
        RouteInfo.TunnelType r5 = r4;
        if (r11 == false) goto L10;
        RouteInfo.LayerType r6 = RouteInfo.LayerType.LAYERED;
    L11:
        this(r9, r8, r3, r11, r5, r6);
        if (r10 == null) goto L15;
        return;
    L15:
        throw new IllegalArgumentException("Proxy host may not be null.");
    L10:
        r6 = RouteInfo.LayerType.PLAIN;
        goto L11
    L6:
        r4 = RouteInfo.TunnelType.PLAIN;
        goto L5
    }
}
