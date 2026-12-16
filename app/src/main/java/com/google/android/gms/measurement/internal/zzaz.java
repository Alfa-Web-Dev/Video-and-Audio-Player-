package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaz {
    public static final zzaz zza = null;
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap zzf;

    static {
        zza = new zzaz(null, 100, null, null);
    }

    zzaz(Boolean r3, int r4, Boolean r5, String r6) {
        EnumMap r7 = new EnumMap(zzjk.class);
        this.zzf = r7;
        r7.put(zzjk.zzc, zzjl.zzh(r3));
        this.zzb = r4;
        this.zzc = zzl();
        this.zzd = r5;
        this.zze = r6;
    }

    static zzaz zza(zzji r3, int r4) {
        EnumMap r5 = new EnumMap(zzjk.class);
        r5.put(zzjk.zzc, r3);
        return new zzaz(r5, -10, null, null);
    }

    public static zzaz zzg(String r9) {
        if (r9 == null) goto L12;
        if (r9.length() <= 0) goto L12;
        String[] r10 = r9.split(":");
        int r3 = Integer.parseInt(r10[0]);
        EnumMap r4 = new EnumMap(zzjk.class);
        zzjk[] r5 = zzjj.zzb.zza();
        int r6 = r5.length;
        int r7 = 1;
        int r8 = 0;
    L7:
        if (r8 >= r6) goto L10;
        r4.put(r5[r8], zzjl.zzj(r10[r7].charAt(0)));
        r8 = r8 + 1;
        r7 = r7 + 1;
        goto L7
    L10:
        return new zzaz(r4, r3, null, null);
    L12:
        return zza;
    }

    public static zzaz zzh(Bundle r7, int r8) {
        Boolean r3 = null;
        if (r7 == null) goto L5;
        EnumMap r4 = new EnumMap(zzjk.class);
        zzjk[] r5 = zzjj.zzb.zza();
        int r6 = r5.length;
        int r9 = 0;
    L7:
        if (r9 >= r6) goto L10;
        zzjk r10 = r5[r9];
        r4.put(r10, zzjl.zzg(r7.getString(r10.zze)));
        r9 = r9 + 1;
        goto L7
    L10:
        if (r7.containsKey("is_dma_region") == false) goto L13;
        r3 = Boolean.valueOf(r7.getString("is_dma_region"));
    L13:
        return new zzaz(r4, r8, r3, r7.getString("cps_display_str"));
    L5:
        return new zzaz(null, r8, null, null);
    }

    public static Boolean zzi(Bundle r3) {
        if (r3 == null) goto L17;
        zzji r4 = zzjl.zzg(r3.getString("ad_personalization"));
        if (r4 == null) goto L15;
        int r5 = r4.ordinal();
        if (r5 == 2) goto L14;
        if (r5 == 3) goto L12;
        return null;
    L12:
        return Boolean.TRUE;
    L14:
        return Boolean.FALSE;
    L15:
        return null;
    L17:
        return null;
    }

    private final String zzl() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.zzb);
        zzjk[] r4 = zzjj.zzb.zza();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        zzjk r7 = r4[r6];
        r3.append(":");
        r3.append(zzjl.zzm((zzji) this.zzf.get(r7)));
        r6 = r6 + 1;
        goto L3
    L6:
        return r3.toString();
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof zzaz) == false) goto L14;
        zzaz r4 = (zzaz) r3;
        if (this.zzc.equalsIgnoreCase(r4.zzc) == true) goto L8;
        return false;
    L8:
        if (Objects.equals(this.zzd, r4.zzd) == true) goto L10;
        return false;
    L10:
        return Objects.equals(this.zze, r4.zze);
    L14:
        return false;
    }

    public final int hashCode() {
        Boolean r3 = this.zzd;
        if (r3 != null) goto L6;
        int r4 = 3;
    L9:
        String r5 = this.zze;
        if (r5 != null) goto L12;
        int r6 = 17;
    L13:
        int r7 = this.zzc.hashCode();
        return (r7 + (r4 * 29)) + (r6 * Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
    L12:
        r6 = r5.hashCode();
        goto L13
    L6:
        if (true == r3.booleanValue()) goto L8;
        r4 = 13;
        goto L9
    L8:
        r4 = 7;
        goto L9
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder("source=");
        r3.append(zzjl.zzd(this.zzb));
        zzjk[] r4 = zzjj.zzb.zza();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L21;
        zzjk r7 = r4[r6];
        r3.append(",");
        r3.append(r7.zze);
        r3.append("=");
        zzji r8 = (zzji) this.zzf.get(r7);
        if (r8 != null) goto L7;
        r3.append("uninitialized");
    L20:
        r6 = r6 + 1;
        goto L3
    L7:
        int r9 = r8.ordinal();
        if (r9 != 0) goto L10;
        r3.append("uninitialized");
        goto L20
    L10:
        if (r9 != 1) goto L12;
        r3.append("eu_consent_policy");
        goto L20
    L12:
        if (r9 != 2) goto L14;
        r3.append("denied");
        goto L20
    L14:
        if (r9 != 3) goto L20;
        r3.append("granted");
        goto L20
    L21:
        Boolean r10 = this.zzd;
        if (r10 == null) goto L24;
        r3.append(",isDmaRegion=");
        r3.append(r10);
    L24:
        String r11 = this.zze;
        if (r11 == null) goto L28;
        r3.append(",cpsDisplayStr=");
        r3.append(r11);
    L28:
        return r3.toString();
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzji zzc() {
        zzji r3 = (zzji) this.zzf.get(zzjk.zzc);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return zzji.zza;
    }

    public final boolean zzd() {
        Iterator r3 = this.zzf.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (((zzji) r3.next()) == zzji.zza) goto L4;
        return true;
    L9:
        return false;
    }

    public final String zze() {
        return this.zzc;
    }

    public final Bundle zzf() {
        Bundle r3 = new Bundle();
        Iterator r4 = this.zzf.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = zzjl.zzi((zzji) r5.getValue());
        if (r6 == null) goto L4;
        r3.putString(((zzjk) r5.getKey()).zze, r6);
        goto L4
    L8:
        Boolean r7 = this.zzd;
        if (r7 == null) goto L11;
        r3.putString("is_dma_region", r7.toString());
    L11:
        String r8 = this.zze;
        if (r8 == null) goto L14;
        r3.putString("cps_display_str", r8);
    L14:
        return r3;
    }

    public final Boolean zzj() {
        return this.zzd;
    }

    public final String zzk() {
        return this.zze;
    }

    private zzaz(EnumMap r3, int r4, Boolean r5, String r6) {
        EnumMap r7 = new EnumMap(zzjk.class);
        this.zzf = r7;
        r7.putAll(r3);
        this.zzb = r4;
        this.zzc = zzl();
        this.zzd = r5;
        this.zze = r6;
    }
}
