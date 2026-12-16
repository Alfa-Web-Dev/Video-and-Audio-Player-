package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Trace;
import java.util.Objects;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes7.dex */
final class zzx extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Network f98692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NetworkChangeNotifierAutoDetect f98693b;

    /* synthetic */ zzx(NetworkChangeNotifierAutoDetect r3, NetworkChangeNotifierAutoDetectIA r4) {
        Objects.requireNonNull(r3);
        this.f98693b = r3;
    }

    private final boolean b(Network r3, zzn r4) {
        if (c(r3) == true) goto L12;
        if (r4 != null) goto L6;
        return true;
    L6:
        if (r4.c(4) == true) goto L8;
        return false;
    L8:
        if (NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(this.f98693b).vpnAccessible(r3) == false) goto L16;
        return false;
    L16:
        return true;
    L12:
        return true;
    }

    private final boolean c(Network r3) {
        Network r4 = this.f98692a;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.equals(r3) == true) goto L10;
        return true;
    L10:
        return false;
    }

    final void a() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.initializeVpnInPlace");
        NetworkChangeNotifierAutoDetect r3 = this.f98693b;     // Catch: Throwable -> L11
        Network[] r4 = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r3), null);     // Catch: Throwable -> L11
        this.f98692a = null;     // Catch: Throwable -> L11
        if (r4.length != 1) goto L13;
        zzn r5 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r3).getNetworkCapabilities(r4[0]);     // Catch: Throwable -> L11
        if (r5 == null) goto L13;
        if (r5.c(4) == false) goto L13;
        this.f98692a = r4[0];     // Catch: Throwable -> L11
    L13:
        Trace.endSection();
        return;
    L11:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L17
    L19:
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r9) {
        TraceEvent r3 = TraceEvent.a("NetworkChangeNotifierCallback::onAvailable", null);
        NetworkChangeNotifierAutoDetect r4 = this.f98693b;     // Catch: Throwable -> L14
        zzn r5 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r4).getNetworkCapabilities(r9);     // Catch: Throwable -> L14
        if (b(r9, r5) == false) goto L7;
    L24:
        if (r3 == null) goto L37;
        r3.close();
        return;
    L37:
        return;
    L7:
        if (r5.c(4) == false) goto L13;
        Network r6 = this.f98692a;     // Catch: Throwable -> L14
        if (r6 != null) goto L11;
    L12:
        boolean r7 = true;
    L16:
        if (r7 == false) goto L18;
        this.f98692a = r9;     // Catch: Throwable -> L14
    L18:
        long r8 = ConnectivityManagerWrapper.networkToNetId(r9);     // Catch: Throwable -> L14
        if (ConnectivityManagerWrapper.getDeriveConnectionTypeFromCapabilities() == false) goto L22;
        int r10 = ConnectivityManagerWrapper.getConnectionTypeFromCapabilities(r5);     // Catch: Throwable -> L14
    L23:
        NetworkChangeNotifierAutoDetect.m456$$Nest$mrunOnThread(r4, new zzs(this, r8, r10, r7));     // Catch: Throwable -> L14
        goto L24
    L22:
        r10 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r4).getConnectionType(r9);     // Catch: Throwable -> L14
        goto L23
    L11:
        if (r9.equals(r6) == false) goto L12;
    L13:
        r7 = false;
    L14:
        th = move-exception;
        if (r3 == null) goto L38;
        r3.close();     // Catch: Throwable -> L30
        throw th;
    L30:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L38:
        throw th;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network r5, NetworkCapabilities r6) {
        TraceEvent r3 = TraceEvent.a("NetworkChangeNotifierCallback::onCapabilitiesChanged", null);
        zzn r4 = new zzn(r6);     // Catch: Throwable -> L9
        if (b(r5, r4) == true) goto L13;
        long r7 = ConnectivityManagerWrapper.networkToNetId(r5);     // Catch: Throwable -> L9
        if (ConnectivityManagerWrapper.getDeriveConnectionTypeFromCapabilities() == false) goto L11;
        int r8 = ConnectivityManagerWrapper.getConnectionTypeFromCapabilities(r4);     // Catch: Throwable -> L9
    L12:
        NetworkChangeNotifierAutoDetect.m456$$Nest$mrunOnThread(this.f98693b, new zzt(this, r7, r8));     // Catch: Throwable -> L9
        goto L13
    L11:
        r8 = NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(this.f98693b).getConnectionType(r5);     // Catch: Throwable -> L9
    L13:
        if (r3 == null) goto L26;
        r3.close();
        return;
    L26:
        return;
    L9:
        th = move-exception;
        if (r3 != null) goto L24;
    L21:
        throw th;
    L24:
        r3.close();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLosing(Network r4, int r5) {
        TraceEvent r6 = TraceEvent.a("NetworkChangeNotifierCallback::onLosing", null);
        NetworkChangeNotifierAutoDetect r3 = this.f98693b;     // Catch: Throwable -> L7
        if (b(r4, NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r3).getNetworkCapabilities(r4)) == true) goto L9;
        NetworkChangeNotifierAutoDetect.m456$$Nest$mrunOnThread(r3, new zzu(this, ConnectivityManagerWrapper.networkToNetId(r4)));     // Catch: Throwable -> L7
    L9:
        if (r6 == null) goto L22;
        r6.close();
        return;
    L22:
        return;
    L7:
        th = move-exception;
        if (r6 != null) goto L18;
    L17:
        throw th;
    L18:
        r6.close();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r6) {
        TraceEvent r3 = TraceEvent.a("NetworkChangeNotifierCallback::onLost", null);
    L11:
        th = move-exception;
        if (r3 != null) goto L25;
    L22:
        throw th;
    L25:
        r3.close();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        th.addSuppressed(th);
        goto L22
    L4:
        if (c(r6) == true) goto L14;
        NetworkChangeNotifierAutoDetect r4 = this.f98693b;     // Catch: Throwable -> L11
        NetworkChangeNotifierAutoDetect.m456$$Nest$mrunOnThread(r4, new zzv(this, r6));     // Catch: Throwable -> L11
        if (this.f98692a == null) goto L14;
        this.f98692a = null;     // Catch: Throwable -> L11
        Network[] r7 = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.m449$$Nest$fgetmConnectivityManagerWrapper(r4), r6);     // Catch: Throwable -> L11
        int r5 = r7.length;     // Catch: Throwable -> L11
        int r8 = 0;
    L9:
        if (r8 >= r5) goto L13;
        onAvailable(r7[r8]);     // Catch: Throwable -> L11
        r8 = r8 + 1;     // Catch: Throwable -> L11
        goto L9
    L13:
        r4.updateCurrentNetworkState();     // Catch: Throwable -> L11
        NetworkChangeNotifierAutoDetect.m456$$Nest$mrunOnThread(r4, new zzw(this, r4.getCurrentNetworkState().getConnectionType()));     // Catch: Throwable -> L11
    L14:
        if (r3 == null) goto L28;
        r3.close();
        return;
    }
}
