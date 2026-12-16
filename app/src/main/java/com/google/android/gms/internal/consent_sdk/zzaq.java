package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.google.android.ump.ConsentInformation;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq {
    static final zzdw zza = null;
    private final Application zzb;
    private final SharedPreferences zzc;
    private final Set zzd;

    static {
        zza = zzdw.zzj(AndroidTcfDataSource.TCF_TCSTRING_KEY, "IABGPP_HDR_GppString", "IABGPP_GppSID", InMobiNetworkKeys.IAB_US_PRIVACY_STRING);
    }

    zzaq(Application r4) {
        this.zzb = r4;
        SharedPreferences r5 = r4.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.zzc = r5;
        this.zzd = new HashSet(r5.getStringSet("written_values", Collections.EMPTY_SET));
    }

    public final int zza() {
        return this.zzc.getInt("consent_status", 0);
    }

    public final ConsentInformation.PrivacyOptionsRequirementStatus zzb() {
        String r3 = ConsentInformation.PrivacyOptionsRequirementStatus.f34949a.name();
        return ConsentInformation.PrivacyOptionsRequirementStatus.valueOf(this.zzc.getString("privacy_options_requirement_status", r3));
    }

    public final Map zzc() {
        Set<String> r3 = this.zzc.getStringSet("stored_info", zzdw.zzi());
        if (r3.isEmpty() == false) goto L5;
        r3 = zza;
    L5:
        HashMap r4 = new HashMap();
        Iterator<String> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L28;
        Application r6 = this.zzb;
        String r7 = r5.next();
        zzcu r8 = zzcw.zza(r6, r7);
        if (r8 == null) goto L10;
        Object r9 = r6.getSharedPreferences(r8.zza, 0).getAll().get(r8.zzb);
        if (r9 == null) goto L13;
        if ((r9 instanceof Boolean) == true) goto L17;
        if ((r9 instanceof Number) == true) goto L22;
        if ((r9 instanceof String) == true) goto L25;
        Log.d("UserMessagingPlatform", "Failed to fetch stored info: ".concat(String.valueOf(r7)));
        goto L7
    L25:
        String r10 = (String) r9;
    L26:
        r4.put(r7, r10);
        goto L7
    L22:
        r10 = r9.toString();
        goto L26
    L17:
        if (true == ((Boolean) r9).booleanValue()) goto L19;
        r10 = "0";
        goto L26
    L19:
        r10 = "1";
        goto L26
    L13:
        Log.d("UserMessagingPlatform", "Stored info not exists: ".concat(String.valueOf(r7)));
        goto L7
    L10:
        Log.d("UserMessagingPlatform", "Fetching request info: failed for key: ".concat(String.valueOf(r7)));
        goto L7
    L28:
        return r4;
    }

    public final Set zzd() {
        return this.zzd;
    }

    public final void zze() {
        Application r3 = this.zzb;
        Set r4 = this.zzd;
        zzcw.zzb(r3, r4);
        r4.clear();
        this.zzc.edit().remove("stored_info").remove("consent_status").remove("consent_type").remove("privacy_options_requirement_status").remove("is_pub_misconfigured").remove("written_values").commit();
    }

    public final void zzf() {
        this.zzc.edit().putStringSet("written_values", this.zzd).commit();
    }

    public final void zzg(int r3) {
        this.zzc.edit().putInt("consent_status", r3).commit();
    }

    public final void zzh(boolean r3) {
        this.zzc.edit().putBoolean("is_pub_misconfigured", r3).commit();
    }

    public final void zzi(ConsentInformation.PrivacyOptionsRequirementStatus r3) {
        this.zzc.edit().putString("privacy_options_requirement_status", r3.name()).commit();
    }

    public final void zzj(Set r3) {
        this.zzc.edit().putStringSet("stored_info", r3).commit();
    }

    public final boolean zzk() {
        return this.zzc.getBoolean("is_pub_misconfigured", false);
    }
}
