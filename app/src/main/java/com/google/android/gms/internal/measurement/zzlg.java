package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class zzlg extends zzlf {
    protected final byte[] zza;

    zzlg(byte[] r3) {
        super(null);
        r3.getClass();
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public final boolean equals(Object r9) {
        if (r9 != this) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzlh) == true) goto L9;
        return false;
    L9:
        if (zzc() == ((zzlh) r9).zzc()) goto L12;
        return false;
    L12:
        if (zzc() != 0) goto L15;
        return true;
    L15:
        if ((r9 instanceof zzlg) == false) goto L38;
        zzlg r10 = (zzlg) r9;
        int r3 = zzi();
        int r4 = r10.zzi();
        if (r3 == 0) goto L22;
        if (r4 == 0) goto L22;
        if (r3 == r4) goto L22;
        return false;
    L22:
        int r5 = zzc();
        if (r5 <= r10.zzc()) goto L25;
        int r6 = zzc();
        StringBuilder r7 = new StringBuilder((String.valueOf(r5).length() + 18) + String.valueOf(r6).length());
        r7.append("Length too large: ");
        r7.append(r5);
        r7.append(r6);
        throw new IllegalArgumentException(r7.toString());
    L25:
        if (r5 > r10.zzc()) goto L33;
        byte[] r8 = this.zza;
        byte[] r11 = r10.zza;
        r10.zzd();
        int r12 = 0;
        int r13 = 0;
    L27:
        if (r12 >= r5) goto L32;
        if (r8[r12] != r11[r13]) goto L30;
        r12 = r12 + 1;
        r13 = r13 + 1;
        goto L27
    L30:
        return false;
    L32:
        return true;
    L33:
        int r14 = r10.zzc();
        StringBuilder r15 = new StringBuilder((String.valueOf(r5).length() + 27) + String.valueOf(r14).length());
        r15.append("Ran off end of other: 0, ");
        r15.append(r5);
        r15.append(", ");
        r15.append(r14);
        throw new IllegalArgumentException(r15.toString());
    L38:
        return r9.equals(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public byte zza(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    byte zzb(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public int zzc() {
        return this.zza.length;
    }

    protected int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public final zzlh zze(int r3, int r4) {
        int r5 = zzlh.zzj(0, r4, zzc());
        if (r5 != 0) goto L7;
        return zzlh.zzb;
    L7:
        return new zzlc(this.zza, 0, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    final void zzf(zzkz r4) throws IOException {
        int r3 = zzc();
        ((zzlk) r4).zzv(this.zza, 0, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    protected final int zzg(int r3, int r4, int r5) {
        return zzmp.zzc(r3, this.zza, 0, r5);
    }
}
