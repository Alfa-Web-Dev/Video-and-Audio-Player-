package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$SavedState;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1972j6 implements Parcelable.ClassLoaderCreator<RecyclerView$SavedState> {
    public C1972j6() {
    }

    private final RecyclerView$SavedState A00(Parcel r3) {
        return new RecyclerView$SavedState(r3, null);
    }

    private final RecyclerView$SavedState A01(Parcel r3, ClassLoader r4) {
        return new RecyclerView$SavedState(r3, r4);
    }

    private final RecyclerView$SavedState[] A02(int r3) {
        return new RecyclerView$SavedState[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ RecyclerView$SavedState createFromParcel(Parcel r3, ClassLoader r4) {
        return A01(r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int r3) {
        return A02(r3);
    }
}
