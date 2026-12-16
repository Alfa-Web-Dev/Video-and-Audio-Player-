package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1641de extends Enum<EnumC1641de> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1641de[] A02 = null;
    public static final EnumC1641de A03 = null;
    public static final EnumC1641de A04 = null;
    public static final EnumC1641de A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 53);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{66, 69, 64, 65, 91, 75, 81, 80, 91, 75, 74, 91, 84, 72, 69, 93, 101, 98, 122, 127, 101, 110, 96, 105, 5, 26, 0, 26, 17, 31, 22};
    }

    static {
        A01 = new String[]{"7GN8MrenydislHWBBPReIB", "P5", "QDtKUFo4Pv7jZ7qumv108KMzWf6HrSMn", "iim9AI0VqZedzbhMlrV0qDo4YMl61NlV", "LtGcJkDv8PpKzGxu4pknm0pyAahoAI9h", "Z7tecEc8tS2JrzNmQM0R9CjEnjCb6ksC", "JuvL09EyJViLP4nPFPxPBzJM00GhcqAu", "kQTCJlS50BSCbahTVqCDmy8LW1L9RVvG"};
        A01();
        A05 = new EnumC1641de(A00(24, 7, 102), 0);
        A04 = new EnumC1641de(A00(16, 8, 25), 1);
        A03 = new EnumC1641de(A00(0, 16, 49), 2);
        A02 = A02();
    }

    public EnumC1641de(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1641de[] A02() {
        return new EnumC1641de[]{A05, A04, A03};
    }

    public static EnumC1641de valueOf(String r3) {
        return (EnumC1641de) Enum.valueOf(EnumC1641de.class, r3);
    }

    public static EnumC1641de[] values() {
        Object r3 = A02.clone();
        String[] r4 = A01;
        String r5 = r4[1];
        String r6 = r4[0];
        if (r5.length() == r6.length()) goto L7;
        A01[3] = "fXviZ9AMoZT5h2KBZwjslTMVyIobOTux";
        return (EnumC1641de[]) r3;
    L7:
        throw new RuntimeException();
    }
}
