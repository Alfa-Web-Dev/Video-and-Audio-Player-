package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ShowFirstParty;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public class zzy {
    private static final zzy zze = null;
    final boolean zza;

    @Nullable
    final String zzb;

    @Nullable
    final Throwable zzc;
    final int zzd;

    static {
        zze = new zzy(true, 3, 1, null, null, -1);
    }

    private zzy(boolean r3, int r4, int r5, @Nullable String r6, @Nullable Throwable r7, long r8) {
        this.zza = r3;
        this.zzd = r4;
        this.zzb = r6;
        this.zzc = r7;
    }

    @Deprecated
    static zzy zzb() {
        return zze;
    }

    static zzy zzc(@NonNull String r8) {
        return new zzy(false, 1, 5, r8, null, -1);
    }

    static zzy zzd(@NonNull String r8, @NonNull Throwable r9) {
        return new zzy(false, 1, 5, r8, r9, -1);
    }

    @VisibleForTesting(otherwise = 3)
    public static zzy zzf(int r8, long r9) {
        return new zzy(true, r8, 1, null, null, r9);
    }

    static zzy zzg(int r8, int r9, @NonNull String r10, @Nullable Throwable r11) {
        return new zzy(false, r8, r9, r10, r11, -1);
    }

    @Nullable
    String zza() {
        return this.zzb;
    }

    final void zze() {
        if (this.zza == false) goto L5;
        return;
    L5:
        if (Log.isLoggable("GoogleCertificatesRslt", 3) == false) goto L13;
        Throwable r3 = this.zzc;
        if (r3 == null) goto L10;
        Log.d("GoogleCertificatesRslt", zza(), r3);
        return;
    L10:
        Log.d("GoogleCertificatesRslt", zza());
        return;
    }

    /* synthetic */ zzy(boolean r3, int r4, int r5, String r6, Throwable r7, long r8, byte[] r9) {
        this(false, 1, 5, null, null, -1);
    }
}
