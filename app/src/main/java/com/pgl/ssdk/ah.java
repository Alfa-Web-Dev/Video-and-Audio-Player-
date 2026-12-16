package com.pgl.ssdk;

import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import android.net.wifi.WifiManager;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class ah {
    private static void a(LinkProperties r3, JSONArray r4) {
        Iterator<InetAddress> r5 = r3.getDnsServers().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        InetAddress r6 = r5.next();
        if (r6 == null) goto L4;
        r4.put(r6.getHostAddress());
        goto L4
    }

    public static String b(Context r3) {
        Configuration r4 = r3.getResources().getConfiguration();     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        return r4.mcc + String.valueOf(r4.mnc);
    L6:
        return "!error!";
    L11:
        return "!error!";
    }

    public static String c(Context r3) {
        WifiManager r4 = (WifiManager) r3.getApplicationContext().getSystemService("wifi");
        String r5 = "0";
        if (r4 == null) goto L10;
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        if (r4.isWifiEnabled() == false) goto L7;
        r5 = "1";
    L7:
        r6.append(r5);
        return r6.toString();
    L10:
        return "0";
    }

    public static String[] a(Context r15) {
        String[] r3 = new String[5];
        ConnectivityManager r16 = (ConnectivityManager) r15.getSystemService("connectivity");
        if (r16 == null) goto L26;
        Network[] r4 = r16.getAllNetworks();
        if (r4 == null) goto L26;
        JSONArray r5 = new JSONArray();
        JSONArray r6 = new JSONArray();
        JSONArray r7 = new JSONArray();
        JSONArray r8 = new JSONArray();
        JSONArray r9 = new JSONArray();
        int r10 = r4.length;
        int r11 = 0;
    L8:
        if (r11 >= r10) goto L25;
        Network r12 = r4[r11];
        if (r12 == null) goto L24;
        NetworkInfo r13 = r16.getNetworkInfo(r12);
        if (r13 == null) goto L24;
        if (r13.getState() != NetworkInfo.State.CONNECTED) goto L24;
        LinkProperties r14 = r16.getLinkProperties(r12);
        if (r14 == null) goto L24;
        int r17 = r13.getType();
        if (r17 == 0) goto L20;
        if (r17 != 1) goto L24;
    L20:
        a(r14, r9);
        if (r17 != 0) goto L23;
        c(r14, r5);
        b(r14, r6);
        goto L24
    L23:
        c(r14, r7);
        b(r14, r8);
    L24:
        r11 = r11 + 1;
        goto L8
    L25:
        r3[0] = r7.toString();
        r3[1] = r8.toString();
        r3[2] = r5.toString();
        r3[3] = r6.toString();
        r3[4] = r9.toString();
    L26:
        return r3;
    }

    private static void b(LinkProperties r3, JSONArray r4) {
        Iterator<RouteInfo> r5 = r3.getRoutes().iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        RouteInfo r6 = r5.next();
        if (r6 == null) goto L4;
        if (r6.isDefaultRoute() == false) goto L4;
        InetAddress r7 = r6.getGateway();
        if (r7 == null) goto L4;
        if ((r7 instanceof Inet6Address) == false) goto L15;
        if ("::".equals(r7.getHostAddress()) == true) goto L4;
    L15:
        r4.put(r7.getHostAddress());
        goto L4
    }

    private static void c(LinkProperties r3, JSONArray r4) {
        Iterator<LinkAddress> r5 = r3.getLinkAddresses().iterator();
    L4:
        if (r5.hasNext() == false) goto L12;
        LinkAddress r6 = r5.next();
        if (r6 == null) goto L4;
        if (r6.getAddress() == null) goto L4;
        if (r6.getAddress().isLoopbackAddress() == true) goto L4;
        r4.put(r6.getAddress().getHostAddress());
        goto L4
    }
}
