package com.iab.omid.library.vungle.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
public class d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f46075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f46076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f46077c;

    public interface a {
        void a(boolean r3);
    }

    public d() {
    }

    public void a(@NonNull Context r3) {
        if ((r3 instanceof Application) == false) goto L6;
        ((Application) r3).registerActivityLifecycleCallbacks(this);
        return;
    }

    @VisibleForTesting
    public ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo r3 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r3);
        return r3;
    }

    public boolean c() {
        return this.f46076b;
    }

    public boolean d() {
        return false;
    }

    public void e() {
        a(a());
    }

    public void f() {
        this.f46075a = true;
        boolean r3 = a();
        this.f46076b = r3;
        b(r3);
    }

    public void g() {
        this.f46075a = false;
        this.f46077c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        a(a());
    }

    public void a(a r3) {
        this.f46077c = r3;
    }

    public void b(boolean r3) {
    }

    private void a(boolean r3) {
        if (this.f46076b == r3) goto L10;
        this.f46076b = r3;
        if (this.f46075a == false) goto L11;
        b(r3);
        a r4 = this.f46077c;
        if (r4 == null) goto L12;
        r4.a(r3);
        return;
    L12:
        return;
    L11:
        return;
    }

    private boolean a() {
        if (b().importance != 100) goto L6;
        return true;
    L6:
        if (d() == false) goto L9;
        return true;
    L9:
        return false;
    }
}
