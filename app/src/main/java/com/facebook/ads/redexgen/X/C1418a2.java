package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.InternalFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1418a2 implements Parcelable.Creator<InternalFrame> {
    public C1418a2() {
    }

    private final InternalFrame A00(Parcel r3) {
        return new InternalFrame(r3);
    }

    private final InternalFrame[] A01(int r3) {
        return new InternalFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ InternalFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ InternalFrame[] newArray(int r3) {
        return A01(r3);
    }
}
