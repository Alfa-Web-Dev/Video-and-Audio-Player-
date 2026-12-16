package com.mbridge.msdk.config.component.status;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f52401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Handler f52406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f52407g;

    public b(Context r3) {
        this.f52401a = new CopyOnWriteArrayList();
        this.f52402b = 0;
        this.f52403c = 0;
        this.f52404d = true;
        this.f52405e = true;
        this.f52406f = new Handler();
        this.f52407g = new g(this);
        if (r3 != null) goto L5;
        return;
    L5:
        ((Application) r3.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    public static /* synthetic */ void a(b r3) {
        r3.c();
    }

    private /* synthetic */ void c() {
        a();
        b();
    }

    public void b(a r3) {
        this.f52401a.remove(r3);     // Catch: Throwable -> L4
        return;
    L4:
        q0.b("LifecyclePublisher", "remove subscriber error");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity r3, @Nullable Bundle r4) {
        a("LifecycleChanged", "onActivityCreated");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity r3) {
        a("LifecycleChanged", "onActivityDestroyed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity r4) {
        this.f52403c--;
        a("LifecycleChanged", "onActivityPaused");
        if (this.f52403c != 0) goto L6;
        this.f52406f.postDelayed(this.f52407g, 700);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity r3) {
        this.f52403c++;
        a("LifecycleChanged", "onActivityResumed");
        if (this.f52403c == 1) goto L5;
        return;
    L5:
        if (this.f52404d == false) goto L8;
        a("916003", "");
        this.f52404d = false;
        return;
    L8:
        this.f52406f.removeCallbacks(this.f52407g);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity r3, @NonNull Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity r3) {
        this.f52402b++;
        a("LifecycleChanged", "onActivityStarted");
        if (this.f52402b == 1) goto L5;
        return;
    L5:
        if (this.f52405e == false) goto L9;
        this.f52405e = false;
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity r3) {
        this.f52402b--;
        a("LifecycleChanged", "onActivityStopped");
        b();
    }

    public void a(a r3) {
        this.f52401a.add(r3);     // Catch: Throwable -> L4
        return;
    L4:
        q0.b("LifecyclePublisher", "add subscriber error");
    }

    private void b() {
        if (this.f52402b == 0) goto L5;
        return;
    L5:
        if (this.f52404d == false) goto L9;
        a("916004", "");
        this.f52405e = true;
        return;
    }

    private void a(com.mbridge.msdk.config.component.base.b r3) {
        Iterator<a> r4 = this.f52401a.iterator();     // Catch: Throwable -> L8
    L4:
        if (r4.hasNext() == false) goto L7;
        r4.next().a(r3);     // Catch: Throwable -> L8
        goto L4
    L7:
        return;
    L8:
        q0.b("LifecyclePublisher", "notifySubscriber error");
    }

    private void a(String r3, String r4) {
        com.mbridge.msdk.config.component.base.b r5 = new com.mbridge.msdk.config.component.base.b();
        r5.b(r3);
        HashMap r6 = new HashMap();
        r6.put(com.mbridge.msdk.config.component.common.util.c.b(StatisticData.ERROR_CODE_NOT_FOUND), r4);
        r5.a(r6);
        a(r5);
    }

    private void a() {
        if (this.f52403c != 0) goto L6;
        this.f52404d = true;
        return;
    }
}
