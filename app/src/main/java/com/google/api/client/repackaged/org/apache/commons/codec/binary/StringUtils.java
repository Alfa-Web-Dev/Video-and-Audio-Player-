package com.google.api.client.repackaged.org.apache.commons.codec.binary;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes4.dex */
public class StringUtils {
    public static byte[] a(String r3, String r4) {
        if (r3 != null) goto L10;
        return null;
    L10:
        return r3.getBytes(r4);
    L7:
        e = move-exception;
        throw c(r4, e);
    }

    public static byte[] b(String r3) {
        return a(r3, "UTF-8");
    }

    private static IllegalStateException c(String r3, UnsupportedEncodingException r4) {
        return new IllegalStateException(r3 + ": " + r4);
    }

    public static String d(byte[] r3, String r4) {
        if (r3 != null) goto L10;
        return null;
    L10:
        return new String(r3, r4);
    L7:
        e = move-exception;
        throw c(r4, e);
    }

    public static String e(byte[] r3) {
        return d(r3, "UTF-8");
    }
}
