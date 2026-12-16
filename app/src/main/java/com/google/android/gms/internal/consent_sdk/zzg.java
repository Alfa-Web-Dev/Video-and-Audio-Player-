package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import com.google.android.ump.FormError;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends Exception {
    private final int zza;

    public zzg(int r3, String r4) {
        super(r4);
        this.zza = r3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    public final FormError zza() {
        if (getCause() != null) goto L5;
        Log.w("UserMessagingPlatform", super.getMessage());
    L7:
        return new FormError(this.zza, super.getMessage());
    L5:
        Log.w("UserMessagingPlatform", super.getMessage(), getCause());
        goto L7
    }

    public zzg(int r3, String r4, Throwable r5) {
        super(r4, r5);
        this.zza = r3;
    }
}
