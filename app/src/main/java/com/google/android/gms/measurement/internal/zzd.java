package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd extends zzf {
    private final Map zza;
    private final Map zzb;
    private long zzc;

    public zzd(zzic r3) {
        super(r3);
        this.zzb = new ArrayMap();
        this.zza = new ArrayMap();
    }

    @WorkerThread
    private final void zzh(long r3, zzlu r5) {
        if (r5 != null) goto L6;
        this.zzu.zzaV().zzk().zza("Not logging ad exposure. No active activity");
        return;
    L6:
        if (r3 >= 1000) goto L9;
        this.zzu.zzaV().zzk().zzb("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(r3));
        return;
    L9:
        Bundle r4 = new Bundle();
        r4.putLong("_xt", r3);
        zzpp.zzav(r5, r4, true);
        this.zzu.zzj().zzF("am", "_xa", r4);
    }

    @WorkerThread
    private final void zzi(String r3, long r4, zzlu r6) {
        if (r6 != null) goto L6;
        this.zzu.zzaV().zzk().zza("Not logging ad unit exposure. No active activity");
        return;
    L6:
        if (r4 >= 1000) goto L9;
        this.zzu.zzaV().zzk().zzb("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(r4));
        return;
    L9:
        Bundle r5 = new Bundle();
        r5.putString("_ai", r3);
        r5.putLong("_xt", r4);
        zzpp.zzav(r6, r5, true);
        this.zzu.zzj().zzF("am", "_xu", r5);
    }

    @WorkerThread
    private final void zzj(long r5) {
        Map r3 = this.zza;
        Iterator r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.put((String) r4.next(), Long.valueOf(r5));
        goto L4
    L7:
        if (r3.isEmpty() == true) goto L11;
        this.zzc = r5;
        return;
    }

    public final void zza(String r3, long r4) {
        if (r3 != null) goto L4;
    L8:
        this.zzu.zzaV().zzb().zza("Ad unit id must be a non-empty string");
        return;
    L4:
        if (r3.length() == 0) goto L8;
        this.zzu.zzaW().zzj(new zza(this, r3, r4));
    }

    public final void zzb(String r3, long r4) {
        if (r3 != null) goto L4;
    L8:
        this.zzu.zzaV().zzb().zza("Ad unit id must be a non-empty string");
        return;
    L4:
        if (r3.length() == 0) goto L8;
        this.zzu.zzaW().zzj(new zzb(this, r3, r4));
    }

    @WorkerThread
    public final void zzc(long r7) {
        zzlu r3 = this.zzu.zzs().zzh(false);
        Map r4 = this.zza;
        Iterator r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        String r6 = (String) r5.next();
        zzi(r6, r7 - ((Long) r4.get(r6)).longValue(), r3);
        goto L4
    L7:
        if (r4.isEmpty() == true) goto L9;
        zzh(r7 - this.zzc, r3);
    L9:
        zzj(r7);
    }

    final /* synthetic */ void zzd(String r5, long r6) {
        zzg();
        Preconditions.checkNotEmpty(r5);
        Map r3 = this.zzb;
        if (r3.isEmpty() == false) goto L5;
        this.zzc = r6;
    L5:
        Integer r4 = (Integer) r3.get(r5);
        if (r4 == null) goto L10;
        r3.put(r5, Integer.valueOf(r4.intValue() + 1));
        return;
    L10:
        if (r3.size() < 100) goto L13;
        this.zzu.zzaV().zze().zza("Too many ads visible");
        return;
    L13:
        r3.put(r5, 1);
        this.zza.put(r5, Long.valueOf(r6));
    }

    final /* synthetic */ void zze(String r6, long r7) {
        zzg();
        Preconditions.checkNotEmpty(r6);
        Map r3 = this.zzb;
        Integer r4 = (Integer) r3.get(r6);
        if (r4 == null) goto L20;
        zzlu r5 = this.zzu.zzs().zzh(false);
        int r8 = r4.intValue() - 1;
        if (r8 != 0) goto L18;
        r3.remove(r6);
        Map r9 = this.zza;
        Long r10 = (Long) r9.get(r6);
        if (r10 != null) goto L9;
        this.zzu.zzaV().zzb().zza("First ad unit exposure time was never set");
    L11:
        if (r3.isEmpty() == false) goto L22;
        long r11 = this.zzc;
        if (r11 != 0) goto L16;
        this.zzu.zzaV().zzb().zza("First ad exposure time was never set");
        return;
    L16:
        zzh(r7 - r11, r5);
        this.zzc = 0;
        return;
    L22:
        return;
    L9:
        long r12 = r7 - r10.longValue();
        r9.remove(r6);
        zzi(r6, r12, r5);
        goto L11
    L18:
        r3.put(r6, Integer.valueOf(r8));
        return;
    L20:
        this.zzu.zzaV().zzb().zzb("Call to endAdUnitExposure for unknown ad unit id", r6);
    }

    final /* synthetic */ void zzf(long r3) {
        zzj(r3);
    }
}
