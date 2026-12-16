package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa {
    private static final ImmutableSet zza = null;
    private String zzb;
    private final long zzc;
    private final Map zzd;

    static {
        zza = ImmutableSet.I("_syn", "_err", "_el");
    }

    public zzaa(String r3, long r4, Map r5) {
        this.zzb = r3;
        this.zzc = r4;
        HashMap r6 = new HashMap();
        this.zzd = r6;
        if (r5 == null) goto L6;
        r6.putAll(r5);
        return;
    }

    public static Object zzh(String r3, Object r4, Object r5) {
        if (zza.contains(r3) == false) goto L10;
        if ((r5 instanceof Double) == false) goto L10;
        return Long.valueOf(Math.round(((Double) r5).doubleValue()));
    L10:
        if (r3.startsWith("_") == false) goto L17;
        if ((r4 instanceof String) == false) goto L14;
        return r5;
    L14:
        if (r4 == null) goto L26;
        return r4;
    L26:
        return r5;
    L17:
        if ((r4 instanceof Double) == true) goto L26;
        if ((r4 instanceof Long) == false) goto L23;
        return Long.valueOf(Math.round(((Double) r5).doubleValue()));
    L23:
        if ((r4 instanceof String) == false) goto L26;
        return r5.toString();
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzg();
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof zzaa) == true) goto L8;
        return false;
    L8:
        zzaa r8 = (zzaa) r7;
        if (this.zzc == r8.zzc) goto L12;
        return false;
    L12:
        if (this.zzb.equals(r8.zzb) == true) goto L15;
        return false;
    L15:
        return this.zzd.equals(r8.zzd);
    }

    public final int hashCode() {
        int r3 = this.zzb.hashCode() * 31;
        long r4 = this.zzc;
        return ((r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        String r3 = this.zzb;
        String r4 = this.zzd.toString();
        int r5 = String.valueOf(r3).length();
        long r6 = this.zzc;
        int r7 = String.valueOf(r6).length();
        int r8 = ((r5 + 25) + r7) + 9;
        StringBuilder r9 = new StringBuilder((r8 + r4.length()) + 1);
        r9.append("Event{name='");
        r9.append(r3);
        r9.append("', timestamp=");
        r9.append(r6);
        r9.append(", params=");
        r9.append(r4);
        r9.append("}");
        return r9.toString();
    }

    public final long zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final void zzc(String r3) {
        this.zzb = r3;
    }

    public final void zzd(String r3, Object r4) {
        if (r4 != null) goto L5;
        this.zzd.remove(r3);
        return;
    L5:
        Map r5 = this.zzd;
        r5.put(r3, zzh(r3, r5.get(r3), r4));
    }

    public final Object zze(String r3) {
        Map r4 = this.zzd;
        if (r4.containsKey(r3) == true) goto L5;
        return null;
    L5:
        return r4.get(r3);
    }

    public final Map zzf() {
        return this.zzd;
    }

    public final zzaa zzg() {
        String r3 = this.zzb;
        HashMap r4 = new HashMap(this.zzd);
        return new zzaa(r3, this.zzc, r4);
    }
}
