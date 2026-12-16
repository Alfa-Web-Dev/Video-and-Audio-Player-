package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfx extends zzfg {
    Object zza;

    private zzfx() {
        throw null;
    }

    public static int zzx(zzhr r3) {
        int r4 = r3.zzn();
        return zzy(r4) + r4;
    }

    public static int zzy(int r3) {
        return (352 - (Integer.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public static int zzz(long r3) {
        return (640 - (Long.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public final void zzA() {
        if (zza() > 0) goto L10;
        if (zza() < 0) goto L8;
        return;
    L8:
        throw new IllegalStateException("Wrote more data than expected.");
    L10:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public abstract int zza();

    public abstract void zzb(byte r3) throws IOException;

    public abstract void zzd(int r3, boolean r4) throws IOException;

    abstract void zze(byte[] r3, int r4, int r5) throws IOException;

    public abstract void zzf(int r3, zzfp r4) throws IOException;

    public abstract void zzg(zzfp r3) throws IOException;

    public abstract void zzh(int r3, int r4) throws IOException;

    public abstract void zzi(int r3) throws IOException;

    public abstract void zzj(int r3, long r4) throws IOException;

    public abstract void zzk(long r3) throws IOException;

    public abstract void zzl(int r3, int r4) throws IOException;

    public abstract void zzm(int r3) throws IOException;

    public abstract void zzn(zzhr r3) throws IOException;

    public abstract void zzo(int r3, zzhr r4) throws IOException;

    public abstract void zzp(int r3, zzfp r4) throws IOException;

    public abstract void zzq(int r3, String r4) throws IOException;

    public abstract void zzr(String r3) throws IOException;

    public abstract void zzs(int r3, int r4) throws IOException;

    public abstract void zzt(int r3, int r4) throws IOException;

    public abstract void zzu(int r3) throws IOException;

    public abstract void zzv(int r3, long r4) throws IOException;

    public abstract void zzw(long r3) throws IOException;

    /* synthetic */ zzfx(zzfw r3) {
    }
}
