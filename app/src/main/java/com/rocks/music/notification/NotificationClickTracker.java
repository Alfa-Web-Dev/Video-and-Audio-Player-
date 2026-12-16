package com.rocks.music.notification;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.rocks.music.notification.inbox.NotificationInbox;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationClickTracker implements Application.ActivityLifecycleCallbacks {
    public NotificationClickTracker() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r4, Bundle r5) {
        if (r5 != null) goto L21;
        Intent r6 = r4.getIntent();     // Catch: Throwable -> L16
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.hasExtra("notif_inbox_key") == false) goto L12;
        NotificationInbox.n(r4, r6.getStringExtra("notif_inbox_key"));     // Catch: Throwable -> L16
        r6.removeExtra("notif_inbox_key");     // Catch: Throwable -> L16
    L12:
        if (r6.hasExtra("notif_landing_type") == false) goto L20;
        NotificationEvents.a(r4, r6.getStringExtra("notif_landing_type"));     // Catch: Throwable -> L16
        r6.removeExtra("notif_landing_type");     // Catch: Throwable -> L16
        return;
    L20:
        return;
    L22:
        return;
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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
    }
}
