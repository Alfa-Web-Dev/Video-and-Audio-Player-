package com.google.android.gms.internal.p001authapiphone;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    private static final ClassLoader zza = null;

    static {
        zza = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static Parcelable zza(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void zzb(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r4);
    }

    public static void zzc(Parcel r3, IInterface r4) {
        r3.writeStrongBinder(r4.asBinder());
    }
}
