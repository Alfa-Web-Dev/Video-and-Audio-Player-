package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1856hA implements Parcelable.ClassLoaderCreator<AbsSavedState> {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 92);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{88, 94, 91, 78, 89, 120, 95, 74, 95, 78, 11, 70, 94, 88, 95, 11, 73, 78, 11, 69, 94, 71, 71};
    }

    public C1856hA() {
    }

    private final AbsSavedState A00(Parcel r3) {
        return A01(r3, null);
    }

    private final AbsSavedState A01(Parcel r4, ClassLoader r5) {
        Parcelable superState = r4.readParcelable(r5);
        if (superState != null) goto L7;
        return AbsSavedState.A02;
    L7:
        throw new IllegalStateException(A02(0, 23, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
    }

    private final AbsSavedState[] A04(int r3) {
        return new AbsSavedState[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ AbsSavedState createFromParcel(Parcel r3, ClassLoader r4) {
        return A01(r3, r4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int r3) {
        return A04(r3);
    }
}
