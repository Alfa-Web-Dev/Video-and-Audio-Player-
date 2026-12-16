package com.google.android.gms.auth;

import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public class UserRecoverableAuthException extends GoogleAuthException {

    @Nullable
    private final Intent zza;

    @Nullable
    private final PendingIntent zzb;
    private final zzn zzc;

    public UserRecoverableAuthException(@Nullable String r3, @Nullable Intent r4) {
        this(r3, r4, null, zzn.zza);
    }

    @NonNull
    public static UserRecoverableAuthException zza(@Nullable String r3, @NonNull Intent r4, @NonNull PendingIntent r5) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        return new UserRecoverableAuthException(r3, r4, r5, zzn.zzb);
    }

    @Nullable
    public Intent getIntent() {
        Intent r3 = this.zza;
        if (r3 != null) goto L17;
        int r4 = this.zzc.ordinal();
        if (r4 != 0) goto L7;
        Log.w("Auth", "Make sure that an intent was provided to class instantiation.");
        return null;
    L7:
        if (r4 != 1) goto L9;
        Log.e("Auth", "This shouldn't happen. Gms API throwing this exception should support the recovery Intent.");
        return null;
    L9:
        if (r4 != 2) goto L20;
        Log.e("Auth", "this instantiation of UserRecoverableAuthException doesn't support an Intent.");
        return null;
    L20:
        return null;
    L17:
        return new Intent(r3);
    }

    private UserRecoverableAuthException(@Nullable String r3, @Nullable Intent r4, @Nullable PendingIntent r5, zzn r6) {
        super(r3);
        this.zzb = r5;
        this.zza = r4;
        this.zzc = (zzn) Preconditions.checkNotNull(r6);
    }
}
