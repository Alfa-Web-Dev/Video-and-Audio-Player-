package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.PrivateCommand;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1432aH implements Parcelable.Creator<PrivateCommand> {
    public C1432aH() {
    }

    private final PrivateCommand A00(Parcel r3) {
        return new PrivateCommand(r3, null);
    }

    private final PrivateCommand[] A01(int r3) {
        return new PrivateCommand[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivateCommand createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PrivateCommand[] newArray(int r3) {
        return A01(r3);
    }
}
