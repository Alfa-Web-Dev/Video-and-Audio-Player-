package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1263Tt implements Parcelable.Creator<DownloadRequest> {
    public C1263Tt() {
    }

    private final DownloadRequest A00(Parcel r3) {
        return new DownloadRequest(r3);
    }

    private final DownloadRequest[] A01(int r3) {
        return new DownloadRequest[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DownloadRequest createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DownloadRequest[] newArray(int r3) {
        return A01(r3);
    }
}
