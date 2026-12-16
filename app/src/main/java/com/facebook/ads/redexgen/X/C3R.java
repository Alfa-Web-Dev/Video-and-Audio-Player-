package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C3R extends AbstractC06083d {
    public static byte[] A00;
    public static String[] A01;
    public static final A6 A02 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] - r6;
        String[] r9 = A01;
        if (r9[0].length() == r9[4].length()) goto L9;
        A01[7] = "D2GoC68isE8fqKLx";
        r7[r8] = (byte) (r3 - 75);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{-77, -40, -47, -30, -67, -47, -28, -45, -40, -43, -30, -98, -34, -33, -34, -43, -104, -103};
        String[] r3 = A01;
        String r4 = r3[0];
        String r5 = r3[4];
        if (r4.length() == r5.length()) goto L7;
        String[] r6 = A01;
        r6[2] = "YQD1ADm9";
        r6[1] = "k98w40brX9MhaPvc3hWHAkkWhOwy";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"TB3w", "A6vQw3N0vI6qCYn8umiCCWw7EEW5", "jhudRQwL", "VsLv9h3htjMp3pv", "sSJ8pC", "Yus348b0XK65C7Y", "AQ5cSW3HhZZpAb6Cwtui8tsxRbQsPCp9", "lLw0OBgM5QBnJzCi"};
        A01();
        A02 = new C3R();
    }

    public C3R() {
        final String r3 = A00(0, 18, 37);
        super(r3);
    }

    @Override // com.facebook.ads.redexgen.X.A6
    public final int A08(CharSequence sequence, int start) {
        int length = sequence.length();
        WZ.A01(start, length);
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.A6
    public final boolean A09(char c3) {
        return false;
    }
}
