package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzfu extends zzfx {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    zzfu(byte[] r3, int r4, int r5) {
        super(null);
        int r6 = r3.length;
        if (((r6 - r5) | r5) < 0) goto L7;
        this.zzb = r3;
        this.zzd = 0;
        this.zzc = r5;
        return;
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r6), 0, Integer.valueOf(r5)}));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzb(byte r10) throws IOException {
        int r3 = this.zzd;
        int r4 = r3 + 1;
        this.zzb[r3] = r10;     // Catch: IndexOutOfBoundsException -> L8
        this.zzd = r4;
        return;
    L8:
        e = e;
        r3 = r4;
    L14:
        throw new zzfv(r3, this.zzc, 1, e);
    L11:
        e = e;
        goto L14
    }

    public final void zzc(byte[] r8, int r9, int r10) throws IOException {
        System.arraycopy(r8, r9, this.zzb, this.zzd, r10);     // Catch: IndexOutOfBoundsException -> L5
        this.zzd += r10;
        return;
    L5:
        e = move-exception;
        throw new zzfv(this.zzd, this.zzc, r10, e);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzd(int r3, boolean r4) throws IOException {
        zzu(r3 << 3);
        zzb(r4 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zze(byte[] r3, int r4, int r5) throws IOException {
        zzu(r5);
        zzc(r3, 0, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzf(int r3, zzfp r4) throws IOException {
        zzu((r3 << 3) | 2);
        zzg(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzg(zzfp r3) throws IOException {
        zzu(r3.zzd());
        r3.zzg(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzh(int r3, int r4) throws IOException {
        zzu((r3 << 3) | 5);
        zzi(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzi(int r10) throws IOException {
        int r3 = this.zzd;
        byte[] r4 = this.zzb;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r3 + 4;
        return;
    L6:
        e = move-exception;
        throw new zzfv(r3, this.zzc, 4, e);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzj(int r3, long r4) throws IOException {
        zzu((r3 << 3) | 1);
        zzk(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzk(long r10) throws IOException {
        int r3 = this.zzd;
        byte[] r4 = this.zzb;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 4] = (byte) (r10 >> 32);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 5] = (byte) (r10 >> 40);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 6] = (byte) (r10 >> 48);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 7] = (byte) (r10 >> 56);     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r3 + 8;
        return;
    L6:
        e = move-exception;
        throw new zzfv(r3, this.zzc, 8, e);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzl(int r3, int r4) throws IOException {
        zzu(r3 << 3);
        zzm(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzm(int r10) throws IOException {
        if (r10 < 0) goto L5;
        zzu(r10);
        return;
    L5:
        int r3 = this.zzd;
        byte[] r4 = this.zzb;     // Catch: IndexOutOfBoundsException -> L29
        long r5 = r10;
        int r11 = r3 + 1;
        r4[r3] = (byte) (((int) r5) | 128);     // Catch: IndexOutOfBoundsException -> L31
        int r6 = r3 + 2;
        r4[r11] = (byte) (((int) (r5 >>> 7)) | 128);     // Catch: IndexOutOfBoundsException -> L35
        int r12 = r3 + 3;
        r4[r6] = (byte) (((int) (r5 >>> 14)) | 128);     // Catch: IndexOutOfBoundsException -> L31
        r6 = r3 + 4;
        r4[r12] = (byte) (((int) (r5 >>> 21)) | 128);     // Catch: IndexOutOfBoundsException -> L35
        int r13 = r3 + 5;
        r4[r6] = (byte) (((int) (r5 >>> 28)) | 128);     // Catch: IndexOutOfBoundsException -> L31
        int r7 = r3 + 6;
        r4[r13] = -1;     // Catch: IndexOutOfBoundsException -> L33
        int r14 = r3 + 7;
        r4[r7] = -1;     // Catch: IndexOutOfBoundsException -> L31
        r7 = r3 + 8;
        r4[r14] = -1;     // Catch: IndexOutOfBoundsException -> L33
        r11 = r3 + 9;
        r4[r7] = -1;     // Catch: IndexOutOfBoundsException -> L31
        r3 = r3 + 10;
        r4[r11] = 1;     // Catch: IndexOutOfBoundsException -> L29
        this.zzd = r3;
        return;
    L33:
        e = move-exception;
        IndexOutOfBoundsException r8 = e;
        r3 = r7;
    L38:
        throw new zzfv(r3, this.zzc, 10, r8);
    L35:
        e = move-exception;
        r8 = e;
        r3 = r6;
    L31:
        e = move-exception;
        r3 = r11;
        r8 = e;
    L29:
        e = move-exception;
        r8 = e;
        goto L38
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzn(zzhr r3) throws IOException {
        zzu(r3.zzn());
        r3.zzD(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzo(int r3, zzhr r4) throws IOException {
        zzu(11);
        zzt(2, r3);
        zzu(26);
        zzn(r4);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzp(int r3, zzfp r4) throws IOException {
        zzu(11);
        zzt(2, r3);
        zzf(3, r4);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzq(int r3, String r4) throws IOException {
        zzu((r3 << 3) | 2);
        zzr(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzr(String r6) throws IOException {
        int r3 = this.zzd;
        int r4 = zzfx.zzy(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L7
        int r5 = zzfx.zzy(r6.length());     // Catch: IndexOutOfBoundsException -> L7
        if (r5 != r4) goto L9;
        int r7 = r3 + r5;     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = r7;     // Catch: IndexOutOfBoundsException -> L7
        byte[] r8 = this.zzb;     // Catch: IndexOutOfBoundsException -> L7
        int r9 = zzjc.zza(r6, r8, r7, r8.length - r7);     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = r3;     // Catch: IndexOutOfBoundsException -> L7
        zzu((r9 - r3) - r5);     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = r9;     // Catch: IndexOutOfBoundsException -> L7
        return;
    L9:
        int r10 = zzjc.zza;     // Catch: IndexOutOfBoundsException -> L7
        zzu(zziz.zzb(r6));     // Catch: IndexOutOfBoundsException -> L7
        byte[] r11 = this.zzb;     // Catch: IndexOutOfBoundsException -> L7
        int r12 = this.zzd;     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = zzjc.zza(r6, r11, r12, r11.length - r12);     // Catch: IndexOutOfBoundsException -> L7
        return;
    L7:
        e = move-exception;
        throw new zzfv(e);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzs(int r3, int r4) throws IOException {
        zzu((r3 << 3) | r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzt(int r3, int r4) throws IOException {
        zzu(r3 << 3);
        zzu(r4);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0011: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:18), block:B:8:0x0010 */
    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzu(int r10) throws IOException {
        int r3 = this.zzd;
        if ((r10 & (-128)) == 0) goto L5;
        byte[] r4 = this.zzb;     // Catch: IndexOutOfBoundsException -> L17
        int r5 = r3 + 1;
        r4[r3] = (byte) (r10 | 128);     // Catch: IndexOutOfBoundsException -> L42
        int r6 = r10 >>> 7;
        if ((r6 & (-128)) != 0) goto L19;
        int r7 = r3 + 2;
        r4[r5] = (byte) r6;     // Catch: IndexOutOfBoundsException -> L17
        this.zzd = r7;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L19:
        int r8 = r3 + 2;
        r4[r5] = (byte) (r6 | 128);     // Catch: IndexOutOfBoundsException -> L38
        int r9 = r10 >>> 14;
        if ((r9 & (-128)) != 0) goto L26;
        int r11 = r3 + 3;
        r4[r8] = (byte) r9;     // Catch: IndexOutOfBoundsException -> L17
        this.zzd = r11;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L26:
        int r12 = r3 + 3;
        r4[r8] = (byte) (r9 | 128);     // Catch: IndexOutOfBoundsException -> L40
        int r13 = r10 >>> 21;
        if ((r13 & (-128)) != 0) goto L33;
        int r14 = r3 + 4;
        r4[r12] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L17
        this.zzd = r14;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L33:
        r8 = r3 + 4;
        r4[r12] = (byte) (r13 | 128);     // Catch: IndexOutOfBoundsException -> L38
        int r15 = r3 + 5;
        r4[r8] = (byte) (r10 >>> 28);     // Catch: IndexOutOfBoundsException -> L17
        this.zzd = r15;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L40:
        e = move-exception;
        IndexOutOfBoundsException r16 = e;
        r3 = r12;
    L45:
        throw new zzfv(r3, this.zzc, 1, r16);
    L38:
        e = move-exception;
        r16 = e;
        r3 = r8;
        goto L45
    L5:
        int r17 = r3 + 1;
        this.zzb[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L42
        this.zzd = r17;     // Catch: IndexOutOfBoundsException -> L42
        return;
    L17:
        e = move-exception;
        r16 = e;
    L42:
        e = move-exception;
        r16 = e;
        r3 = r2;
        goto L45
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzv(int r3, long r4) throws IOException {
        zzu(r3 << 3);
        zzw(r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final void zzw(long r13) throws IOException {
        long r3 = r13 & (-128);
        int r4 = this.zzd;
        if (r3 != 0) goto L8;
        this.zzb[r4] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 1;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L8:
        byte[] r5 = this.zzb;     // Catch: IndexOutOfBoundsException -> L6
        r5[r4] = (byte) (((int) r13) | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r6 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L6
        long r7 = r13 >>> 7;     // Catch: IndexOutOfBoundsException -> L6
        long r9 = r7 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r8 = (int) r7;     // Catch: IndexOutOfBoundsException -> L6
        if (r9 != 0) goto L12;
        r5[r6] = (byte) r8;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 2;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L12:
        r5[r6] = (byte) (r8 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r10 = r4 + 2;     // Catch: IndexOutOfBoundsException -> L6
        long r11 = r13 >>> 14;     // Catch: IndexOutOfBoundsException -> L6
        long r12 = r11 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r14 = (int) r11;     // Catch: IndexOutOfBoundsException -> L6
        if (r12 != 0) goto L16;
        r5[r10] = (byte) r14;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 3;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L16:
        r5[r10] = (byte) (r14 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r15 = r4 + 3;     // Catch: IndexOutOfBoundsException -> L6
        long r16 = r13 >>> 21;     // Catch: IndexOutOfBoundsException -> L6
        long r17 = r16 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r18 = (int) r16;     // Catch: IndexOutOfBoundsException -> L6
        if (r17 != 0) goto L20;
        r5[r15] = (byte) r18;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 4;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L20:
        r5[r15] = (byte) (r18 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r19 = r4 + 4;     // Catch: IndexOutOfBoundsException -> L6
        long r20 = r13 >>> 28;     // Catch: IndexOutOfBoundsException -> L6
        long r21 = r20 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r22 = (int) r20;     // Catch: IndexOutOfBoundsException -> L6
        if (r21 != 0) goto L24;
        r5[r19] = (byte) r22;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 5;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L24:
        r5[r19] = (byte) (r22 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r23 = r4 + 5;     // Catch: IndexOutOfBoundsException -> L6
        long r24 = r13 >>> 35;     // Catch: IndexOutOfBoundsException -> L6
        long r25 = r24 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r26 = (int) r24;     // Catch: IndexOutOfBoundsException -> L6
        if (r25 != 0) goto L28;
        r5[r23] = (byte) r26;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 6;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L28:
        r5[r23] = (byte) (r26 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r27 = r4 + 6;     // Catch: IndexOutOfBoundsException -> L6
        long r28 = r13 >>> 42;     // Catch: IndexOutOfBoundsException -> L6
        long r29 = r28 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r30 = (int) r28;     // Catch: IndexOutOfBoundsException -> L6
        if (r29 != 0) goto L32;
        r5[r27] = (byte) r30;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 7;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L32:
        r5[r27] = (byte) (r30 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r31 = r4 + 7;     // Catch: IndexOutOfBoundsException -> L6
        long r32 = r13 >>> 49;     // Catch: IndexOutOfBoundsException -> L6
        long r33 = r32 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r34 = (int) r32;     // Catch: IndexOutOfBoundsException -> L6
        if (r33 != 0) goto L36;
        r5[r31] = (byte) r34;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 8;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L36:
        r5[r31] = (byte) (r34 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r35 = r4 + 8;     // Catch: IndexOutOfBoundsException -> L6
        long r36 = r13 >>> 56;     // Catch: IndexOutOfBoundsException -> L6
        int r37 = (int) r36;     // Catch: IndexOutOfBoundsException -> L6
        if (((-128) & r36) != 0) goto L40;
        r5[r35] = (byte) r37;     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 9;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L40:
        r5[r35] = (byte) (r37 | 128);     // Catch: IndexOutOfBoundsException -> L6
        r5[r4 + 9] = (byte) (r13 >>> 63);     // Catch: IndexOutOfBoundsException -> L6
        this.zzd = r4 + 10;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L6:
        e = move-exception;
        throw new zzfv(r4, this.zzc, 1, e);
    }
}
