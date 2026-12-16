package com.unity3d.ads.core.data.datasource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u001a\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidCurrentActivityDataSource;", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "currentActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "getCurrentActivity", "onActivityResumed", "", "activity", "onActivityStopped", "onActivityDestroyed", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityPaused", "onActivitySaveInstanceState", "outState", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidCurrentActivityDataSource implements CurrentActivityDataSource, Application.ActivityLifecycleCallbacks {

    @Nullable
    private volatile WeakReference<Activity> currentActivity;

    public AndroidCurrentActivityDataSource(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        Context r4 = r3.getApplicationContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Application");
        ((Application) r4).registerActivityLifecycleCallbacks(this);
    }

    @Override // com.unity3d.ads.core.data.datasource.CurrentActivityDataSource
    @Nullable
    public Activity getCurrentActivity() {
        WeakReference<Activity> r3 = this.currentActivity;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r3, @Nullable Bundle r4) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r3) {
        Intrinsics.h(r3, "activity");
        WeakReference<Activity> r4 = this.currentActivity;
        if (r4 == null) goto L5;
        Activity r5 = r4.get();
    L6:
        if (r5 != r3) goto L9;
        this.currentActivity = null;
        return;
    L9:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r3) {
        Intrinsics.h(r3, "activity");
        this.currentActivity = new WeakReference(r3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r3, @NotNull Bundle r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r3) {
        Intrinsics.h(r3, "activity");
        WeakReference<Activity> r4 = this.currentActivity;
        if (r4 == null) goto L5;
        Activity r5 = r4.get();
    L6:
        if (r5 != r3) goto L9;
        this.currentActivity = null;
        return;
    L9:
        return;
    L5:
        r5 = null;
        goto L6
    }
}
