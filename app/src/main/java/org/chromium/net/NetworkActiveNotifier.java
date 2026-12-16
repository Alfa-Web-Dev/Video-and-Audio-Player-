package org.chromium.net;

import android.net.ConnectivityManager;
import internal.J.N;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkActiveNotifier implements ConnectivityManager.OnNetworkActiveListener {
    private boolean mAreNotificationsEnabled;
    private final ConnectivityManager mConnectivityManager;
    private final long mNativeNetworkActiveObserver;

    private NetworkActiveNotifier(long r3) {
        this.mNativeNetworkActiveObserver = r3;
        this.mConnectivityManager = (ConnectivityManager) org.chromium.base.zze.a().getSystemService("connectivity");
    }

    @CalledByNative
    public static NetworkActiveNotifier build(long r3) {
        return new NetworkActiveNotifier(r3);
    }

    @CalledByNative
    public void disableNotifications() {
        this.mAreNotificationsEnabled = false;
        this.mConnectivityManager.removeDefaultNetworkActiveListener(this);
    }

    @CalledByNative
    public void enableNotifications() {
        this.mAreNotificationsEnabled = true;
        this.mConnectivityManager.addDefaultNetworkActiveListener(this);
    }

    @CalledByNative
    public void fakeDefaultNetworkActive() {
        if (this.mAreNotificationsEnabled == false) goto L6;
        onNetworkActive();
        return;
    }

    @CalledByNative
    public boolean isDefaultNetworkActive() {
        return this.mConnectivityManager.isDefaultNetworkActive();
    }

    @Override // android.net.ConnectivityManager.OnNetworkActiveListener
    public void onNetworkActive() {
        N.MSZPA7qE(this.mNativeNetworkActiveObserver);
    }
}
