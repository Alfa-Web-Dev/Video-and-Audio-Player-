package org.jaudiotagger.logging;

/* JADX INFO: loaded from: classes7.dex */
public class Hex {
    public Hex() {
    }

    public static String asDecAndHex(long r3) {
        return r3 + " (" + asHex(r3) + ")";
    }

    public static String asHex(long r3) {
        String r4 = Long.toHexString(r3);
        if (r4.length() != 1) goto L7;
        return "0x0" + r4;
    L7:
        return "0x" + r4;
    }

    public static String asHex(int r3) {
        return "0x" + Integer.toHexString(r3);
    }

    public static String asHex(byte r3) {
        return "0x" + Integer.toHexString(r3);
    }
}
