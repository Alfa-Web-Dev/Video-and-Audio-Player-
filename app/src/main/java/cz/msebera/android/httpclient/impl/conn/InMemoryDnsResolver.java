package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.conn.DnsResolver;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.util.Args;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class InMemoryDnsResolver implements DnsResolver {
    private final Map<String, InetAddress[]> dnsMap;
    public HttpClientAndroidLog log;

    public InMemoryDnsResolver() {
        this.log = new HttpClientAndroidLog(InMemoryDnsResolver.class);
        this.dnsMap = new ConcurrentHashMap();
    }

    public void add(String r3, InetAddress... r4) {
        Args.notNull(r3, "Host name");
        Args.notNull(r4, "Array of IP addresses");
        this.dnsMap.put(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.conn.DnsResolver
    public InetAddress[] resolve(String r5) throws UnknownHostException {
        InetAddress[] r3 = this.dnsMap.get(r5);
        if (this.log.isInfoEnabled() == false) goto L5;
        this.log.info("Resolving " + r5 + " to " + Arrays.deepToString(r3));
    L5:
        if (r3 == null) goto L8;
        return r3;
    L8:
        throw new UnknownHostException(r5 + " cannot be resolved");
    }
}
