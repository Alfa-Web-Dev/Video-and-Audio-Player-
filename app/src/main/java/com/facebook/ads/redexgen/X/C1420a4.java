package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.PrivFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1420a4 implements Parcelable.Creator<PrivFrame> {
    public C1420a4() {
    }

    private final PrivFrame A00(Parcel r3) {
        return new PrivFrame(r3);
    }

    private final PrivFrame[] A01(int r3) {
        return new PrivFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivFrame[] newArray(int r3) {
        return A01(r3);
    }
}
