package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzkq extends Enum implements zzmj {
    public static final zzkq zza = null;
    public static final zzkq zzb = null;
    public static final zzkq zzc = null;
    public static final zzkq zzd = null;
    public static final zzkq zze = null;
    private static final /* synthetic */ zzkq[] zzg = null;
    private final int zzf;

    static {
        zzkq r3 = new zzkq("PURPOSE_RESTRICTION_NOT_ALLOWED", 0, 0);
        zza = r3;
        zzkq r4 = new zzkq("PURPOSE_RESTRICTION_REQUIRE_CONSENT", 1, 1);
        zzb = r4;
        zzkq r5 = new zzkq("PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST", 2, 2);
        zzc = r5;
        zzkq r6 = new zzkq("PURPOSE_RESTRICTION_UNDEFINED", 3, 3);
        zzd = r6;
        zzkq r7 = new zzkq("UNRECOGNIZED", 4, -1);
        zze = r7;
        zzg = new zzkq[]{r3, r4, r5, r6, r7};
    }

    private zzkq(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzf = r5;
    }

    public static zzkq[] values() {
        return (zzkq[]) zzg.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final int zza() {
        if (this == zze) goto L7;
        return this.zzf;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
