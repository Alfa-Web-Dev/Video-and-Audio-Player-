package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC07539k<E> extends AbstractC1304Vl<E> implements List<E>, RandomAccess {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final C9Q<Object> A02 = null;
    public static final long serialVersionUID = -889275714;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <E> AbstractC07539k<E> A05(Collection<? extends E> elements) {
        if ((elements instanceof AbstractC1304Vl) == false) goto L9;
        AbstractC07539k<E> r3 = ((AbstractC1304Vl) elements).A0J();
        if (r3.A0K() == true) goto L7;
        return r3;
    L7:
        return A06(r3.toArray());
    L9:
        return A08(elements.toArray());
    }

    public static String A0A(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 84);
        String[] r9 = A01;
        if (r9[1].charAt(21) == r9[0].charAt(21)) goto L9;
        String[] r10 = A01;
        r10[3] = "dhQRA9x0T6ID6JuO896L24zk9QRH59k7";
        r10[7] = "7htLPED1qaLsB4bVZYo3T5RxRWmBeLII";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0B() {
        A00 = new byte[]{-74, -44, -58, -127, -76, -58, -45, -54, -62, -51, -54, -37, -58, -59, -89, -48, -45, -50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 1;
        int r4 = size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3 = ~(~((r3 * 31) + get(r5).hashCode()));
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }

    static {
        A01 = new String[]{"fA1fnNssArdKpNGuPvEGSzi7pOUZHm7v", "qns5CkO3MVDTshXVoTiVucy5w98kVhX8", "FBilluItLEFIj11sI", "xhOoaGlUfdtuNUXUR7COCy2p48irks40", "B9QowLQGlwGuP7x5xkpjNnYcMu4XR0jN", "IeItZmW1RXx", "W7RLvvUGiTAKxasjeCPHrioAHehOTeSb", "bhxfXmBriQ73PypRFft5YTIqbznKEvYb"};
        A0B();
        A02 = new C3Z(C4X.A02, 0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public AbstractC07539k() {
    }

    public static <E> C06334d<E> A01() {
        return new C06334d();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    private final AbstractC07539k<E> A02(final int fromIndex, int toIndex) {
        final int r3 = toIndex - fromIndex;
        return new C06324c(this, fromIndex, r3);
    }

    public static <E> AbstractC07539k<E> A03() {
        return (AbstractC07539k<E>) C4X.A02;
    }

    public static <E> AbstractC07539k<E> A04(E e3) {
        return A08(new Object[]{e3});
    }

    public static <E> AbstractC07539k<E> A06(Object[] elements) {
        return A09(elements, elements.length);
    }

    public static <E> AbstractC07539k<E> A07(E[] elements) {
        if (elements.length != 0) goto L7;
        return A03();
    L7:
        return A08((Object[]) elements.clone());
    }

    public static <E> AbstractC07539k<E> A08(Object... elements) {
        return A06(VV.A03(elements));
    }

    public static <E> AbstractC07539k<E> A09(Object[] elements, int length) {
        if (length != 0) goto L6;
        return A03();
    L6:
        return new C4X(elements, length);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    public int A0I(Object[] dst, int offset) {
        int r3 = size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L6;
        int i3 = offset + r4;
        dst[i3] = get(r4);
        r4 = r4 + 1;
        goto L3
    L6:
        return offset + r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    @Deprecated
    public final AbstractC07539k<E> A0J() {
        return this;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public AbstractC07539k<E> A0M(int fromIndex, int toIndex) {
        WZ.A0B(fromIndex, toIndex, size());
        int r3 = toIndex - fromIndex;
        int length = size();
        if (r3 != length) goto L5;
        return this;
    L5:
        if (r3 != 0) goto L9;
        return A03();
    L9:
        return A02(fromIndex, toIndex);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public final VM<E> A0N() {
        return A0O();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public final C9Q<E> A0O() {
        return A0P(0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public C9Q<E> A0P(int r3) {
        WZ.A01(r3, size());
        if (isEmpty() == false) goto L7;
        return (C9Q<E>) A02;
    L7:
        return new C3Z(this, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    @Deprecated
    public final void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int index, Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object object) {
        if (indexOf(object) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        return AbstractC1297Ve.A06(this, obj);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    public int indexOf(@CheckForNull Object object) {
        if (object != null) goto L6;
        return -1;
    L6:
        return AbstractC1297Ve.A00(this, object);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return A0N();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    public int lastIndexOf(@CheckForNull Object object) {
        if (object != null) goto L6;
        return -1;
    L6:
        return AbstractC1297Ve.A01(this, object);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return A0O();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
        return A0P(index);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException(A0A(0, 18, 13));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    @Deprecated
    public final E remove(int index) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    @Override // java.util.List
    @Deprecated
    public final E set(int index, E element) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public /* bridge */ /* synthetic */ List subList(int fromIndex, int toIndex) {
        return A0M(fromIndex, toIndex);
    }
}
