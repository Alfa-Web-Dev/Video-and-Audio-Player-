package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.UrlLinkFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1422a6 implements Parcelable.Creator<UrlLinkFrame> {
    public C1422a6() {
    }

    private final UrlLinkFrame A00(Parcel r3) {
        return new UrlLinkFrame(r3);
    }

    private final UrlLinkFrame[] A01(int r3) {
        return new UrlLinkFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UrlLinkFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UrlLinkFrame[] newArray(int r3) {
        return A01(r3);
    }
}
