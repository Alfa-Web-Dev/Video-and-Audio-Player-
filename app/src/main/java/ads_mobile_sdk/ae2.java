package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ae2 implements j34, if1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NetworkCapabilities f364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Network f365d;

    public ae2(Context r3, ExecutorService r4) {
        this.f364c = null;
        this.f365d = null;
        this.f362a = r3;
        this.f363b = r4;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3, Context r4, View r5) {
    }

    @Override // ads_mobile_sdk.j34
    public final void b(HashMap r3) {
    }

    public final void c() {
        zd2 r3 = new zd2(this);
        ((ConnectivityManager) Preconditions.t(this.f362a.getSystemService("connectivity"))).registerDefaultNetworkCallback(r3);     // Catch: Throwable -> L5
        return;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3) {
        monitor-enter(this);
        NetworkCapabilities r4 = this.f364c;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        r3.put("ntc", r4);
        r3.put("nt", Long.valueOf(b()));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final long b() {
        monitor-enter(this);
        NetworkCapabilities r3 = this.f364c;     // Catch: Throwable -> L10
        if (r3 != null) goto L6;
    L22:
        monitor-exit(this);     // Catch: Throwable -> L10
        return -1;
    L6:
        if (r3.hasTransport(4) == false) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L10
        return 2;
    L13:
        if (this.f364c.hasTransport(1) == false) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L10
        return 1;
    L18:
        if (this.f364c.hasTransport(0) == false) goto L22;
        monitor-exit(this);     // Catch: Throwable -> L10
        return 0;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // ads_mobile_sdk.if1
    public final ListenableFuture a() {
        return Futures.m(new rf4(this), this.f363b);
    }
}
