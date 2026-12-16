package com.google.android.gms.internal.base;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class zac {
    private static final ClassLoader zaa = null;

    static {
        zaa = zac.class.getClassLoader();
    }

    private zac() {
    }

    public static Parcelable zaa(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void zab(Parcel r3, Parcelable r4) {
        if (r4 != null) goto L6;
        r3.writeInt(0);
        return;
    L6:
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    public static void zac(Parcel r3, IInterface r4) {
        if (r4 != null) goto L5;
        r3.writeStrongBinder(null);
        return;
    L5:
        r3.writeStrongBinder(r4.asBinder());
    }

    public static void zad(Parcel r3) {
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
