package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class L2 implements Parcelable.Creator<Metadata> {
    public L2() {
    }

    private final Metadata A00(Parcel r3) {
        return new Metadata(r3);
    }

    private final Metadata[] A01(int r3) {
        return new Metadata[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Metadata createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Metadata[] newArray(int r3) {
        return A01(r3);
    }
}
