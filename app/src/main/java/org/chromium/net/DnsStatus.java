package org.chromium.net;

import internal.org.jni_zero.CalledByNative;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DnsStatus {
    private final List<InetAddress> mDnsServers;
    private final boolean mPrivateDnsActive;
    private final String mPrivateDnsServerName;
    private final String mSearchDomains;

    public DnsStatus(List<InetAddress> r3, boolean r4, String r5, String r6) {
        this.mDnsServers = r3;
        this.mPrivateDnsActive = r4;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        this.mPrivateDnsServerName = r5;
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        this.mSearchDomains = r6;
    }

    @CalledByNative
    public byte[][] getDnsServers() {
        byte[][] r3 = new byte[this.mDnsServers.size()][];
        int r4 = 0;
    L4:
        if (r4 >= this.mDnsServers.size()) goto L6;
        r3[r4] = this.mDnsServers.get(r4).getAddress();
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @CalledByNative
    public boolean getPrivateDnsActive() {
        return this.mPrivateDnsActive;
    }

    @CalledByNative
    public String getPrivateDnsServerName() {
        return this.mPrivateDnsServerName;
    }

    @CalledByNative
    public String getSearchDomains() {
        return this.mSearchDomains;
    }
}
