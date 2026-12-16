package com.facebook.ads.internal.androidx.support.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1944ic;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class LinearLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<LinearLayoutManager$SavedState> CREATOR = null;
    public int A00;
    public int A01;
    public boolean A02;

    static {
        CREATOR = new C1944ic();
    }

    public LinearLayoutManager$SavedState() {
    }

    public LinearLayoutManager$SavedState(Parcel r3) {
        this.A01 = r3.readInt();
        this.A00 = r3.readInt();
        boolean r4 = true;
        if (r3.readInt() != 1) goto L6;
    L4:
        this.A02 = r4;
        return;
    L6:
        r4 = false;
        goto L4
    }

    public LinearLayoutManager$SavedState(LinearLayoutManager$SavedState r3) {
        this.A01 = r3.A01;
        this.A00 = r3.A00;
        this.A02 = r3.A02;
    }

    public final void A00() {
        this.A01 = -1;
    }

    public final boolean A01() {
        if (this.A01 < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A01);
        r3.writeInt(this.A00);
        r3.writeInt(this.A02 ? 1 : 0);
    }
}
