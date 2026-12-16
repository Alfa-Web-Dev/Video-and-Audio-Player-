package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzab extends GoogleApi implements zzg {
    private static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;
    private static final Api zzc = null;
    private static final Logger zzd = null;
    private final Context zze;

    static {
        Api.ClientKey r3 = new Api.ClientKey();
        zza = r3;
        zzv r4 = new zzv();
        zzb = r4;
        zzc = new Api("GoogleAuthService.API", r4, r3);
        zzd = com.google.android.gms.auth.zzd.zza(new String[]{"GoogleAuthServiceClient"});
    }

    zzab(@NonNull Context r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zze = r4;
    }

    static /* bridge */ /* synthetic */ void zzf(Status r3, Object r4, TaskCompletionSource r5) {
        if (TaskUtil.trySetResultOrApiException(r3, r4, r5) == true) goto L6;
        zzd.w("The task is already complete.", new Object[0]);
        return;
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zza(final zzbw r3) {
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.auth.zze.zzl}).run(new zzt(this, r3)).setMethodKey(1513).build());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzb(@NonNull final AccountChangeEventsRequest r3) {
        Preconditions.checkNotNull(r3, "request cannot be null.");
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.auth.zze.zzk}).run(new zzu(this, r3)).setMethodKey(1515).build());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzc(@NonNull final Account r3, @NonNull final String r4, final Bundle r5) {
        Preconditions.checkNotNull(r3, "Account name cannot be null!");
        Preconditions.checkNotEmpty(r4, "Scope cannot be null!");
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.auth.zze.zzl}).run(new zzs(this, r3, r4, r5)).setMethodKey(1512).build());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzd(@NonNull final Account r3) {
        Preconditions.checkNotNull(r3, "account cannot be null.");
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.auth.zze.zzk}).run(new zzr(this, r3)).setMethodKey(1517).build());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zze(@NonNull final String r3) {
        Preconditions.checkNotNull(r3, "Client package name cannot be null!");
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.auth.zze.zzk}).run(new zzq(this, r3)).setMethodKey(1514).build());
    }
}
