package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfj extends zzfm {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    zzfj(byte[] r3, int r4, int r5) {
        super(null);
        zzfp.zzj(r4, r4 + r5, r3.length);
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    static /* bridge */ /* synthetic */ int zzb(zzfj r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ byte[] zzi(zzfj r3) {
        return r3.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    final byte zza(int r3) {
        int r4 = this.zzc;
        return this.zzb[r4 + r3];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final int zzc(int r3, int r4, int r5) {
        return zzgv.zzb(r3, this.zzb, this.zzc, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final zzfp zze(int r3, int r4) {
        int r5 = zzfp.zzj(r3, r4, this.zzd);
        if (r5 != 0) goto L7;
        return zzfp.zza;
    L7:
        return new zzfj(this.zzb, this.zzc + r3, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final void zzf(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.zzb, this.zzc, r3, 0, r6);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    final void zzg(zzfg r4) throws IOException {
        ((zzfu) r4).zzc(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final boolean zzh(zzfp r5) {
        boolean r3 = r5 instanceof zzfn;
        if (r3 == false) goto L5;
    L9:
        int r4 = this.zzd;
        if (r4 > r5.zzd()) goto L26;
        if (r4 > r5.zzd()) goto L24;
        if (r3 == false) goto L18;
        return zzfp.zzl(this.zzb, this.zzc, zzfn.zzb((zzfn) r5), 0, r4);
    L18:
        if ((r5 instanceof zzfj) == false) goto L21;
        zzfj r6 = (zzfj) r5;
        return zzfp.zzl(this.zzb, this.zzc, r6.zzb, r6.zzc, r4);
    L21:
        zzfp r7 = r5.zze(0, r4);
        int r8 = this.zzc;
        return r7.equals(zze(r8, r4 + r8));
    L24:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r4 + ", " + r5.zzd());
    L26:
        throw new IllegalArgumentException("Length too large: " + r4 + r4);
    L5:
        if ((r5 instanceof zzfj) == true) goto L9;
        return r5.zzh(this);
    }
}
