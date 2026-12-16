package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2405qF {
    public static Serializable A00(byte[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r4 = Parcel.obtain();
        r4.unmarshall(r3, 0, r3.length);
        r4.setDataPosition(0);
        Serializable r5 = r4.readSerializable();
        r4.recycle();
        return r5;
    }

    public static byte[] A01(Serializable r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r4 = Parcel.obtain();
        r4.writeSerializable(r3);
        byte[] r5 = r4.marshall();
        r4.recycle();
        return r5;
    }
}
