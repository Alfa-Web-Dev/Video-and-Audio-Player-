package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzqf {
    private static final zzqf zzd = null;
    final zzsi zza;
    boolean zzb;
    boolean zzc;

    static {
        zzd = new zzqf(true);
    }

    private zzqf() {
        this.zza = new zzsd();
    }

    static int zza(zzsz r3, int r4, Object r5) {
        int r6 = zzpv.zzC(r4 << 3);
        if (r3 != zzsz.zzj) goto L6;
        r6 = r6 + r6;
    L6:
        return r6 + zzb(r3, r5);
    }

    static int zzb(zzsz r3, Object r4) {
        zzsz r5 = zzsz.zza;
        zzta r6 = zzta.zza;
        switch(r3.ordinal()) {
            case 0: goto L54;
            case 1: goto L52;
            case 2: goto L51;
            case 3: goto L49;
            case 4: goto L47;
            case 5: goto L44;
            case 6: goto L42;
            case 7: goto L40;
            case 8: goto L36;
            case 9: goto L34;
            case 10: goto L29;
            case 11: goto L23;
            case 12: goto L21;
            case 13: goto L15;
            case 14: goto L12;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L5;
        };
    L6:
        long r7 = ((Long) r4).longValue();
        return zzpv.zzD((r7 >> 63) ^ (r7 + r7));
    L8:
        int r8 = ((Integer) r4).intValue();
        return zzpv.zzC((r8 >> 31) ^ (r8 + r8));
    L10:
        ((Long) r4).getClass();
        int r9 = zzpv.zzf;
        return 8;
    L12:
        ((Integer) r4).getClass();
        int r10 = zzpv.zzf;
        return 4;
    L40:
        ((Boolean) r4).getClass();
        int r11 = zzpv.zzf;
        return 1;
    L42:
        ((Integer) r4).getClass();
        int r12 = zzpv.zzf;
        return 4;
    L44:
        ((Long) r4).getClass();
        int r13 = zzpv.zzf;
        return 8;
    L52:
        ((Float) r4).getClass();
        int r14 = zzpv.zzf;
        return 4;
    L54:
        ((Double) r4).getClass();
        int r15 = zzpv.zzf;
        return 8;
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L15:
        if ((r4 instanceof zzqo) == false) goto L19;
        return zzpv.zzD(((zzqo) r4).zza());
    L19:
        return zzpv.zzD(((Integer) r4).intValue());
    L21:
        return zzpv.zzC(((Integer) r4).intValue());
    L23:
        if ((r4 instanceof zzpm) == false) goto L27;
        int r16 = zzpv.zzf;
        int r17 = ((zzpm) r4).zzd();
        int r18 = zzpv.zzC(r17);
    L26:
        return r18 + r17;
    L27:
        int r19 = zzpv.zzf;
        r17 = ((byte[]) r4).length;
        r18 = zzpv.zzC(r17);
        goto L26
    L29:
        if ((r4 instanceof zzqz) == false) goto L32;
        r17 = ((zzqz) r4).zza();
        r18 = zzpv.zzC(r17);
        goto L26
    L32:
        return zzpv.zzA((zzrq) r4);
    L34:
        return ((zzrq) r4).zzn();
    L36:
        if ((r4 instanceof zzpm) == false) goto L39;
        int r20 = zzpv.zzf;
        r17 = ((zzpm) r4).zzd();
        r18 = zzpv.zzC(r17);
        goto L26
    L39:
        return zzpv.zzB((String) r4);
    L47:
        return zzpv.zzD(((Integer) r4).intValue());
    L49:
        return zzpv.zzD(((Long) r4).longValue());
    L51:
        return zzpv.zzD(((Long) r4).longValue());
    }

    public static int zzc(zzqe r5, Object r6) {
        zzsz r3 = r5.zzb();
        int r4 = r5.zza();
        if (r5.zze() == false) goto L19;
        List r7 = (List) r6;
        int r8 = r7.size();
        int r9 = 0;
        if (r5.zzd() == true) goto L7;
        int r10 = 0;
    L15:
        if (r9 >= r8) goto L17;
        r10 = r10 + zza(r3, r4, r7.get(r9));
        r9 = r9 + 1;
        goto L15
    L17:
        return r10;
    L7:
        if (r7.isEmpty() == true) goto L13;
        int r11 = 0;
    L9:
        if (r9 >= r8) goto L12;
        r11 = r11 + zzb(r3, r7.get(r9));
        r9 = r9 + 1;
        goto L9
    L12:
        return (zzpv.zzC(r4 << 3) + r11) + zzpv.zzC(r11);
    L13:
        return 0;
    L19:
        return zza(r3, r4, r6);
    }

    public static zzqf zze() {
        return zzd;
    }

    static void zzi(zzpv r3, zzsz r4, int r5, Object r6) throws IOException {
        if (r4 == zzsz.zzj) goto L55;
        r3.zzu(r5, r4.zza());
        zzta r7 = zzta.zza;
        switch(r4.ordinal()) {
            case 0: goto L53;
            case 1: goto L51;
            case 2: goto L49;
            case 3: goto L47;
            case 4: goto L45;
            case 5: goto L43;
            case 6: goto L41;
            case 7: goto L39;
            case 8: goto L34;
            case 9: goto L31;
            case 10: goto L29;
            case 11: goto L24;
            case 12: goto L21;
            case 13: goto L16;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L6;
        };
    L6:
        return;
    L7:
        long r8 = ((Long) r6).longValue();
        long r9 = r8 + r8;
        r3.zzy((r8 >> 63) ^ r9);
        return;
    L9:
        int r10 = ((Integer) r6).intValue();
        int r11 = r10 + r10;
        r3.zzw((r10 >> 31) ^ r11);
        return;
    L11:
        r3.zzm(((Long) r6).longValue());
        return;
    L13:
        r3.zzk(((Integer) r6).intValue());
        return;
    L21:
        r3.zzw(((Integer) r6).intValue());
        return;
    L29:
        r3.zzp((zzrq) r6);
        return;
    L31:
        ((zzrq) r6).zzB(r3);
        return;
    L39:
        r3.zzJ(((Boolean) r6).booleanValue() ? 1 : 0);
        return;
    L41:
        r3.zzk(((Integer) r6).intValue());
        return;
    L43:
        r3.zzm(((Long) r6).longValue());
        return;
    L45:
        r3.zzo(((Integer) r6).intValue());
        return;
    L47:
        r3.zzy(((Long) r6).longValue());
        return;
    L49:
        r3.zzy(((Long) r6).longValue());
        return;
    L51:
        r3.zzk(Float.floatToRawIntBits(((Float) r6).floatValue()));
        return;
    L53:
        r3.zzm(Double.doubleToRawLongBits(((Double) r6).doubleValue()));
        return;
    L16:
        if ((r6 instanceof zzqo) == false) goto L19;
        r3.zzo(((zzqo) r6).zza());
        return;
    L19:
        r3.zzo(((Integer) r6).intValue());
        return;
    L24:
        if ((r6 instanceof zzpm) == false) goto L27;
        r3.zzi((zzpm) r6);
        return;
    L27:
        byte[] r12 = (byte[]) r6;
        r3.zzL(r12, 0, r12.length);
        return;
    L34:
        if ((r6 instanceof zzpm) == false) goto L37;
        r3.zzi((zzpm) r6);
        return;
    L37:
        r3.zzt((String) r6);
        return;
    L55:
        r3.zzu(r5, 3);
        ((zzrq) r6).zzB(r3);
        r3.zzu(r5, 4);
    }

    private static boolean zzk(Map.Entry r4) {
        zzqe r3 = (zzqe) r4.getKey();
        if (r3.zzc() == zzta.zzi) goto L5;
        return true;
    L5:
        if (r3.zze() == false) goto L13;
        List r5 = (List) r4.getValue();
        int r6 = r5.size();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L18;
        if (zzl(r5.get(r7)) == false) goto L10;
        r7 = r7 + 1;
        goto L7
    L10:
        return false;
    L18:
        return true;
    L13:
        return zzl(r4.getValue());
    }

    private static boolean zzl(Object r3) {
        if ((r3 instanceof zzrr) == false) goto L7;
        return ((zzrr) r3).zzo();
    L7:
        if ((r3 instanceof zzqz) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzm(Map.Entry r5) {
        zzqe r3 = (zzqe) r5.getKey();
        Object r4 = r5.getValue();
        if (r3.zzc() != zzta.zzi) goto L15;
        if (r3.zze() == true) goto L15;
        if (r3.zzd() == true) goto L15;
        if ((r4 instanceof zzqz) == false) goto L13;
        int r6 = ((zzqe) r5.getKey()).zza();
        int r7 = zzpv.zzC(8);
        int r8 = r7 + r7;
        int r9 = zzpv.zzC(16) + zzpv.zzC(r6);
        int r10 = zzpv.zzC(24);
        int r11 = ((zzqz) r4).zza();
        int r12 = r10 + (zzpv.zzC(r11) + r11);
    L12:
        return (r8 + r9) + r12;
    L13:
        int r13 = ((zzqe) r5.getKey()).zza();
        int r14 = zzpv.zzC(8);
        r8 = r14 + r14;
        r9 = zzpv.zzC(16) + zzpv.zzC(r13);
        r12 = zzpv.zzC(24) + zzpv.zzA((zzrq) r4);
    L15:
        return zzc(r3, r4);
    }

    private static final void zzn(zzqe r3, Object r4) {
        zzsz r5 = r3.zzb();
        byte[] r6 = zzqs.zzb;
        r4.getClass();
        zzsz r7 = zzsz.zza;
        zzta r8 = zzta.zza;
        switch(r5.zzb().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L29;
        };
    L20:
        boolean r9 = r4 instanceof String;
    L26:
        if (r9 == false) goto L29;
        return;
    L21:
        r9 = r4 instanceof Boolean;
        goto L26
    L22:
        r9 = r4 instanceof Double;
        goto L26
    L23:
        r9 = r4 instanceof Float;
        goto L26
    L24:
        r9 = r4 instanceof Long;
        goto L26
    L25:
        r9 = r4 instanceof Integer;
        goto L26
    L6:
        if ((r4 instanceof zzrq) == false) goto L8;
        return;
    L8:
        if ((r4 instanceof zzqz) == false) goto L29;
        return;
    L11:
        if ((r4 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r4 instanceof zzqo) == false) goto L29;
        return;
    L16:
        if ((r4 instanceof zzpm) == false) goto L18;
        return;
    L18:
        if ((r4 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.zza()), r3.zzb().zzb(), r4.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzqf r3 = new zzqf();
        zzsi r4 = this.zza;
        int r5 = r4.zzc();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        Map.Entry r7 = r4.zzg(r6);
        r3.zzh((zzqe) ((zzse) r7).zza(), r7.getValue());
        r6 = r6 + 1;
        goto L3
    L5:
        Iterator r8 = r4.zzd().iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        Map.Entry r9 = (Map.Entry) r8.next();
        r3.zzh((zzqe) r9.getKey(), r9.getValue());
        goto L7
    L9:
        r3.zzc = this.zzc;
        return r3;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzqf) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzqf) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzsi r3 = this.zza;
        int r4 = r3.zzc();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r6 = r6 + zzm(r3.zzg(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r7 = r3.zzd().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        r6 = r6 + zzm((Map.Entry) r7.next());
        goto L7
    L9:
        return r6;
    }

    public final Iterator zzf() {
        zzsi r3 = this.zza;
        if (r3.isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.zzc == false) goto L11;
        return new zzqx(r3.entrySet().iterator());
    L11:
        return r3.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzb == false) goto L5;
        return;
    L5:
        zzsi r3 = this.zza;
        int r4 = r3.zzc();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L11;
        Object r6 = r3.zzg(r5).getValue();
        if ((r6 instanceof zzqm) == false) goto L10;
        ((zzqm) r6).zzx();
    L10:
        r5 = r5 + 1;
        goto L6
    L11:
        Iterator r7 = r3.zzd().iterator();
    L13:
        if (r7.hasNext() == false) goto L17;
        Object r8 = ((Map.Entry) r7.next()).getValue();
        if ((r8 instanceof zzqm) == false) goto L13;
        ((zzqm) r8).zzx();
        goto L13
    L17:
        r3.zza();
        this.zzb = true;
    }

    public final void zzh(zzqe r5, Object r6) {
        if (r5.zze() == true) goto L5;
        zzn(r5, r6);
    L14:
        if ((r6 instanceof zzqz) == false) goto L16;
        this.zzc = true;
    L16:
        this.zza.zzf(r5, r6);
        return;
    L5:
        if ((r6 instanceof List) == false) goto L11;
        List r7 = (List) r6;
        int r3 = r7.size();
        ArrayList r4 = new ArrayList(r3);
        int r8 = 0;
    L7:
        if (r8 >= r3) goto L9;
        Object r9 = r7.get(r8);
        zzn(r5, r9);
        r4.add(r9);
        r8 = r8 + 1;
        goto L7
    L9:
        r6 = r4;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public final boolean zzj() {
        zzsi r3 = this.zza;
        int r4 = r3.zzc();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        if (zzk(r3.zzg(r5)) == false) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        Iterator r6 = r3.zzd().iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        if (zzk((Map.Entry) r6.next()) == true) goto L10;
        return false;
    L14:
        return true;
    }

    private zzqf(boolean r3) {
        this.zza = new zzsd();
        zzg();
        zzg();
    }
}
