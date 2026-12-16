package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
final class zzb implements Parcelable.Creator {
    zzb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        PendingIntent r4 = (PendingIntent) r3.readParcelable(ReviewInfo.class.getClassLoader());
        if (r3.readInt() == 0) goto L5;
        boolean r5 = true;
    L7:
        return new zza(r4, r5);
    L5:
        r5 = false;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ReviewInfo[r3];
    }
}
