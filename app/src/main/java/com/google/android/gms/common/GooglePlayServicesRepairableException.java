package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    private final int zza;

    public GooglePlayServicesRepairableException(int r3, @NonNull String r4, @NonNull Intent r5) {
        super(r4, r5);
        this.zza = r3;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
