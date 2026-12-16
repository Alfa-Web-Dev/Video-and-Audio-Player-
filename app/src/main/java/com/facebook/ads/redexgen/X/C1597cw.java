package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1597cw {
    public static byte[] A09;
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C1084Mk A07;
    public final C1092Ms A08;

    static {
        A06();
    }

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A09 = new byte[]{-104, -118, -65, -35, -45, -40, -47, -118, -66, -77, -73, -81, -55, -65, -72, -67, -81, -66, -118, -45, -40, -35, -34, -49, -53, -50, -104, 37, 74, 82, 61, 72, 69, 64, -4, 64, 81, 78, 61, 80, 69, 75, 74, 22, -4, 35, 66, 19, 68, 65, 48, 67, 56, 62, 61, 33, 52, 48, 51, 52, 65};
    }

    public C1597cw(int r4) {
        this.A06 = r4;
        this.A08 = new C1092Ms(0);
        this.A01 = -9223372036854775807L;
        this.A02 = -9223372036854775807L;
        this.A00 = -9223372036854775807L;
        this.A07 = new C1084Mk();
    }

    private int A00(Q3 r3) {
        this.A07.A0i(N1.A07);
        this.A03 = true;
        r3.AK4();
        return 0;
    }

    private int A01(Q3 r9, ZH r10, int r11) throws IOException {
        int r7 = (int) Math.min(this.A06, r9.A90());
        if (r9.A9Q() == 0) goto L6;
        r10.A00 = 0;
        return 1;
    L6:
        this.A07.A0d(r7);
        r9.AK4();
        r9.AI7(this.A07.A0l(), 0, r7);
        this.A01 = A03(this.A07, r11);
        this.A04 = true;
        return 0;
    }

    private int A02(Q3 r8, ZH r9, int r10) throws IOException {
        long inputLength = r8.A90();
        int r4 = (int) Math.min(this.A06, inputLength);
        long inputLength2 = inputLength - ((long) r4);
        if (r8.A9Q() == inputLength2) goto L6;
        r9.A00 = inputLength2;
        return 1;
    L6:
        this.A07.A0d(r4);
        r8.AK4();
        r8.AI7(this.A07.A0l(), 0, r4);
        this.A02 = A04(this.A07, r10);
        this.A05 = true;
        return 0;
    }

    private long A03(C1084Mk r8, int r9) {
        int r6 = r8.A09();
        int r5 = r8.A0A();
    L4:
        if (r6 >= r5) goto L11;
        int searchEndPosition = r8.A0l()[r6];
        if (searchEndPosition != 71) goto L7;
        long r3 = AbstractC1605d4.A01(r8, r6, r9);
        if (r3 == (-9223372036854775807L)) goto L7;
        return r3;
    L7:
        r6 = r6 + 1;
        goto L4
    L11:
        return -9223372036854775807L;
    }

    private long A04(C1084Mk r9, int r10) {
        int r7 = r9.A09();
        int r6 = r9.A0A();
        int r5 = r6 + NetError.ERR_PROXY_DELEGATE_CANCELED_CONNECT_RESPONSE;
    L4:
        if (r5 < r7) goto L11;
        if (AbstractC1605d4.A03(r9.A0l(), r7, r6, r5) == false) goto L7;
        long r3 = AbstractC1605d4.A01(r9, r5, r10);
        if (r3 == (-9223372036854775807L)) goto L7;
        return r3;
    L7:
        r5 = r5 - 1;
        goto L4
    L11:
        return -9223372036854775807L;
    }

    public final int A07(Q3 r8, ZH r9, int r10) throws IOException {
        if (r10 > 0) goto L6;
        return A00(r8);
    L6:
        if (this.A05 == true) goto L10;
        return A02(r8, r9, r10);
    L10:
        if (this.A02 != (-9223372036854775807L)) goto L14;
        return A00(r8);
    L14:
        if (this.A04 == true) goto L18;
        return A01(r8, r9, r10);
    L18:
        if (this.A01 == (-9223372036854775807L)) goto L20;
        this.A00 = this.A08.A06(this.A02) - this.A08.A06(this.A01);
        if (this.A00 >= 0) goto L25;
        MV.A07(A05(45, 16, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), A05(27, 18, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) + this.A00 + A05(0, 27, 11));
        this.A00 = -9223372036854775807L;
    L25:
        return A00(r8);
    L20:
        return A00(r8);
    }

    public final long A08() {
        return this.A00;
    }

    public final C1092Ms A09() {
        return this.A08;
    }

    public final boolean A0A() {
        return this.A03;
    }
}
