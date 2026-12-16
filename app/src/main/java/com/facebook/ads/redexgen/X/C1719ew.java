package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1719ew extends BroadcastReceiver {
    public static byte[] A04;
    public InterfaceC1065Lq A00;
    public InterfaceC1718ev A01;
    public C0952Hc A02;
    public String A03;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{103, 80, 92, 94, 29, 85, 82, 80, 86, 81, 92, 92, 88, 29, 82, 87, 64, 29, 81, 82, 93, 93, 86, 65, 29, 80, 95, 90, 80, 88, 86, 87};
    }

    public C1719ew(C0952Hc r3, String r4, InterfaceC1065Lq r5, InterfaceC1718ev r6) {
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r6;
        this.A00 = r5;
    }

    public final void A02() {
        IntentFilter r4 = new IntentFilter();
        r4.addAction(A00(1, 31, 80) + A00(0, 1, 62) + this.A03);
        C1842gw.A00(this.A02).A06(this, r4);
    }

    public final void A03() {
        C1842gw.A00(this.A02).A05(this);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r5, Intent r6) {
        String r3 = r6.getAction();
        if (r3 != null) goto L5;
        return;
    L5:
        String intentAction = A00(0, 1, 62);
        String[] parts = r3.split(intentAction);
        String r4 = parts[0];
        if (r4 != null) goto L8;
        return;
    L8:
        String intentAction2 = A00(1, 31, 80);
        if (intentAction2.equals(r4) == false) goto L12;
        this.A01.AE8(this.A00);
        return;
    }
}
