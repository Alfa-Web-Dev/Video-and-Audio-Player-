package cz.msebera.android.httpclient.util;

import cz.msebera.android.httpclient.Consts;

/* JADX INFO: loaded from: classes6.dex */
public final class EncodingUtils {
    private EncodingUtils() {
    }

    public static byte[] getAsciiBytes(String r3) {
        Args.notNull(r3, "Input");
        return r3.getBytes(Consts.ASCII);
    }

    public static String getAsciiString(byte[] r3, int r4, int r5) {
        Args.notNull(r3, "Input");
        return new String(r3, r4, r5, Consts.ASCII);
    }

    public static byte[] getBytes(String r3, String r4) {
        Args.notNull(r3, "Input");
        Args.notEmpty(r4, "Charset");
        return r3.getBytes(r4);
    L6:
        return r3.getBytes();
    }

    public static String getString(byte[] r3, int r4, int r5, String r6) {
        Args.notNull(r3, "Input");
        Args.notEmpty(r6, "Charset");
        return new String(r3, r4, r5, r6);
    L6:
        return new String(r3, r4, r5);
    }

    public static String getAsciiString(byte[] r3) {
        Args.notNull(r3, "Input");
        return getAsciiString(r3, 0, r3.length);
    }

    public static String getString(byte[] r3, String r4) {
        Args.notNull(r3, "Input");
        return getString(r3, 0, r3.length, r4);
    }
}
