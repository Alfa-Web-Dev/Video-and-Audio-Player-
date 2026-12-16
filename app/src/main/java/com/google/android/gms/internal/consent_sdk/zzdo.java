package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdo {
    private final zzdk zza;

    private zzdo(zzdk r3) {
        int r4 = zzdg.zzb;
        this.zza = r3;
    }

    public static zzdo zza(char r3) {
        return new zzdo(new zzdk(new zzde(',')));
    }

    static /* bridge */ /* synthetic */ Iterator zzc(zzdo r3, CharSequence r4) {
        return new zzdl(r3, r4, r3.zza.zza);
    }

    public final Iterable zzb(CharSequence r3) {
        return new zzdm(this, r3);
    }
}
