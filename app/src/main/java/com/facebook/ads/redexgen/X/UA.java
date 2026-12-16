package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.exoplayer.scheduler.Requirements;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class UA implements Parcelable.Creator<Requirements> {
    public UA() {
    }

    private final Requirements A00(Parcel r3) {
        return new Requirements(r3.readInt());
    }

    private final Requirements[] A01(int r3) {
        return new Requirements[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Requirements createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Requirements[] newArray(int r3) {
        return A01(r3);
    }
}
