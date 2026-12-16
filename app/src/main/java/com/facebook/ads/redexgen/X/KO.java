package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.ColorInfo;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KO implements Parcelable.Creator<ColorInfo> {
    public KO() {
    }

    private final ColorInfo A00(Parcel r3) {
        return new ColorInfo(r3);
    }

    private final ColorInfo[] A01(int r3) {
        return new ColorInfo[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ColorInfo createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ColorInfo[] newArray(int r3) {
        return A01(r3);
    }
}
