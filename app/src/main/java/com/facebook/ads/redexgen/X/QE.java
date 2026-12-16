package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QE implements InterfaceC1356Xr, DisplayManager.DisplayListener {
    public static byte[] A02;
    public InterfaceC1355Xq A00;
    public final DisplayManager A01;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 29);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A02 = new byte[]{44, 33, 59, 56, 36, 41, 49};
    }

    public QE(DisplayManager r3) {
        this.A01 = r3;
    }

    private Display A00() {
        return this.A01.getDisplay(0);
    }

    public static QE A01(Context r3) {
        DisplayManager r4 = (DisplayManager) r3.getSystemService(A02(0, 7, 85));
        if (r4 != null) goto L5;
        return null;
    L5:
        return new QE(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1356Xr
    public final void AIm(InterfaceC1355Xq r3) {
        this.A00 = r3;
        this.A01.registerDisplayListener(this, N1.A0Y());
        r3.AEe(A00());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1356Xr
    public final void ALr() {
        this.A01.unregisterDisplayListener(this);
        this.A00 = null;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int r3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int r3) {
        if (this.A00 == null) goto L7;
        if (r3 != 0) goto L8;
        this.A00.AEe(A00());
        return;
    L8:
        return;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int r3) {
    }
}
