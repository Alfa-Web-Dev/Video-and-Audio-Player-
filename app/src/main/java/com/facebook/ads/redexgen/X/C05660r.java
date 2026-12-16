package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05660r implements Set, Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final C05660r A02 = null;
    public static final long serialVersionUID = 3406603774387020532L;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[4].length() == 26) goto L11;
        A01[1] = "rbdgGJA4k";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 27);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{-69, -36, -47, -34, -51, -32, -43, -37, -38, -116, -43, -33, -116, -38, -37, -32, -116, -33, -31, -36, -36, -37, -34, -32, -47, -48, -116, -46, -37, -34, -116, -34, -47, -51, -48, -103, -37, -38, -40, -27, -116, -49, -37, -40, -40, -47, -49, -32, -43, -37, -38, -55, -53, -52, -35, -35, -52, -28, -102, -95, -102, -94, -102, -93, -87, -95, -88, -95, -87, -95, -86, -80, -81};
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object r4) {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection r4) {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r4) {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r4) {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r4) {
        throw new UnsupportedOperationException(A01(0, 51, 81));
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC05811i.A02(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] r4) {
        C1g.A09(r4, A01(53, 5, 80));
        return (T[]) AbstractC05811i.A03(this, r4);
    }

    static {
        A01 = new String[]{"O45ZwpGBv0akYkVqgPvslGGrsSvfKAyM", "5NEQ473", "BxzjeCv7ZN6igdaQI9b", "JhZInNsp6Nr1yjZEv4oJzPdbV0ahTOvv", "uiuOd1skgOBDPmwa3b2Ey", "x3lMwpWicyIGKl3WPILPVfAsnbiMHAof", "8DHbGHWVfFNVXqdhdsO", "BtOzf3"};
        A02();
        A02 = new C05660r();
    }

    public C05660r() {
    }

    private final int A00() {
        return 0;
    }

    private final boolean A03(Void r4) {
        C1g.A09(r4, A01(58, 7, 26));
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if (0 != 0) goto L7;
        return false;
    L7:
        return A03(null);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r4) {
        C1g.A09(r4, A01(65, 8, 33));
        return r4.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object r3) {
        if ((r3 instanceof Set) == true) goto L5;
    L8:
        return false;
    L5:
        if (((Set) r3).isEmpty() == false) goto L8;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return C05690u.A02;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return A00();
    }

    public final String toString() {
        return A01(51, 2, 83);
    }
}
