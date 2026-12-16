package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PH implements InterfaceC1448aX {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC1447aW A03;
    public final C1453ac A04;
    public final ArrayDeque<C1445aU> A05;
    public final byte[] A06;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A07 = new byte[]{-68, -31, -23, -44, -33, -36, -41, -109, -40, -33, -40, -32, -40, -31, -25, -109, -25, -20, -29, -40, -109, 90, 127, -121, 114, 125, 122, 117, 49, 119, 125, -128, 114, -123, 49, -124, 122, -117, 118, 75, 49, -56, -19, -11, -32, -21, -24, -29, -97, -24, -19, -13, -28, -26, -28, -15, -97, -14, -24, -7, -28, -71, -97, -69, -36, -38, -47, -42, -49, -120, -51, -44, -51, -43, -51, -42, -36, -120, -37, -47, -30, -51, -94, -120};
    }

    static {
        A08 = new String[]{"jK8UhifJWm7LGNT9x83", "ahZWWDw4BvgkwhnavwtotOK5eXTc44sD", "0CXVDnwVFrflXRFnzBkGMOHixzWuntUg", "r2uOtam2DnYk6RfMjVczuds7hDzFwYfy", "Y7xoZaDRXgMa9Ri3FQQYkYI2mX0smZaf", "GcnVxQElwfqOySl79huPeZqc4LwXo1K5", "nNU", "kwtlNLh8EVMEjDqX8RD2nfIBzDSvN"};
        A05();
    }

    public PH() {
        this.A06 = new byte[8];
        this.A05 = new ArrayDeque();
        this.A04 = new C1453ac();
    }

    private double A00(Q3 r4, int r5) throws IOException {
        long r3 = A02(r4, r5);
        if (r5 != 4) goto L7;
        return Float.intBitsToFloat((int) r3);
    L7:
        return Double.longBitsToDouble(r3);
    }

    @RequiresNonNull
    private long A01(Q3 r5) throws IOException {
        r5.AK4();
    L3:
        r5.AI7(this.A06, 0, 4);
        int potentialId = C1453ac.A00(this.A06[0]);
        if (potentialId == (-1)) goto L12;
        if (potentialId > 4) goto L12;
        int r3 = (int) C1453ac.A01(this.A06, potentialId, false);
        if (this.A03.ABE(r3) == false) goto L12;
        r5.ALM(potentialId);
        if (A08[7].length() == 15) goto L14;
        A08[6] = "fM7";
        return r3;
    L14:
        throw new RuntimeException();
    L12:
        r5.ALM(1);
        goto L3
    }

    private long A02(Q3 r6, int r7) throws IOException {
        r6.readFully(this.A06, 0, r7);
        long r3 = 0;
        int i3 = 0;
    L3:
        if (i3 >= r7) goto L5;
        long value = this.A06[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3 = (r3 << 8) | value;
        i3 = i3 + 1;
        goto L3
    L5:
        return r3;
    }

    public static String A04(Q3 r6, int r7) throws IOException {
        if (r7 == 0) goto L4;
        byte[] r5 = new byte[r7];
        r6.readFully(r5, 0, r7);
    L6:
        if (r7 <= 0) goto L15;
        int r3 = r7 - 1;
        if (A08[7].length() == 15) goto L13;
        A08[0] = "9767kXh3hsr56EYAJ7AVFn4L";
        if (r5[r3] != 0) goto L15;
        r7 = r7 - 1;
        goto L6
    L13:
        throw new RuntimeException();
    L15:
        return new String(r5, 0, r7);
    L4:
        return A03(0, 0, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1448aX
    public final void AAr(InterfaceC1447aW r3) {
        this.A03 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1448aX
    public final boolean AIc(Q3 r14) throws IOException {
        AbstractC1062Ln.A02(this.A03);
    L3:
        C1445aU head = this.A05.peek();
        if (head == null) goto L10;
        if (r14.A9Q() < C1445aU.A01(head)) goto L10;
        this.A03.A6w(C1445aU.A00(this.A05.pop()));
        return true;
    L10:
        if (this.A01 != 0) goto L19;
        long r3 = this.A04.A05(r14, true, false, 4);
        if (r3 != (-2)) goto L15;
        r3 = A01(r14);
    L15:
        if (r3 == (-1)) goto L16;
        this.A00 = (int) r3;
        this.A01 = 1;
        goto L19
    L16:
        return false;
    L19:
        if (this.A01 != 1) goto L21;
        this.A02 = this.A04.A05(r14, false, true, 8);
        this.A01 = 2;
    L21:
        int r4 = this.A03.A8V(this.A00);
        switch(r4) {
            case 0: goto L25;
            case 1: goto L48;
            case 2: goto L43;
            case 3: goto L37;
            case 4: goto L34;
            case 5: goto L27;
            default: goto L24;
        };
    L25:
        r14.ALM((int) this.A02);
        this.A01 = 0;
        goto L3
    L24:
        throw L9.A01(A03(0, 21, 102) + r4, null);
    L27:
        if (this.A02 != 4) goto L29;
    L30:
        this.A03.A7A(this.A00, A00(r14, (int) this.A02));
        this.A01 = 0;
        return true;
    L29:
        if (this.A02 == 8) goto L30;
        throw L9.A01(A03(21, 20, 4) + this.A02, null);
    L34:
        this.A03.A5B(this.A00, (int) this.A02, r14);
        this.A01 = 0;
        return true;
    L37:
        if (this.A02 > 2147483647L) goto L41;
        this.A03.ALe(this.A00, A04(r14, (int) this.A02));
        this.A01 = 0;
        return true;
    L41:
        throw L9.A01(A03(63, 21, 91) + this.A02, null);
    L43:
        if (this.A02 > 8) goto L47;
        this.A03.AAv(this.A00, A02(r14, (int) this.A02));
        this.A01 = 0;
        return true;
    L47:
        throw L9.A01(A03(41, 22, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE) + this.A02, null);
    L48:
        long r9 = r14.A9Q();
        this.A05.push(new C1445aU(this.A00, r9 + this.A02, null));
        this.A03.ALT(this.A00, r9, this.A02);
        this.A01 = 0;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1448aX
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
