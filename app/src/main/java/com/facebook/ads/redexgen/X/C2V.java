package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2V {
    public static byte[] A04;
    public static String[] A05;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{42, 33, 34, 47, 44, 33, 31, 40, 46, 57, 70, 77, 78, 67, 64, 77, 119, 72, 82, 72, 67, 77, 68, 115, 68, 66, 85, 122, 97, 125, 112, 103};
    }

    static {
        A05 = new String[]{"RqNCfYVB9HcetPiLXgcR24BvBlIOsLdC", "Jjzzq6P1DJMY2ecHgqR77gm7q0r1MAHE", "j2FVYTA9nJkJnbb8uaWPIRwS", "hLf8ExjyA", "D8F9b", "bbeAi1jhdNPMHZVSXcf8M50grzTUQaeq", "1QOqBs9AyrzVTw2pWh52rQv4jWW7dN01", "ety9gl5x1RfsignWG2yE5"};
        A01();
    }

    public C2V() {
    }

    public final C2V A02() {
        C2V copy = new C2V();
        copy.A05(this);
        return copy;
    }

    public final void A03() {
        this.A03 = false;
        this.A00 = false;
        this.A01 = false;
        this.A02 = false;
    }

    public final void A04(Rect r7, Rect r8) {
        C1g.A09(r7, A00(10, 17, 108));
        C1g.A09(r8, A00(0, 10, 0));
        if (r7.isEmpty() == false) goto L5;
        return;
    L5:
        if (r8.isEmpty() == true) goto L24;
        int r5 = r7.top;
        int r4 = r8.top;
        if (A05[2].length() == 23) goto L23;
        A05[7] = "xwAKRuvjn2VosnGHReA6c";
        if (r5 > r4) goto L13;
        this.A03 = true;
    L13:
        if (r7.bottom < r8.bottom) goto L16;
        this.A00 = true;
    L16:
        if (r7.left > r8.left) goto L19;
        this.A01 = true;
    L19:
        if (r7.right < r8.right) goto L25;
        this.A02 = true;
        return;
    L25:
        return;
    L23:
        throw new RuntimeException();
    }

    public final void A05(C2V r4) {
        C1g.A09(r4, A00(27, 5, 88));
        this.A03 = r4.A03;
        this.A00 = r4.A00;
        this.A01 = r4.A01;
        this.A02 = r4.A02;
    }

    public final boolean A06() {
        if (this.A03 == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A00 == false) goto L10;
        boolean r3 = this.A01;
        if (A05[7].length() != 21) goto L9;
        A05[3] = "9NhPAOaCp";
        if (r3 == false) goto L10;
        if (this.A02 == false) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }
}
