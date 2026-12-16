package com.google.android.gms.internal.measurement;

import androidx.media3.muxer.MuxerUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh {
    public static void zza(String r3, int r4, List r5) {
        if (r5.size() != r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static void zzb(String r3, int r4, List r5) {
        if (r5.size() < r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static void zzc(String r3, int r4, List r5) {
        if (r5.size() > r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static boolean zzd(zzao r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Double r6 = r5.zzd();
        if (r6.isNaN() == false) goto L8;
    L13:
        return false;
    L8:
        if (r6.doubleValue() < 0.0d) goto L13;
        if (r6.equals(Double.valueOf(Math.floor(r6.doubleValue()))) == false) goto L13;
        return true;
    }

    public static zzbk zze(String r3) {
        zzbk r4 = null;
        if (r3 != null) goto L5;
    L7:
        if (r4 == null) goto L10;
        return r4;
    L10:
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", new Object[]{r3}));
    L5:
        if (r3.isEmpty() == true) goto L7;
        r4 = zzbk.zza(Integer.parseInt(r3));
        goto L7
    }

    public static boolean zzf(zzao r4, zzao r5) {
        if (r4.getClass().equals(r5.getClass()) == true) goto L6;
        return false;
    L6:
        if ((r4 instanceof zzat) == false) goto L8;
    L31:
        return true;
    L8:
        if ((r4 instanceof zzam) == true) goto L31;
        if ((r4 instanceof zzah) == false) goto L21;
        if (Double.isNaN(r4.zzd().doubleValue()) == false) goto L15;
    L19:
        return false;
    L15:
        if (Double.isNaN(r5.zzd().doubleValue()) == true) goto L19;
        return r4.zzd().equals(r5.zzd());
    L21:
        if ((r4 instanceof zzas) == false) goto L25;
        return r4.zzc().equals(r5.zzc());
    L25:
        if ((r4 instanceof zzaf) == true) goto L27;
        if (r4 != r5) goto L30;
        return true;
    L30:
        return false;
    L27:
        return r4.zze().equals(r5.zze());
    }

    public static int zzg(double r3) {
        if (Double.isNaN(r3) == false) goto L5;
        return 0;
    L5:
        if (Double.isInfinite(r3) == false) goto L7;
        return 0;
    L7:
        if (r3 == 0.0d) goto L17;
        if (r3 <= 0.0d) goto L11;
        int r4 = 1;
    L13:
        return (int) ((r4 * Math.floor(Math.abs(r3))) % 4.294967296E9d);
    L11:
        r4 = -1;
        goto L13
    L17:
        return 0;
    }

    public static long zzh(double r3) {
        return ((long) zzg(r3)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    public static double zzi(double r3) {
        if (Double.isNaN(r3) == false) goto L6;
        return 0.0d;
    L6:
        if (Double.isInfinite(r3) == false) goto L8;
    L16:
        return r3;
    L8:
        if (r3 == 0.0d) goto L16;
        if (r3 == 0.0d) goto L16;
        if (r3 <= 0.0d) goto L13;
        int r4 = 1;
    L15:
        return r4 * Math.floor(Math.abs(r3));
    L13:
        r4 = -1;
        goto L15
    }

    public static Object zzj(zzao r3) {
        if (zzao.zzg.equals(r3) == false) goto L7;
        return null;
    L7:
        if (zzao.zzf.equals(r3) == false) goto L11;
        return "";
    L11:
        if ((r3 instanceof zzal) == false) goto L15;
        return zzk((zzal) r3);
    L15:
        if ((r3 instanceof zzae) == false) goto L24;
        ArrayList r4 = new ArrayList();
        Iterator r5 = ((zzae) r3).iterator();
    L18:
        if (r5.hasNext() == false) goto L22;
        Object r6 = zzj((zzao) r5.next());
        if (r6 == null) goto L18;
        r4.add(r6);
        goto L18
    L22:
        return r4;
    L24:
        if (r3.zzd().isNaN() == true) goto L28;
        return r3.zzd();
    L28:
        return r3.zzc();
    }

    public static Map zzk(zzal r4) {
        HashMap r3 = new HashMap();
        Iterator r5 = r4.zzb().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r6 = (String) r5.next();
        Object r7 = zzj(r4.zzk(r6));
        if (r7 == null) goto L4;
        r3.put(r6, r7);
        goto L4
    L8:
        return r3;
    }

    public static int zzl(zzg r5) {
        int r3 = zzg(r5.zzh("runtime.counter").zzd().doubleValue() + 1.0d);
        if (r3 > 1000000) goto L7;
        r5.zze("runtime.counter", new zzah(Double.valueOf(r3)));
        return r3;
    L7:
        throw new IllegalStateException("Instructions allowed exceeded");
    }
}
