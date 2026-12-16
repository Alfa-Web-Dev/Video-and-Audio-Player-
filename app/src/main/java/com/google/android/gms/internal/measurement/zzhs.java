package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhs extends zzmf implements zznn {
    private static final zzhs zzj = null;
    private int zzb;
    private zzmo zzd;
    private String zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        zzhs r3 = new zzhs();
        zzj = r3;
        zzmf.zzcp(zzhs.class, r3);
    }

    private zzhs() {
        this.zzd = zzmf.zzcv();
        this.zze = "";
    }

    public static zzhr zzk() {
        return (zzhr) zzj.zzck();
    }

    static /* synthetic */ zzhs zzv() {
        return zzj;
    }

    private final void zzw() {
        zzmo r3 = this.zzd;
        if (r3.zza() == true) goto L6;
        this.zzd = zzmf.zzcw(r3);
        return;
    }

    public final List zza() {
        return this.zzd;
    }

    public final int zzb() {
        return this.zzd.size();
    }

    public final zzhw zzc(int r3) {
        return (zzhw) this.zzd.get(r3);
    }

    public final String zzd() {
        return this.zze;
    }

    public final boolean zze() {
        if ((this.zzb & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final long zzf() {
        return this.zzf;
    }

    public final boolean zzg() {
        if ((this.zzb & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final long zzh() {
        return this.zzg;
    }

    public final boolean zzi() {
        if ((this.zzb & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzj() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r9, Object r10, Object r11) {
        int r12 = r9 - 1;
        if (r12 == 0) goto L22;
        if (r12 == 2) goto L20;
        if (r12 == 3) goto L18;
        byte[] r13 = null;
        if (r12 == 4) goto L16;
        if (r12 == 5) goto L13;
        throw null;
    L13:
        return zzj;
    L16:
        return new zzhr(r13);
    L18:
        return new zzhs();
    L20:
        return zzmf.zzcq(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", zzhw.class, "zze", "zzf", "zzg", "zzh", "zzi"});
    L22:
        return (byte) 1;
    }

    final /* synthetic */ void zzm(int r3, zzhw r4) {
        r4.getClass();
        zzw();
        this.zzd.set(r3, r4);
    }

    final /* synthetic */ void zzn(zzhw r3) {
        r3.getClass();
        zzw();
        this.zzd.add(r3);
    }

    final /* synthetic */ void zzo(Iterable r3) {
        zzw();
        zzks.zzce(r3, this.zzd);
    }

    final /* synthetic */ void zzp() {
        this.zzd = zzmf.zzcv();
    }

    final /* synthetic */ void zzq(int r3) {
        zzw();
        this.zzd.remove(r3);
    }

    final /* synthetic */ void zzr(String r3) {
        r3.getClass();
        this.zzb |= 1;
        this.zze = r3;
    }

    final /* synthetic */ void zzs(long r3) {
        this.zzb |= 2;
        this.zzf = r3;
    }

    final /* synthetic */ void zzt(long r3) {
        this.zzb |= 4;
        this.zzg = r3;
    }

    final /* synthetic */ void zzu(long r3) {
        this.zzb |= 16;
        this.zzi = r3;
    }
}
