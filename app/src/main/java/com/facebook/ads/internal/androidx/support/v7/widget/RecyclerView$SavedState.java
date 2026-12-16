package com.facebook.ads.internal.androidx.support.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState;
import com.facebook.ads.redexgen.X.AbstractC1962iw;
import com.facebook.ads.redexgen.X.C1972j6;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RecyclerView$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<RecyclerView$SavedState> CREATOR = null;
    public Parcelable A00;

    static {
        CREATOR = new C1972j6();
    }

    public RecyclerView$SavedState(Parcel r3, ClassLoader r4) {
        super(r3, r4);
        if (r4 == null) goto L6;
    L4:
        this.A00 = r3.readParcelable(r4);
        return;
    L6:
        r4 = AbstractC1962iw.class.getClassLoader();
        goto L4
    }

    public RecyclerView$SavedState(Parcelable r3) {
        super(r3);
    }

    public final void A05(RecyclerView$SavedState r3) {
        this.A00 = r3.A00;
    }

    @Override // com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        super.writeToParcel(r3, r4);
        r3.writeParcelable(this.A00, 0);
    }
}
