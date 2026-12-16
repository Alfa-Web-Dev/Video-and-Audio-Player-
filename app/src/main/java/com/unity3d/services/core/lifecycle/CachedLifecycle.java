package com.unity3d.services.core.lifecycle;

import com.unity3d.services.core.properties.ClientProperties;

/* JADX INFO: loaded from: classes6.dex */
public class CachedLifecycle {
    private static LifecycleCache _listener;

    public CachedLifecycle() {
    }

    public static LifecycleCache getLifecycleListener() {
        return _listener;
    }

    public static void register() {
        if (ClientProperties.getApplication() != null) goto L5;
        return;
    L5:
        if (getLifecycleListener() != null) goto L9;
        setLifecycleListener(new LifecycleCache());
        ClientProperties.getApplication().registerActivityLifecycleCallbacks(getLifecycleListener());
        return;
    }

    public static void setLifecycleListener(LifecycleCache r3) {
        _listener = r3;
    }

    public static void unregister() {
        if (ClientProperties.getApplication() != null) goto L5;
        return;
    L5:
        if (getLifecycleListener() == null) goto L9;
        ClientProperties.getApplication().unregisterActivityLifecycleCallbacks(getLifecycleListener());
        setLifecycleListener(null);
        return;
    }
}
