package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.flac.PictureFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1404Zo implements Parcelable.Creator<PictureFrame> {
    public C1404Zo() {
    }

    private final PictureFrame A00(Parcel r3) {
        return new PictureFrame(r3);
    }

    private final PictureFrame[] A01(int r3) {
        return new PictureFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PictureFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PictureFrame[] newArray(int r3) {
        return A01(r3);
    }
}
