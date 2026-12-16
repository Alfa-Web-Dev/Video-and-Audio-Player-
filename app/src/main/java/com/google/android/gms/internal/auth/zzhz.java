package com.google.android.gms.internal.auth;

import android.util.Base64;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhz implements zzhx {
    public static final zzdc zza = null;
    public static final zzdc zzb = null;
    public static final zzdc zzc = null;
    public static final zzdc zzd = null;
    public static final zzdc zze = null;
    public static final zzdc zzf = null;
    public static final zzdc zzg = null;
    public static final zzdc zzh = null;
    public static final zzdc zzi = null;
    public static final zzdc zzj = null;
    public static final zzdc zzk = null;
    public static final zzdc zzl = null;
    public static final zzdc zzm = null;

    static {
        zzcz r3 = new zzcz(zzcr.zza("com.google.android.gms.auth_account")).zzb().zza();
        zza = r3.zzc("getTokenRefactor__account_data_service_sample_percentage", 0.0d);
        zzb = r3.zze("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        zzc = r3.zzd("getTokenRefactor__account_manager_timeout_seconds", 20);
        zzd = r3.zzd("getTokenRefactor__android_id_shift", 0);
        zze = r3.zzf("getTokenRefactor__blocked_packages", zzhs.zzp(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), zzhy.zza);     // Catch: Exception -> L6
        zzf = r3.zze("getTokenRefactor__chimera_get_token_evolved", true);
        zzg = r3.zzd("getTokenRefactor__clear_token_timeout_seconds", 20);
        zzh = r3.zzd("getTokenRefactor__default_task_timeout_seconds", 20);
        zzi = r3.zze("getTokenRefactor__gaul_accounts_api_evolved", false);
        zzj = r3.zze("getTokenRefactor__gaul_token_api_evolved", false);
        zzk = r3.zzd("getTokenRefactor__get_token_timeout_seconds", 120);
        zzl = r3.zze("getTokenRefactor__gms_account_authenticator_evolved", true);
        zzm = r3.zzc("getTokenRefactor__gms_account_authenticator_sample_percentage", 0.0d);
        return;
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public zzhz() {
    }

    @Override // com.google.android.gms.internal.auth.zzhx
    public final zzhs zza() {
        return (zzhs) zze.zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzhx
    public final boolean zzb() {
        return ((Boolean) zzi.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.auth.zzhx
    public final boolean zzc() {
        return ((Boolean) zzj.zzb()).booleanValue();
    }
}
