package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
final enum zzam extends Enum {
    public static final zzam zza = null;
    public static final zzam zzb = null;
    public static final zzam zzc = null;
    public static final zzam zzd = null;
    public static final zzam zze = null;
    public static final zzam zzf = null;
    public static final zzam zzg = null;
    public static final zzam zzh = null;
    public static final zzam zzi = null;
    public static final zzam zzj = null;
    private static final /* synthetic */ zzam[] zzl = null;
    private final char zzk;

    static {
        zzam r3 = new zzam("UNSET", 0, '0');
        zza = r3;
        zzam r4 = new zzam("REMOTE_DEFAULT", 1, '1');
        zzb = r4;
        zzam r5 = new zzam("REMOTE_DELEGATION", 2, '2');
        zzc = r5;
        zzam r6 = new zzam("MANIFEST", 3, '3');
        zzd = r6;
        zzam r7 = new zzam("INITIALIZATION", 4, '4');
        zze = r7;
        zzam r8 = new zzam("API", 5, '5');
        zzf = r8;
        zzam r9 = new zzam("CHILD_ACCOUNT", 6, '6');
        zzg = r9;
        zzam r10 = new zzam("TCF", 7, '7');
        zzh = r10;
        zzam r11 = new zzam("REMOTE_ENFORCED_DEFAULT", 8, '8');
        zzi = r11;
        zzam r12 = new zzam("FAILSAFE", 9, '9');
        zzj = r12;
        zzl = new zzam[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
    }

    private zzam(String r3, int r4, char r5) {
        super(r3, r4);
        this.zzk = r5;
    }

    public static zzam[] values() {
        return (zzam[]) zzl.clone();
    }

    public static zzam zza(char r5) {
        zzam[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        zzam r7 = r3[r6];
        if (r7.zzk == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return zza;
    }

    final /* synthetic */ char zzb() {
        return this.zzk;
    }
}
