package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$SavedState;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1893hn implements Parcelable.ClassLoaderCreator<ViewPager$SavedState> {
    public C1893hn() {
    }

    private final ViewPager$SavedState A00(Parcel r3) {
        return new ViewPager$SavedState(r3, null);
    }

    private final ViewPager$SavedState A01(Parcel r3, ClassLoader r4) {
        return new ViewPager$SavedState(r3, r4);
    }

    private final ViewPager$SavedState[] A02(int r3) {
        return new ViewPager$SavedState[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ ViewPager$SavedState createFromParcel(Parcel r3, ClassLoader r4) {
        return A01(r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int r3) {
        return A02(r3);
    }
}
