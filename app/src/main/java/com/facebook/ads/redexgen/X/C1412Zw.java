package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.ChapterFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1412Zw implements Parcelable.Creator<ChapterFrame> {
    public C1412Zw() {
    }

    private final ChapterFrame A00(Parcel r3) {
        return new ChapterFrame(r3);
    }

    private final ChapterFrame[] A01(int r3) {
        return new ChapterFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterFrame[] newArray(int r3) {
        return A01(r3);
    }
}
