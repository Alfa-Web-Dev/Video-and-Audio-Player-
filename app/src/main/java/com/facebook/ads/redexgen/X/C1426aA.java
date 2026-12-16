package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.SlowMotionData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1426aA implements Parcelable.Creator<SlowMotionData> {
    public C1426aA() {
    }

    private final SlowMotionData A00(Parcel r3) {
        ArrayList r4 = new ArrayList();
        r3.readList(r4, SlowMotionData.Segment.class.getClassLoader());
        return new SlowMotionData(r4);
    }

    private final SlowMotionData[] A01(int r3) {
        return new SlowMotionData[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SlowMotionData createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SlowMotionData[] newArray(int r3) {
        return A01(r3);
    }
}
