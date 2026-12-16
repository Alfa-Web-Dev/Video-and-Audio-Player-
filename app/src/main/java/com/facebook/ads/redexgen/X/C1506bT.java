package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1506bT {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 83);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-51};
    }

    public C1506bT() {
    }

    public final AbstractC07539k<C1245Tb> A02(byte[] r5) {
        Parcel r3 = Parcel.obtain();
        r3.unmarshall(r5, 0, r5.length);
        r3.setDataPosition(0);
        Bundle r4 = r3.readBundle(Bundle.class.getClassLoader());
        r3.recycle();
        ArrayList r6 = (ArrayList) AbstractC1062Ln.A01(r4.getParcelableArrayList(A00(0, 1, 23)));
        return C1068Lt.A01(C1245Tb.A0I, r6);
    }
}
