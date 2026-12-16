package com.facebook.ads.internal.androidx.support.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1893hn;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewPager$SavedState extends AbsSavedState {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<ViewPager$SavedState> CREATOR = null;
    public int A00;
    public Parcelable A01;
    public ClassLoader A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 31);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {26, 74, 85, 73, 83, 78, 83, 85, 84, 7, 104, 92, 79, 73, 67, 75, 64, 90, 126, 79, 73, 75, 92, 0, 125, 79, 88, 75, 74, 125, 90, 79, 90, 75, 85, 110};
        if (A04[0].length() == 0) goto L7;
        String[] r4 = A04;
        r4[4] = "6MXMF3gfP26OkwGb8wx6s6o6EzMLPjev";
        r4[6] = "tN9YMGevxJBQbN1CuNoijuB9DRrwOltB";
        A03 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"AuWUrmLwM7GJPOP8rAuSpECd", "zFZ56n4eT6FX9g05wYbCu7I1KdVlhoN5", "3SSlkU9NidmbZe3U4TW9jjT4o2WSslgz", "APX54tRZsJmOx3lXT4kxzRZl5L0Cy1ng", "WyhnJgw7sEVfHQ6PVTSepOeMPj7Mc4Ks", "C9gBfAnfslWjb6MmPGJedCbgsvPnDQHc", "ftNuqlGlWzKSfY1f2k31BPROKX0YPmxK", "PuGcjbCEvSEVXUJBdaZJQ0xYiuJzE14G"};
        A01();
        CREATOR = new C1893hn();
    }

    public ViewPager$SavedState(Parcel r3, ClassLoader r4) {
        super(r3, r4);
        if (r4 != null) goto L5;
        r4 = getClass().getClassLoader();
    L5:
        this.A00 = r3.readInt();
        this.A01 = r3.readParcelable(r4);
        this.A02 = r4;
    }

    public ViewPager$SavedState(Parcelable r3) {
        super(r3);
    }

    public final String toString() {
        return A00(10, 25, 49) + Integer.toHexString(System.identityHashCode(this)) + A00(0, 10, 37) + this.A00 + A00(35, 1, 12);
    }

    @Override // com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        super.writeToParcel(r3, r4);
        r3.writeInt(this.A00);
        r3.writeParcelable(this.A01, r4);
    }
}
