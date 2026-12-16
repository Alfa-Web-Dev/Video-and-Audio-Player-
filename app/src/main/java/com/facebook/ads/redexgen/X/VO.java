package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VO {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> A03(SortedSet<E> unfiltered, WW<? super E> predicate) {
        if ((unfiltered instanceof C9R) == false) goto L7;
        C9R r3 = (C9R) unfiltered;
        A4 r4 = WF.A00(r3.A00, predicate);
        return new C4P((SortedSet) r3.A01, r4);
    L7:
        return new C4P((SortedSet) WZ.A04(unfiltered), (WW) WZ.A04(predicate));
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 20);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <E> Set<E> A07(Set<E> unfiltered, WW<? super E> predicate) {
        if ((unfiltered instanceof SortedSet) == false) goto L11;
        SortedSet r3 = (SortedSet) unfiltered;
        if (A01[6].charAt(19) != 'E') goto L7;
        A01[3] = "0sbmWUWyQlmvjyhdy5fYSVjXpZvLd7HM";
        return A03(r3, predicate);
    L7:
        throw new RuntimeException();
    L11:
        if ((unfiltered instanceof C9R) == false) goto L15;
        C9R r4 = (C9R) unfiltered;
        A4 r5 = WF.A00(r4.A00, predicate);
        return new C9R((Set) r4.A01, r5);
    L15:
        return new C9R((Set) WZ.A04(unfiltered), (WW) WZ.A04(predicate));
    }

    public static void A08() {
        A00 = new byte[]{-63, -56, -63, -55, -63, -54, -48, -81, -63, -48, -77, -91, -76, 113, -106, -120, -105, 85};
    }

    static {
        A01 = new String[]{"68wwMGwwuUFZ7g", "YuqMrs0q8bp4a12qikFmL3Ppo7qMUl3U", "tgXT0NDQP1B5LdYDzd7ljLMJZIXRCBfq", "JYvrHCuVxf2igyaT3pTroE58b5otJbLk", "k4SPxrqQauFxqAecpvPyvyDf59kAhf", "SefJ0DPWhaxjxk", "uhVLOlB5oqEr7Urqve8EGpxWAEvJEWcG", "2koSenUzO6vra0m8ZZVJjXkgvntAKCJF"};
        A08();
    }

    public static int A00(Set<?> s3) {
        int r5 = 0;
        Iterator<?> r4 = s3.iterator();
    L3:
        boolean r3 = r4.hasNext();
        String[] r6 = A01;
        String r7 = r6[7];
        String r8 = r6[2];
        int r9 = r7.charAt(27);
        int hashCode = r8.charAt(27);
        if (r9 == hashCode) goto L14;
        A01[4] = "p1ZlUJQp6TLQJ3IHiykje0duJvjLZP";
        if (r3 == false) goto L12;
        Object r10 = r4.next();
        if (r10 == null) goto L11;
        int hashCode2 = r10.hashCode();
    L10:
        int hashCode3 = ~(r5 + hashCode2);
        r5 = ~hashCode3;
        goto L3
    L11:
        hashCode2 = 0;
        goto L10
    L12:
        return r5;
    L14:
        throw new RuntimeException();
    }

    public static <E> VP<E> A01(final Set<? extends E> set1, final Set<? extends E> set2) {
        WZ.A05(set1, A04(10, 4, 44));
        WZ.A05(set2, A04(14, 4, 15));
        return new C9T(set1, set2);
    }

    public static <E> VP<E> A02(final Set<E> set1, final Set<?> set2) {
        WZ.A05(set1, A04(10, 4, 44));
        WZ.A05(set2, A04(14, 4, 15));
        return new C9S(set1, set2);
    }

    public static <E> HashSet<E> A05() {
        return new HashSet();
    }

    public static <E> HashSet<E> A06(int expectedSize) {
        return new HashSet(AbstractC1294Vb.A00(expectedSize));
    }

    public static boolean A09(@CheckForNull Set<?> s3, Object object) {
        if (s3 != object) goto L6;
        return true;
    L6:
        if ((object instanceof Set) == false) goto L16;
        Set<?> s4 = (Set) object;
    L15:
        return false;
    L9:
        if (s3.size() != s4.size()) goto L13;
        if (s3.containsAll(s4) == false) goto L13;
        return true;
    L13:
        return false;
    L16:
        return false;
    }

    public static boolean A0A(Set<?> set, Collection<?> collection) {
        WZ.A04(collection);
        if (0 == 0) goto L7;
        throw new NullPointerException(A04(0, 10, 72));
    L7:
        if ((collection instanceof Set) == false) goto L13;
        if (collection.size() <= set.size()) goto L13;
        return AbstractC1298Vf.A0E(set.iterator(), collection);
    L13:
        return A0B(set, collection.iterator());
    }

    public static boolean A0B(Set<?> set, Iterator<?> iterator) {
        boolean r3 = false;
    L3:
        boolean changed = iterator.hasNext();
        if (changed == false) goto L6;
        boolean changed2 = set.remove(iterator.next());
        r3 = r3 | changed2;
        goto L3
    L6:
        return r3;
    }
}
