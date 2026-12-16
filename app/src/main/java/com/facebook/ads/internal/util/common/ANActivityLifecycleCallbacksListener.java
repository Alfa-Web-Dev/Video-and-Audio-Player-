package com.facebook.ads.internal.util.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class ANActivityLifecycleCallbacksListener implements Application.ActivityLifecycleCallbacks {
    public static final int ACTIVITY_CREATED = 1;
    public static final int ACTIVITY_DESTROYED = 6;
    public static final int ACTIVITY_PAUSED = 4;
    public static final int ACTIVITY_RESUMED = 3;
    public static final int ACTIVITY_STARTED = 2;
    public static final int ACTIVITY_STOPPED = 5;

    @Nullable
    private static ANActivityLifecycleCallbacksListener sANActivityLifecycleCallbacksListener;
    private static final Map<Activity, Integer> sActivityStateMap = null;

    static {
        sActivityStateMap = Collections.synchronizedMap(new WeakHashMap());
    }

    public ANActivityLifecycleCallbacksListener() {
    }

    @Nullable
    public static synchronized ANActivityLifecycleCallbacksListener getANActivityLifecycleCallbacksListener() {
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
        ANActivityLifecycleCallbacksListener r3 = sANActivityLifecycleCallbacksListener;     // Catch: Throwable -> L7
        monitor-exit(ANActivityLifecycleCallbacksListener.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static void registerActivityCallbacks(Context r3) {
        Context r4 = r3.getApplicationContext();
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if ((r4 instanceof Application) == true) goto L7;
    L11:
        monitor-exit(ANActivityLifecycleCallbacksListener.class);     // Catch: Throwable -> L9
        return;
    L7:
        if (sANActivityLifecycleCallbacksListener != null) goto L11;
        ANActivityLifecycleCallbacksListener r5 = new ANActivityLifecycleCallbacksListener();     // Catch: Throwable -> L9
        sANActivityLifecycleCallbacksListener = r5;     // Catch: Throwable -> L9
        ((Application) r4).registerActivityLifecycleCallbacks(r5);     // Catch: Throwable -> L9
        goto L11
    }

    public static void unregisterActivityCallbacks(Context r3) {
        Context r4 = r3.getApplicationContext();
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if ((r4 instanceof Application) == false) goto L9;
        ((Application) r4).unregisterActivityLifecycleCallbacks(sANActivityLifecycleCallbacksListener);     // Catch: Throwable -> L7
        sANActivityLifecycleCallbacksListener = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(ANActivityLifecycleCallbacksListener.class);     // Catch: Throwable -> L7
    }

    public Map<Activity, Integer> getActivityStateMap() {
        return sActivityStateMap;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
        sActivityStateMap.put(r3, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
        sActivityStateMap.put(r3, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
        sActivityStateMap.put(r3, 4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
        sActivityStateMap.put(r3, 3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        sActivityStateMap.put(r3, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        sActivityStateMap.put(r3, 5);
    }
}
