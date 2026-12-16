package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1944ic implements Parcelable.Creator<LinearLayoutManager$SavedState> {
    public C1944ic() {
    }

    private final LinearLayoutManager$SavedState A00(Parcel r3) {
        return new LinearLayoutManager$SavedState(r3);
    }

    private final LinearLayoutManager$SavedState[] A01(int r3) {
        return new LinearLayoutManager$SavedState[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LinearLayoutManager$SavedState createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LinearLayoutManager$SavedState[] newArray(int r3) {
        return A01(r3);
    }
}
