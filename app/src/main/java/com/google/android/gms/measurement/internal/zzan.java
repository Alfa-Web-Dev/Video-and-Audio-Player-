package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzan {
    private final EnumMap zza;

    zzan() {
        this.zza = new EnumMap(zzjk.class);
    }

    public static zzan zzd(String r7) {
        EnumMap r3 = new EnumMap(zzjk.class);
        if (r7.length() < zzjk.values().length) goto L13;
        int r4 = 0;
        if (r7.charAt(0) != '1') goto L13;
        zzjk[] r5 = zzjk.values();
        int r6 = r5.length;
        int r8 = 1;
    L8:
        if (r4 >= r6) goto L11;
        int r9 = r8 + 1;
        r3.put(r5[r4], zzam.zza(r7.charAt(r8)));
        r4 = r4 + 1;
        r8 = r9;
        goto L8
    L11:
        return new zzan(r3);
    L13:
        return new zzan();
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder("1");
        zzjk[] r4 = zzjk.values();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        zzjk r7 = r4[r6];
        zzam r8 = (zzam) this.zza.get(r7);
        if (r8 != null) goto L7;
        r8 = zzam.zza;
    L7:
        r3.append(r8.zzb());
        r6 = r6 + 1;
        goto L3
    L9:
        return r3.toString();
    }

    public final zzam zza(zzjk r3) {
        zzam r4 = (zzam) this.zza.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return zzam.zza;
    }

    public final void zzb(zzjk r3, int r4) {
        zzam r5 = zzam.zza;
        if (r4 != (-30)) goto L5;
        r5 = zzam.zzh;
    L16:
        this.zza.put(r3, r5);
        return;
    L5:
        if (r4 != (-20)) goto L7;
    L14:
        r5 = zzam.zzf;
        goto L16
    L7:
        if (r4 == (-10)) goto L13;
        if (r4 == 0) goto L14;
        if (r4 != 30) goto L16;
        r5 = zzam.zze;
        goto L16
    L13:
        r5 = zzam.zzd;
        goto L16
    }

    public final void zzc(zzjk r3, zzam r4) {
        this.zza.put(r3, r4);
    }

    private zzan(EnumMap r3) {
        EnumMap r4 = new EnumMap(zzjk.class);
        this.zza = r4;
        r4.putAll(r3);
    }
}
