package com.google.android.gms.internal.auth;

import android.accounts.Account;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.account.WorkAccountApi;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzai implements WorkAccountApi.AddAccountResult {
    private static final Account zza = null;
    private final Status zzb;
    private final Account zzc;

    static {
        zza = new Account("DUMMY_NAME", "com.google");
    }

    public zzai(Status r3, @Nullable Account r4) {
        this.zzb = r3;
        if (r4 != null) goto L5;
        r4 = zza;
    L5:
        this.zzc = r4;
    }

    @Override // com.google.android.gms.auth.account.WorkAccountApi.AddAccountResult
    public final Account getAccount() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zzb;
    }
}
