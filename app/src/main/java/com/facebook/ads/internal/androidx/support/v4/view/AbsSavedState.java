package com.facebook.ads.internal.androidx.support.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1856hA;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbsSavedState implements Parcelable {
    public static byte[] A01;
    public static final AbsSavedState A02 = null;
    public static final Parcelable.Creator<AbsSavedState> CREATOR = null;

    @Nullable
    public final Parcelable A00;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 43);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A01 = new byte[]{49, 55, 50, 39, 48, 17, 54, 35, 54, 39, 98, 47, 55, 49, 54, 98, 44, 45, 54, 98, 32, 39, 98, 44, 55, 46, 46};
    }

    static {
        A03();
        A02 = new AnonymousClass1();
        CREATOR = new C1856hA();
    }

    public AbsSavedState() {
        this.A00 = null;
    }

    public AbsSavedState(Parcel r3, ClassLoader r4) {
        Parcelable superState = r3.readParcelable(r4);
        if (superState == null) goto L6;
    L4:
        this.A00 = superState;
        return;
    L6:
        superState = A02;
        goto L4
    }

    public AbsSavedState(Parcelable r4) {
        if (r4 == null) goto L10;
        if (r4 == A02) goto L8;
    L6:
        this.A00 = r4;
        return;
    L8:
        r4 = null;
        goto L6
    L10:
        throw new IllegalArgumentException(A02(0, 27, 105));
    }

    public /* synthetic */ AbsSavedState(AnonymousClass1 r3) {
        this();
    }

    @Nullable
    public final Parcelable A04() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(this.A00, r4);
    }
}
