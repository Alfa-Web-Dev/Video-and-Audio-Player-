package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX WARN: Unexpected interfaces in signature: [kotlin.jvm.internal.markers.KMappedMarker] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05730y<E> implements Collection<E> {
    public static byte[] A00;
    public static String[] A01;

    public static /* synthetic */ CharSequence A09(AbstractC05730y r3, Object r4) {
        return A08(r3, r4);
    }

    public static String A0A(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 28);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0B() {
        A00 = new byte[]{68, -112, -124, -123, -113, 60, 95, -117, -120, -120, -127, 127, -112, -123, -117, -118, 69, 87, 75, -126, -93, -104, -91, -108, -89, -100, -94, -95, 83, -100, -90, 83, -95, -94, -89, 83, -90, -88, -93, -93, -94, -91, -89, -104, -105, 83, -103, -94, -91, 83, -91, -104, -108, -105, 96, -94, -95, -97, -84, 83, -106, -94, -97, -97, -104, -106, -89, -100, -94, -95, -22, -99, -89, -72, -72, -89, -65, -10, -3, -10, -2, -10, -1, 5, 4};
    }

    public abstract int A0C();

    @Override // java.util.Collection
    public final boolean add(E r4) {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends E> r4) {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> r4) {
        C1g.A09(r4, A0A(77, 8, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        Collection<?> r5 = r4;
        if (r5.isEmpty() == false) goto L5;
        return true;
    L5:
        Iterator<T> r3 = r5.iterator();
    L7:
        if (r3.hasNext() == false) goto L15;
        if (contains(r3.next()) == true) goto L7;
        return false;
    L15:
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public abstract Iterator<E> iterator();

    @Override // java.util.Collection
    public final boolean remove(Object r4) {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<?> r4) {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<?> r4) {
        throw new UnsupportedOperationException(A0A(19, 51, 23));
    }

    static {
        A01 = new String[]{"vpqNXUEZRAyywosRDfA1klskIajZed", "OHtIs9AL0l", "MLwNR7EASioILyVlIbGXwLV7TCbYE8Bh", "wPJI2GbFDuXbz4x7LgUCS1JDTvkmrQWe", "Oad1wY6FMbzjC20tZEnzqVoj9IblLiUi", "lRmyixXyRoksWskF89hESh3U8UhIe2Vs", "nkJYZkIWegDMfSCLriuG3dJId", "kWatFbSy5VoKX3rN5NMrFvDtFj2em1kx"};
        A0B();
    }

    public AbstractC05730y() {
    }

    public static final CharSequence A08(AbstractC05730y r3, Object r4) {
        if (r4 != r3) goto L8;
        String r5 = A0A(0, 17, 0);
    L4:
        String r6 = r5;
        if (A01[6].length() != 25) goto L7;
        String[] r7 = A01;
        r7[1] = "bzgdEk706S";
        r7[0] = "QSalxJR18k84fBzlQ7DrSdaJF2ak13";
        return r6;
    L7:
        throw new RuntimeException();
    L8:
        r5 = String.valueOf(r4);
        goto L4
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object r7) {
        AbstractC05730y<E> r3 = this;
        if ((r3 instanceof Collection) == true) goto L5;
    L7:
        Iterator<E> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L22;
        boolean r5 = C1g.A0C(r4.next(), r7);
        String[] r6 = A01;
        String r8 = r6[1];
        String r9 = r6[0];
        if (r8.length() == r9.length()) goto L16;
        String[] r10 = A01;
        r10[1] = "sRJmN2MMEv";
        r10[0] = "rlos11EJgA8vpDSt1wHrGDeXVXDu3T";
        if (r5 == false) goto L9;
        return true;
    L16:
        throw new RuntimeException();
    L22:
        return false;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return false;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return A0C();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC05811i.A02(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] r4) {
        C1g.A09(r4, A0A(72, 5, 42));
        return (T[]) AbstractC05811i.A03(this, r4);
    }

    public final String toString() {
        return AnonymousClass05.A03(this, A0A(17, 2, 15), A0A(70, 1, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), A0A(71, 1, 36), 0, null, new C05510c(this), 24, null);
    }
}
