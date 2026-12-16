package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JJ<T> implements InterfaceC1853h7<T> {
    public static byte[] A02;
    public static String[] A03;
    public int A00;
    public final Object[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        String[] r9 = A03;
        String r10 = r9[4];
        String r11 = r9[7];
        if (r10.length() == r11.length()) goto L9;
        A03[5] = "P1E265Ge3cQ";
        r7[r8] = (byte) ((r3 ^ r6) ^ 106);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A02 = new byte[]{44, 1, 31, 8, 12, 9, 20, 77, 4, 3, 77, 25, 5, 8, 77, 29, 2, 2, 1, 76, 76, 112, 125, 56, 117, 121, 96, 56, 104, 119, 119, 116, 56, 107, 113, 98, 125, 56, 117, 109, 107, 108, 56, 122, 125, 56, 38, 56, 40};
    }

    static {
        A03 = new String[]{"pRcBA4OWefysSNzvRxIkpBVTVwfc3AVE", "RPn4qv0f1UarsEXGS1XogTnrbpEJEmnV", "xmsaI0t9E", "ZcBN", "DIlRoYRb", "oKMZSswBXiC", "UEhtJ1eDnORTZ2wzgc9obnj9WqOhgFHK", "4xQT2X5Ea9Pr"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JJ != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    public JJ(int r4) {
        if (r4 <= 0) goto L7;
        this.A01 = new Object[r4];
        return;
    L7:
        throw new IllegalArgumentException(A00(20, 29, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JJ != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    private boolean A02(T r6) {
        int r4 = 0;
    L3:
        int i3 = this.A00;
        if (r4 >= i3) goto L14;
        Object r3 = this.A01[r4];
        String[] r5 = A03;
        String r7 = r5[2];
        String r8 = r5[3];
        int r9 = r7.length();
        int i4 = r8.length();
        if (r9 == i4) goto L13;
        String[] r10 = A03;
        r10[4] = "IsiBXNP8";
        r10[7] = "yZIlFrLQCuaZ";
        if (r3 == r6) goto L9;
        r4 = r4 + 1;
        goto L3
    L9:
        return true;
    L13:
        throw new RuntimeException();
    L14:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JJ != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1853h7
    @Nullable
    public T A3X() {
        if (this.A00 <= 0) goto L6;
        int r3 = this.A00 - 1;
        T r4 = (T) this.A01[r3];
        this.A01[r3] = null;
        this.A00--;
        return r4;
    L6:
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JJ != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1853h7
    public boolean AIu(T r4) {
        if (A02(r4) == true) goto L11;
        if (this.A00 >= this.A01.length) goto L8;
        this.A01[this.A00] = r4;
        this.A00++;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalStateException(A00(0, 20, 7));
    }
}
