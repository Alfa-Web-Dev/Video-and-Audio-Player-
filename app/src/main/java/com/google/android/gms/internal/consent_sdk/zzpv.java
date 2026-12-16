package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpv extends zzpe {
    private static final Logger zza = null;
    private static final boolean zzb = false;
    public static final /* synthetic */ int zzf = 0;
    Object zze;

    static {
        zza = Logger.getLogger(zzpv.class.getName());
        zzb = zzsw.zzx();
    }

    private zzpv() {
        throw null;
    }

    public static int zzA(zzrq r3) {
        int r4 = r3.zzn();
        return zzC(r4) + r4;
    }

    public static int zzB(String r3) {
        int r4 = zzsy.zzb(r3);     // Catch: zzsx -> L4
    L6:
        return zzC(r4) + r4;
    L4:
        r4 = r3.getBytes(zzqs.zza).length;
        goto L6
    }

    public static int zzC(int r3) {
        return (352 - (Integer.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public static int zzD(long r3) {
        return (640 - (Long.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    static /* bridge */ /* synthetic */ boolean zzF() {
        return zzb;
    }

    final void zzE(String r7, zzsx r8) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzqs.zza);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzw(r10);     // Catch: IndexOutOfBoundsException -> L5
        zza(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzps(e);
    }

    public abstract void zzI() throws IOException;

    public abstract void zzJ(byte r3) throws IOException;

    public abstract void zzK(int r3, boolean r4) throws IOException;

    abstract void zzL(byte[] r3, int r4, int r5) throws IOException;

    @Override // com.google.android.gms.internal.consent_sdk.zzpe
    public abstract void zza(byte[] r3, int r4, int r5) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int r3, zzpm r4) throws IOException;

    public abstract void zzi(zzpm r3) throws IOException;

    public abstract void zzj(int r3, int r4) throws IOException;

    public abstract void zzk(int r3) throws IOException;

    public abstract void zzl(int r3, long r4) throws IOException;

    public abstract void zzm(long r3) throws IOException;

    public abstract void zzn(int r3, int r4) throws IOException;

    public abstract void zzo(int r3) throws IOException;

    public abstract void zzp(zzrq r3) throws IOException;

    public abstract void zzq(int r3, zzrq r4) throws IOException;

    public abstract void zzr(int r3, zzpm r4) throws IOException;

    public abstract void zzs(int r3, String r4) throws IOException;

    public abstract void zzt(String r3) throws IOException;

    public abstract void zzu(int r3, int r4) throws IOException;

    public abstract void zzv(int r3, int r4) throws IOException;

    public abstract void zzw(int r3) throws IOException;

    public abstract void zzx(int r3, long r4) throws IOException;

    public abstract void zzy(long r3) throws IOException;

    /* synthetic */ zzpv(zzpu r3) {
    }
}
