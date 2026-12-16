package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.BinaryFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1411Zv implements Parcelable.Creator<BinaryFrame> {
    public C1411Zv() {
    }

    private final BinaryFrame A00(Parcel r3) {
        return new BinaryFrame(r3);
    }

    private final BinaryFrame[] A01(int r3) {
        return new BinaryFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ BinaryFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ BinaryFrame[] newArray(int r3) {
        return A01(r3);
    }
}
