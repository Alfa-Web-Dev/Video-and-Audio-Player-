package org.chromium.net;

import android.net.ConnectivityManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r3, ConnectivityManager.NetworkCallback r4, Handler r5) {
        r3.registerDefaultNetworkCallback(r4, r5);
    }
}
