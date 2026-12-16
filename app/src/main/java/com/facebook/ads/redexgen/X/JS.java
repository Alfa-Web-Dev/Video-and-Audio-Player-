package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JS {
    public static byte[] A03;
    public final C1819gZ A00;
    public final InterfaceC1660dy A01;
    public final List<JR> A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 49);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{126, 121, 108, 121, 100, 126, 121, 100, 110, 126, 106, 123, 109, 106, 109};
    }

    public JS(List<AbstractC1817gX> r7, Bundle r8, InterfaceC1660dy r9) {
        this.A02 = new ArrayList(r7.size());
        this.A01 = r9;
        ArrayList r5 = r8.getParcelableArrayList(A00(10, 5, 15));
        int r4 = 0;
    L4:
        if (r4 >= r7.size()) goto L6;
        this.A02.add(new JR(r7.get(r4), (Bundle) r5.get(r4)));
        r4 = r4 + 1;
        goto L4
    L6:
        this.A00 = (C1819gZ) AbstractC2405qF.A00(r8.getByteArray(A00(0, 10, 28)));
    }

    public JS(List<AbstractC1817gX> r5, InterfaceC1660dy r6) {
        this.A02 = new ArrayList(r5.size());
        this.A01 = r6;
        Iterator<AbstractC1817gX> r3 = r5.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        AbstractC1817gX r4 = r3.next();
        this.A02.add(new JR(r4));
        goto L4
    L6:
        this.A00 = new C1819gZ();
    }

    public final Bundle A02() {
        Bundle r4 = new Bundle();
        byte[] r3 = AbstractC2405qF.A01(this.A00);
        r4.putByteArray(A00(0, 10, 28), r3);
        ArrayList<? extends Parcelable> r5 = new ArrayList(this.A02.size());
        Iterator<JR> r6 = this.A02.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Bundle bundle = r6.next().A05();
        r5.add(bundle);
        goto L4
    L6:
        r4.putParcelableArrayList(A00(10, 5, 15), r5);
        return r4;
    }

    public final C1819gZ A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<JR> r3 = this.A02.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().A06();
        goto L4
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double r5, double r7) {
        if (r7 < 0.0d) goto L5;
        this.A00.A05(r5, r7);
    L5:
        double r3 = this.A01.AA9();
        this.A00.A04(r5, r3);
        Iterator<JR> r4 = this.A02.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        r4.next().A07(r5, r3);
        goto L7
    }
}
