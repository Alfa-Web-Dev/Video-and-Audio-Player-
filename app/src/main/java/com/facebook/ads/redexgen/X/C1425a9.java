package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1425a9 implements Parcelable.Creator<MotionPhotoMetadata> {
    public C1425a9() {
    }

    private final MotionPhotoMetadata A00(Parcel r3) {
        return new MotionPhotoMetadata(r3, null);
    }

    private final MotionPhotoMetadata[] A01(int r3) {
        return new MotionPhotoMetadata[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MotionPhotoMetadata createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MotionPhotoMetadata[] newArray(int r3) {
        return A01(r3);
    }
}
