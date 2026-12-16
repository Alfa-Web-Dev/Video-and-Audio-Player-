package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzfn extends zzfm {
    private final byte[] zzb;

    zzfn(byte[] r3) {
        super(null);
        this.zzb = r3;
    }

    static /* bridge */ /* synthetic */ byte[] zzb(zzfn r3) {
        return r3.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    final byte zza(int r3) {
        return this.zzb[r3];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final int zzc(int r3, int r4, int r5) {
        return zzgv.zzb(r3, this.zzb, 0, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int zzd() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final zzfp zze(int r3, int r4) {
        byte[] r5 = this.zzb;
        int r6 = zzfp.zzj(0, r4, r5.length);
        if (r6 != 0) goto L7;
        return zzfp.zza;
    L7:
        return new zzfj(r5, 0, r6);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final void zzf(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.zzb, 0, r3, 0, r6);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    final void zzg(zzfg r4) throws IOException {
        byte[] r3 = this.zzb;
        ((zzfu) r4).zzc(r3, 0, r3.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    protected final boolean zzh(zzfp r6) {
        boolean r3 = r6 instanceof zzfn;
        if (r3 == true) goto L5;
        boolean r4 = r6 instanceof zzfj;
        if (r4 == false) goto L26;
        byte[] r5 = this.zzb;
        int r7 = r6.zzd();
        int r8 = r5.length;
        if (r8 > r7) goto L24;
        if (r8 > r6.zzd()) goto L22;
        if (r3 == true) goto L15;
        if (r4 == false) goto L20;
        zzfj r9 = (zzfj) r6;
        return zzfp.zzl(r5, 0, zzfj.zzi(r9), zzfj.zzb(r9), r8);
    L20:
        return r6.zze(0, r8).equals(zze(0, r8));
    L15:
        return zzfp.zzl(r5, 0, ((zzfn) r6).zzb, 0, r8);
    L22:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r8 + ", " + r6.zzd());
    L24:
        throw new IllegalArgumentException("Length too large: " + r8 + r8);
    L26:
        return r6.zzh(this);
    L5:
        return Arrays.equals(this.zzb, ((zzfn) r6).zzb);
    }
}
