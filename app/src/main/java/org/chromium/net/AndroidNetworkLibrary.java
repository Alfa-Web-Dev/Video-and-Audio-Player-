package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.os.Build;
import android.os.Process;
import android.security.NetworkSecurityPolicy;
import androidx.annotation.RequiresApi;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class AndroidNetworkLibrary {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f97696a;

    public static class NetworkSecurityPolicyProxy {
        private static NetworkSecurityPolicyProxy sInstance;

        static {
            sInstance = new NetworkSecurityPolicyProxy();
        }

        public NetworkSecurityPolicyProxy() {
        }

        public static NetworkSecurityPolicyProxy getInstance() {
            return sInstance;
        }

        static /* synthetic */ void lambda$setInstanceForTesting$0(NetworkSecurityPolicyProxy r3) {
            sInstance = r3;
        }

        public static void setInstanceForTesting(NetworkSecurityPolicyProxy r3) {
            sInstance = r3;
        }

        @RequiresApi(37)
        public int getDomainEncryptionMode(String r3) {
            if (Build.VERSION.SDK_INT >= 37) goto L7;
            return 0;
        L7:
            return NetworkSecurityPolicy.getInstance().getDomainEncryptionMode(r3);
        }

        @RequiresApi(23)
        public boolean isCleartextTrafficPermitted() {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }

        @RequiresApi(24)
        public boolean isCleartextTrafficPermitted(String r3) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(r3);
        }
    }

    public static DnsStatus a(Network r5) {
        if (f97696a != null) goto L11;
        if (org.chromium.base.zze.a().checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) goto L8;
        boolean r3 = true;
    L9:
        f97696a = Boolean.valueOf(r3);
    L8:
        r3 = false;
    L11:
        if (f97696a.booleanValue() == false) goto L36;
        ConnectivityManager r4 = (ConnectivityManager) org.chromium.base.zze.a().getSystemService("connectivity");
        if (r4 == null) goto L26;
        if (r5 != null) goto L17;
        r5 = r4.getActiveNetwork();
    L17:
        if (r5 == null) goto L34;
        LinkProperties r6 = r4.getLinkProperties(r5);     // Catch: RuntimeException -> L29
        if (r6 == null) goto L35;
        List<InetAddress> r7 = r6.getDnsServers();
        String r8 = r6.getDomains();
        if (Build.VERSION.SDK_INT < 28) goto L25;
        return new DnsStatus(r7, a.a(r6), b.a(r6), r8);
    L25:
        return new DnsStatus(r7, false, "", r8);
    L35:
        return null;
    L37:
        return null;
    L34:
        return null;
    L26:
        return null;
    L36:
        return null;
    }
}
