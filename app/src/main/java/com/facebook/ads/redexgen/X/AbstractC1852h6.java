package com.facebook.ads.redexgen.X;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1852h6<K, V> {

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/h6<TK;TV;>.EntrySet; */
    @Nullable
    public C1848h2 A00;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/h6<TK;TV;>.KeySet; */
    @Nullable
    public C1849h3 A01;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/h6<TK;TV;>.ValuesCollection; */
    @Nullable
    public C1851h5 A02;

    public abstract int A04();

    public abstract int A05(Object r3);

    public abstract int A06(Object r3);

    public abstract Map<K, V> A07();

    public abstract Object A0B(int r3, int r4);

    public abstract V A0C(int r3, V r4);

    public abstract void A0D();

    public abstract void A0E(int r3);

    public abstract void A0F(K r3, V r4);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public AbstractC1852h6() {
    }

    public static <K, V> boolean A00(Map<K, V> map, Collection<?> collection) {
        Iterator<?> r3 = collection.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (map.containsKey(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public static <K, V> boolean A01(Map<K, V> map, Collection<?> collection) {
        int r3 = map.size();
        Iterator<?> it = collection.iterator();
    L4:
        if (it.hasNext() == false) goto L6;
        map.remove(it.next());
        goto L4
    L6:
        int oldSize = map.size();
        if (r3 == oldSize) goto L10;
        return true;
    L10:
        return false;
    }

    public static <K, V> boolean A02(Map<K, V> map, Collection<?> collection) {
        int r3 = map.size();
        Iterator<K> it = map.keySet().iterator();
    L4:
        if (it.hasNext() == false) goto L8;
        if (collection.contains(it.next()) == true) goto L4;
        it.remove();
        goto L4
    L8:
        int oldSize = map.size();
        if (r3 == oldSize) goto L12;
        return true;
    L12:
        return false;
    }

    public static <T> boolean A03(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L17;
        Set<T> set = (Set) r5;
    L15:
        return false;
    L16:
        return false;
    L9:
        if (r4.size() != set.size()) goto L13;
        if (r4.containsAll(set) == false) goto L13;
        return true;
    L13:
        return false;
    L17:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Set<Map.Entry<K, V>> A08() {
        if (this.A00 != null) goto L6;
        this.A00 = new C1848h2(this);
    L6:
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Set<K> A09() {
        if (this.A01 != null) goto L6;
        this.A01 = new C1849h3(this);
    L6:
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Collection<V> A0A() {
        if (this.A02 != null) goto L6;
        this.A02 = new C1851h5(this);
    L6:
        return this.A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Object[] A0G(int r5) {
        int r3 = A04();
        Object[] r4 = new Object[r3];
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4[r6] = A0B(r6, r5);
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h6 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final <T> T[] A0H(T[] r4, int r5) {
        int r3 = A04();
        if (r4.length >= r3) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r3));
    L5:
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L9;
        T[] r7 = r4;
        r7[r6] = A0B(r6, r5);
        r6 = r6 + 1;
        goto L6
    L9:
        if (r4.length <= r3) goto L11;
        r4[r3] = null;
    L11:
        return r4;
    }
}
