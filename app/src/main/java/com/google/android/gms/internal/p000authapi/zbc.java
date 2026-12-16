package com.google.android.gms.internal.p000authapi;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zbc {
    private static final ClassLoader zba = null;

    static {
        zba = zbc.class.getClassLoader();
    }

    private zbc() {
    }

    public static Parcelable zba(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void zbb(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r4);
    }

    public static void zbc(Parcel r3, Parcelable r4) {
        if (r4 != null) goto L6;
        r3.writeInt(0);
        return;
    L6:
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    public static void zbd(Parcel r3, IInterface r4) {
        r3.writeStrongBinder(r4.asBinder());
    }
}
