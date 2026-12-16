package com.google.android.play.core.splitinstall.internal;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ClassLoader f34741a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f34742b = 0;

    static {
        f34741a = zzm.class.getClassLoader();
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
}
