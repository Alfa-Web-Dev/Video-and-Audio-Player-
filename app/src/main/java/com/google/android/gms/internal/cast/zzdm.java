package com.google.android.gms.internal.cast;

import android.hardware.display.VirtualDisplay;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.CastRemoteDisplay;
import com.google.android.gms.cast.CastRemoteDisplayApi;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzdm implements CastRemoteDisplayApi {
    private static final Logger zza = null;
    private final Api zzb;

    @Nullable
    private VirtualDisplay zzc;
    private final zzdu zzd;

    static {
        zza = new Logger("CastRemoteDisplayApiImpl");
    }

    public zzdm(Api r3) {
        this.zzd = new zzde(this);
        this.zzb = r3;
    }

    static /* bridge */ /* synthetic */ VirtualDisplay zza(zzdm r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ Logger zzb() {
        return zza;
    }

    static /* bridge */ /* synthetic */ zzdu zzc(zzdm r3) {
        return r3.zzd;
    }

    static /* bridge */ /* synthetic */ Api zzd(zzdm r3) {
        return r3.zzb;
    }

    static /* bridge */ /* synthetic */ void zze(zzdm r3, VirtualDisplay r4) {
        r3.zzc = r4;
    }

    static /* bridge */ /* synthetic */ void zzf(zzdm r5) {
        VirtualDisplay r3 = r5.zzc;
        if (r3 != null) goto L5;
    L8:
        r5.zzc = null;
        return;
    L5:
        if (r3.getDisplay() == null) goto L7;
        zza.d("releasing virtual display: " + r3.getDisplay().getDisplayId(), new Object[0]);
    L7:
        r3.release();
        goto L8
    }

    @Override // com.google.android.gms.cast.CastRemoteDisplayApi
    public final PendingResult<CastRemoteDisplay.CastRemoteDisplaySessionResult> startRemoteDisplay(GoogleApiClient r4, String r5) {
        zza.d("startRemoteDisplay", new Object[0]);
        return r4.execute(new zzdf(this, r4, r5));
    }

    @Override // com.google.android.gms.cast.CastRemoteDisplayApi
    public final PendingResult<CastRemoteDisplay.CastRemoteDisplaySessionResult> stopRemoteDisplay(GoogleApiClient r4) {
        zza.d("stopRemoteDisplay", new Object[0]);
        return r4.execute(new zzdg(this, r4));
    }
}
