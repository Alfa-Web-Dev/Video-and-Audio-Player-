package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzpq extends zzpv {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    zzpq(int r3) {
        super(null);
        if (r3 < 0) goto L7;
        byte[] r4 = new byte[Math.max(r3, 20)];
        this.zza = r4;
        this.zzb = r4.length;
        return;
    L7:
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int zzb() {
        throw null;
    }

    final void zzc(byte r3) {
        byte[] r4 = this.zza;
        int r5 = this.zzc;
        r4[r5] = r3;
        this.zzc = r5 + 1;
        this.zzd++;
    }

    final void zzd(int r5) {
        int r3 = this.zzc;
        byte[] r4 = this.zza;
        r4[r3] = (byte) r5;
        r4[r3 + 1] = (byte) (r5 >> 8);
        r4[r3 + 2] = (byte) (r5 >> 16);
        r4[r3 + 3] = (byte) (r5 >> 24);
        this.zzc = r3 + 4;
        this.zzd += 4;
    }

    final void zze(long r7) {
        int r3 = this.zzc;
        byte[] r4 = this.zza;
        r4[r3] = (byte) r7;
        r4[r3 + 1] = (byte) (r7 >> 8);
        r4[r3 + 2] = (byte) ((int) (r7 >> 16));
        r4[r3 + 3] = (byte) ((int) (r7 >> 24));
        r4[r3 + 4] = (byte) ((int) (r7 >> 32));
        r4[r3 + 5] = (byte) ((int) (r7 >> 40));
        r4[r3 + 6] = (byte) ((int) (r7 >> 48));
        r4[r3 + 7] = (byte) (r7 >> 56);
        this.zzc = r3 + 8;
        this.zzd += 8;
    }

    final void zzf(int r7) {
        if (zzpv.zzF() == false) goto L11;
        long r3 = this.zzc;
    L6:
        if ((r7 & (-128)) == 0) goto L7;
        byte[] r4 = this.zza;
        int r5 = this.zzc;
        this.zzc = r5 + 1;
        zzsw.zzn(r4, r5, (byte) (r7 | 128));
        r7 = r7 >>> 7;
        goto L6
    L7:
        byte[] r6 = this.zza;
        int r8 = this.zzc;
        this.zzc = r8 + 1;
        zzsw.zzn(r6, r8, (byte) r7);
        this.zzd += (int) (((long) this.zzc) - r3);
        return;
    L11:
        if ((r7 & (-128)) == 0) goto L12;
        byte[] r9 = this.zza;
        int r10 = this.zzc;
        this.zzc = r10 + 1;
        r9[r10] = (byte) (r7 | 128);
        this.zzd++;
        r7 = r7 >>> 7;
        goto L11
    L12:
        byte[] r11 = this.zza;
        int r12 = this.zzc;
        this.zzc = r12 + 1;
        r11[r12] = (byte) r7;
        this.zzd++;
    }

    final void zzg(long r12) {
        if (zzpv.zzF() == false) goto L10;
        long r6 = this.zzc;
    L5:
        int r8 = (int) r12;
        if ((r12 & (-128)) == 0) goto L7;
        byte[] r3 = this.zza;
        int r9 = this.zzc;
        this.zzc = r9 + 1;
        zzsw.zzn(r3, r9, (byte) (r8 | 128));
        r12 = r12 >>> 7;
        goto L5
    L7:
        byte[] r13 = this.zza;
        int r14 = this.zzc;
        this.zzc = r14 + 1;
        zzsw.zzn(r13, r14, (byte) r8);
        this.zzd += (int) (((long) this.zzc) - r6);
        return;
    L10:
        int r7 = (int) r12;
        if ((r12 & (-128)) == 0) goto L12;
        byte[] r4 = this.zza;
        int r10 = this.zzc;
        this.zzc = r10 + 1;
        r4[r10] = (byte) (r7 | 128);
        this.zzd++;
        r12 = r12 >>> 7;
        goto L10
    L12:
        byte[] r15 = this.zza;
        int r16 = this.zzc;
        this.zzc = r16 + 1;
        r15[r16] = (byte) r7;
        this.zzd++;
    }
}
