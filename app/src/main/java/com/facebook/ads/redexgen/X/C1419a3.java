package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.MlltFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1419a3 implements Parcelable.Creator<MlltFrame> {
    public C1419a3() {
    }

    private final MlltFrame A00(Parcel r3) {
        return new MlltFrame(r3);
    }

    private final MlltFrame[] A01(int r3) {
        return new MlltFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MlltFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MlltFrame[] newArray(int r3) {
        return A01(r3);
    }
}
