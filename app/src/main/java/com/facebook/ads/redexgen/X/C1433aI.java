package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1433aI implements Parcelable.Creator<SpliceInsertCommand> {
    public C1433aI() {
    }

    private final SpliceInsertCommand A00(Parcel r3) {
        return new SpliceInsertCommand(r3, null);
    }

    private final SpliceInsertCommand[] A01(int r3) {
        return new SpliceInsertCommand[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceInsertCommand createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceInsertCommand[] newArray(int r3) {
        return A01(r3);
    }
}
