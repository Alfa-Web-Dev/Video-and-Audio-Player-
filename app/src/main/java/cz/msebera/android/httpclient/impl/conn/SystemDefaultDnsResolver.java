package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.conn.DnsResolver;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
public class SystemDefaultDnsResolver implements DnsResolver {
    public static final SystemDefaultDnsResolver INSTANCE = null;

    static {
        INSTANCE = new SystemDefaultDnsResolver();
    }

    public SystemDefaultDnsResolver() {
    }

    @Override // cz.msebera.android.httpclient.conn.DnsResolver
    public InetAddress[] resolve(String r3) throws UnknownHostException {
        return InetAddress.getAllByName(r3);
    }
}
