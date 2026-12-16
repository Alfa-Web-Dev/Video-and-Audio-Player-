package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.TextInformationFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1421a5 implements Parcelable.Creator<TextInformationFrame> {
    public C1421a5() {
    }

    private final TextInformationFrame A00(Parcel r3) {
        return new TextInformationFrame(r3, null);
    }

    private final TextInformationFrame[] A01(int r3) {
        return new TextInformationFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TextInformationFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TextInformationFrame[] newArray(int r3) {
        return A01(r3);
    }
}
