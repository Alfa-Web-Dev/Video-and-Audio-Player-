package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RS implements InterfaceC1018Jt {
    public static byte[] A03;
    public static String[] A04;
    public static final InterfaceC1017Js<RS> A05 = null;
    public static final RS A06 = null;
    public static final String A07 = null;
    public int A00;
    public final int A01;
    public final AbstractC07539k<C1268Tz> A02;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{81, 105, 112, 104, 117, 108, 112, 121, 60, 117, 120, 121, 114, 104, 117, 127, 125, 112, 60, 72, 110, 125, 127, 119, 91, 110, 115, 105, 108, 111, 60, 125, 120, 120, 121, 120, 60, 104, 115, 60, 115, 114, 121, 60, 72, 110, 125, 127, 119, 91, 110, 115, 105, 108, 93, 110, 110, 125, 101, 50, 92, 122, 105, 107, 99, 79, 122, 103, 125, 120, 73, 122, 122, 105, 113};
    }

    static {
        A04 = new String[]{"32nmVqBUd6ScGXhzrcUZ2CoYZys4fj3l", "PWPCosQ00gNrcPfGN38ZB6jam7FVQo2g", "gBtlgyishh25rXcE8gQOIP5", "oRVSretvekHEc0u7ZcHL3TYeJWiha7Vu", "pugzzwsVxwFcLcrv7dmQlm5oRrud03T8", "kBBAjHcN0yNpX5mlrjNjuVcYB9m1hD3B", "m1N8vtxAtiD", "0OYDTbgdrtgr9rFtJFCT4MvdwnZYglyu"};
        A03();
        A06 = new RS(new C1268Tz[0]);
        A07 = N1.A0h(0);
        A05 = new RT();
    }

    public RS(C1268Tz... r3) {
        this.A02 = AbstractC07539k.A07(r3);
        this.A01 = r3.length;
        A02();
    }

    public static /* synthetic */ RS A00(Bundle r3) {
        ArrayList r4 = r3.getParcelableArrayList(A07);
        if (r4 != null) goto L7;
        return new RS(new C1268Tz[0]);
    L7:
        return new RS((C1268Tz[]) C1068Lt.A01(C1268Tz.A07, r4).toArray(new C1268Tz[0]));
    }

    private void A02() {
        int r5 = 0;
    L3:
        int i3 = this.A02.size();
        if (r5 >= i3) goto L17;
        int r4 = r5 + 1;
    L6:
        int i4 = this.A02.size();
        if (r4 >= i4) goto L16;
        boolean r3 = this.A02.get(r5).equals(this.A02.get(r4));
        String[] r6 = A04;
        String r7 = r6[0];
        String r8 = r6[5];
        int j3 = r7.charAt(23);
        int i5 = r8.charAt(23);
        if (j3 != i5) goto L11;
        String[] r9 = A04;
        r9[1] = "OaUuQcLcnGshcJMYkzCqCN2DspTcMkyf";
        r9[3] = "EIzHMAunraDOcgjXYUoXQzUwWy5yr8uP";
        if (r3 == false) goto L15;
        IllegalArgumentException r10 = new IllegalArgumentException(A01(0, 60, 44));
        MV.A08(A01(60, 15, 56), A01(0, 0, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), r10);
    L15:
        r4 = r4 + 1;
        goto L6
    L11:
        throw new RuntimeException();
    L16:
        r5 = r5 + 1;
        goto L3
    }

    public final int A04(C1268Tz r3) {
        int index = this.A02.indexOf(r3);
        if (index < 0) goto L5;
        return index;
    L5:
        return -1;
    }

    public final C1268Tz A05(int r3) {
        return this.A02.get(r3);
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L5;
        return true;
    L5:
        String[] r3 = A04;
        String r4 = r3[0];
        String r5 = r3[5];
        if (r4.charAt(23) != r5.charAt(23)) goto L8;
        String[] r7 = A04;
        r7[0] = "mi6i1C7pUp0AwcX8yxLD7WeY5ZX2gm87";
        r7[5] = "n7jobHx1WufBwwMu40rfALLYWmGr4Z4E";
        if (r6 != null) goto L12;
    L13:
        return false;
    L12:
        if (getClass() != r6.getClass()) goto L13;
        RS r8 = (RS) r6;
        if (this.A01 == r8.A01) goto L17;
    L19:
        return false;
    L17:
        if (this.A02.equals(r8.A02) == false) goto L19;
        return true;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L6;
        this.A00 = this.A02.hashCode();
    L6:
        return this.A00;
    }
}
