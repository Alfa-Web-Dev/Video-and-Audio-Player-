package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzpr extends zzpv {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    zzpr(byte[] r3, int r4, int r5) {
        super(null);
        int r6 = r3.length;
        if (((r6 - r5) | r5) < 0) goto L7;
        this.zza = r3;
        this.zzc = 0;
        this.zzb = r5;
        return;
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r6), 0, Integer.valueOf(r5)}));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzI() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzJ(byte r10) throws IOException {
        int r3 = this.zzc;
        int r4 = r3 + 1;
        this.zza[r3] = r10;     // Catch: IndexOutOfBoundsException -> L8
        this.zzc = r4;
        return;
    L8:
        e = e;
        r3 = r4;
    L14:
        throw new zzps(r3, this.zzb, 1, e);
    L11:
        e = e;
        goto L14
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzK(int r3, boolean r4) throws IOException {
        zzw(r3 << 3);
        zzJ(r4 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzL(byte[] r3, int r4, int r5) throws IOException {
        zzw(r5);
        zze(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void zza(byte[] r3, int r4, int r5) throws IOException {
        zze(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] r8, int r9, int r10) throws IOException {
        System.arraycopy(r8, 0, this.zza, this.zzc, r10);     // Catch: IndexOutOfBoundsException -> L5
        this.zzc += r10;
        return;
    L5:
        e = move-exception;
        throw new zzps(this.zzc, this.zzb, r10, e);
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
        zzw((r3 << 3) | 5);
        zzk(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzk(int r10) throws IOException {
        int r3 = this.zzc;
        byte[] r4 = this.zza;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        this.zzc = r3 + 4;
        return;
    L6:
        e = move-exception;
        throw new zzps(r3, this.zzb, 4, e);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzl(int r3, long r4) throws IOException {
        zzw((r3 << 3) | 1);
        zzm(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzm(long r10) throws IOException {
        int r3 = this.zzc;
        byte[] r4 = this.zza;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 4] = (byte) (r10 >> 32);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 5] = (byte) (r10 >> 40);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 6] = (byte) (r10 >> 48);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 7] = (byte) (r10 >> 56);     // Catch: IndexOutOfBoundsException -> L6
        this.zzc = r3 + 8;
        return;
    L6:
        e = move-exception;
        throw new zzps(r3, this.zzb, 8, e);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzn(int r3, int r4) throws IOException {
        zzw(r3 << 3);
        zzo(r4);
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
        int r3 = this.zzc;
        int r4 = zzpv.zzC(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        int r5 = zzpv.zzC(r6.length());     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        if (r5 != r4) goto L11;
        int r7 = r3 + r5;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        this.zzc = r7;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        int r8 = zzsy.zza(r6, this.zza, r7, this.zzb - r7);     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        this.zzc = r3;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        zzw((r8 - r3) - r5);     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        this.zzc = r8;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        return;
    L11:
        zzw(zzsy.zzb(r6));     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        byte[] r9 = this.zza;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        int r10 = this.zzc;     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        this.zzc = zzsy.zza(r6, r9, r10, this.zzb - r10);     // Catch: IndexOutOfBoundsException -> L7 zzsx -> L9
        return;
    L9:
        e = move-exception;
        this.zzc = r3;
        zzE(r6, e);
        return;
    L7:
        e = move-exception;
        throw new zzps(e);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzu(int r3, int r4) throws IOException {
        zzw((r3 << 3) | r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzv(int r3, int r4) throws IOException {
        zzw(r3 << 3);
        zzw(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzw(int r10) throws IOException {
        int r3 = this.zzc;
    L4:
        if ((r10 & (-128)) == 0) goto L5;
    L12:
        e = move-exception;
        IndexOutOfBoundsException r8 = e;
    L20:
        throw new zzps(r3, this.zzb, 1, r8);
    L15:
        int r4 = r3 + 1;
        this.zza[r3] = (byte) (r10 | 128);     // Catch: IndexOutOfBoundsException -> L10
        r10 = r10 >>> 7;
        r3 = r4;
    L10:
        e = move-exception;
        r8 = e;
        r3 = r4;
        goto L20
    L5:
        r4 = r3 + 1;
        this.zza[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L10
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzx(int r3, long r4) throws IOException {
        zzw(r3 << 3);
        zzy(r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzy(long r11) throws IOException {
        int r3 = this.zzc;
        if (zzpv.zzF() == true) goto L5;
    L10:
        int r4 = r3;
    L12:
        if ((r11 & (-128)) == 0) goto L13;
    L20:
        e = move-exception;
        IndexOutOfBoundsException r8 = e;
    L30:
        throw new zzps(r4, this.zzb, 1, r8);
    L23:
        int r7 = r4 + 1;
        this.zza[r4] = (byte) (((int) r11) | 128);     // Catch: IndexOutOfBoundsException -> L26
        r11 = r11 >>> 7;
        r4 = r7;
    L26:
        e = move-exception;
        r8 = e;
        r4 = r7;
        goto L30
    L13:
        int r5 = r4 + 1;
        this.zza[r4] = (byte) r11;     // Catch: IndexOutOfBoundsException -> L18
    L16:
        this.zzc = r5;
        return;
    L18:
        e = move-exception;
        r8 = e;
        r4 = r5;
        goto L30
    L5:
        if ((this.zzb - r3) < 10) goto L10;
    L7:
        if ((r11 & (-128)) == 0) goto L8;
        zzsw.zzn(this.zza, r3, (byte) (((int) r11) | 128));
        r11 = r11 >>> 7;
        r3 = r3 + 1;
        goto L7
    L8:
        r5 = r3 + 1;
        zzsw.zzn(this.zza, r3, (byte) r11);
        goto L16
    }
}
