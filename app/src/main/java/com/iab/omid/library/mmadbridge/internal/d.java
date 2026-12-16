package com.iab.omid.library.mmadbridge.internal;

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
    private boolean f45786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f45787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f45788c;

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
    ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo r3 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r3);
        return r3;
    }

    public boolean c() {
        return this.f45787b;
    }

    protected boolean d() {
        return false;
    }

    public void e() {
        this.f45786a = true;
        boolean r3 = a();
        this.f45787b = r3;
        b(r3);
    }

    public void f() {
        this.f45786a = false;
        this.f45788c = null;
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
        this.f45788c = r3;
    }

    protected void b(boolean r3) {
    }

    private void a(boolean r3) {
        if (this.f45787b == r3) goto L10;
        this.f45787b = r3;
        if (this.f45786a == false) goto L11;
        b(r3);
        a r4 = this.f45788c;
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
