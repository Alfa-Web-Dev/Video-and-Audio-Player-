package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzcf extends ContentObserver {
    final /* synthetic */ zzcg zza;

    zzcf(zzcg r3, Handler r4) {
        this.zza = r3;
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        this.zza.zze();
    }
}
