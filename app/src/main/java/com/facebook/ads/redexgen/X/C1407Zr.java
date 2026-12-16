package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyHeaders;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1407Zr implements Parcelable.Creator<IcyHeaders> {
    public C1407Zr() {
    }

    private final IcyHeaders A00(Parcel r3) {
        return new IcyHeaders(r3);
    }

    private final IcyHeaders[] A01(int r3) {
        return new IcyHeaders[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ IcyHeaders createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ IcyHeaders[] newArray(int r3) {
        return A01(r3);
    }
}
