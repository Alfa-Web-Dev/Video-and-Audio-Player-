package com.facebook.ads.redexgen.X;

import com.google.common.base.ParametricNullness;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import javax.annotation.CheckForNull;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class A4<T> implements WW<T>, Serializable {
    public static byte[] A01;
    public static final long serialVersionUID = 0;
    public final List<? extends WW<? super T>> A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_NO_RENEGOTIATION);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{71, 84, 74};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    public A4(List<? extends WW<? super T>> components) {
        this.A00 = components;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    public /* synthetic */ A4(List r3, WP r4) {
        this(r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    @Override // com.facebook.ads.redexgen.X.WW
    public final boolean A4d(@ParametricNullness T t2) {
        int r3 = 0;
    L3:
        int i3 = this.A00.size();
        if (r3 >= i3) goto L10;
        if (this.A00.get(r3).A4d(t2) == false) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return false;
    L10:
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<?> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    public final boolean equals(@CheckForNull Object obj) {
        if ((obj instanceof A4) == true) goto L5;
        return false;
    L5:
        return this.A00.equals(((A4) obj).A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    public final int hashCode() {
        return this.A00.hashCode() + 306654252;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A4 != com.google.common.base.Predicates$AndPredicate<T> */
    public final String toString() {
        return WF.A03(A00(0, 3, 107), this.A00);
    }
}
