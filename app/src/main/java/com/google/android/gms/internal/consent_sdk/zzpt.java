package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzpt extends zzpq {
    private final OutputStream zzg;

    zzpt(OutputStream r3, int r4) {
        super(r4);
        if (r3 == null) goto L7;
        this.zzg = r3;
        return;
    L7:
        throw new NullPointerException("out");
    }

    private final void zzG() throws IOException {
        int r3 = this.zzc;
        this.zzg.write(this.zza, 0, r3);
        this.zzc = 0;
    }

    private final void zzH(int r3) throws IOException {
        if ((this.zzb - this.zzc) >= r3) goto L6;
        zzG();
        return;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzI() throws IOException {
        if (this.zzc <= 0) goto L6;
        zzG();
        return;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzJ(byte r3) throws IOException {
        if (this.zzc != this.zzb) goto L5;
        zzG();
    L5:
        zzc(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzK(int r3, boolean r4) throws IOException {
        zzH(11);
        zzf(r3 << 3);
        zzc(r4 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzL(byte[] r3, int r4, int r5) throws IOException {
        zzw(r5);
        zzz(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void zza(byte[] r3, int r4, int r5) throws IOException {
        zzz(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzh(int r3, zzpm r4) throws IOException {
        zzw((r3 << 3) | 2);
        zzi(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzi(zzpm r3) throws IOException {
        zzw(r3.zzd());
        r3.zzg(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzj(int r3, int r4) throws IOException {
        zzH(14);
        zzf((r3 << 3) | 5);
        zzd(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzk(int r3) throws IOException {
        zzH(4);
        zzd(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzl(int r3, long r4) throws IOException {
        zzH(18);
        zzf((r3 << 3) | 1);
        zze(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzm(long r3) throws IOException {
        zzH(8);
        zze(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzn(int r3, int r4) throws IOException {
        zzH(20);
        zzf(r3 << 3);
        if (r4 < 0) goto L6;
        zzf(r4);
        return;
    L6:
        zzg(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzo(int r3) throws IOException {
        if (r3 < 0) goto L5;
        zzw(r3);
        return;
    L5:
        zzy(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzp(zzrq r3) throws IOException {
        zzw(r3.zzn());
        r3.zzB(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzq(int r3, zzrq r4) throws IOException {
        zzw(11);
        zzv(2, r3);
        zzw(26);
        zzp(r4);
        zzw(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzr(int r3, zzpm r4) throws IOException {
        zzw(11);
        zzv(2, r3);
        zzh(3, r4);
        zzw(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzs(int r3, String r4) throws IOException {
        zzw((r3 << 3) | 2);
        zzt(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzt(String r6) throws IOException {
        int r3 = r6.length() * 3;     // Catch: zzsx -> L6
        int r4 = zzpv.zzC(r3);     // Catch: zzsx -> L6
        int r5 = r4 + r3;     // Catch: zzsx -> L6
        int r7 = this.zzb;     // Catch: zzsx -> L6
        if (r5 <= r7) goto L9;
        byte[] r8 = new byte[r3];     // Catch: zzsx -> L6
        int r9 = zzsy.zza(r6, r8, 0, r3);     // Catch: zzsx -> L6
        zzw(r9);     // Catch: zzsx -> L6
        zzz(r8, 0, r9);     // Catch: zzsx -> L6
        return;
    L9:
        if (r5 <= (r7 - this.zzc)) goto L11;
        zzG();     // Catch: zzsx -> L6
    L11:
        int r10 = zzpv.zzC(r6.length());     // Catch: zzsx -> L6
        int r11 = this.zzc;     // Catch: zzsx -> L6
        if (r10 != r4) goto L19;
        int r12 = r11 + r10;
        this.zzc = r12;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        int r13 = zzsy.zza(r6, this.zza, r12, r7 - r12);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        this.zzc = r11;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        int r14 = (r13 - r11) - r10;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        zzf(r14);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        this.zzc = r13;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
    L20:
        this.zzd += r14;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        return;
    L19:
        r14 = zzsy.zzb(r6);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        zzf(r14);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
        this.zzc = zzsy.zza(r6, this.zza, this.zzc, r14);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzsx -> L17
    L17:
        e = move-exception;
        this.zzd -= this.zzc - r11;     // Catch: zzsx -> L6
        this.zzc = r11;     // Catch: zzsx -> L6
        throw e;     // Catch: zzsx -> L6
    L15:
        e = move-exception;
        throw new zzps(e);     // Catch: zzsx -> L6
    L6:
        e = move-exception;
        zzE(r6, e);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzu(int r3, int r4) throws IOException {
        zzw((r3 << 3) | r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzv(int r3, int r4) throws IOException {
        zzH(20);
        zzf(r3 << 3);
        zzf(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzw(int r3) throws IOException {
        zzH(5);
        zzf(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzx(int r3, long r4) throws IOException {
        zzH(20);
        zzf(r3 << 3);
        zzg(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzy(long r3) throws IOException {
        zzH(10);
        zzg(r3);
    }

    public final void zzz(byte[] r5, int r6, int r7) throws IOException {
        int r8 = this.zzb;
        int r3 = this.zzc;
        int r4 = r8 - r3;
        if (r4 < r7) goto L6;
        System.arraycopy(r5, 0, this.zza, r3, r7);
        this.zzc += r7;
        this.zzd += r7;
        return;
    L6:
        byte[] r9 = this.zza;
        System.arraycopy(r5, 0, r9, r3, r4);
        this.zzc = r8;
        this.zzd += r4;
        zzG();
        int r10 = r7 - r4;
        if (r10 > r8) goto L9;
        System.arraycopy(r5, r4, r9, 0, r10);
        this.zzc = r10;
    L10:
        this.zzd += r10;
        return;
    L9:
        this.zzg.write(r5, r4, r10);
        goto L10
    }
}
