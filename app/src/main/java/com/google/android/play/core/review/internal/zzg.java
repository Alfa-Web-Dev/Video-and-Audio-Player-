package com.google.android.play.core.review.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzg extends zzb implements zzh {
    public zzg() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // com.google.android.play.core.review.internal.zzb
    protected final boolean N(int r3, Parcel r4, Parcel r5, int r6) {
        if (r3 != 2) goto L6;
        Bundle r7 = (Bundle) zzc.a(r4, Bundle.CREATOR);
        zzc.b(r4);
        zzb(r7);
        return true;
    L6:
        return false;
    }
}
