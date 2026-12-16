package org.chromium.net;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class NetworkChangeNotifierAutoDetect$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ NetworkChangeNotifierAutoDetect f$0;
    public /* synthetic */ ConnectivityManager.NetworkCallback f$1;

    public /* synthetic */ NetworkChangeNotifierAutoDetect$$ExternalSyntheticLambda2(NetworkChangeNotifierAutoDetect r3, ConnectivityManager.NetworkCallback r4) {
        this.f$0 = r3;
        this.f$1 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect.$r8$lambda$OOy97_eO0TEROR6VMI7jDYVRQxE(this.f$0, this.f$1);
    }
}
