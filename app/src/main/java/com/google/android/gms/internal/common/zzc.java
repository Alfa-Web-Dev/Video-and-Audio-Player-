package com.google.android.gms.internal.common;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    public static final /* synthetic */ int zza = 0;
    private static final ClassLoader zzb = null;

    static {
        zzb = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static boolean zza(Parcel r3) {
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static Parcelable zzb(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void zzc(Parcel r3, Parcelable r4) {
        if (r4 != null) goto L6;
        r3.writeInt(0);
        return;
    L6:
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    public static void zzd(Parcel r3, Parcelable r4) {
        if (r4 != null) goto L5;
        r3.writeInt(0);
        return;
    L5:
        r3.writeInt(1);
        r4.writeToParcel(r3, 1);
    }

    public static void zze(Parcel r3, IInterface r4) {
        if (r4 != null) goto L5;
        r3.writeStrongBinder(null);
        return;
    L5:
        r3.writeStrongBinder(r4.asBinder());
    }

    public static void zzf(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L5;
        return;
    L5:
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + 45);
        r5.append("Parcel data not fully consumed, unread size: ");
        r5.append(r4);
        throw new BadParcelableException(r5.toString());
    }
}
