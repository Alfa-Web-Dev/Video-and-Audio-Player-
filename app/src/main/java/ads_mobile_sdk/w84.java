package ads_mobile_sdk;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.view.View;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class w84 implements j34, if1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f17468h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zy f17469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f17471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17475g;

    static {
        f17468h = new String[]{"android:establish_vpn_service", "android:establish_vpn_manager"};
    }

    public w84(Context r3, zy r4, ExecutorService r5, String[] r6) {
        this.f17472d = 0;
        this.f17473e = 0;
        this.f17474f = -1;
        this.f17475g = false;
        this.f17469a = r4;
        this.f17470b = r3;
        this.f17471c = r5;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r6) {
        c();
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f17475g == false) goto L11;
        long r3 = this.f17473e - this.f17472d;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
    L13:
        r6.put("vs", Long.valueOf(r3));
        r6.put("vf", Long.valueOf(b()));
        return;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L9
        r3 = -1;
        goto L13
    }

    @Override // ads_mobile_sdk.j34
    public final void b(HashMap r3) {
        c();
    }

    public final void c() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f17475g == false) goto L8;
        this.f17469a.getClass();     // Catch: Throwable -> L6
        this.f17473e = System.currentTimeMillis();     // Catch: Throwable -> L6
    L8:
        monitor-exit(this);     // Catch: Throwable -> L6
    }

    public final void d() {
        v84 r3 = new v84(this);
        on4.a((AppOpsManager) Preconditions.t(this.f17470b.getSystemService("appops")), f17468h, this.f17471c, r3);     // Catch: Throwable -> L5
        return;
    }

    public final long b() {
        monitor-enter(this);
        long r3 = this.f17474f;     // Catch: Throwable -> L6
        this.f17474f = -1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3, Context r4, View r5) {
        c();
    }

    @Override // ads_mobile_sdk.if1
    public final ListenableFuture a() {
        if (Build.VERSION.SDK_INT >= 30) goto L7;
        return Futures.k();
    L7:
        return Futures.m(new pn4(this), this.f17471c);
    }
}
