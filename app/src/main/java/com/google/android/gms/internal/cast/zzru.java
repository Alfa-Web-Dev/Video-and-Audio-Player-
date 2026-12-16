package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzru extends zzrc {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = null;
    private static final boolean zzd = false;
    zzrv zza;

    static {
        zzc = Logger.getLogger(zzru.class.getName());
        zzd = zzvb.zzx();
    }

    private zzru() {
    }

    static /* bridge */ /* synthetic */ boolean zzC() {
        return zzd;
    }

    @Deprecated
    static int zzt(int r3, zztp r4, zzua r5) {
        int r6 = ((zzqz) r4).zzp(r5);
        int r7 = zzx(r3 << 3);
        return (r7 + r7) + r6;
    }

    public static int zzu(int r3) {
        if (r3 >= 0) goto L4;
        return 10;
    L4:
        return zzx(r3);
    }

    static int zzv(zztp r3, zzua r4) {
        int r5 = ((zzqz) r3).zzp(r4);
        return zzx(r5) + r5;
    }

    public static int zzw(String r3) {
        int r4 = zzvf.zzc(r3);     // Catch: zzve -> L4
    L6:
        return zzx(r4) + r4;
    L4:
        r4 = r3.getBytes(zzsq.zzb).length;
        goto L6
    }

    public static int zzx(int r3) {
        if ((r3 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r3 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r3) != 0) goto L15;
        return 3;
    L15:
        if ((r3 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public static int zzy(long r6) {
        if (((-128) & r6) != 0) goto L6;
        return 1;
    L6:
        if (r6 >= 0) goto L10;
        return 10;
    L10:
        if (((-34359738368L) & r6) == 0) goto L12;
        r6 = r6 >>> 28;
        int r3 = 6;
    L14:
        if (((-2097152) & r6) == 0) goto L17;
        r6 = r6 >>> 14;
        r3 = r3 + 2;
    L17:
        if ((r6 & (-16384)) != 0) goto L19;
        return r3;
    L19:
        return r3 + 1;
    L12:
        r3 = 2;
        goto L14
    }

    public static zzru zzz(byte[] r3, int r4, int r5) {
        return new zzrr(r3, 0, r5);
    }

    public final void zzA() {
        if (zza() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    final void zzB(String r7, zzve r8) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzsq.zzb);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzq(r10);     // Catch: IndexOutOfBoundsException -> L5
        zzl(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzrs(e);
    }

    public abstract int zza();

    public abstract void zzb(byte r3) throws IOException;

    public abstract void zzd(int r3, boolean r4) throws IOException;

    public abstract void zze(int r3, zzrm r4) throws IOException;

    public abstract void zzf(int r3, int r4) throws IOException;

    public abstract void zzg(int r3) throws IOException;

    public abstract void zzh(int r3, long r4) throws IOException;

    public abstract void zzi(long r3) throws IOException;

    public abstract void zzj(int r3, int r4) throws IOException;

    public abstract void zzk(int r3) throws IOException;

    public abstract void zzl(byte[] r3, int r4, int r5) throws IOException;

    public abstract void zzm(int r3, String r4) throws IOException;

    public abstract void zzo(int r3, int r4) throws IOException;

    public abstract void zzp(int r3, int r4) throws IOException;

    public abstract void zzq(int r3) throws IOException;

    public abstract void zzr(int r3, long r4) throws IOException;

    public abstract void zzs(long r3) throws IOException;

    /* synthetic */ zzru(zzrt r3) {
    }
}
