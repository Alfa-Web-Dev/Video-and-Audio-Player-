package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1905hz {
    public static byte[] A00;

    static {
        A01();
    }

    public /* synthetic */ C1905hz(AbstractC05801h r3) {
        this();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 83);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{56, 47, 34, 59, 43};
    }

    public C1905hz() {
    }

    @JvmStatic
    public final EnumC1901hv A02(String r4) {
        C1g.A09(r4, A00(0, 5, 29));
        Iterator<EnumC1901hv> r3 = EnumC1901hv.A02().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        EnumC1901hv r5 = r3.next();
        if (C1g.A0C(r5.A05(), r4) == false) goto L4;
    L8:
        return r5;
    L9:
        r5 = null;
        goto L8
    }
}
