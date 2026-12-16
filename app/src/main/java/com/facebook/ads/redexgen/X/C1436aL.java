package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1436aL implements Parcelable.Creator<SpliceScheduleCommand> {
    public C1436aL() {
    }

    private final SpliceScheduleCommand A00(Parcel r3) {
        return new SpliceScheduleCommand(r3, null);
    }

    private final SpliceScheduleCommand[] A01(int r3) {
        return new SpliceScheduleCommand[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceScheduleCommand createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SpliceScheduleCommand[] newArray(int r3) {
        return A01(r3);
    }
}
