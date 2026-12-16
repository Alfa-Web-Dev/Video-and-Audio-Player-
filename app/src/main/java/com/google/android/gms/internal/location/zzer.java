package com.google.android.gms.internal.location;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzer {
    public static void zza(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void zzb(boolean r3, @CheckForNull Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException((String) r4);
    }

    public static int zzc(int r3, int r4, String r5) {
        if (r3 < 0) goto L7;
        if (r3 >= r4) goto L7;
        return r3;
    L7:
        if (r3 < 0) goto L12;
        if (r4 >= 0) goto L11;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4).length() + 15);
        r6.append("negative size: ");
        r6.append(r4);
        throw new IllegalArgumentException(r6.toString());
    L11:
        String r7 = zzes.zza("%s (%s) must be less than size (%s)", new Object[]{TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(r3), Integer.valueOf(r4)});
    L14:
        throw new IndexOutOfBoundsException(r7);
    L12:
        r7 = zzes.zza("%s (%s) must not be negative", new Object[]{TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(r3)});
        goto L14
    }

    public static int zzd(int r3, int r4, String r5) {
        if (r3 < 0) goto L6;
        if (r3 > r4) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException(zzf(r3, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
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
        String r6 = zzes.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r4), Integer.valueOf(r3)});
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
        if (r4 >= 0) goto L7;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4).length() + 15);
        r6.append("negative size: ");
        r6.append(r4);
        throw new IllegalArgumentException(r6.toString());
    L7:
        return zzes.zza("%s (%s) must not be greater than size (%s)", new Object[]{r5, Integer.valueOf(r3), Integer.valueOf(r4)});
    L4:
        return zzes.zza("%s (%s) must not be negative", new Object[]{r5, Integer.valueOf(r3)});
    }
}
