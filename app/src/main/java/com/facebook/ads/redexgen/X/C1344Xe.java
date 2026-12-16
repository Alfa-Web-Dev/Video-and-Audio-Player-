package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1344Xe {
    public static byte[] A02;
    public static String[] A03;
    public final String A00;
    public final String A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 67;
        String[] r9 = A03;
        String r10 = r9[0];
        String r11 = r9[7];
        if (r10.charAt(0) == r11.charAt(0)) goto L9;
        A03[1] = "5nMJwc7N0f";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A02 = new byte[]{77, 115, 84, 73, 67, 75, 69, 82, 97, 83, 83, 69, 84, 105, 68, 89, 103, 64, 93, 87, 95, 81, 70, 96, 77, 68, 81};
    }

    static {
        A03 = new String[]{"YMyukGOZbElzYCjXswiDasEnRUtQuAqy", "JnVs1XQ6w91", "NsTJUgSwloTuhweQ5ivOL2wOLZzbzgff", "VAH1kqIZVJnfwmSiKCDdiZaRqhNQ1XLZ", "NLmrBkjBx0Hyu", "ljpN0VclCovmUpo6ImdBt", "bpuRdzSpwxjKrXfgwcnzsCSb7A4SkKum", "1ExyBUrzeSL54Qw63WkKw8rE2Y6GRgHz"};
        A01();
    }

    public C1344Xe(String r4, String r5) {
        C1g.A09(r4, A00(15, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        C1g.A09(r5, A00(0, 15, 99));
        this.A01 = r4;
        this.A00 = r5;
    }
}
