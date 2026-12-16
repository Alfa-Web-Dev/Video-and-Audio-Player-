package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSDKNotificationManager {
    private static final List<AdSDKNotificationListener> sNotificationListeners = null;

    static {
        sNotificationListeners = Collections.synchronizedList(new ArrayList());
    }

    public AdSDKNotificationManager() {
    }

    public static void addSDKNotificationListener(AdSDKNotificationListener r3) {
        List<AdSDKNotificationListener> r4 = sNotificationListeners;
        monitor-enter(r4);
        r4.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static List<AdSDKNotificationListener> getNotificationListeners() {
        return sNotificationListeners;
    }

    public static void removeSDKNotificationListener(AdSDKNotificationListener r3) {
        List<AdSDKNotificationListener> r4 = sNotificationListeners;
        monitor-enter(r4);
        r4.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
