package com.mbridge.msdk.videocommon.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes5.dex */
public class NetStateOnReceive extends BroadcastReceiver {
    public NetStateOnReceive() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r4.getAction()) == false) goto L23;
        NetworkInfo r5 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L12
        if (r5 != null) goto L7;
    L18:
        b.getInstance().b(false);     // Catch: Exception -> L12
        return;
    L7:
        if (r5.isAvailable() == false) goto L18;
        if (r5.getType() != 1) goto L15;
        b.getInstance().a(true);     // Catch: Exception -> L12
        return;
    L15:
        if (r5.getType() != 0) goto L24;
        b.getInstance().a();     // Catch: Exception -> L12
        return;
    L24:
        return;
    }
}
