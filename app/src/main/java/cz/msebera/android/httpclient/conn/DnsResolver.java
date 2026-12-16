package cz.msebera.android.httpclient.conn;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
public interface DnsResolver {
    InetAddress[] resolve(String r3) throws UnknownHostException;
}
