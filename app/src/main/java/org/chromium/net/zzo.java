package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzo implements NetworkChangeNotifierAutoDetect.Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NetworkChangeNotifier f98673a;

    zzo(NetworkChangeNotifier r3) {
        Objects.requireNonNull(r3);
        this.f98673a = r3;
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onConnectionCostChanged(int r3) {
        this.f98673a.notifyObserversOfConnectionCostChange(r3);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onConnectionSubtypeChanged(int r3) {
        this.f98673a.notifyObserversOfConnectionSubtypeChange(r3);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onConnectionTypeChanged(int r3) {
        NetworkChangeNotifier.m447$$Nest$mupdateCurrentConnectionType(this.f98673a, r3);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onNetworkConnect(long r3, int r4) {
        this.f98673a.notifyObserversOfNetworkConnect(r3, r4);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onNetworkDisconnect(long r3) {
        this.f98673a.notifyObserversOfNetworkDisconnect(r3);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void onNetworkSoonToDisconnect(long r3) {
        this.f98673a.notifyObserversOfNetworkSoonToDisconnect(r3);
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.Observer
    public final void purgeActiveNetworkList(long[] r3) {
        this.f98673a.notifyObserversToPurgeActiveNetworkList(r3);
    }
}
