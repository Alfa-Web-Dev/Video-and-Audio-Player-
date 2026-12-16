package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public interface zzg extends HasApiKey {
    Task zza(zzbw r3);

    Task zzb(@NonNull AccountChangeEventsRequest r3);

    Task zzc(@NonNull Account r3, @NonNull String r4, Bundle r5);

    Task zzd(@NonNull Account r3);

    Task zze(@NonNull String r3);
}
