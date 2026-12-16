package com.google.android.gms.cast.framework;

import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzbb extends zzar {
    final /* synthetic */ SessionProvider zza;

    /* synthetic */ zzbb(SessionProvider r3, zzba r4) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.framework.zzas
    @Nullable
    public final IObjectWrapper zzb(@Nullable String r3) {
        Session r4 = this.zza.createSession(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.zzl();
    }

    @Override // com.google.android.gms.cast.framework.zzas
    public final String zzc() {
        return this.zza.getCategory();
    }

    @Override // com.google.android.gms.cast.framework.zzas
    public final boolean zzd() {
        return this.zza.isSessionRecoverable();
    }
}
