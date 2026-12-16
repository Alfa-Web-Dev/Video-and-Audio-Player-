package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KT implements Parcelable.Creator<DrmInitData> {
    public KT() {
    }

    private final DrmInitData A00(Parcel r3) {
        return new DrmInitData(r3);
    }

    private final DrmInitData[] A01(int r3) {
        return new DrmInitData[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DrmInitData[] newArray(int r3) {
        return A01(r3);
    }
}
