package com.facebook.ads.redexgen.X;

import android.system.ErrnoException;
import android.system.OsConstants;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NZ {
    public static boolean A00(Throwable r3) {
        if ((r3 instanceof ErrnoException) == true) goto L5;
    L8:
        return false;
    L5:
        if (((ErrnoException) r3).errno != OsConstants.EACCES) goto L8;
        return true;
    }

    public static /* synthetic */ boolean A01(Throwable r3) {
        return A00(r3);
    }
}
