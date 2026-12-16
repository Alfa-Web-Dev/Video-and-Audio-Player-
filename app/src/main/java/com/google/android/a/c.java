package com.google.android.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    static {
        c.class.getClassLoader();
    }

    public static Parcelable a(Parcel r3, Parcelable.Creator r4) {
        if (r3.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r4.createFromParcel(r3);
    }

    public static void b(Parcel r3, Parcelable r4) {
        r3.writeInt(1);
        r4.writeToParcel(r3, 0);
    }

    public static void c(Parcel r3, Parcelable r4) {
        if (r4 != null) goto L5;
        r3.writeInt(0);
        return;
    L5:
        r3.writeInt(1);
        r4.writeToParcel(r3, 1);
    }
}
