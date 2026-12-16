package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdh implements Serializable {
    zzdh() {
    }

    public static zzdh zzc() {
        return zzdf.zza;
    }

    public static zzdh zzd(Object r3) {
        return new zzdi(r3);
    }

    public abstract Object zza();

    public abstract boolean zzb();
}
