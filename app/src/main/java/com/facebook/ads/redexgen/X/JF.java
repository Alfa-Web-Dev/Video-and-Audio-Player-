package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class JF implements ServiceConnection {
    public static byte[] A01;
    public Context A00;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A01 = new byte[]{1, 55, 49, 54, 45, 47, 98, 22, 35, 32, 49, 98, 17, 39, 48, 52, 43, 33, 39, 98, 33, 45, 44, 44, 39, 33, 54, 39, 38, 98, 32, 39, 36, 45, 48, 39, 98, 35, 44, 98, 35, 50, 50, 46, 43, 33, 35, 54, 43, 45, 44, 33, 45, 44, 54, 39, 58, 54, 98, 42, 35, 49, 98, 32, 39, 39, 44, 98, 50, 48, 45, 52, 43, 38, 39, 38, 108};
    }

    public abstract void A04(ComponentName r3, AbstractC0990Io r4);

    public JF() {
    }

    public final void A05(Context r3) {
        this.A00 = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        if (this.A00 == null) goto L7;
        A04(r4, new VL(this, ICustomTabsService.Stub.asInterface(r5), r4, this.A00));
        return;
    L7:
        throw new IllegalStateException(A02(0, 77, 10));
    }
}
