package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05680t implements List, Serializable, RandomAccess {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final C05680t A02 = null;
    public static final long serialVersionUID = -7390468764508069838L;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{45, 33, 117, 110, 72, 111, 101, 100, 121, 59, 33, 6, 46, 51, 55, 58, 99, 47, 42, 48, 55, 99, 39, 44, 38, 48, 45, 100, 55, 99, 32, 44, 45, 55, 34, 42, 45, 99, 38, 47, 38, 46, 38, 45, 55, 99, 34, 55, 99, 42, 45, 39, 38, 59, 99, 43, 12, 6, 7, 26, 88, 66, 93, 98, 119, 96, 115, 102, 123, 125, 124, 50, 123, 97, 50, 124, 125, 102, 50, 97, 103, 98, 98, 125, 96, 102, 119, 118, 50, 116, 125, 96, 50, 96, 119, 115, 118, 63, 125, 124, 126, 107, 50, 113, 125, 126, 126, 119, 113, 102, 123, 125, 124, 102, 96, 6, 21, 21, 6, 30, 64, 73, 64, 72, 64, 75, 81, 92, 85, 92, 84, 92, 87, 77, 74, 23, 3, 30, 28, 56, 31, 21, 20, 9, 75, 81};
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r4, Object r5) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List
    public final boolean addAll(int r4, Collection r5) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r4) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r4, Object r5) {
        throw new UnsupportedOperationException(A03(62, 51, 107));
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC05811i.A02(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] r4) {
        C1g.A09(r4, A03(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 5, 30));
        return (T[]) AbstractC05811i.A03(this, r4);
    }

    static {
        A01 = new String[]{"k9ZzZ1cBuIGk0xZJYgRHtQUHu", "8haS1krON", "znf8DCOZs", "ZMxYCfvi9WuUDddmWblMZYVPAkvMwUDz", "R2yUt708fMCVn0dbeavb6cPXCCqIMhou", "XBnyXjlini4GNVGVFXrvp0WQTqYWSo5F", "KlLYvr3z7jMCyAWmrrkxwySNv", "nW4LfrwBKj43WODDmI32HmWf2C7iwmjL"};
        A05();
        A02 = new C05680t();
    }

    public C05680t() {
    }

    private final int A00() {
        return 0;
    }

    private final int A01(Void r4) {
        C1g.A09(r4, A03(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 7, 92));
        return -1;
    }

    private final int A02(Void r4) {
        C1g.A09(r4, A03(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 7, 92));
        return -1;
    }

    private final Void A04(int r5) {
        throw new IndexOutOfBoundsException(A03(11, 44, 58) + r5 + '.');
    }

    private final boolean A06(Void r4) {
        C1g.A09(r4, A03(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 7, 92));
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if (0 != 0) goto L7;
        return false;
    L7:
        return A06(null);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r4) {
        C1g.A09(r4, A03(127, 8, 64));
        return r4.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object r3) {
        if ((r3 instanceof List) == true) goto L5;
    L8:
        return false;
    L5:
        if (((List) r3).isEmpty() == false) goto L8;
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        A04(r3);
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return 1;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object r3) {
        if (0 != 0) goto L7;
        return -1;
    L7:
        return A01(null);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return C05690u.A02;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object r5) {
        if (0 != 0) goto L11;
        String[] r3 = A01;
        String r4 = r3[7];
        String r6 = r3[4];
        if (r4.charAt(25) != r6.charAt(25)) goto L7;
        String[] r7 = A01;
        r7[6] = "W2d0lzCQvqhLN2OCBXEuBxfE2";
        r7[0] = "N76B7Y8TbLiorNvPcjFGl7PP3";
        return -1;
    L7:
        throw new RuntimeException();
    L11:
        return A02(null);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return C05690u.A02;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r5) {
        if (r5 != 0) goto L6;
        return C05690u.A02;
    L6:
        throw new IndexOutOfBoundsException(A03(55, 7, 27) + r5);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return A00();
    }

    @Override // java.util.List
    public final List subList(int r5, int r6) {
        if (r5 != 0) goto L7;
        if (r6 != 0) goto L7;
        return this;
    L7:
        throw new IndexOutOfBoundsException(A03(135, 11, 8) + r5 + A03(0, 11, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL) + r6);
    }

    public final String toString() {
        return A03(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 2, 68);
    }
}
