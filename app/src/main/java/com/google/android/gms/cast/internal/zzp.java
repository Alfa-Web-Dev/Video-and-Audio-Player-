package com.google.android.gms.cast.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzp {
    protected final Logger zza;
    private final String zzb;

    @Nullable
    private zzar zzc;

    protected zzp(String r3, String r4, @Nullable String r5) {
        CastUtils.throwIfInvalidNamespace(r3);
        this.zzb = r3;
        this.zza = new Logger("MediaControlChannel", null);
    }

    protected final long zzd() {
        zzar r3 = this.zzc;
        if (r3 != null) goto L7;
        this.zza.e("Attempt to generate requestId without a sink", new Object[0]);
        return 0;
    L7:
        return r3.zza();
    }

    public final String zze() {
        return this.zzb;
    }

    public void zzf() {
        throw null;
    }

    protected final void zzg(String r7, long r8, @Nullable String r10) throws IllegalStateException {
        zzar r3 = this.zzc;
        if (r3 != null) goto L6;
        this.zza.e("Attempt to send text message without a sink", new Object[0]);
        return;
    L6:
        r3.zzb(this.zzb, r7, r8, null);
    }

    public final void zzh(@Nullable zzar r3) {
        this.zzc = r3;
        if (r3 != null) goto L6;
        zzf();
        return;
    }
}
