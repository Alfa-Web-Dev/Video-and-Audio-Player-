package com.facebook.ads.redexgen.X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractBinderC1016Jr extends Binder {
    public static String[] A00;
    public static final int A01 = 0;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AbstractC07539k<Bundle> A00(IBinder r6) {
        C06334d r5 = AbstractC07539k.A01();
        int r4 = 0;
        int r3 = 1;
    L3:
        if (r3 == 0) goto L22;
        Parcel r7 = Parcel.obtain();
        if (A00[3].length() == 21) goto L20;
        String[] r8 = A00;
        r8[4] = "ObW4G5OfoNZQaJSbaKlFQzia2U1";
        r8[1] = "tAZqcWoM2jmMSNwdAp7onK";
        Parcel r9 = Parcel.obtain();
        r7.writeInt(r4);     // Catch: Throwable -> L16
        r6.transact(1, r7, r9, 0);     // Catch: RemoteException -> L13 Throwable -> L16
    L9:
        r3 = r9.readInt();     // Catch: Throwable -> L16
        if (r3 != 1) goto L12;
        r5.A04((Bundle) AbstractC1062Ln.A01(r9.readBundle()));     // Catch: Throwable -> L16
        r4 = r4 + 1;     // Catch: Throwable -> L16
        goto L9
    L12:
        r9.recycle();
        r7.recycle();
        goto L3
    L13:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r9.recycle();
        r7.recycle();
        throw th;
    L20:
        throw new RuntimeException();
    L22:
        return r5.A05();
    }

    static {
        A00 = new String[]{"ffE", "sdO4olSjVqEdMqQVERJmpH", "V5ZNgdZxj", "xN21IZnnCVsOAG7", "le9pvkcGozoJcN0rgEGWAi904lq", "iM3YLscjMRqpeZ6LGtl1sZgubTh", "r9D9IxE", "oJWJnsMa3mxPolzWOg5TaX2nVEsKAdwZ"};
        if (N1.A02 < 30) goto L7;
        int r3 = IBinder.getSuggestedMaxIpcSizeBytes();
    L5:
        A01 = r3;
        return;
    L7:
        r3 = 65536;
        goto L5
    }
}
