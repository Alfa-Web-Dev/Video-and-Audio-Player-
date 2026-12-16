package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhv implements zzhu {
    public static final zzdc zza = null;
    public static final zzdc zzb = null;
    public static final zzdc zzc = null;
    public static final zzdc zzd = null;
    public static final zzdc zze = null;

    static {
        zzcz r3 = new zzcz(zzcr.zza("com.google.android.gms.auth_account")).zzb().zza();
        zza = r3.zze("Aang__create_auth_exception_with_pending_intent", false);
        zzb = r3.zze("Aang__enable_add_account_restrictions", false);
        zzc = r3.zze("Aang__log_missing_gaia_id_event", true);
        zzd = r3.zze("Aang__log_obfuscated_gaiaid_status", true);
        zze = r3.zze("Aang__switch_clear_token_to_aang", false);
    }

    public zzhv() {
    }

    @Override // com.google.android.gms.internal.auth.zzhu
    public final boolean zza() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
