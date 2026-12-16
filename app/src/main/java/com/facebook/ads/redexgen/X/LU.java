package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.StreamKey;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class LU implements Parcelable.Creator<StreamKey> {
    public LU() {
    }

    private final StreamKey A00(Parcel r3) {
        return new StreamKey(r3);
    }

    private final StreamKey[] A01(int r3) {
        return new StreamKey[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ StreamKey createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ StreamKey[] newArray(int r3) {
        return A01(r3);
    }
}
