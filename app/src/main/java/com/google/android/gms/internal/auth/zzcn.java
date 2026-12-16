package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzcn extends ContentObserver {
    zzcn(zzco r3, Handler r4) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        zzdc.zzc();
    }
}
