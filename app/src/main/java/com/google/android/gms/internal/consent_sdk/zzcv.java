package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcv {
    private static final zzdw zza = null;
    private final Map zzb;
    private final Context zzc;
    private final Map zzd;

    static {
        zza = zzdw.zzk("UMP_CoMoAdStoragePurposeConsentStatus", "UMP_CoMoAdUserDataPurposeConsentStatus", "UMP_CoMoAdPersonalizationPurposeConsentStatus", "UMP_CoMoAnalyticsStoragePurposeConsentStatus", "IABTCF_gdprApplies");
    }

    public zzcv(Context r3) {
        this.zzb = new HashMap();
        this.zzd = new HashMap();
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ SharedPreferences.Editor zza(zzcv r3, String r4) {
        return r3.zzf(r4);
    }

    private final SharedPreferences.Editor zzf(String r4) {
        Map r3 = this.zzd;
        if (r3.containsKey(r4) == true) goto L6;
        r3.put(r4, this.zzc.getSharedPreferences(r4, 0).edit());
    L6:
        return (SharedPreferences.Editor) r3.get(r4);
    }

    public final Map zzb() {
        return this.zzb;
    }

    public final void zzc() {
        Iterator r3 = this.zzd.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((SharedPreferences.Editor) r3.next()).commit();
        goto L4
    }

    public final void zzd() {
        this.zzb.clear();
    }

    public final boolean zze(String r5, @Nullable Object r6) {
        zzcu r7 = zzcw.zza(this.zzc, r5);
        if (r7 != null) goto L5;
        return false;
    L5:
        SharedPreferences.Editor r3 = zzf(r7.zza);
        if ((r6 instanceof Integer) == false) goto L11;
        Integer r8 = (Integer) r6;
        String r9 = r7.zzb;
        r3.putInt(r9, r8.intValue());
        if (zza.contains(r9) == false) goto L28;
        this.zzb.put(r9, r8);
        return true;
    L28:
        return true;
    L11:
        if ((r6 instanceof Long) == false) goto L14;
        r3.putLong(r7.zzb, ((Long) r6).longValue());
        return true;
    L14:
        if ((r6 instanceof Double) == false) goto L17;
        r3.putFloat(r7.zzb, ((Double) r6).floatValue());
        return true;
    L17:
        if ((r6 instanceof Float) == false) goto L20;
        r3.putFloat(r7.zzb, ((Float) r6).floatValue());
        return true;
    L20:
        if ((r6 instanceof Boolean) == false) goto L23;
        r3.putBoolean(r7.zzb, ((Boolean) r6).booleanValue());
        return true;
    L23:
        if ((r6 instanceof String) == false) goto L27;
        String r10 = r7.zzb;
        r3.putString(r10, (String) r6);
        return true;
    L27:
        return false;
    }
}
