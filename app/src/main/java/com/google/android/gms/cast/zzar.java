package com.google.android.gms.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzar extends BroadcastReceiver {
    private zzar() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if ("com.google.android.gms.cast.remote_display.ACTION_NOTIFICATION_DISCONNECT".equals(r4.getAction()) == false) goto L7;
        CastRemoteDisplayLocalService.stopService();
        return;
    L7:
        if ("com.google.android.gms.cast.remote_display.ACTION_SESSION_ENDED".equals(r4.getAction()) == false) goto L10;
        CastRemoteDisplayLocalService.zzr(false);
        return;
    }

    /* synthetic */ zzar(zzaq r3) {
    }
}
