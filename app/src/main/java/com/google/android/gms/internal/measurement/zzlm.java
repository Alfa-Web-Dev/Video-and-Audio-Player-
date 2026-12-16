package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzlm extends zzkz {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = null;
    private static final boolean zzd = false;
    zzln zza;

    static {
        zzc = Logger.getLogger(zzlm.class.getName());
        zzd = zzop.zza();
    }

    private zzlm() {
        throw null;
    }

    public static int zzA(long r3) {
        return (640 - (Long.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public static int zzB(String r3) {
        int r4 = zzos.zzb(r3);     // Catch: zzor -> L4
    L6:
        return zzz(r4) + r4;
    L4:
        r4 = r3.getBytes(zzmp.zza).length;
        goto L6
    }

    public static int zzC(zznm r3) {
        int r4 = r3.zzcn();
        return zzz(r4) + r4;
    }

    static int zzD(zznm r3, zznx r4) {
        int r5 = ((zzks) r3).zzcd(r4);
        return zzz(r5) + r5;
    }

    @Deprecated
    static int zzG(int r3, zznm r4, zznx r5) {
        int r6 = zzz(r3 << 3);
        return (r6 + r6) + ((zzks) r4).zzcd(r5);
    }

    static /* synthetic */ boolean zzH() {
        return zzd;
    }

    public static int zzz(int r3) {
        return (352 - (Integer.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public final void zzE() {
        if (zzy() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    final void zzF(String r7, zzor r8) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzmp.zza);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzr(r10);     // Catch: IndexOutOfBoundsException -> L5
        zzw(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzll(e);
    }

    public abstract void zza(int r3, int r4) throws IOException;

    public abstract void zzb(int r3, int r4) throws IOException;

    public abstract void zzc(int r3, int r4) throws IOException;

    public abstract void zzd(int r3, int r4) throws IOException;

    public abstract void zze(int r3, long r4) throws IOException;

    public abstract void zzf(int r3, long r4) throws IOException;

    public abstract void zzg(int r3, boolean r4) throws IOException;

    public abstract void zzh(int r3, String r4) throws IOException;

    public abstract void zzi(int r3, zzlh r4) throws IOException;

    public abstract void zzj(zzlh r3) throws IOException;

    abstract void zzk(byte[] r3, int r4, int r5) throws IOException;

    abstract void zzl(int r3, zznm r4, zznx r5) throws IOException;

    public abstract void zzm(int r3, zznm r4) throws IOException;

    public abstract void zzn(int r3, zzlh r4) throws IOException;

    public abstract void zzo(zznm r3) throws IOException;

    public abstract void zzp(byte r3) throws IOException;

    public abstract void zzq(int r3) throws IOException;

    public abstract void zzr(int r3) throws IOException;

    public abstract void zzs(int r3) throws IOException;

    public abstract void zzt(long r3) throws IOException;

    public abstract void zzu(long r3) throws IOException;

    public abstract void zzw(byte[] r3, int r4, int r5) throws IOException;

    public abstract void zzx(String r3) throws IOException;

    public abstract int zzy();

    /* synthetic */ zzlm(byte[] r3) {
    }
}
