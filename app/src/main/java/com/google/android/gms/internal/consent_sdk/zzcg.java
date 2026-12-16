package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzcg extends Enum {
    public static final zzcg zza = null;
    public static final zzcg zzb = null;
    public static final zzcg zzc = null;
    public static final zzcg zzd = null;
    public static final zzcg zze = null;
    public static final zzcg zzf = null;
    public static final zzcg zzg = null;
    public static final zzcg zzh = null;
    private static final /* synthetic */ zzcg[] zzi = null;

    static {
        zzcg r3 = new zzcg("DEBUG_PARAM_UNKNOWN", 0);
        zza = r3;
        zzcg r4 = new zzcg("ALWAYS_SHOW", 1);
        zzb = r4;
        zzcg r5 = new zzcg("GEO_OVERRIDE_EEA", 2);
        zzc = r5;
        zzcg r6 = new zzcg("GEO_OVERRIDE_REGULATED_US_STATE", 3);
        zzd = r6;
        zzcg r7 = new zzcg("GEO_OVERRIDE_OTHER", 4);
        zze = r7;
        zzcg r8 = new zzcg("GEO_OVERRIDE_NON_EEA", 5);
        zzf = r8;
        zzcg r9 = new zzcg("PREVIEWING_DEBUG_MESSAGES", 6);
        zzg = r9;
        zzcg r10 = new zzcg("GEO_OVERRIDE_USFL", 7);
        zzh = r10;
        zzi = new zzcg[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private zzcg(String r3, int r4) {
        super(r3, r4);
    }

    public static zzcg[] values() {
        return (zzcg[]) zzi.clone();
    }
}
