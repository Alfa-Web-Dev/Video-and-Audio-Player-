package com.google.android.gms.internal.cast;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzrr extends zzru {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    zzrr(byte[] r3, int r4, int r5) {
        super(null);
        if (r3 == null) goto L11;
        int r6 = r3.length;
        if (((r6 - r5) | r5) < 0) goto L9;
        this.zzc = r3;
        this.zze = 0;
        this.zzd = r5;
        return;
    L9:
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r6), 0, Integer.valueOf(r5)}));
    L11:
        throw new NullPointerException("buffer");
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final int zza() {
        return this.zzd - this.zze;
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzb(byte r5) throws IOException {
        byte[] r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r4 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r3[r4] = r5;     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    public final void zzc(byte[] r3, int r4, int r5) throws IOException {
        System.arraycopy(r3, 0, this.zzc, this.zze, r5);     // Catch: IndexOutOfBoundsException -> L4
        this.zze += r5;     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), Integer.valueOf(r5)}), e);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzd(int r3, boolean r4) throws IOException {
        zzq(r3 << 3);
        zzb(r4 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zze(int r3, zzrm r4) throws IOException {
        zzq((r3 << 3) | 2);
        zzq(r4.zzd());
        r4.zzh(this);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzf(int r3, int r4) throws IOException {
        zzq((r3 << 3) | 5);
        zzg(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzg(int r6) throws IOException {
        byte[] r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r4 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
        int r5 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r5;     // Catch: IndexOutOfBoundsException -> L4
        r3[r4] = (byte) (r6 & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r7 = r4 + 2;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r7;     // Catch: IndexOutOfBoundsException -> L4
        r3[r5] = (byte) ((r6 >> 8) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r8 = r4 + 3;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r8;     // Catch: IndexOutOfBoundsException -> L4
        r3[r7] = (byte) ((r6 >> 16) & 255);     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r4 + 4;     // Catch: IndexOutOfBoundsException -> L4
        r3[r8] = (byte) ((r6 >> 24) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzh(int r3, long r4) throws IOException {
        zzq((r3 << 3) | 1);
        zzi(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzi(long r8) throws IOException {
        byte[] r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r4 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
        int r5 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r5;     // Catch: IndexOutOfBoundsException -> L4
        r3[r4] = (byte) (((int) r8) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r6 = r4 + 2;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r6;     // Catch: IndexOutOfBoundsException -> L4
        r3[r5] = (byte) (((int) (r8 >> 8)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r7 = r4 + 3;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r7;     // Catch: IndexOutOfBoundsException -> L4
        r3[r6] = (byte) (((int) (r8 >> 16)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r9 = r4 + 4;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r9;     // Catch: IndexOutOfBoundsException -> L4
        r3[r7] = (byte) (((int) (r8 >> 24)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r10 = r4 + 5;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r10;     // Catch: IndexOutOfBoundsException -> L4
        r3[r9] = (byte) (((int) (r8 >> 32)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r11 = r4 + 6;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r11;     // Catch: IndexOutOfBoundsException -> L4
        r3[r10] = (byte) (((int) (r8 >> 40)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r12 = r4 + 7;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r12;     // Catch: IndexOutOfBoundsException -> L4
        r3[r11] = (byte) (((int) (r8 >> 48)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r4 + 8;     // Catch: IndexOutOfBoundsException -> L4
        r3[r12] = (byte) (((int) (r8 >> 56)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzj(int r3, int r4) throws IOException {
        zzq(r3 << 3);
        zzk(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzk(int r3) throws IOException {
        if (r3 < 0) goto L5;
        zzq(r3);
        return;
    L5:
        zzs(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzl(byte[] r3, int r4, int r5) throws IOException {
        zzc(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzm(int r3, String r4) throws IOException {
        zzq((r3 << 3) | 2);
        zzn(r4);
    }

    public final void zzn(String r6) throws IOException {
        int r3 = this.zze;
        int r4 = zzru.zzx(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        int r5 = zzru.zzx(r6.length());     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        if (r5 != r4) goto L11;
        int r7 = r3 + r5;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        this.zze = r7;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        int r8 = zzvf.zzb(r6, this.zzc, r7, this.zzd - r7);     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        this.zze = r3;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        zzq((r8 - r3) - r5);     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        this.zze = r8;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        return;
    L11:
        zzq(zzvf.zzc(r6));     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        byte[] r9 = this.zzc;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        int r10 = this.zze;     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        this.zze = zzvf.zzb(r6, r9, r10, this.zzd - r10);     // Catch: IndexOutOfBoundsException -> L7 zzve -> L9
        return;
    L9:
        e = move-exception;
        this.zze = r3;
        zzB(r6, e);
        return;
    L7:
        e = move-exception;
        throw new zzrs(e);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzo(int r3, int r4) throws IOException {
        zzq((r3 << 3) | r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzp(int r3, int r4) throws IOException {
        zzq(r3 << 3);
        zzq(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzq(int r5) throws IOException {
    L3:
        if ((r5 & (-128)) == 0) goto L4;
        byte[] r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L6
        int r4 = this.zze;     // Catch: IndexOutOfBoundsException -> L6
        this.zze = r4 + 1;     // Catch: IndexOutOfBoundsException -> L6
        r3[r4] = (byte) ((r5 & 127) | 128);     // Catch: IndexOutOfBoundsException -> L6
        r5 = r5 >>> 7;
    L6:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    L4:
        byte[] r6 = this.zzc;     // Catch: IndexOutOfBoundsException -> L6
        int r7 = this.zze;     // Catch: IndexOutOfBoundsException -> L6
        this.zze = r7 + 1;     // Catch: IndexOutOfBoundsException -> L6
        r6[r7] = (byte) r5;     // Catch: IndexOutOfBoundsException -> L6
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzr(int r3, long r4) throws IOException {
        zzq(r3 << 3);
        zzs(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzru
    public final void zzs(long r10) throws IOException {
        if (zzru.zzC() == false) goto L12;
        if ((this.zzd - this.zze) < 10) goto L12;
    L7:
        if ((r10 & (-128)) == 0) goto L8;
        byte[] r3 = this.zzc;
        int r6 = this.zze;
        this.zze = r6 + 1;
        zzvb.zzn(r3, r6, (byte) ((((int) r10) & 127) | 128));
        r10 = r10 >>> 7;
        goto L7
    L8:
        byte[] r4 = this.zzc;
        int r5 = this.zze;
        this.zze = r5 + 1;
        zzvb.zzn(r4, r5, (byte) r10);
        return;
    L12:
        if ((r10 & (-128)) == 0) goto L13;
        byte[] r7 = this.zzc;     // Catch: IndexOutOfBoundsException -> L15
        int r8 = this.zze;     // Catch: IndexOutOfBoundsException -> L15
        this.zze = r8 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r7[r8] = (byte) ((((int) r10) & 127) | 128);     // Catch: IndexOutOfBoundsException -> L15
        r10 = r10 >>> 7;
    L15:
        e = move-exception;
        throw new zzrs(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    L13:
        byte[] r9 = this.zzc;     // Catch: IndexOutOfBoundsException -> L15
        int r11 = this.zze;     // Catch: IndexOutOfBoundsException -> L15
        this.zze = r11 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r9[r11] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L15
    }
}
