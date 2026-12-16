package com.google.crypto.tink.internal;

import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Asn1EncodingUtil {
    public static byte[] a(BigInteger r5) {
        byte[] r6 = r5.toByteArray();
        byte[] r3 = b(r6.length);
        byte[] r4 = new byte[(r3.length + 1) + r6.length];
        r4[0] = 2;
        System.arraycopy(r3, 0, r4, 1, r3.length);
        System.arraycopy(r6, 0, r4, r3.length + 1, r6.length);
        return r4;
    }

    private static byte[] b(int r4) {
        if (r4 <= 127) goto L5;
        int r3 = r4;
        int r5 = 0;
    L7:
        if (r3 <= 0) goto L9;
        r5 = r5 + 1;
        r3 = r3 >> 8;
        goto L7
    L9:
        byte[] r6 = new byte[r5 + 1];
        r6[0] = (byte) (r5 | 128);
    L10:
        if (r5 <= 0) goto L12;
        r6[r5] = (byte) (r4 & 255);
        r4 = r4 >> 8;
        r5 = r5 - 1;
        goto L10
    L12:
        return r6;
    L5:
        return new byte[]{(byte) r4};
    }

    public static byte[] c(byte[] r5) {
        byte[] r3 = b(r5.length);
        byte[] r4 = new byte[(r3.length + 1) + r5.length];
        r4[0] = 4;
        System.arraycopy(r3, 0, r4, 1, r3.length);
        System.arraycopy(r5, 0, r4, r3.length + 1, r5.length);
        return r4;
    }

    public static byte[] d(List r5) {
        Iterator r3 = r5.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + ((byte[]) r3.next()).length;
        goto L4
    L6:
        byte[] r6 = b(r4);
        byte[] r7 = new byte[(r6.length + 1) + r4];
        r7[0] = 48;
        System.arraycopy(r6, 0, r7, 1, r6.length);
        int r8 = r6.length + 1;
        Iterator r9 = r5.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        byte[] r10 = (byte[]) r9.next();
        System.arraycopy(r10, 0, r7, r8, r10.length);
        r8 = r8 + r10.length;
        goto L8
    L10:
        return r7;
    }
}
