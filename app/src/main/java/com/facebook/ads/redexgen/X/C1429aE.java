package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1429aE implements Parcelable.Creator<SmtaMetadataEntry> {
    public C1429aE() {
    }

    private final SmtaMetadataEntry A00(Parcel r3) {
        return new SmtaMetadataEntry(r3, null);
    }

    private final SmtaMetadataEntry[] A01(int r3) {
        return new SmtaMetadataEntry[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SmtaMetadataEntry createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SmtaMetadataEntry[] newArray(int r3) {
        return A01(r3);
    }
}
