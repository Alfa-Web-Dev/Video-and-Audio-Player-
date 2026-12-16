package ads_mobile_sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class n74 extends BroadcastReceiver implements j34, if1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f10680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10681c;

    public n74(Context r3, ExecutorService r4) {
        this.f10681c = true;
        this.f10679a = r3;
        this.f10680b = r4;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3) {
        monitor-enter(this);
        boolean r4 = this.f10681c;     // Catch: Throwable -> L8
        monitor-exit(this);
        r3.put("up", Boolean.valueOf(r4));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // ads_mobile_sdk.j34
    public final void b(HashMap r3) {
        monitor-enter(this);
        boolean r4 = this.f10681c;     // Catch: Throwable -> L8
        monitor-exit(this);
        r3.put("up", Boolean.valueOf(r4));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void c() {
        monitor-enter(this);
        this.f10681c = false;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if ("android.intent.action.USER_PRESENT".equals(r4.getAction()) == false) goto L13;
        monitor-enter(this);
        this.f10681c = true;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        if ("android.intent.action.SCREEN_OFF".equals(r4.getAction()) == false) goto L18;
        c();
        return;
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3, Context r4, View r5) {
        monitor-enter(this);
        boolean r6 = this.f10681c;     // Catch: Throwable -> L8
        monitor-exit(this);
        r3.put("up", Boolean.valueOf(r6));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final /* synthetic */ Void b() {
        IntentFilter r3 = new IntentFilter();
        r3.addAction("android.intent.action.USER_PRESENT");
        r3.addAction("android.intent.action.SCREEN_OFF");
        this.f10679a.registerReceiver(this, r3);
        return null;
    }

    @Override // ads_mobile_sdk.if1
    public final ListenableFuture a() {
        return Futures.n(new ck4(this), this.f10680b);
    }
}
