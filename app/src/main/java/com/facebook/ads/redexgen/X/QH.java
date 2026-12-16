package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.WindowManager;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QH implements InterfaceC1356Xr {
    public static byte[] A01;
    public final WindowManager A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 60);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{11, -3, 2, -8, 3, 11};
    }

    public QH(WindowManager r3) {
        this.A00 = r3;
    }

    public static QH A00(Context r3) {
        WindowManager r4 = (WindowManager) r3.getSystemService(A01(0, 6, 88));
        if (r4 != null) goto L5;
        return null;
    L5:
        return new QH(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1356Xr
    public final void AIm(InterfaceC1355Xq r3) {
        r3.AEe(this.A00.getDefaultDisplay());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1356Xr
    public final void ALr() {
    }
}
