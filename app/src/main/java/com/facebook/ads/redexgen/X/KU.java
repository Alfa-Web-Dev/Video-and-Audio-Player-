package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KU implements Parcelable.Creator<DrmInitData.SchemeData> {
    public KU() {
    }

    private final DrmInitData.SchemeData A00(Parcel r3) {
        return new DrmInitData.SchemeData(r3);
    }

    private final DrmInitData.SchemeData[] A01(int r3) {
        return new DrmInitData.SchemeData[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData.SchemeData createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData.SchemeData[] newArray(int r3) {
        return A01(r3);
    }
}
