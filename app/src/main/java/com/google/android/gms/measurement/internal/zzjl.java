package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjl {
    public static final zzjl zza = null;
    private final EnumMap zzb;
    private final int zzc;

    static {
        zza = new zzjl(null, null, 100);
    }

    public zzjl(Boolean r3, Boolean r4, int r5) {
        EnumMap r6 = new EnumMap(zzjk.class);
        this.zzb = r6;
        r6.put(zzjk.zza, zzh(null));
        r6.put(zzjk.zzb, zzh(null));
        this.zzc = r5;
    }

    public static zzjl zza(zzji r3, zzji r4, int r5) {
        EnumMap r6 = new EnumMap(zzjk.class);
        r6.put(zzjk.zza, r3);
        r6.put(zzjk.zzb, r4);
        return new zzjl(r6, -10);
    }

    static String zzd(int r3) {
        if (r3 != (-30)) goto L5;
        return "TCF";
    L5:
        if (r3 != (-20)) goto L7;
        return "API";
    L7:
        if (r3 == (-10)) goto L25;
        if (r3 != 0) goto L10;
        return "1P_API";
    L10:
        if (r3 != 30) goto L12;
        return "1P_INIT";
    L12:
        if (r3 != 90) goto L14;
        return "REMOTE_CONFIG";
    L14:
        if (r3 == 100) goto L17;
        return "OTHER";
    L17:
        return "UNKNOWN";
    L25:
        return "MANIFEST";
    }

    public static zzjl zze(Bundle r6, int r7) {
        if (r6 == null) goto L4;
        EnumMap r3 = new EnumMap(zzjk.class);
        zzjk[] r4 = zzjj.zza.zzb();
        int r5 = r4.length;
        int r8 = 0;
    L6:
        if (r8 >= r5) goto L9;
        zzjk r9 = r4[r8];
        r3.put(r9, zzg(r6.getString(r9.zze)));
        r8 = r8 + 1;
        goto L6
    L9:
        return new zzjl(r3, r7);
    L4:
        return new zzjl(null, null, r7);
    }

    public static zzjl zzf(String r7, int r8) {
        EnumMap r3 = new EnumMap(zzjk.class);
        zzjk[] r4 = zzjj.zza.zza();
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L14;
        if (r7 != null) goto L7;
        String r6 = "";
    L8:
        zzjk r9 = r4[r5];
        int r10 = r5 + 2;
        if (r10 >= r6.length()) goto L11;
        r3.put(r9, zzj(r6.charAt(r10)));
    L12:
        r5 = r5 + 1;
        goto L4
    L11:
        r3.put(r9, zzji.zza);
        goto L12
    L7:
        r6 = r7;
        goto L8
    L14:
        return new zzjl(r3, r8);
    }

    static zzji zzg(String r3) {
        if (r3 != null) goto L6;
        return zzji.zza;
    L6:
        if (r3.equals("granted") == false) goto L10;
        return zzji.zzd;
    L10:
        if (r3.equals("denied") == false) goto L14;
        return zzji.zzc;
    L14:
        return zzji.zza;
    }

    static zzji zzh(Boolean r3) {
        if (r3 != null) goto L6;
        return zzji.zza;
    L6:
        if (r3.booleanValue() == false) goto L10;
        return zzji.zzd;
    L10:
        return zzji.zzc;
    }

    static String zzi(zzji r3) {
        int r4 = r3.ordinal();
        if (r4 != 2) goto L5;
        return "denied";
    L5:
        if (r4 == 3) goto L8;
        return null;
    L8:
        return "granted";
    }

    static zzji zzj(char r3) {
        if (r3 == '+') goto L15;
        if (r3 == '0') goto L13;
        if (r3 == '1') goto L11;
        return zzji.zza;
    L11:
        return zzji.zzd;
    L13:
        return zzji.zzc;
    L15:
        return zzji.zzb;
    }

    static char zzm(zzji r3) {
        if (r3 == null) goto L16;
        int r4 = r3.ordinal();
        if (r4 != 1) goto L6;
        return '+';
    L6:
        if (r4 != 2) goto L8;
        return '0';
    L8:
        if (r4 != 3) goto L18;
        return '1';
    L18:
        return '-';
    L16:
        return '-';
    }

    public static boolean zzu(int r3, int r4) {
        int r5 = -30;
        if (r3 != (-20)) goto L6;
        if (r4 == (-30)) goto L15;
        r3 = -20;
        goto L6
    L15:
        return true;
    L6:
        if (r3 != (-30)) goto L9;
        if (r4 == (-20)) goto L17;
    L10:
        if (r5 == r4) goto L19;
        if (r3 < r4) goto L18;
        return false;
    L18:
        return true;
    L19:
        return true;
    L17:
        return true;
    L9:
        r5 = r3;
        goto L10
    }

    public final boolean equals(Object r8) {
        if ((r8 instanceof zzjl) == true) goto L5;
        return false;
    L5:
        zzjl r9 = (zzjl) r8;
        zzjk[] r3 = zzjj.zza.zzb();
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L12;
        zzjk r6 = r3[r5];
        if (this.zzb.get(r6) != r9.zzb.get(r6)) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        return false;
    L12:
        if (this.zzc != r9.zzc) goto L15;
        return true;
    L15:
        return false;
    }

    public final int hashCode() {
        Iterator r3 = this.zzb.values().iterator();
        int r4 = this.zzc * 17;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = (r4 * 31) + ((zzji) r3.next()).hashCode();
        goto L4
    L6:
        return r4;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder("source=");
        r3.append(zzd(this.zzc));
        zzjk[] r4 = zzjj.zza.zzb();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        zzjk r7 = r4[r6];
        r3.append(",");
        r3.append(r7.zze);
        r3.append("=");
        zzji r8 = (zzji) this.zzb.get(r7);
        if (r8 != null) goto L7;
        r8 = zzji.zza;
    L7:
        r3.append(r8);
        r6 = r6 + 1;
        goto L3
    L9:
        return r3.toString();
    }

    public final int zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        Iterator r3 = this.zzb.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (((zzji) r3.next()) == zzji.zza) goto L4;
        return true;
    L9:
        return false;
    }

    public final String zzk() {
        StringBuilder r3 = new StringBuilder("G1");
        zzjk[] r4 = zzjj.zza.zza();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L19;
        zzjk r7 = r4[r6];
        zzji r8 = (zzji) this.zzb.get(r7);
        char r9 = '-';
        if (r8 == null) goto L17;
        int r10 = r8.ordinal();
        if (r10 == 0) goto L17;
        if (r10 != 1) goto L11;
    L16:
        r9 = '1';
        goto L17
    L11:
        if (r10 != 2) goto L13;
        r9 = '0';
        goto L17
    L13:
        if (r10 == 3) goto L16;
    L17:
        r3.append(r9);
        r6 = r6 + 1;
        goto L3
    L19:
        return r3.toString();
    }

    public final String zzl() {
        StringBuilder r3 = new StringBuilder("G1");
        zzjk[] r4 = zzjj.zza.zza();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        zzjk r7 = r4[r6];
        r3.append(zzm((zzji) this.zzb.get(r7)));
        r6 = r6 + 1;
        goto L3
    L6:
        return r3.toString();
    }

    public final Bundle zzn() {
        Bundle r3 = new Bundle();
        Iterator r4 = this.zzb.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = zzi((zzji) r5.getValue());
        if (r6 == null) goto L4;
        r3.putString(((zzjk) r5.getKey()).zze, r6);
        goto L4
    L8:
        return r3;
    }

    public final boolean zzo(zzjk r3) {
        if (((zzji) this.zzb.get(r3)) != zzji.zzc) goto L6;
        return false;
    L6:
        return true;
    }

    public final zzji zzp() {
        zzji r3 = (zzji) this.zzb.get(zzjk.zza);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return zzji.zza;
    }

    public final zzji zzq() {
        zzji r3 = (zzji) this.zzb.get(zzjk.zzb);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return zzji.zza;
    }

    public final boolean zzr(zzjl r9) {
        EnumMap r3 = this.zzb;
        zzjk[] r4 = (zzjk[]) r3.keySet().toArray(new zzjk[0]);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L10;
        zzjk r7 = r4[r6];
        zzji r8 = (zzji) r3.get(r7);
        zzji r10 = (zzji) r9.zzb.get(r7);
        zzji r11 = zzji.zzc;
        if (r8 != r11) goto L9;
        if (r10 == r11) goto L9;
        return true;
    L9:
        r6 = r6 + 1;
        goto L3
    L10:
        return false;
    }

    public final zzjl zzs(zzjl r9) {
        EnumMap r3 = new EnumMap(zzjk.class);
        zzjk[] r4 = zzjj.zza.zzb();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L26;
        zzjk r7 = r4[r6];
        zzji r8 = (zzji) this.zzb.get(r7);
        zzji r10 = (zzji) r9.zzb.get(r7);
        if (r8 == null) goto L14;
        if (r10 == null) goto L22;
        zzji r11 = zzji.zza;
        if (r8 == r11) goto L14;
        if (r10 == r11) goto L22;
        zzji r12 = zzji.zzb;
        if (r8 == r12) goto L14;
        if (r10 == r12) goto L22;
        zzji r13 = zzji.zzc;
        if (r8 == r13) goto L21;
        if (r10 == r13) goto L21;
        r8 = zzji.zzd;
    L21:
        r8 = r13;
    L22:
        if (r8 == null) goto L24;
        r3.put(r7, r8);
    L24:
        r6 = r6 + 1;
    L14:
        r8 = r10;
        goto L22
    L26:
        return new zzjl(r3, 100);
    }

    public final zzjl zzt(zzjl r8) {
        EnumMap r3 = new EnumMap(zzjk.class);
        zzjk[] r4 = zzjj.zza.zzb();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L11;
        zzjk r7 = r4[r6];
        zzji r9 = (zzji) this.zzb.get(r7);
        if (r9 != zzji.zza) goto L7;
        r9 = (zzji) r8.zzb.get(r7);
    L7:
        if (r9 == null) goto L9;
        r3.put(r7, r9);
    L9:
        r6 = r6 + 1;
        goto L3
    L11:
        return new zzjl(r3, this.zzc);
    }

    private zzjl(EnumMap r3, int r4) {
        EnumMap r5 = new EnumMap(zzjk.class);
        this.zzb = r5;
        r5.putAll(r3);
        this.zzc = r4;
    }
}
