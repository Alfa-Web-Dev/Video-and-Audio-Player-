package ads_mobile_sdk;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class jj4 {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r3, NetworkRequest r4, ConnectivityManager.NetworkCallback r5, Handler r6) {
        r3.registerBestMatchingNetworkCallback(r4, r5, r6);
    }
}
