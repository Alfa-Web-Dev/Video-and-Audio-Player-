package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC06344e<K, V> extends AbstractC07659w<K, V> implements Serializable {
    public static byte[] A02 = null;
    public static String[] A03 = null;
    public static final long serialVersionUID = 2447537837011683357L;
    public transient int A00;
    public transient Map<K, Collection<V>> A01;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        A02 = new byte[]{14, 37, 55, 96, 3, 47, 44, 44, 37, 35, 52, 41, 47, 46, 96, 54, 41, 47, 44, 33, 52, 37, 36, 96, 52, 40, 37, 96, 3, 47, 44, 44, 37, 35, 52, 41, 47, 46, 96, 51, 48, 37, 35};
    }

    public abstract Collection<V> A0D();

    public abstract Collection<V> A0F(@ParametricNullness K key, Collection<V> collection);

    public abstract <E> Collection<E> A0G(Collection<E> collection);

    static {
        A03 = new String[]{"CFqdYrNFqozxVsEXuclWp5kj7BTcigVB", "3CwrOYcAVgjpR6iTz4fC", "UCIF93wXvJTfTAT1flu1ESoYD0usKOB", "cw", "hv", "dpJjIkRheSEpuKg7anQr689e1pRAvWlR", "r0FFbjKWsYq", "e4S8qg31usv4K8KGEqP3ThmJHIH8eUlE"};
        A08();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public AbstractC06344e(Map<K, Collection<V>> map) {
        WZ.A0C(map.isEmpty());
        this.A01 = map;
    }

    public static /* synthetic */ int A00(AbstractC06344e r3) {
        int r4 = r3.A00;
        r3.A00 = r4 + 1;
        return r4;
    }

    public static /* synthetic */ int A01(AbstractC06344e r3) {
        int r4 = r3.A00;
        r3.A00 = r4 - 1;
        return r4;
    }

    public static /* synthetic */ int A02(AbstractC06344e r3, int r4) {
        int r5 = r3.A00 + r4;
        r3.A00 = r5;
        return r5;
    }

    public static /* synthetic */ int A03(AbstractC06344e r3, int r4) {
        int r5 = r3.A00 - r4;
        r3.A00 = r5;
        return r5;
    }

    public static <E> Iterator<E> A05(Collection<E> collection) {
        if ((collection instanceof List) == false) goto L7;
        return ((List) collection).listIterator();
    L7:
        return collection.iterator();
    }

    public static /* synthetic */ Iterator A06(Collection r3) {
        return A05(r3);
    }

    public static /* synthetic */ Map A07(AbstractC06344e r3) {
        return r3.A01;
    }

    public static /* synthetic */ void A09(AbstractC06344e r3, Object r4) {
        r3.A0A(r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    private void A0A(@CheckForNull Object key) {
        Collection<V> collection = (Collection) AbstractC1294Vb.A06(this.A01, key);
        if (collection == null) goto L6;
        int count = collection.size();
        collection.clear();
        this.A00 -= count;
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC07659w
    public final Collection<V> A0B() {
        return new W0(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC07659w
    public Iterator<V> A0C() {
        return new A0(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public Collection<V> A0E(@ParametricNullness K key) {
        return A0D();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    /* JADX WARN: Incorrect inner types in method signature: (TK;Ljava/util/List<TV;>;Lcom/facebook/ads/redexgen/X/4e<TK;TV;>.WrappedCollection;)Ljava/util/List<TV;>; */
    public final List A0H(@ParametricNullness Object key, @CheckForNull List list, W2 ancestor) {
        if ((list instanceof RandomAccess) == false) goto L7;
        return new C06364g(this, key, list, ancestor);
    L7:
        return new C07669x(this, key, list, ancestor);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public Map<K, Collection<V>> A0I() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public final Map<K, Collection<V>> A0J() {
        if ((this.A01 instanceof NavigableMap) == false) goto L7;
        return new C06063b(this, (NavigableMap) this.A01);
    L7:
        if ((this.A01 instanceof SortedMap) == false) goto L11;
        return new C06354f(this, (SortedMap) this.A01);
    L11:
        return new C07689z(this, this.A01);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public final Set<K> A0K() {
        if ((this.A01 instanceof NavigableMap) == false) goto L7;
        return new C3Q(this, (NavigableMap) this.A01);
    L7:
        if ((this.A01 instanceof SortedMap) == false) goto L11;
        return new C3a(this, (SortedMap) this.A01);
    L11:
        return new C06374h(this, this.A01);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    public final void A0L(Map<K, Collection<V>> map) {
        this.A01 = map;
        this.A00 = 0;
        Iterator<Collection<V>> r3 = map.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Collection<V> r4 = r3.next();
        WZ.A0C(!r4.isEmpty());
        this.A00 += r4.size();
        goto L4
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1293Va
    public boolean AIS(@ParametricNullness K key, @ParametricNullness V value) {
        Collection<V> collection = this.A01.get(key);
        if (collection != null) goto L15;
        Collection<V> r4 = A0E(key);
        if (r4.add(value) == false) goto L13;
        int r3 = this.A00 + 1;
        if (A03[6].length() == 10) goto L11;
        String[] r5 = A03;
        r5[5] = "ChrSn2a1QTE4YKBA4wCmw8huk0G5mxlS";
        r5[7] = "eqR5HWIv3WFZu0owXdjhPSRllQGx9dlV";
        this.A00 = r3;
        this.A01.put(key, r4);
        return true;
    L11:
        throw new RuntimeException();
    L13:
        throw new AssertionError(A04(0, 43, 55));
    L15:
        if (collection.add(value) == false) goto L18;
        this.A00++;
        return true;
    L18:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1293Va
    public void clear() {
        Iterator<Collection<V>> r3 = this.A01.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().clear();
        goto L4
    L6:
        this.A01.clear();
        this.A00 = 0;
        if (A03[6].length() == 10) goto L11;
        String[] r4 = A03;
        r4[5] = "osYd2Adb7UzfwvNeM6F0OGAG4u191OlP";
        r4[7] = "g3XaS2AWzMjDIPwUkus9IC2iuVkk2Rld";
        return;
    L11:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1293Va
    public int size() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.AbstractMapBasedMultimap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC07659w, com.facebook.ads.redexgen.X.InterfaceC1293Va
    public Collection<V> values() {
        return super.values();
    }
}
