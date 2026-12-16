package com.facebook.ads.redexgen.X;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1349Xk {
    public static final C1349Xk A00 = null;

    static {
        A00 = new C1349Xk();
    }

    public C1349Xk() {
    }

    @JvmStatic
    public static final int A00(int r3, int r4, int r5) {
        if (A00.A01(r3) == false) goto L8;
        if (Xj.A01.A00() == true) goto L8;
        return r3;
    L8:
        if (A02(r4, r5) == false) goto L11;
        return 1;
    L11:
        return 3;
    }

    private final boolean A01(int r3) {
        if ((-1) <= r3) goto L5;
        return false;
    L5:
        if (r3 >= 7) goto L9;
        return true;
    L9:
        return false;
    }

    @JvmStatic
    public static final boolean A02(int r3, int r4) {
        int r5 = Calendar.getInstance().get(11);
        if (r5 >= r3) goto L5;
        if (r5 <= r4) goto L5;
        return false;
    L5:
        return true;
    }
}
