package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzkw {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzlr zzd;
    public int zze;

    zzkw() {
        int r3 = zzlr.zzb;
        int r4 = zznu.zza;
        this.zzd = zzlr.zza;
    }

    static /* synthetic */ String zza(int r3, int r4, byte r5, String r6, String r7) {
        int r8 = String.valueOf(r4).length();
        int r9 = r8 + r5;
        StringBuilder r10 = new StringBuilder(r9 + String.valueOf(r3).length());
        r10.append(r6);
        r10.append(r4);
        r10.append(r7);
        r10.append(r3);
        return r10.toString();
    }

    zzkw(zzlr r3) {
        r3.getClass();
        this.zzd = r3;
    }
}
