package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2U {
    public static byte[] A03;
    public static String[] A04;
    public final C2V A00;
    public final Long A01;
    public final Map<String, C2V> A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 51);
        if (A04[7].length() == 30) goto L9;
        A04[7] = "FZLXdY905ya3ncLppmzo";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A03 = new byte[]{-21, -16, -15, -12, -20, -50, -3, -12, -12, -34, -15, -19, -1, -51, -20, -17, -19, -37, -4, -23, -4, -19, -5, -54, 1, -47, -10, -4, -19, -6, -10, -23, -12, -45, -19, 1, -96, -81, -90, -90, -112, -93, -97, -79, 127, -98, -95, -97, -115, -82, -101, -82, -97};
    }

    static {
        A04 = new String[]{"DNt4kWaTJgBtEZhcRaG6gWsx0aE29", "V5rxkr4Dm1WNpPUrhcfVUSsv", "fiK5hWNfgss21J5SkxOoY9gexdh1prSq", "7xWl8g0mpuUkV", "stKCDhEXmwOo39l8SVv6hNYAbR2", "gzEdphkWLPsNsTZ", "DpAQvr3on7HrxNbWsdt5eTfO", "AlV"};
        A01();
    }

    public C2U(C2V r4, Map<String, C2V> r5, Long r6) {
        C1g.A09(r4, A00(36, 17, 7));
        C1g.A09(r5, A00(0, 36, 85));
        this.A00 = r4;
        this.A02 = r5;
        this.A01 = r6;
    }

    public final C2V A02() {
        return this.A00;
    }

    public final Long A03() {
        return this.A01;
    }

    public final Map<String, C2V> A04() {
        return this.A02;
    }
}
