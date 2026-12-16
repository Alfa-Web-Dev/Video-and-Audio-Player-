package cz.msebera.android.httpclient.util;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes6.dex */
public final class NetUtils {
    public NetUtils() {
    }

    public static void formatAddress(StringBuilder r3, SocketAddress r4) {
        Args.notNull(r3, "Buffer");
        Args.notNull(r4, "Socket address");
        if ((r4 instanceof InetSocketAddress) == false) goto L9;
        InetSocketAddress r5 = (InetSocketAddress) r4;
        InetAddress r6 = r5.getAddress();
        Object r7 = r6;
        if (r6 == null) goto L7;
        r7 = r6.getHostAddress();
    L7:
        r3.append(r7);
        r3.append(':');
        r3.append(r5.getPort());
        return;
    L9:
        r3.append(r4);
    }
}
