package com.unity3d.services.core.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.unity3d.services.core.properties.ClientProperties;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectivityChangeReceiver extends BroadcastReceiver {
    private static ConnectivityChangeReceiver _receiver;

    static {
    }

    public ConnectivityChangeReceiver() {
    }

    public static void register() {
        if (_receiver != null) goto L6;
        _receiver = new ConnectivityChangeReceiver();
        ClientProperties.getApplicationContext().registerReceiver(_receiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        return;
    }

    public static void unregister() {
        if (_receiver == null) goto L6;
        ClientProperties.getApplicationContext().unregisterReceiver(_receiver);
        _receiver = null;
        return;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        if (r4.getBooleanExtra("noConnectivity", false) == false) goto L6;
        ConnectivityMonitor.disconnected();
        return;
    L6:
        ConnectivityManager r5 = (ConnectivityManager) r3.getSystemService("connectivity");
        if (r5 == null) goto L17;
        NetworkInfo r6 = r5.getActiveNetworkInfo();
        if (r6 != null) goto L12;
        return;
    L12:
        if (r6.isConnected() == false) goto L16;
        ConnectivityMonitor.connected();
        return;
    L16:
        return;
    }
}
