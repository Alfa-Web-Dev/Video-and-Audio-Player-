package com.google.android.gms.auth.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public final class AuthProxyOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final AuthProxyOptions zza = null;
    private final Bundle zzb;

    static {
        zza = new AuthProxyOptions(new Bundle(), null);
    }

    /* synthetic */ AuthProxyOptions(Bundle r3, zzb r4) {
        this.zzb = r3;
    }

    public final boolean equals(@Nullable Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof AuthProxyOptions) == true) goto L10;
        return false;
    L10:
        return Objects.checkBundlesEquality(this.zzb, ((AuthProxyOptions) r3).zzb);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb});
    }

    @NonNull
    public final Bundle zza() {
        return new Bundle(this.zzb);
    }
}
