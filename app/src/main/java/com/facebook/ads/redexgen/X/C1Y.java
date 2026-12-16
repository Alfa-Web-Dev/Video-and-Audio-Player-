package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C1Y {
    public static byte[] A00;

    static {
        A09();
    }

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A00 = new byte[]{25, 81, 77, 76, 86, 27};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void A0A(Appendable r3, T r4, InterfaceC05610m<? super T, ? extends CharSequence> r5) {
        C1g.A09(r3, A08(0, 6, 6));
        if (r5 == null) goto L6;
        r3.append(r5.AB1(r4));
        return;
    L6:
        if (r4 != 0) goto L10;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L12;
        r3.append((CharSequence) r4);
        return;
    L12:
        if ((r4 instanceof Character) == false) goto L14;
        r3.append(((Character) r4).charValue());
        return;
    L14:
        r3.append(r4.toString());
        return;
    L10:
        r6 = r4 instanceof CharSequence;
        goto L8
    }
}
