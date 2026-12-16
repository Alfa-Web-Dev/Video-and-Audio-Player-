package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl {
    private final zzam zza;
    private final Context zzb;

    zzl(Application r3, zzam r4) {
        this.zza = r4;
        this.zzb = r3.getApplicationContext();
    }

    public final void zza(Map r17) {
        zzam r3 = this.zza;
        if (r3.zzd() == true) goto L5;
        return;
    L5:
        r3.zzb(this.zzb);
        Integer r4 = (Integer) r17.get("IABTCF_gdprApplies");
        HashMap r5 = new HashMap();
        Iterator r6 = r17.keySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L61;
        String r7 = (String) r6.next();
        if (r7.equals("IABTCF_gdprApplies") == true) goto L7;
        switch(r7.hashCode()) {
            case -1926457382: goto L23;
            case -142866440: goto L20;
            case 1068702385: goto L17;
            case 1479307131: goto L14;
            default: goto L7;
        };
    L14:
        if (r7.equals("UMP_CoMoAdUserDataPurposeConsentStatus") == false) goto L7;
        String r8 = "google_analytics_default_allow_ad_user_data";
        String r11 = "AD_USER_DATA";
    L25:
        int r9 = ((Integer) r17.get(r7)).intValue();
        if (r9 == (-1)) goto L7;
        String r12 = "GRANTED";
        if (r9 != 1) goto L30;
        r5.put(r11, "GRANTED");
        goto L7
    L30:
        if (r9 != 2) goto L32;
        r5.put(r11, "DENIED");
        goto L7
    L32:
        if (r9 == 4) goto L7;
        if (r9 != 5) goto L35;
        Object r10 = r3.zza(r8);
        if (r10 == null) goto L38;
        if ((r10 instanceof Boolean) == true) goto L42;
        if ((r10 instanceof String) == false) goto L58;
        if (r10.equals("eu_consent_policy") == false) goto L58;
        if (r11.equals("AD_PERSONALIZATION") == false) goto L52;
    L53:
        if (r4 == null) goto L58;
        if (r4.intValue() != 1) goto L57;
        r12 = "DENIED";
    L57:
        r5.put(r11, r12);
        goto L7
    L52:
        if (r11.equals("AD_USER_DATA") == true) goto L53;
    L58:
        Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
        goto L7
    L42:
        if (true == ((Boolean) r10).booleanValue()) goto L44;
        r12 = "DENIED";
    L44:
        r5.put(r11, r12);
        goto L7
    L38:
        Log.w("UserMessagingPlatform", "No default metadata");
        goto L7
    L35:
        Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + r9);
        goto L7
    L17:
        if (r7.equals("UMP_CoMoAdStoragePurposeConsentStatus") == false) goto L7;
        r8 = "google_analytics_default_allow_ad_storage";
        r11 = "AD_STORAGE";
        goto L25
    L20:
        if (r7.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus") == false) goto L7;
        r8 = "google_analytics_default_allow_analytics_storage";
        r11 = "ANALYTICS_STORAGE";
        goto L25
    L23:
        if (r7.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus") == false) goto L7;
        r8 = "google_analytics_default_allow_ad_personalization_signals";
        r11 = "AD_PERSONALIZATION";
        goto L25
    L61:
        r3.zzc(r5);
    }
}
