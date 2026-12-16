package com.google.android.gms.internal.play_billing;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {
    private final zzbq zza;
    private boolean zzb;
    private long zzc;
    private long zzd;

    zzbn() {
        this.zza = zzbq.zzb();
    }

    public static zzbn zzb(zzbq r3) {
        zzbn r4 = new zzbn(r3);
        r4.zze();
        return r4;
    }

    public static zzbn zzc(zzbq r3) {
        return new zzbn(r3);
    }

    private final long zzh() {
        if (this.zzb == false) goto L7;
        return (this.zza.zza() - this.zzd) + this.zzc;
    L7:
        return this.zzc;
    }

    public final String toString() {
        long r3 = zzh();
        TimeUnit r4 = TimeUnit.DAYS;
        TimeUnit r5 = TimeUnit.NANOSECONDS;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = TimeUnit.HOURS;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = TimeUnit.MINUTES;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = TimeUnit.SECONDS;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = TimeUnit.MILLISECONDS;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = TimeUnit.MICROSECONDS;
        if (r4.convert(r3, r5) > 0) goto L21;
        r4 = r5;
    L21:
        String r6 = String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(r3 / r5.convert(1, r4))});
        switch(zzbm.zza[r4.ordinal()]) {
            case 1: goto L31;
            case 2: goto L30;
            case 3: goto L29;
            case 4: goto L28;
            case 5: goto L27;
            case 6: goto L26;
            case 7: goto L25;
            default: goto L24;
        };
    L25:
        String r7 = "d";
    L33:
        return r6 + " " + r7;
    L26:
        r7 = CmcdData.STREAMING_FORMAT_HLS;
        goto L33
    L27:
        r7 = "min";
        goto L33
    L28:
        r7 = CmcdData.STREAMING_FORMAT_SS;
        goto L33
    L29:
        r7 = "ms";
        goto L33
    L30:
        r7 = "μs";
        goto L33
    L31:
        r7 = "ns";
        goto L33
    L24:
        throw new AssertionError();
    }

    public final long zza(TimeUnit r4) {
        return r4.convert(zzh(), TimeUnit.NANOSECONDS);
    }

    public final zzbn zzd() {
        this.zzc = 0;
        this.zzb = false;
        return this;
    }

    public final zzbn zze() {
        zzbl.zze(!this.zzb, "This stopwatch is already running.");
        this.zzb = true;
        this.zzd = this.zza.zza();
        return this;
    }

    public final zzbn zzf() {
        long r3 = this.zza.zza();
        zzbl.zze(this.zzb, "This stopwatch is already stopped.");
        this.zzb = false;
        this.zzc += r3 - this.zzd;
        return this;
    }

    public final boolean zzg() {
        return this.zzb;
    }

    zzbn(zzbq r3) {
        zzbl.zzc(r3, "ticker");
        this.zza = r3;
    }
}
