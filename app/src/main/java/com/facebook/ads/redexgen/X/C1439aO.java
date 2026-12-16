package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.TimeSignalCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1439aO implements Parcelable.Creator<TimeSignalCommand> {
    public C1439aO() {
    }

    private final TimeSignalCommand A00(Parcel r7) {
        return new TimeSignalCommand(r7.readLong(), r7.readLong(), null);
    }

    private final TimeSignalCommand[] A01(int r3) {
        return new TimeSignalCommand[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TimeSignalCommand createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TimeSignalCommand[] newArray(int r3) {
        return A01(r3);
    }
}
