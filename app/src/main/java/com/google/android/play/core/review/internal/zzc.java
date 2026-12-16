package com.google.android.play.core.review.internal;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ClassLoader f34597a = null;

    static {
        f34597a = zzc.class.getClassLoader();
    }

    public static Parcelable a(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void b(Parcel r3) {
        int r4 = r3.dataAvail();
        if (r4 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r4);
    }

    public static void c(Parcel r3, Parcelable r4) {
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Parcel r3, IInterface r4) {
        r3.writeStrongBinder(r4);
    }
}
