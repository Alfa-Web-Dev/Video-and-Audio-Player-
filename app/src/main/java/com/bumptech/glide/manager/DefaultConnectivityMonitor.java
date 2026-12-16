package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ConnectivityMonitor.ConnectivityListener f25326b;

    DefaultConnectivityMonitor(Context r3, ConnectivityMonitor.ConnectivityListener r4) {
        this.f25325a = r3.getApplicationContext();
        this.f25326b = r4;
    }

    private void a() {
        SingletonConnectivityReceiver.a(this.f25325a).d(this.f25326b);
    }

    private void f() {
        SingletonConnectivityReceiver.a(this.f25325a).e(this.f25326b);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
        a();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
        f();
    }
}
