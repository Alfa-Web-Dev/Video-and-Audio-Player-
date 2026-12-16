package com.google.android.gms.internal.flags;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    private static final ClassLoader zza = null;

    static {
        zza = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static void zza(Parcel r3, boolean r4) {
        r3.writeInt(r4 ? 1 : 0);
    }

    public static void zzb(Parcel r3, IInterface r4) {
        if (r4 != null) goto L5;
        r3.writeStrongBinder(null);
        return;
    L5:
        r3.writeStrongBinder(r4.asBinder());
    }

    public static boolean zzc(Parcel r3) {
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
