package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc implements UserMessagingPlatform.OnConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener {
    private final UserMessagingPlatform.OnConsentFormLoadSuccessListener zza;
    private final UserMessagingPlatform.OnConsentFormLoadFailureListener zzb;

    /* synthetic */ zzbc(UserMessagingPlatform.OnConsentFormLoadSuccessListener r3, UserMessagingPlatform.OnConsentFormLoadFailureListener r4, zzbd r5) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
    public final void onConsentFormLoadFailure(FormError r3) {
        this.zzb.onConsentFormLoadFailure(r3);
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
    public final void onConsentFormLoadSuccess(ConsentForm r3) {
        this.zza.onConsentFormLoadSuccess(r3);
    }
}
