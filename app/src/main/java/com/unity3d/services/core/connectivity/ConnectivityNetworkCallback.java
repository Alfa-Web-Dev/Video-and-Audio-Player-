package com.unity3d.services.core.connectivity;

import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.unity3d.services.core.properties.ClientProperties;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(21)
public class ConnectivityNetworkCallback extends ConnectivityManager.NetworkCallback {
    private static ConnectivityNetworkCallback _impl;

    static {
    }

    public ConnectivityNetworkCallback() {
    }

    public static synchronized void register() {
        monitor-enter(ConnectivityNetworkCallback.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (_impl != null) goto L10;
        _impl = new ConnectivityNetworkCallback();     // Catch: Throwable -> L8
        ((ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().build(), _impl);     // Catch: Throwable -> L8
    L10:
        monitor-exit(ConnectivityNetworkCallback.class);
    }

    public static synchronized void unregister() {
        monitor-enter(ConnectivityNetworkCallback.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (_impl == null) goto L10;
        ((ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")).unregisterNetworkCallback(_impl);     // Catch: Throwable -> L8
        _impl = null;     // Catch: Throwable -> L8
    L10:
        monitor-exit(ConnectivityNetworkCallback.class);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network r3) {
        ConnectivityMonitor.connected();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network r3, NetworkCapabilities r4) {
        ConnectivityMonitor.connectionStatusChanged();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network r3, LinkProperties r4) {
        ConnectivityMonitor.connectionStatusChanged();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network r3) {
        ConnectivityMonitor.disconnected();
    }
}
