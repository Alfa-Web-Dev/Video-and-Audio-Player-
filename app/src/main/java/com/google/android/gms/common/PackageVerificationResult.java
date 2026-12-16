package com.google.android.gms.common;

import androidx.annotation.NonNull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class PackageVerificationResult {
    private final String zza;
    private final boolean zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final Throwable zzd;

    private PackageVerificationResult(String r3, int r4, boolean r5, @Nullable String r6, @Nullable Throwable r7, @Nullable com.google.android.gms.common.signatureverification.zza r8) {
        this.zza = r3;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
    }

    public static PackageVerificationResult zza(String r7, @NonNull String r8, @Nullable Throwable r9, @Nullable com.google.android.gms.common.signatureverification.zza r10) {
        return new PackageVerificationResult(r7, 1, false, r8, r9, null);
    }

    public static PackageVerificationResult zzd(String r7, int r8, @Nullable com.google.android.gms.common.signatureverification.zza r9) {
        return new PackageVerificationResult(r7, r8, true, null, null, null);
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final void zzc() {
        if (this.zzb == true) goto L10;
        String r3 = this.zzc;
        Throwable r4 = this.zzd;
        String r5 = "PackageVerificationRslt: ".concat(String.valueOf(r3));
        if (r4 == null) goto L9;
        throw new SecurityException(r5, r4);
    L9:
        throw new SecurityException(r5);
    }
}
