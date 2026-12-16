package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1300Vh {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @ParametricNullness
    public static <T> T A00(@ParametricNullness Iterable<? extends T> r3, T r4) {
        return (T) AbstractC1298Vf.A06(r3.iterator(), r4);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T> boolean A02(Iterable<T> iterable, WW<? super T> predicate) {
        return AbstractC1298Vf.A0B(iterable.iterator(), predicate);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T> boolean A03(Iterable<T> removeFrom, WW<? super T> predicate) {
        if ((removeFrom instanceof RandomAccess) == false) goto L9;
        if ((removeFrom instanceof List) == false) goto L9;
        return A04((List) removeFrom, (WW) WZ.A04(predicate));
    L9:
        return AbstractC1298Vf.A0C(removeFrom.iterator(), predicate);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> void A01(List<T> list, WW<? super T> predicate, int to, int from) {
        int r3 = list.size() - 1;
    L3:
        if (r3 <= from) goto L8;
        if (predicate.A4d(list.get(r3)) == false) goto L7;
        list.remove(r3);
    L7:
        r3 = r3 - 1;
        goto L3
    L8:
        int n3 = from - 1;
    L9:
        if (n3 < to) goto L11;
        list.remove(n3);
        n3 = n3 - 1;
        goto L9
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> boolean A04(List<T> list, WW<? super T> predicate) {
        int r4 = 0;
        int r3 = 0;
    L3:
        int from = list.size();
        if (r4 >= from) goto L15;
        T r5 = list.get(r4);
        if (predicate.A4d(r5) == true) goto L10;
        if (r4 > r3) goto L19;
    L9:
        r3 = r3 + 1;     // Catch: IllegalArgumentException -> L11 UnsupportedOperationException -> L13
        goto L10
    L19:
        list.set(r3, r5);     // Catch: IllegalArgumentException -> L11 UnsupportedOperationException -> L13
    L11:
        A01(list, predicate, r3, r4);
        return true;
    L13:
        A01(list, predicate, r3, r4);
        return true;
    L10:
        r4 = r4 + 1;     // Catch: IllegalArgumentException -> L11 UnsupportedOperationException -> L13
        goto L3
    L15:
        int from2 = list.size();
        list.subList(r3, from2).clear();
        if (r4 == r3) goto L18;
        return true;
    L18:
        return false;
    }
}
