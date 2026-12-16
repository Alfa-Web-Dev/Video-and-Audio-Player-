package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class D1 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1 f46398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f46399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f46400c;

    public D1(Context r3) {
        this.f46400c = r3;
        Looper r4 = Looper.getMainLooper();
        Intrinsics.g(r4, "getMainLooper(...)");
        this.f46398a = new C1(r4);
    }

    public static final void a(Context r3, D1 r4) {
        if (E1.a(r3) == false) goto L5;
        return;
    L5:
        if (r4.f46399b != null) goto L9;
        r4.f46398a.sendEmptyMessageDelayed(1001, androidx.media3.common.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
        Intrinsics.h(r3, "activity");
        WeakReference r4 = this.f46399b;
        if (r4 == null) goto L5;
        Activity r5 = (Activity) r4.get();
    L7:
        if (Intrinsics.c(r5, r3) == true) goto L9;
        this.f46399b = new WeakReference(r3);
    L9:
        this.f46398a.removeMessages(1001);
        this.f46398a.sendEmptyMessage(1002);
        return;
    L5:
        r5 = null;
        goto L7
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
        Intrinsics.h(r3, "activity");
        WeakReference r4 = this.f46399b;
        if (r4 == null) goto L5;
        Activity r5 = (Activity) r4.get();
    L7:
        if (Intrinsics.c(r5, r3) == true) goto L9;
        this.f46399b = new WeakReference(r3);
    L9:
        this.f46398a.removeMessages(1001);
        this.f46398a.sendEmptyMessage(1002);
        return;
    L5:
        r5 = null;
        goto L7
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r4) {
        Intrinsics.h(r4, "activity");
        WeakReference r3 = this.f46399b;
        if (r3 == null) goto L5;
        Activity r5 = (Activity) r3.get();
    L7:
        if (Intrinsics.c(r5, r4) == false) goto L11;
        this.f46398a.sendEmptyMessageDelayed(1001, androidx.media3.common.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        return;
    L11:
        if (this.f46399b != null) goto L14;
        final Context r6 = this.f46400c;
        Runnable r7 = new i0.i(r6, this);
        Context r8 = Ji.f46860a;
        Intrinsics.h(r7, "runnable");
        Ji.f46866g.submit(r7);
        return;
    L14:
        return;
    L5:
        r5 = null;
        goto L7
    }
}
