package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceNullCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1435aK implements Parcelable.Creator<SpliceNullCommand> {
    public C1435aK() {
    }

    private final SpliceNullCommand A00(Parcel r3) {
        return new SpliceNullCommand();
    }

    private final SpliceNullCommand[] A01(int r3) {
        return new SpliceNullCommand[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceNullCommand createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceNullCommand[] newArray(int r3) {
        return A01(r3);
    }
}
