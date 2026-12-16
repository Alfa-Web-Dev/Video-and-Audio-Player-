package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.MdtaMetadataEntry;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1424a8 implements Parcelable.Creator<MdtaMetadataEntry> {
    public C1424a8() {
    }

    private final MdtaMetadataEntry A00(Parcel r3) {
        return new MdtaMetadataEntry(r3, null);
    }

    private final MdtaMetadataEntry[] A01(int r3) {
        return new MdtaMetadataEntry[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MdtaMetadataEntry createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MdtaMetadataEntry[] newArray(int r3) {
        return A01(r3);
    }
}
