package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.ChapterTocFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1413Zx implements Parcelable.Creator<ChapterTocFrame> {
    public C1413Zx() {
    }

    private final ChapterTocFrame A00(Parcel r3) {
        return new ChapterTocFrame(r3);
    }

    private final ChapterTocFrame[] A01(int r3) {
        return new ChapterTocFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterTocFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ChapterTocFrame[] newArray(int r3) {
        return A01(r3);
    }
}
