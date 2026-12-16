package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class UserRecoverableException extends Exception {
    private final Intent zza;

    public UserRecoverableException(@NonNull String r3, @NonNull Intent r4) {
        super(r3);
        this.zza = r4;
    }

    @NonNull
    public Intent getIntent() {
        return new Intent(this.zza);
    }
}
