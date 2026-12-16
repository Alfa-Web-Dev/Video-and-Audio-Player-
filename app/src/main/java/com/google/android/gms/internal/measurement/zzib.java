package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzib extends zzmf implements zznn {
    private static final zzib zzh = null;
    private int zzb;
    private zzmo zzd;
    private String zze;
    private String zzf;
    private int zzg;

    static {
        zzib r3 = new zzib();
        zzh = r3;
        zzmf.zzcp(zzib.class, r3);
    }

    private zzib() {
        this.zzd = zzmf.zzcv();
        this.zze = "";
        this.zzf = "";
    }

    public static zzhz zzh() {
        return (zzhz) zzh.zzck();
    }

    public static zzhz zzi(zzib r3) {
        zzmb r4 = zzh.zzck();
        r4.zzbd(r3);
        return (zzhz) r4;
    }

    static /* synthetic */ zzib zzq() {
        return zzh;
    }

    private final void zzr() {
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

    public final zzid zzc(int r3) {
        return (zzid) this.zzd.get(r3);
    }

    public final boolean zzd() {
        if ((this.zzb & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final String zze() {
        return this.zze;
    }

    public final boolean zzf() {
        if ((this.zzb & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String zzg() {
        return this.zzf;
    }

    final /* synthetic */ void zzj(int r3, zzid r4) {
        r4.getClass();
        zzr();
        this.zzd.set(r3, r4);
    }

    final /* synthetic */ void zzk(zzid r3) {
        r3.getClass();
        zzr();
        this.zzd.add(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r8, Object r9, Object r10) {
        int r11 = r8 - 1;
        if (r11 == 0) goto L22;
        if (r11 == 2) goto L20;
        if (r11 == 3) goto L18;
        byte[] r12 = null;
        if (r11 == 4) goto L16;
        if (r11 == 5) goto L13;
        throw null;
    L13:
        return zzh;
    L16:
        return new zzhz(r12);
    L18:
        return new zzib();
    L20:
        return zzmf.zzcq(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", zzid.class, "zze", "zzf", "zzg", zzia.zza});
    L22:
        return (byte) 1;
    }

    final /* synthetic */ void zzm(Iterable r3) {
        zzr();
        zzks.zzce(r3, this.zzd);
    }

    final /* synthetic */ void zzn() {
        this.zzd = zzmf.zzcv();
    }

    final /* synthetic */ void zzo(String r3) {
        r3.getClass();
        this.zzb |= 1;
        this.zze = r3;
    }

    final /* synthetic */ void zzp(String r3) {
        r3.getClass();
        this.zzb |= 2;
        this.zzf = r3;
    }
}
