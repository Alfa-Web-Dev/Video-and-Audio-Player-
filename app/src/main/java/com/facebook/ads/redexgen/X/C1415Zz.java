package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.GeobFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1415Zz implements Parcelable.Creator<GeobFrame> {
    public C1415Zz() {
    }

    private final GeobFrame A00(Parcel r3) {
        return new GeobFrame(r3);
    }

    private final GeobFrame[] A01(int r3) {
        return new GeobFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GeobFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GeobFrame[] newArray(int r3) {
        return A01(r3);
    }
}
