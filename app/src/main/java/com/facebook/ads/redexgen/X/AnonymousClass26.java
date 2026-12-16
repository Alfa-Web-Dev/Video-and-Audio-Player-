package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class AnonymousClass26<A, B> implements Serializable {
    public static byte[] A02;
    public final A A00;
    public final B A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 59);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{88, 84};
    }

    public final A A02() {
        return this.A00;
    }

    public final B A03() {
        return this.A01;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnonymousClass26) == true) goto L8;
        return false;
    L8:
        AnonymousClass26 r6 = (AnonymousClass26) r5;
        if (C1g.A0C(this.A00, r6.A00) == true) goto L12;
        return false;
    L12:
        if (C1g.A0C(this.A01, r6.A01) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = 0;
        if (this.A00 != null) goto L10;
        int r4 = 0;
    L5:
        int r5 = r4 * 31;
        if (this.A01 == null) goto L8;
        r3 = this.A01.hashCode();
    L8:
        return r5 + r3;
    L10:
        r4 = this.A00.hashCode();
        goto L5
    }

    public AnonymousClass26(A r3, B r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public final String toString() {
        return '(' + this.A00 + A00(0, 2, 79) + this.A01 + ')';
    }
}
