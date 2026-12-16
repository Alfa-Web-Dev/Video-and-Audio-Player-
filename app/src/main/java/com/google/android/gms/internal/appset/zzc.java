package com.google.android.gms.internal.appset;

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

    public static <T extends Parcelable> T zza(Parcel r3, Parcelable.Creator<T> r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return r4.createFromParcel(r3);
    }

    public static void zzb(Parcel r3, Parcelable r4) {
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void zzc(Parcel r3, IInterface r4) {
        r3.writeStrongBinder(r4);
    }
}
