package cz.msebera.android.httpclient.conn.routing;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class HttpRoute implements RouteInfo, Cloneable {
    private final RouteInfo.LayerType layered;
    private final InetAddress localAddress;
    private final List<HttpHost> proxyChain;
    private final boolean secure;
    private final HttpHost targetHost;
    private final RouteInfo.TunnelType tunnelled;

    private HttpRoute(HttpHost r3, InetAddress r4, List<HttpHost> r5, boolean r6, RouteInfo.TunnelType r7, RouteInfo.LayerType r8) {
        Args.notNull(r3, "Target host");
        this.targetHost = normalize(r3);
        this.localAddress = r4;
        if (r5 != null) goto L5;
    L7:
        this.proxyChain = null;
    L9:
        if (r7 == RouteInfo.TunnelType.TUNNELLED) goto L11;
    L15:
        this.secure = r6;
        if (r7 != null) goto L19;
        r7 = RouteInfo.TunnelType.PLAIN;
    L19:
        this.tunnelled = r7;
        if (r8 != null) goto L23;
        r8 = RouteInfo.LayerType.PLAIN;
    L23:
        this.layered = r8;
        return;
    L11:
        if (this.proxyChain == null) goto L13;
        boolean r9 = true;
    L14:
        Args.check(r9, "Proxy required if tunnelled");
        goto L15
    L13:
        r9 = false;
        goto L14
    L5:
        if (r5.isEmpty() == true) goto L7;
        this.proxyChain = new ArrayList(r5);
        goto L9
    }

    private static int getDefaultPort(String r3) {
        if ("http".equalsIgnoreCase(r3) == false) goto L7;
        return 80;
    L7:
        if ("https".equalsIgnoreCase(r3) == false) goto L10;
        return 443;
    L10:
        return -1;
    }

    private static HttpHost normalize(HttpHost r3) {
        if (r3.getPort() < 0) goto L5;
        return r3;
    L5:
        InetAddress r4 = r3.getAddress();
        String r5 = r3.getSchemeName();
        if (r4 == null) goto L10;
        return new HttpHost(r4, getDefaultPort(r5), r5);
    L10:
        return new HttpHost(r3.getHostName(), getDefaultPort(r5), r5);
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

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final int getHopCount() {
        List<HttpHost> r3 = this.proxyChain;
        if (r3 != null) goto L5;
        return 1;
    L5:
        return r3.size() + 1;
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
        return this.proxyChain.get(r5);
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

    public final InetSocketAddress getLocalSocketAddress() {
        if (this.localAddress != null) goto L5;
        return null;
    L5:
        return new InetSocketAddress(this.localAddress, 0);
    }

    @Override // cz.msebera.android.httpclient.conn.routing.RouteInfo
    public final HttpHost getProxyHost() {
        List<HttpHost> r3 = this.proxyChain;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.proxyChain.get(0);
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
        List<HttpHost> r4 = this.proxyChain;
        if (r4 == null) goto L9;
        Iterator<HttpHost> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L9;
        r3 = LangUtils.hashCode(r3, r5.next());
    L9:
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(r3, this.secure), this.tunnelled), this.layered);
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

    public final String toString() {
        StringBuilder r3 = new StringBuilder((getHopCount() * 30) + 50);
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
        List<HttpHost> r5 = this.proxyChain;
        if (r5 == null) goto L20;
        Iterator<HttpHost> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L20;
        r3.append(r6.next());
        r3.append("->");
    L20:
        r3.append(this.targetHost);
        return r3.toString();
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost[] r10, boolean r11, RouteInfo.TunnelType r12, RouteInfo.LayerType r13) {
        if (r10 == null) goto L5;
        List r14 = Arrays.asList(r10);
    L6:
        this(r8, r9, r14, r11, r12, r13);
        return;
    L5:
        r14 = null;
        goto L6
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost r10, boolean r11, RouteInfo.TunnelType r12, RouteInfo.LayerType r13) {
        if (r10 == null) goto L5;
        List r14 = Collections.singletonList(r10);
    L6:
        this(r8, r9, r14, r11, r12, r13);
        return;
    L5:
        r14 = null;
        goto L6
    }

    public HttpRoute(HttpHost r8, InetAddress r9, boolean r10) {
        this(r8, r9, Collections.EMPTY_LIST, r10, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public HttpRoute(HttpHost r8) {
        this(r8, null, Collections.EMPTY_LIST, false, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public HttpRoute(HttpHost r8, InetAddress r9, HttpHost r10, boolean r11) {
        List r3 = Collections.singletonList(Args.notNull(r10, "Proxy host"));
        if (r11 == false) goto L6;
        RouteInfo.TunnelType r12 = RouteInfo.TunnelType.TUNNELLED;
    L5:
        RouteInfo.TunnelType r5 = r12;
        if (r11 == false) goto L10;
        RouteInfo.LayerType r13 = RouteInfo.LayerType.LAYERED;
    L11:
        this(r8, r9, r3, r11, r5, r13);
        return;
    L10:
        r13 = RouteInfo.LayerType.PLAIN;
        goto L11
    L6:
        r12 = RouteInfo.TunnelType.PLAIN;
        goto L5
    }

    public HttpRoute(HttpHost r3, HttpHost r4) {
        this(r3, null, r4, false);
    }
}
