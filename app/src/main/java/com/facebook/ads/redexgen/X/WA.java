package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class WA {
    public static String[] A04;
    public final int A00;
    public final A6 A01;
    public final WC A02;
    public final boolean A03;

    static {
        A04 = new String[]{"GDF7LT9zaN1tQTqlfLNLfAIfOtG9s0hL", "1cIEi", "LEB4R7gs6bsfmRbxrEjZlrEpKVzBfHoW", "GRwMr", "vE3lOApuJipIWEcGhcTLuWUdfiSHNcaM", "VHJbobYshQpQJc84hdTVV33YzEjVEGH4", "BPjDLgO1rk9tBxxzuhgjx7EasFoI5ksj", "We4pisMx0yRYlbPFur3a9KCcHEHqNzeD"};
    }

    public WA(WC strategy) {
        this(strategy, false, A6.A03(), Integer.MAX_VALUE);
    }

    public WA(WC strategy, boolean omitEmptyStrings, A6 trimmer, int limit) {
        this.A02 = strategy;
        this.A03 = omitEmptyStrings;
        this.A01 = trimmer;
        this.A00 = limit;
    }

    public static /* synthetic */ int A00(WA r3) {
        return r3.A00;
    }

    public static /* synthetic */ A6 A01(WA r3) {
        return r3.A01;
    }

    public static WA A02(char separator) {
        return A03(A6.A02(separator));
    }

    public static WA A03(final A6 separatorMatcher) {
        WZ.A04(separatorMatcher);
        return new WA(new A3(separatorMatcher));
    }

    private Iterator<String> A04(CharSequence sequence) {
        return this.A02.ABT(this, sequence);
    }

    public static /* synthetic */ boolean A05(WA r3) {
        return r3.A03;
    }

    public final List<String> A06(CharSequence sequence) {
        WZ.A04(sequence);
        Iterator<String> r5 = A04(sequence);
        ArrayList r3 = new ArrayList();
    L3:
        boolean r4 = r5.hasNext();
        String[] r6 = A04;
        String r7 = r6[7];
        String r8 = r6[5];
        if (r7.charAt(8) == r8.charAt(8)) goto L11;
        String[] r9 = A04;
        r9[7] = "8TlqMoe7Qz8AAdZs3cRhuRffJeUXlyVi";
        r9[5] = "2lJKwnsTF8A7HJC30NZyYWaavFcWeBv2";
        if (r4 == false) goto L9;
        r3.add(r5.next());
        goto L3
    L9:
        return Collections.unmodifiableList(r3);
    L11:
        throw new RuntimeException();
    }
}
