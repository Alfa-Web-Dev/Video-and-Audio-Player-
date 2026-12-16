package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.ApicFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1410Zu implements Parcelable.Creator<ApicFrame> {
    public C1410Zu() {
    }

    private final ApicFrame A00(Parcel r3) {
        return new ApicFrame(r3);
    }

    private final ApicFrame[] A01(int r3) {
        return new ApicFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ApicFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ApicFrame[] newArray(int r3) {
        return A01(r3);
    }
}
