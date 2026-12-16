package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C07649v<F, T> extends VU<F> implements Serializable {
    public static byte[] A02;
    public static final long serialVersionUID = 0;
    public final InterfaceC1322Wg<F, ? extends T> A00;
    public final VU<T> A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{109, 21, 84, 85, 105, 94, 72, 78, 87, 79, 116, 93, 19};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object object) {
        if (object != this) goto L6;
        return true;
    L6:
        if ((object instanceof C07649v) == false) goto L13;
        C07649v r4 = (C07649v) object;
        if (this.A00.equals(r4.A00) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.A01.equals(r4.A01) == false) goto L12;
        return true;
    L13:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9v != com.google.common.collect.ByFunctionOrdering<F, T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VU != com.google.common.collect.Ordering<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wg != com.google.common.base.Function<F, ? extends T> */
    public C07649v(InterfaceC1322Wg<F, ? extends T> function, VU<T> ordering) {
        this.A00 = (InterfaceC1322Wg) WZ.A04(function);
        this.A01 = (VU) WZ.A04(ordering);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9v != com.google.common.collect.ByFunctionOrdering<F, T> */
    @Override // com.facebook.ads.redexgen.X.VU, java.util.Comparator
    public final int compare(@ParametricNullness F r4, @ParametricNullness F r5) {
        return this.A01.compare(this.A00.A4c(r4), this.A00.A4c(r5));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9v != com.google.common.collect.ByFunctionOrdering<F, T> */
    public final int hashCode() {
        return A5.A00(new Object[]{this.A00, this.A01});
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9v != com.google.common.collect.ByFunctionOrdering<F, T> */
    public final String toString() {
        return this.A01 + A00(1, 12, 54) + this.A00 + A00(0, 1, 73);
    }
}
