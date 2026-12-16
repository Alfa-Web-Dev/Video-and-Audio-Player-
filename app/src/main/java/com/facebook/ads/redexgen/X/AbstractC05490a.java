package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import org.chromium.net.NetError;

/* JADX WARN: Unexpected interfaces in signature: [kotlin.jvm.internal.markers.KMappedMarker] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05490a<E> extends AbstractC05730y<E> implements List<E> {
    public static byte[] A00;
    public static String[] A01;
    public static final C1u A02 = null;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[4].charAt(17) != 'B') goto L6;
        A01[5] = "g090LmixS2shdtXN00k1fUpYmTec5Rl3";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) + NetError.ERR_CONNECTION_TIMED_OUT);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A07() {
        byte[] r3 = {-21, 12, 1, 14, -3, 16, 5, 11, 10, -68, 5, 15, -68, 10, 11, 16, -68, 15, 17, 12, 12, 11, 14, 16, 1, 0, -68, 2, 11, 14, -68, 14, 1, -3, 0, -55, 11, 10, 8, 21, -68, -1, 11, 8, 8, 1, -1, 16, 5, 11, 10};
        if (A01[3].length() == 24) goto L7;
        String[] r4 = A01;
        r4[0] = "JUfY89Gw2s4";
        r4[1] = "2A8vB3DQCih";
        A00 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // java.util.List
    public final void add(int r4, E r5) {
        throw new UnsupportedOperationException(A06(0, 51, 38));
    }

    @Override // java.util.List
    public final boolean addAll(int r4, Collection<? extends E> r5) {
        throw new UnsupportedOperationException(A06(0, 51, 38));
    }

    public abstract E get(int r3);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int indexOf(Object r4) {
        int r3 = 0;
        Iterator<E> r5 = iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (C1g.A0C(r5.next(), r4) == true) goto L12;
        r3 = r3 + 1;
        goto L4
    L12:
        return r3;
    L9:
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int lastIndexOf(Object r3) {
        AbstractC05490a<E> r4 = this;
        ListIterator<E> r5 = r4.listIterator(r4.size());
    L4:
        if (r5.hasPrevious() == false) goto L9;
        if (C1g.A0C(r5.previous(), r3) == false) goto L4;
        return r5.nextIndex();
    L9:
        return -1;
    }

    @Override // java.util.List
    public final E remove(int r4) {
        throw new UnsupportedOperationException(A06(0, 51, 38));
    }

    @Override // java.util.List
    public final E set(int r4, E r5) {
        throw new UnsupportedOperationException(A06(0, 51, 38));
    }

    static {
        A01 = new String[]{"8MJW7qL63X9", "G9aG2oIn1Y4", "HqPOsgzYagb9l4J9VzVkZ8o4DQz4V9lO", "xJmplYEd", "tRQ4jDSCys0NBNjWiBDDhKLDNc3mQFOg", "4p2K0RIvYgiFEE4cJyGXuzJhjREv5DiA", "7kO1qpo2YPdStit", "T7n9PzVqaAEs33V"};
        A07();
        A02 = new C1u(null);
    }

    public AbstractC05490a() {
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof List) == true) goto L10;
        return false;
    L10:
        return A02.A06(this, (Collection) r3);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        return A02.A02(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05730y, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C05720x(this);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C05500b(this, 0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int r3) {
        return new C05500b(this, r3);
    }

    public List<E> subList(int r3, int r4) {
        return new C0O(this, r3, r4);
    }
}
