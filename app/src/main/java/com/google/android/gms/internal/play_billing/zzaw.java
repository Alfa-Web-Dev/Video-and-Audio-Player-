package com.google.android.gms.internal.play_billing;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaw {
    public static final /* synthetic */ int zza = 0;

    static {
        zzaw.class.getClassLoader();
    }

    private zzaw() {
    }

    public static Parcelable zza(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void zzb(Parcel r3, Parcelable r4) {
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    public static void zzc(Parcel r3, IInterface r4) {
        r3.writeStrongBinder(r4.asBinder());
    }
}
