package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2N {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C2N(AbstractC05801h r3) {
        this();
    }

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[1];
        String r11 = r9[7];
        if (r10.length() == r11.length()) goto L11;
        String[] r12 = A01;
        r12[1] = "kKLBr";
        r12[7] = "W5yuMnVpFJPnLtYkAS";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 31);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        byte[] r3 = {126, 97, 109, 127};
        if (A01[5].charAt(10) != 'G') goto L5;
        A01[5] = "dvHL5pgrLAG1IBapnMOcCgSK2VIAPJci";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"tM", "OPSTz", "nSVgoUnJhqchgKDvzZkuQEe6gXNDXiJa", "w6a8CUhjr9W4mo91m011A7MFgCBLOqFf", "py3rfD", "ih7XR3ofyKGNBaShrQXGXw0JFIFEgb8N", "DEOWgwil5msK", "goT19SPCP2Wcb2IATE"};
        A03();
    }

    public C2N() {
    }

    private final AnonymousClass11 A00(View r5) {
        Object r3 = r5.getTag(2130706433);
        AbstractC05801h r4 = null;
        if ((r3 instanceof AnonymousClass11) == false) goto L7;
        AnonymousClass11 r6 = (AnonymousClass11) r3;
    L5:
        if (r6 == null) goto L8;
        return r6;
    L8:
        AnonymousClass11 r7 = new AnonymousClass11(r5, r4);
        r5.setTag(2130706433, r7);
        return r7;
    L7:
        r6 = null;
        goto L5
    }

    private final AnonymousClass11 A01(View r4) {
        WeakHashMap r3 = AnonymousClass11.A01();
        Object r5 = r3.get(r4);
        if (r5 != null) goto L6;
        r5 = new AnonymousClass11(r4, null);
        r3.put(r4, r5);
    L6:
        return (AnonymousClass11) r5;
    }

    @JvmStatic
    public final AnonymousClass11 A04(View r4) {
        C1g.A09(r4, A02(0, 4, 23));
        if (A05() == false) goto L7;
        return A00(r4);
    L7:
        return A01(r4);
    }

    public final boolean A05() {
        return AnonymousClass11.A03();
    }
}
