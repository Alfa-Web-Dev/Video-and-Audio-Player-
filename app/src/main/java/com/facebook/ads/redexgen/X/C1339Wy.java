package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1339Wy {
    public static byte[] A00;
    public static String[] A01;
    public static final C1339Wy A02 = null;
    public static final Map<XA, Boolean> A03 = null;
    public static final Map<X3, Integer> A04 = null;
    public static final Map<EnumC1340Wz, Long> A05 = null;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[4].length() != 8) goto L6;
        A01[0] = "Wxb8869CUA3PW7Pka76CxSNnrhCrgYel";
        if (r7 >= r8) goto L15;
        int r9 = (r3[r7] - r6) + NetError.ERR_PROXY_AUTH_REQUESTED;
        String[] r10 = A01;
        String r11 = r10[7];
        String r12 = r10[5];
        if (r11.charAt(29) == r12.charAt(29)) goto L13;
        String[] r13 = A01;
        r13[1] = "NXEgAqXZpHN6WJo4cWO5I5jR2jnCkkNq";
        r13[3] = "N52oFcNKMlMo0DuF5mHkzzMPiX7VPgn1";
        r3[r7] = (byte) r9;
        r7 = r7 + 1;
        goto L3
    L13:
        throw new RuntimeException();
    L15:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        byte[] r3 = {-13, 6, 18, 22, 10, 19, 6, 5, -63, 23, 2, 13, 22, 6, -63, 24, 2, 20, -63, 15, 22, 13, 13, -49, 37, 32, 23, 34, 17, 20, 21, -7, 20, 21, 30, 36, 25, 22, 25, 21, 34};
        String[] r4 = A01;
        String r5 = r4[1];
        String r6 = r4[3];
        if (r5.charAt(0) != r6.charAt(0)) goto L5;
        String[] r7 = A01;
        r7[1] = "NmsikXUzAO8QGJXdreecvw5A7J7m0GR9";
        r7[3] = "NdfzphoOqiw5xnhYShAlCS4F0fmh1hmh";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"0jExEk3vUyUPDq2mXs9i7CjDAbMzMZ1V", "N2n5XiOjQGU5khKoAGptGx4mwB0u8DRu", "resp06pXrpgrV6CIpEQDGv5j1qPgZGdx", "NMJj0cg3gGeCUywRgatE5qc85hbhTF7H", "WmMiqOFk", "tPnLiNRq1Ash1dzEMf1RNf7rxIM2vZlD", "a2DU8xzS9MiI9kTeMeBg6CGRquwdJWvb", "qCwF4vW7JFuDlchxEU53PHpfD0dNOWKs"};
        A02();
        A02 = new C1339Wy();
        A03 = new EnumMap(XA.class);
        A04 = new EnumMap(X3.class);
        A05 = new EnumMap(EnumC1340Wz.class);
        XA[] r3 = XA.values();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        A03.put(r3[r6], false);
        r6 = r6 + 1;
        goto L3
    L5:
        X3[] r7 = X3.values();
        int r8 = r7.length;
        int r9 = 0;
    L6:
        if (r9 >= r8) goto L8;
        A04.put(r7[r9], -1);
        r9 = r9 + 1;
        goto L6
    L8:
        EnumC1340Wz[] r10 = EnumC1340Wz.values();
        int r11 = r10.length;
    L9:
        if (r5 >= r11) goto L11;
        A05.put(r10[r5], -1L);
        r5 = r5 + 1;
        goto L9
    L11:
        A03.put(XA.A0f, true);
        A03.put(XA.A0V, true);
        A03.put(XA.A2M, true);
        A03.put(XA.A1a, true);
        A04.put(X3.A06, 100);
    }

    public C1339Wy() {
    }

    @JvmStatic
    public static final int A00(X3 r3) {
        C1g.A09(r3, A01(24, 17, 49));
        Integer r4 = A04.get(r3);
        if (r4 == null) goto L7;
        return r4.intValue();
    L7:
        throw new IllegalStateException(A01(0, 24, 34).toString());
    }

    @JvmStatic
    public static final boolean A03(XA r3) {
        C1g.A09(r3, A01(24, 17, 49));
        return C1g.A0C(true, A03.get(r3));
    }
}
