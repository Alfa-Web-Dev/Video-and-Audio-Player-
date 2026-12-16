package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultConnectivityMonitorFactory implements ConnectivityMonitorFactory {
    public DefaultConnectivityMonitorFactory() {
    }

    @Override // com.bumptech.glide.manager.ConnectivityMonitorFactory
    public ConnectivityMonitor a(Context r4, ConnectivityMonitor.ConnectivityListener r5) {
        if (ContextCompat.checkSelfPermission(r4, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L5;
        boolean r3 = true;
    L7:
        if (Log.isLoggable("ConnectivityMonitor", 3) == false) goto L12;
        if (r3 == false) goto L10;
        String r6 = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
    L11:
        Log.d("ConnectivityMonitor", r6);
        goto L12
    L10:
        r6 = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
    L12:
        if (r3 == false) goto L16;
        return new DefaultConnectivityMonitor(r4, r5);
    L16:
        return new NullConnectivityMonitor();
    L5:
        r3 = false;
        goto L7
    }
}
