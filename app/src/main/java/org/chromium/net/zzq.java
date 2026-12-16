package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi(28)
final class zzq extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LinkProperties f98675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zzn f98676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ NetworkChangeNotifierAutoDetect f98677c;

    /* synthetic */ zzq(NetworkChangeNotifierAutoDetect r3, NetworkChangeNotifierAutoDetectIA r4) {
        Objects.requireNonNull(r3);
        this.f98677c = r3;
    }

    private final ConnectivityManagerWrapper.NetworkState a(Network r13) {
        int r3 = -1;
        if (this.f98676b.c(1) == false) goto L5;
    L6:
        int r6 = 1;
    L7:
        int r7 = -1;
    L34:
        return new ConnectivityManagerWrapper.NetworkState(true, r6, r7, !this.f98676b.b(11), String.valueOf(ConnectivityManagerWrapper.networkToNetId(r13)), a.a(this.f98675a), b.a(this.f98675a));
    L5:
        if (this.f98676b.c(5) == true) goto L6;
        int r4 = 0;
        if (this.f98676b.c(0) == false) goto L18;
        if (ConnectivityManagerWrapper.getDeriveConnectionTypeFromCapabilities() == false) goto L14;
        r3 = ConnectivityManagerWrapper.cellularSubtypeFromKbps(this.f98676b.a());
    L13:
        r7 = r3;
        r6 = r4;
        goto L34
    L14:
        NetworkInfo r5 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(this.f98677c).getRawNetworkInfo(r13);
        if (r5 == null) goto L13;
        r3 = r5.getSubtype();
        goto L13
    L18:
        if (this.f98676b.c(3) == false) goto L22;
        int r8 = 9;
    L20:
        r6 = r8;
        goto L7
    L22:
        if (this.f98676b.c(2) == false) goto L25;
        r8 = 7;
        goto L20
    L25:
        if (this.f98676b.c(4) == false) goto L32;
        r4 = 17;
        if (ConnectivityManagerWrapper.getDeriveConnectionTypeFromCapabilities() == true) goto L13;
        NetworkInfo r9 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(this.f98677c).getNetworkInfo(r13);
        if (r9 == null) goto L13;
        r4 = r9.getType();
        goto L13
    L32:
        r6 = -1;
        r7 = -1;
        goto L34
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r3) {
        this.f98675a = null;
        this.f98676b = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network r3, NetworkCapabilities r4) {
        this.f98676b = new zzn(r4);
        NetworkChangeNotifierAutoDetect r5 = this.f98677c;
        if (NetworkChangeNotifierAutoDetect.m452$$Nest$fgetmRegistered(r5) == true) goto L5;
        return;
    L5:
        if (this.f98675a != null) goto L7;
        return;
    L7:
        if (this.f98676b == null) goto L12;
        NetworkChangeNotifierAutoDetect.m455$$Nest$mconnectionTypeChangedTo(r5, a(r3));
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network r3, LinkProperties r4) {
        this.f98675a = r4;
        NetworkChangeNotifierAutoDetect r5 = this.f98677c;
        if (NetworkChangeNotifierAutoDetect.m452$$Nest$fgetmRegistered(r5) == true) goto L5;
        return;
    L5:
        if (this.f98675a != null) goto L7;
        return;
    L7:
        if (this.f98676b == null) goto L12;
        NetworkChangeNotifierAutoDetect.m455$$Nest$mconnectionTypeChangedTo(r5, a(r3));
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r10) {
        this.f98675a = null;
        this.f98676b = null;
        NetworkChangeNotifierAutoDetect r11 = this.f98677c;
        if (NetworkChangeNotifierAutoDetect.m452$$Nest$fgetmRegistered(r11) == false) goto L6;
        NetworkChangeNotifierAutoDetect.m455$$Nest$mconnectionTypeChangedTo(r11, new ConnectivityManagerWrapper.NetworkState(false, -1, -1, false, null, false, ""));
        return;
    }
}
