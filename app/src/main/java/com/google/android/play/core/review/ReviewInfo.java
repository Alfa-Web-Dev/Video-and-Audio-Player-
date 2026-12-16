package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = null;

    static {
        CREATOR = new zzb();
    }

    public ReviewInfo() {
    }

    public static ReviewInfo c(PendingIntent r3, boolean r4) {
        return new zza(r3, false);
    }

    abstract PendingIntent a();

    abstract boolean b();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(a(), 0);
        r3.writeInt(b() ? 1 : 0);
    }
}
