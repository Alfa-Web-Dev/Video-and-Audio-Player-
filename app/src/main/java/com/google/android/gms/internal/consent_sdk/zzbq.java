package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.UserMessagingPlatform;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbq {
    private final zztm zza;
    private final Executor zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;

    zzbq(zztm r3, Executor r4) {
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zza = r3;
        this.zzb = r4;
    }

    public static /* synthetic */ void zza(zzbq r3, zzbe r4) {
        final AtomicReference r5 = r3.zzd;
        Objects.requireNonNull(r5);
        r4.zzf(new zzbh(r5), new zzbi());
    }

    public final void zzb(UserMessagingPlatform.OnConsentFormLoadSuccessListener r3, UserMessagingPlatform.OnConsentFormLoadFailureListener r4, boolean r5) {
        zzcz.zza();
        zzbs r6 = (zzbs) this.zzc.get();
        if (r6 != null) goto L6;
        r4.onConsentFormLoadFailure(new zzg(3, "No available form can be built.").zza());
        return;
    L6:
        zzbe r7 = ((zzay) this.zza.zzb()).zza(r6).zzb().zza();
        r7.zzb = r5;
        r7.zzf(r3, r4);
    }

    @WorkerThread
    public final void zzc() {
        zzbs r3 = (zzbs) this.zzc.get();
        if (r3 != null) goto L6;
        Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
        return;
    L6:
        final zzbe r4 = ((zzay) this.zza.zzb()).zza(r3).zzb().zza();
        r4.zza = true;
        zzcz.zza.post(new zzbg(this, r4));
    }

    public final void zzd(zzbs r3) {
        this.zzc.set(r3);
    }

    public final void zze(Activity r4, final ConsentForm.OnConsentFormDismissedListener r5) {
        zzcz.zza();
        zzj r3 = zza.zza(r4).zzb();
        if (r3 != null) goto L7;
        zzcz.zza.post(new zzbj(r5));
        return;
    L7:
        if (r3.isConsentFormAvailable() == true) goto L14;
        if (r3.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.f34950b) goto L14;
        zzcz.zza.post(new zzbk(r5));
        r3.zza(r4);
        return;
    L14:
        if (r3.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.f34950b) goto L17;
        zzcz.zza.post(new zzbl(r5));
        return;
    L17:
        ConsentForm r6 = (ConsentForm) this.zzd.get();
        if (r6 != null) goto L21;
        zzcz.zza.post(new zzbm(r5));
        return;
    L21:
        r6.show(r4, r5);
        this.zzb.execute(new zzbn(this));
    }

    public final boolean zzf() {
        if (this.zzc.get() == null) goto L6;
        return true;
    L6:
        return false;
    }
}
