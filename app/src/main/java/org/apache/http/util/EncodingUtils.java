package org.apache.http.util;

/* JADX INFO: loaded from: classes7.dex */
public final class EncodingUtils {
    private EncodingUtils() {
    }

    public static byte[] getAsciiBytes(String r3) {
        if (r3 == null) goto L8;
        return r3.getBytes("US-ASCII");
    L6:
        throw new Error("HttpClient requires ASCII support");
    L8:
        throw new IllegalArgumentException("Parameter may not be null");
    }

    public static String getAsciiString(byte[] r3, int r4, int r5) {
        if (r3 == null) goto L8;
        return new String(r3, r4, r5, "US-ASCII");
    L6:
        throw new Error("HttpClient requires ASCII support");
    L8:
        throw new IllegalArgumentException("Parameter may not be null");
    }

    public static byte[] getBytes(String r3, String r4) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r4.length() == 0) goto L11;
        return r3.getBytes(r4);
    L9:
        return r3.getBytes();
    L11:
        throw new IllegalArgumentException("charset may not be null or empty");
    L13:
        throw new IllegalArgumentException("data may not be null");
    }

    public static String getString(byte[] r3, int r4, int r5, String r6) {
        if (r3 == null) goto L13;
        if (r6 == null) goto L11;
        if (r6.length() == 0) goto L11;
        return new String(r3, r4, r5, r6);
    L9:
        return new String(r3, r4, r5);
    L11:
        throw new IllegalArgumentException("charset may not be null or empty");
    L13:
        throw new IllegalArgumentException("Parameter may not be null");
    }

    public static String getAsciiString(byte[] r3) {
        if (r3 == null) goto L6;
        return getAsciiString(r3, 0, r3.length);
    L6:
        throw new IllegalArgumentException("Parameter may not be null");
    }

    public static String getString(byte[] r3, String r4) {
        if (r3 == null) goto L6;
        return getString(r3, 0, r3.length, r4);
    L6:
        throw new IllegalArgumentException("Parameter may not be null");
    }
}
