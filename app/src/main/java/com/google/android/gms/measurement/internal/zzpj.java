package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpj {
    private final long zza;
    private final com.google.android.gms.internal.measurement.zzib zzb;
    private final String zzc;
    private final Map zzd;
    private final zzls zze;
    private final long zzf;
    private final long zzg;
    private final long zzh;
    private final int zzi;

    /* synthetic */ zzpj(long r3, com.google.android.gms.internal.measurement.zzib r4, String r5, Map r6, zzls r7, long r8, long r9, long r11, int r13, byte[] r14) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r11;
        this.zzi = r13;
    }

    public final zzot zza() {
        return new zzot(this.zzc, this.zzd, this.zze, null);
    }

    public final zzom zzb() {
        Bundle r5 = new Bundle();
        Iterator r3 = this.zzd.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r3.next();
        r5.putString((String) r4.getKey(), (String) r4.getValue());
        goto L4
    L6:
        long r6 = this.zza;
        com.google.android.gms.internal.measurement.zzib r7 = this.zzb;
        String r8 = this.zzc;
        zzls r9 = this.zze;
        long r10 = this.zzg;
        return new zzom(r6, r7.zzcc(), r8, r5, r9.zza(), r10, "");
    }

    public final long zzc() {
        return this.zza;
    }

    @Nullable
    public final com.google.android.gms.internal.measurement.zzib zzd() {
        return this.zzb;
    }

    public final String zze() {
        return this.zzc;
    }

    public final zzls zzf() {
        return this.zze;
    }

    public final long zzg() {
        return this.zzf;
    }

    public final long zzh() {
        return this.zzh;
    }

    public final int zzi() {
        return this.zzi;
    }
}
