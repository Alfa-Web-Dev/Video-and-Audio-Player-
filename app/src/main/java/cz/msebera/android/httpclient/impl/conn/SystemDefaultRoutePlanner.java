package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.SchemePortResolver;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class SystemDefaultRoutePlanner extends DefaultRoutePlanner {
    private final ProxySelector proxySelector;

    /* JADX INFO: renamed from: cz.msebera.android.httpclient.impl.conn.SystemDefaultRoutePlanner$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$net$Proxy$Type = null;

        static {
            int[] r3 = new int[Proxy.Type.values().length];
            $SwitchMap$java$net$Proxy$Type = r3;
            r3[Proxy.Type.DIRECT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$java$net$Proxy$Type[Proxy.Type.HTTP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$java$net$Proxy$Type[Proxy.Type.SOCKS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public SystemDefaultRoutePlanner(SchemePortResolver r3, ProxySelector r4) {
        super(r3);
        this.proxySelector = r4;
    }

    private Proxy chooseProxy(List<Proxy> r6) {
        Proxy r3 = null;
        int r4 = 0;
    L3:
        if (r3 != null) goto L13;
        if (r4 >= r6.size()) goto L13;
        Proxy r5 = r6.get(r4);
        int r7 = AnonymousClass1.$SwitchMap$java$net$Proxy$Type[r5.type().ordinal()];
        if (r7 != 1) goto L9;
    L11:
        r3 = r5;
    L12:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r7 == 2) goto L11;
    L13:
        if (r3 == null) goto L15;
        return r3;
    L15:
        return Proxy.NO_PROXY;
    }

    private String getHost(InetSocketAddress r3) {
        if (r3.isUnresolved() == false) goto L7;
        return r3.getHostName();
    L7:
        return r3.getAddress().getHostAddress();
    }

    @Override // cz.msebera.android.httpclient.impl.conn.DefaultRoutePlanner
    protected HttpHost determineProxy(HttpHost r3, HttpRequest r4, HttpContext r5) throws HttpException {
        URI r6 = new URI(r3.toURI());     // Catch: URISyntaxException -> L18
        ProxySelector r7 = this.proxySelector;
        if (r7 != null) goto L7;
        r7 = ProxySelector.getDefault();
    L7:
        if (r7 != null) goto L9;
        return null;
    L9:
        Proxy r8 = chooseProxy(r7.select(r6));
        if (r8.type() == Proxy.Type.HTTP) goto L12;
        return null;
    L12:
        if ((r8.address() instanceof InetSocketAddress) == false) goto L16;
        InetSocketAddress r9 = (InetSocketAddress) r8.address();
        return new HttpHost(getHost(r9), r9.getPort());
    L16:
        throw new HttpException("Unable to handle non-Inet proxy address: " + r8.address());
    L18:
        e = move-exception;
        throw new HttpException("Cannot convert host to URI: " + r3, e);
    }

    public SystemDefaultRoutePlanner(ProxySelector r3) {
        this(null, r3);
    }
}
