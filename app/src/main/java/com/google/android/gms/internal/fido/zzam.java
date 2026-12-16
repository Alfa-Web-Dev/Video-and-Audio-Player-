package com.google.android.gms.internal.fido;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam {
    public static int zza(int r3, int r4, String r5) {
        if (r3 < 0) goto L7;
        if (r3 >= r4) goto L7;
        return r3;
    L7:
        if (r3 < 0) goto L12;
        if (r4 < 0) goto L10;
        String r6 = zzan.zza("%s (%s) must be less than size (%s)", new Object[]{TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(r3), Integer.valueOf(r4)});
    L14:
        throw new IndexOutOfBoundsException(r6);
    L10:
        throw new IllegalArgumentException("negative size: " + r4);
    L12:
        r6 = zzan.zza("%s (%s) must not be negative", new Object[]{TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(r3)});
        goto L14
    }

    public static int zzb(int r3, int r4, String r5) {
        if (r3 < 0) goto L6;
        if (r3 > r4) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException(zzf(r3, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
    }

    public static void zzc(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void zzd(boolean r3, String r4, char r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(zzan.zza(r4, new Object[]{Character.valueOf(r5)}));
    }

    public static void zze(int r3, int r4, int r5) {
        if (r3 < 0) goto L8;
        if (r4 < r3) goto L8;
        if (r4 > r5) goto L8;
        return;
    L8:
        if (r3 < 0) goto L15;
        if (r3 > r5) goto L15;
        if (r4 < 0) goto L14;
        if (r4 > r5) goto L14;
        String r6 = zzan.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r4), Integer.valueOf(r3)});
    L17:
        throw new IndexOutOfBoundsException(r6);
    L14:
        r6 = zzf(r4, r5, "end index");
    L15:
        r6 = zzf(r3, r5, "start index");
        goto L17
    }

    private static String zzf(int r3, int r4, String r5) {
        if (r3 < 0) goto L4;
        if (r4 < 0) goto L9;
        return zzan.zza("%s (%s) must not be greater than size (%s)", new Object[]{r5, Integer.valueOf(r3), Integer.valueOf(r4)});
    L9:
        throw new IllegalArgumentException("negative size: " + r4);
    L4:
        return zzan.zza("%s (%s) must not be negative", new Object[]{r5, Integer.valueOf(r3)});
    }
}
