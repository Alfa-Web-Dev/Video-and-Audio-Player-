package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1408Zs implements Parcelable.Creator<IcyInfo> {
    public C1408Zs() {
    }

    private final IcyInfo A00(Parcel r3) {
        return new IcyInfo(r3);
    }

    private final IcyInfo[] A01(int r3) {
        return new IcyInfo[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ IcyInfo createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ IcyInfo[] newArray(int r3) {
        return A01(r3);
    }
}
