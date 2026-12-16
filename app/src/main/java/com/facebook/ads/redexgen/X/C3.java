package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C3 implements InterfaceC1911i5 {
    public static byte[] A01;
    public static String[] A02;
    public final C1915i9 A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A02;
        if (r9[2].charAt(6) != r9[0].charAt(6)) goto L6;
        A02[5] = "r8wF";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 57);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {30, 35, 41, 26, 39, 22, 24, 41, 30, 43, 26, -8, 22, 39, 25, -2, 35, 27, 36};
        if (A02[1].charAt(9) != 'g') goto L5;
        String[] r4 = A02;
        r4[3] = "VIYCWdXm4TA11vruTJz60e8scrJTgHDz";
        r4[6] = "srnAvO6BvH8twjiZ0JA6fwlDf4zn1yep";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"v5eiq5orQ63mjFn9Ab0xa5hfEt7dVNGs", "GMa9Std1SgwhnqBjupiNZjPVh9G1tahW", "b7jzSYoVv0MCbhy8LuFi2cIYMwqTErso", "atsYm2Lmjuth32CZCVF5cWr6gK32cW43", "LWmjOPy3yc9gDkFg3Mwfy8jPueKDhZoG", "V2GkfKfoO69T6BtDY6bk6DvF6FD5Reg", "9MXbHwoY1oDOACaQooDrI18eOuBIdJFZ", "BO4SfdT76rtaAZQZgdLRkcRu0"};
        A01();
    }

    public C3(C1915i9 r4) {
        C1g.A09(r4, A00(0, 19, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final List<C1915i9> A7q() {
        return AbstractC05831r.A0E(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final int A8p() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final int A97() {
        return 2;
    }
}
