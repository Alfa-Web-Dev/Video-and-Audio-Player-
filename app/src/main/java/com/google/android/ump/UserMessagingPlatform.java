package com.google.android.ump;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.consent_sdk.zzbo;
import com.google.android.gms.internal.consent_sdk.zzbp;
import com.google.android.gms.internal.consent_sdk.zzbq;
import com.google.android.gms.internal.consent_sdk.zzcz;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class UserMessagingPlatform {

    public interface OnConsentFormLoadFailureListener {
        void onConsentFormLoadFailure(FormError r3);
    }

    public interface OnConsentFormLoadSuccessListener {
        void onConsentFormLoadSuccess(ConsentForm r3);
    }

    public static ConsentInformation a(Context r3) {
        return com.google.android.gms.internal.consent_sdk.zza.zza(r3).zzb();
    }

    public static void b(final Activity r3, final ConsentForm.OnConsentFormDismissedListener r4) {
        com.google.android.gms.internal.consent_sdk.zza r5 = com.google.android.gms.internal.consent_sdk.zza.zza(r3);
        if (r5.zzb().canRequestAds() == false) goto L6;
        r4.a(null);
        return;
    L6:
        r5.zzd().zzc();
        zzbq r6 = r5.zzc();
        zzcz.zza();
        OnConsentFormLoadSuccessListener r7 = new zzbo(r3, r4);
        Objects.requireNonNull(r4);
        r6.zzb(r7, new zzbp(r4), true);
    }
}
