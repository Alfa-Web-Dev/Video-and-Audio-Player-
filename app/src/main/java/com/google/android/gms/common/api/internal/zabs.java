package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zabs extends BroadcastReceiver {

    @Nullable
    Context zaa;
    private final zabr zab;

    public zabs(zabr r3) {
        this.zab = r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        Uri r5 = r4.getData();
        if (r5 == null) goto L5;
        String r6 = r5.getSchemeSpecificPart();
    L7:
        if ("com.google.android.gms".equals(r6) == false) goto L10;
        this.zab.zaa();
        zab();
        return;
    L10:
        return;
    L5:
        r6 = null;
        goto L7
    }

    public final void zaa(Context r3) {
        this.zaa = r3;
    }

    public final synchronized void zab() {
        monitor-enter(this);
        Context r3 = this.zaa;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.unregisterReceiver(this);     // Catch: Throwable -> L6
    L8:
        this.zaa = null;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
