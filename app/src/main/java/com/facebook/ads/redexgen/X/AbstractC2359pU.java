package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSize;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2359pU {
    public static byte[] A00;
    public static String[] A01;
    public static final Map<EnumC2266nw, EnumC2267nx> A02 = null;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 25);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A00 = new byte[]{125, 95, 80, 25, 74, 30, 93, 76, 91, 95, 74, 91, 30, 127, 90, 109, 87, 68, 91, 30, 75, 77, 87, 80, 89, 30, 74, 86, 87, 77, 30, 73, 87, 90, 74, 86, 30, 95, 80, 90, 30, 86, 91, 87, 89, 86, 74, 16, 115, 72, 77, 72, 73, 81, 72, 6, 103, 66, 117, 79, 92, 67, 6, 82, 95, 86, 67, 8};
    }

    static {
        A01 = new String[]{"gFe3mTVqEc", "o3XICwck3thy8t5khkuFfgIyTYcE10rb", "CXZamXhEArpjjLRWzP01hTJHhdHKIPhL", "oFEH5ENhqq8Jzm18l75xaKQx7AXJNwzV", "R1QKRY6v8stJjzPTGoE1sFm3d511QSKK", "fRlItu1oZcW1vgjv2TfsauDW1x1gg146", "rMZj8KW6uJSswCV0wJ61u4oJuHgPLcpr", "VRcOG4k1oxgWu574CIBxVkEWQ"};
        A07();
        A02 = new HashMap();
        A02.put(EnumC2266nw.A08, EnumC2267nx.A0C);
        A02.put(EnumC2266nw.A06, EnumC2267nx.A0E);
        A02.put(EnumC2266nw.A05, EnumC2267nx.A0D);
    }

    public static AdSize A00(EnumC2266nw r3) {
        return AdSize.fromWidthAndHeight(r3.A04(), r3.A03());
    }

    public static AdSize A01(EnumC2267nx r3) {
        Iterator<Map.Entry<EnumC2266nw, EnumC2267nx>> r4 = A02.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<EnumC2266nw, EnumC2267nx> r5 = r4.next();
        if (r5.getValue() != r3) goto L4;
        return A00(r5.getKey());
    L9:
        AdSize r6 = AdSize.BANNER_320_50;
        if (A01[2].charAt(13) != 'L') goto L12;
        String[] r7 = A01;
        r7[3] = "8yxIcOBY3dyXYw8tx9RnPYEelWv3PiEU";
        r7[5] = "RuT7gwLbx9UlwnZGushHq4GsGVsr9kdh";
        return r6;
    L12:
        throw new RuntimeException();
    }

    public static EnumC2266nw A02(int r3) {
        switch(r3) {
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 100: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException(A06(48, 20, 63));
    L6:
        return EnumC2266nw.A07;
    L8:
        return EnumC2266nw.A08;
    L10:
        return EnumC2266nw.A06;
    L12:
        return EnumC2266nw.A05;
    L14:
        return EnumC2266nw.A04;
    }

    public static EnumC2266nw A03(int r3, int r4) {
        if (EnumC2266nw.A07.A03() != r4) goto L13;
        if (EnumC2266nw.A07.A04() != r3) goto L13;
        EnumC2266nw r5 = EnumC2266nw.A07;
        if (A01[2].charAt(13) != 'L') goto L9;
        String[] r6 = A01;
        r6[4] = "oPyqycdUDaMLkpnFUSD1lOVVut5Ak4ux";
        r6[6] = "t44MnsVi8idfM7jbHI01veBsrnLqKP4H";
        return r5;
    L9:
        throw new RuntimeException();
    L13:
        if (EnumC2266nw.A04.A03() != r4) goto L19;
        if (EnumC2266nw.A04.A04() != r3) goto L19;
        return EnumC2266nw.A04;
    L19:
        if (EnumC2266nw.A05.A03() != r4) goto L29;
        if (EnumC2266nw.A05.A04() != r3) goto L29;
        EnumC2266nw r7 = EnumC2266nw.A05;
        if (A01[1].charAt(1) == 'd') goto L27;
        String[] r8 = A01;
        r8[4] = "zTuOoFSTcjvo6siKnZ91TQqR6FN8Kxgy";
        r8[6] = "bIxUq8CGRMwo1zGvdui1T5X5wsDAfXTH";
        return r7;
    L27:
        throw new RuntimeException();
    L29:
        if (EnumC2266nw.A06.A03() != r4) goto L35;
        if (EnumC2266nw.A06.A04() != r3) goto L35;
        return EnumC2266nw.A06;
    L35:
        if (EnumC2266nw.A08.A03() != r4) goto L41;
        if (EnumC2266nw.A08.A04() != r3) goto L41;
        return EnumC2266nw.A08;
    L41:
        throw new IllegalArgumentException(A06(0, 48, 39));
    }

    public static EnumC2266nw A04(AdSize r3) {
        return A03(r3.getWidth(), r3.getHeight());
    }

    public static EnumC2267nx A05(EnumC2266nw r3) {
        EnumC2267nx adTemplate = A02.get(r3);
        if (adTemplate != null) goto L10;
        EnumC2267nx r4 = EnumC2267nx.A0F;
        if (A01[1].charAt(1) == 'd') goto L9;
        String[] r5 = A01;
        r5[3] = "UG6JCyDXDBzWMb76AfK0hQ3l3bgkgswO";
        r5[5] = "9YhmwLNWXnVy8pTRO5fFllqJZ4ALiPvn";
        return r4;
    L9:
        throw new RuntimeException();
    L10:
        return adTemplate;
    }
}
