package com.google.android.gms.auth;

import android.content.Intent;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zza;

    GooglePlayServicesAvailabilityException(int r3, @Nullable String r4, @Nullable Intent r5) {
        super(r4, r5);
        this.zza = r3;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
