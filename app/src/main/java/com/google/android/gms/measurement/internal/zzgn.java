package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgn {
    protected static final AtomicReference zza = null;
    protected static final AtomicReference zzb = null;
    protected static final AtomicReference zzc = null;
    private final zzgm zzd;

    static {
        zza = new AtomicReference();
        zzb = new AtomicReference();
        zzc = new AtomicReference();
    }

    public zzgn(zzgm r3) {
        this.zzd = r3;
    }

    private static final String zzg(String r3, String[] r4, String[] r5, AtomicReference r6) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        int r7 = 0;
        if (r4.length != r5.length) goto L5;
        boolean r8 = true;
    L6:
        Preconditions.checkArgument(r8);
    L8:
        if (r7 >= r4.length) goto L25;
        if (Objects.equals(r3, r4[r7]) == true) goto L11;
        r7 = r7 + 1;
        goto L8
    L11:
        monitor-enter(r6);
        String[] r9 = (String[]) r6.get();     // Catch: Throwable -> L15
        if (r9 != null) goto L17;
        r9 = new String[r5.length];     // Catch: Throwable -> L15
        r6.set(r9);     // Catch: Throwable -> L15
    L17:
        String r10 = r9[r7];     // Catch: Throwable -> L15
        if (r10 != null) goto L20;
        r10 = r5[r7] + "(" + r4[r7] + ")";     // Catch: Throwable -> L15
        r9[r7] = r10;     // Catch: Throwable -> L15
    L20:
        monitor-exit(r6);     // Catch: Throwable -> L15
        return r10;
    L15:
        th = move-exception;
        throw th;
    L25:
        return r3;
    L5:
        r8 = false;
        goto L6
    }

    protected final String zza(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        return zzg(r4, zzjm.zzc, zzjm.zza, zza);
    }

    protected final String zzb(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        return zzg(r4, zzjn.zzb, zzjn.zza, zzb);
    }

    protected final String zzc(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        if (r4.startsWith("_exp_") == false) goto L13;
        return "experiment_id(" + r4 + ")";
    L13:
        return zzg(r4, zzjo.zzb, zzjo.zza, zzc);
    }

    protected final String zzd(zzbg r4) {
        zzgm r3 = this.zzd;
        if (r3.zza() == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append("origin=");
        r5.append(r4.zzc);
        r5.append(",name=");
        r5.append(zza(r4.zza));
        r5.append(",params=");
        zzbe r6 = r4.zzb;
        if (r6 != null) goto L10;
        String r7 = null;
    L13:
        r5.append(r7);
        return r5.toString();
    L10:
        if (r3.zza() == true) goto L12;
        r7 = r6.toString();
        goto L13
    L12:
        r7 = zze(r6.zzf());
        goto L13
    L5:
        return r4.toString();
    }

    protected final String zze(Bundle r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == false) goto L8;
        StringBuilder r3 = new StringBuilder();
        r3.append("Bundle[{");
        Iterator<String> r4 = r6.keySet().iterator();
    L11:
        if (r4.hasNext() == false) goto L26;
        String r5 = r4.next();
        if (r3.length() == 8) goto L15;
        r3.append(", ");
    L15:
        r3.append(zzb(r5));
        r3.append("=");
        Object r7 = r6.get(r5);
        if ((r7 instanceof Bundle) == false) goto L19;
        String r8 = zzf(new Object[]{r7});
    L25:
        r3.append(r8);
        goto L11
    L19:
        if ((r7 instanceof Object[]) == false) goto L22;
        r8 = zzf((Object[]) r7);
        goto L25
    L22:
        if ((r7 instanceof ArrayList) == false) goto L24;
        r8 = zzf(((ArrayList) r7).toArray());
        goto L25
    L24:
        r8 = String.valueOf(r7);
        goto L25
    L26:
        r3.append("}]");
        return r3.toString();
    L8:
        return r6.toString();
    }

    protected final String zzf(Object[] r6) {
        if (r6 != null) goto L5;
        return "[]";
    L5:
        StringBuilder r3 = new StringBuilder();
        r3.append("[");
        int r4 = 0;
    L7:
        if (r4 >= r6.length) goto L18;
        Object r5 = r6[r4];
        if ((r5 instanceof Bundle) == false) goto L11;
        String r7 = zze((Bundle) r5);
    L12:
        if (r7 == null) goto L17;
        if (r3.length() == 1) goto L16;
        r3.append(", ");
    L16:
        r3.append(r7);
    L17:
        r4 = r4 + 1;
        goto L7
    L11:
        r7 = String.valueOf(r5);
        goto L12
    L18:
        r3.append("]");
        return r3.toString();
    }
}
