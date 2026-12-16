package com.google.android.gms.cast.internal;

import android.content.Context;
import com.google.android.gms.cast.zzax;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends GoogleApi {
    private static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;
    private static final Api zzc = null;

    static {
        Api.ClientKey r3 = new Api.ClientKey();
        zza = r3;
        zzi r4 = new zzi();
        zzb = r4;
        zzc = new Api("CastApi.API", r4, r3);
    }

    public zzn(Context r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public final Task zza(final String[] r3) {
        return doRead(TaskApiCall.builder().run(new zzg(this, r3)).setFeatures(new Feature[]{zzax.zzd}).setAutoResolveMissingFeatures(false).setMethodKey(8425).build());
    }
}
