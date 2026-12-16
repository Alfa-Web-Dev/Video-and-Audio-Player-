package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;

/* JADX INFO: loaded from: classes3.dex */
final class zzn {
    private final Application zza;
    private final zzaq zzb;

    zzn(Application r3, zzaq r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    static /* bridge */ /* synthetic */ Application zza(zzn r3) {
        return r3.zza;
    }

    static /* bridge */ /* synthetic */ zzaq zzb(zzn r3) {
        return r3.zzb;
    }

    final zzcl zzc(Activity r8, ConsentRequestParameters r9) throws zzg {
        ConsentDebugSettings r3 = r9.a();
        if (r3 != null) goto L6;
        r3 = new ConsentDebugSettings.Builder(this.zza).a();
    L6:
        return zzp.zza(new zzp(this, r8, r3, r9, null));
    }
}
