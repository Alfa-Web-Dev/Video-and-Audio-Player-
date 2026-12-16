package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.38, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AnonymousClass38 extends AbstractList<Integer> implements RandomAccess, Serializable {
    public static byte[] A03;
    public static final long serialVersionUID = 0;
    public final int A00;
    public final int A01;
    public final int[] A02;

    static {
        A04();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 89);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A03 = new byte[]{22, 26};
    }

    public AnonymousClass38(int[] array) {
        this(array, 0, array.length);
    }

    public AnonymousClass38(int[] array, int start, int end) {
        this.A02 = array;
        this.A01 = start;
        this.A00 = end;
    }

    private final Integer A00(int index) {
        WZ.A00(index, size());
        return Integer.valueOf(this.A02[this.A01 + index]);
    }

    private final Integer A01(int index, Integer element) {
        WZ.A00(index, size());
        int r3 = this.A02[this.A01 + index];
        int[] r4 = this.A02;
        int r5 = this.A01 + index;
        int oldValue = ((Integer) WZ.A04(element)).intValue();
        r4[r5] = oldValue;
        return Integer.valueOf(r3);
    }

    private final Spliterator.OfInt A03() {
        return Spliterators.spliterator(this.A02, this.A01, this.A00, 0);
    }

    public final int[] A05() {
        return Arrays.copyOfRange(this.A02, this.A01, this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@CheckForNull Object target) {
        if ((target instanceof Integer) == true) goto L5;
    L8:
        return false;
    L5:
        if (AnonymousClass18.A06(this.A02, ((Integer) target).intValue(), this.A01, this.A00) == (-1)) goto L8;
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object object) {
        if (object != this) goto L6;
        return true;
    L6:
        if ((object instanceof AnonymousClass38) == false) goto L18;
        AnonymousClass38 r8 = (AnonymousClass38) object;
        int r5 = size();
        if (r8.size() == r5) goto L10;
        return false;
    L10:
        int i3 = 0;
    L11:
        if (i3 >= r5) goto L16;
        int size = this.A02[this.A01 + i3];
        if (size != r8.A02[r8.A01 + i3]) goto L14;
        i3 = i3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return super.equals(object);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int index) {
        return A00(index);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        int r3 = this.A01;
    L3:
        int result = this.A00;
        if (r3 >= result) goto L6;
        int result2 = this.A02[r3];
        i3 = (i3 * 31) + AnonymousClass18.A00(result2);
        r3 = r3 + 1;
        goto L3
    L6:
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(@CheckForNull Object target) {
        if ((target instanceof Integer) == false) goto L8;
        int r3 = AnonymousClass18.A06(this.A02, ((Integer) target).intValue(), this.A01, this.A00);
        if (r3 < 0) goto L10;
        int i3 = this.A01;
        return r3 - i3;
    L10:
        return -1;
    L8:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(@CheckForNull Object target) {
        if ((target instanceof Integer) == false) goto L8;
        int r3 = AnonymousClass18.A07(this.A02, ((Integer) target).intValue(), this.A01, this.A00);
        if (r3 < 0) goto L10;
        int i3 = this.A01;
        return r3 - i3;
    L10:
        return -1;
    L8:
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int index, Object element) {
        return A01(index, (Integer) element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00 - this.A01;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return A03();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<Integer> subList(int fromIndex, int toIndex) {
        int size = size();
        WZ.A0B(fromIndex, toIndex, size);
        if (fromIndex != toIndex) goto L7;
        return Collections.emptyList();
    L7:
        return new AnonymousClass38(this.A02, this.A01 + fromIndex, this.A01 + toIndex);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder r4 = new StringBuilder(size() * 5);
        r4.append('[').append(this.A02[this.A01]);
        int r3 = this.A01 + 1;
    L4:
        if (r3 >= this.A00) goto L6;
        r4.append(A02(0, 2, 99)).append(this.A02[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        StringBuilder builder = r4.append(']');
        return builder.toString();
    }
}
