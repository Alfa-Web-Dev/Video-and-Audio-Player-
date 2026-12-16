package com.rocks.music.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    public NotificationDismissReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        NotificationEvents.c(r3, r4.getStringExtra("notif_landing_type"));
    }
}
