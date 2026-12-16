package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r3, NetworkRequest r4, ConnectivityManager.NetworkCallback r5, Handler r6) {
        r3.registerNetworkCallback(r4, r5, r6);
    }
}
