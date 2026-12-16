package com.google.android.play.core.review.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r3) {
        super(r3, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // com.google.android.play.core.review.internal.zzf
    public final void M(String r3, Bundle r4, zzh r5) {
        Parcel r6 = N();
        r6.writeString(r3);
        zzc.c(r6, r4);
        zzc.d(r6, r5);
        O(2, r6);
    }
}
