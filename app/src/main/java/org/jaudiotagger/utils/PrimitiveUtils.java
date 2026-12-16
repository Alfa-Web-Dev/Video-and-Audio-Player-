package org.jaudiotagger.utils;

/* JADX INFO: loaded from: classes6.dex */
public class PrimitiveUtils {
    public PrimitiveUtils() {
    }

    public static int safeLongToInt(long r3) {
        if (r3 < (-2147483648L)) goto L9;
        if (r3 > 2147483647L) goto L9;
        return (int) r3;
    L9:
        throw new IllegalArgumentException(r3 + " cannot be cast to int without changing its value.");
    }
}
