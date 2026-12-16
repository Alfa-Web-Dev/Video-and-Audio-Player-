package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1387Yx {
    public static int A00(Q3 r3, byte[] r4, int r5, int r6) throws IOException {
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L6;
        int totalBytesPeeked = r6 - r7;
        int bytesPeeked = r3.AI6(r4, r5 + r7, totalBytesPeeked);
        if (bytesPeeked == (-1)) goto L6;
        r7 = r7 + bytesPeeked;
    L6:
        return r7;
    }

    @Pure
    public static void A01(boolean r3, String r4) throws L9 {
        if (r3 == false) goto L5;
        return;
    L5:
        throw L9.A01(r4, null);
    }

    public static boolean A02(Q3 r3, int r4) throws IOException {
        r3.ALM(r4);     // Catch: EOFException -> L3
        return true;
    L3:
        return false;
    }

    public static boolean A03(Q3 r3, byte[] r4, int r5, int r6) throws IOException {
        r3.readFully(r4, r5, r6);     // Catch: EOFException -> L3
        return true;
    L3:
        return false;
    }

    public static boolean A04(Q3 r3, byte[] r4, int r5, int r6, boolean r7) throws IOException {
        return r3.AI8(r4, r5, r6, r7);
    L4:
        e = move-exception;
        if (r7 == false) goto L8;
        return false;
    L8:
        throw e;
    }
}
