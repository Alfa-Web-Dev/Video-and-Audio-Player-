package com.facebook.ads.redexgen.X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1296Vd<K, V> extends AbstractCollection<V> {
    public static String[] A01;
    public final Map<K, V> A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c3) {
        return super.removeAll((Collection) WZ.A04(c3));
    L4:
        HashSet r3 = VO.A05();
        Iterator<Map.Entry<K, V>> r4 = A00().entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<K, V> r5 = r4.next();
        if (c3.contains(r5.getValue()) == false) goto L6;
        r3.add(r5.getKey());
        goto L6
    L11:
        return A00().keySet().removeAll(r3);
    }

    static {
        A01 = new String[]{"yTUnBulZIuqrpxE40JtgUcuNUcMyNK25", "l3QC8ioujHC2mSRp22Ox2jXzgpDB5mpm", "ongFSNZ10OVOdC8aFspIFRy5RUteCevl", "HFHufBUHu7gmla9DTawnZmfE", "Cx0f6OdQuQKVsJSHFjhC5IpJndBb881", "kVc1ZeJ", "M2QUPgeXONzviQzvNt6CFqre3UEoj", "2DUqhKjtgEUdjtiVCBn8hKtQVfsSs"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    public C1296Vd(Map<K, V> map) {
        this.A00 = (Map) WZ.A04(map);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    private final Map<K, V> A00() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        A00().clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object o3) {
        return A00().containsValue(o3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return A00().isEmpty();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return AbstractC1294Vb.A03(A00().entrySet().iterator());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(@CheckForNull Object o3) {
        return super.remove(o3);
    L4:
        Iterator<Map.Entry<K, V>> r4 = A00().entrySet().iterator();
    L5:
        boolean r3 = r4.hasNext();
        if (A01[2].length() != 32) goto L8;
        A01[5] = "JKGkCDAmqM2PrB";
        if (r3 == false) goto L15;
        Map.Entry<K, V> entry = r4.next();
        if (A5.A01(o3, entry.getValue()) == false) goto L5;
        A00().remove(entry.getKey());
        return true;
    L15:
        return false;
    L8:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> c3) {
        return super.retainAll((Collection) WZ.A04(c3));
    L4:
        HashSet r3 = VO.A05();
        Set<Map.Entry<K, V>> r4 = A00().entrySet();
        if (A01[4].length() == 15) goto L15;
        A01[3] = "2VaRJAwe6sXEgYvWjxM9k4jY";
        Iterator<Map.Entry<K, V>> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        Map.Entry<K, V> r6 = r5.next();
        if (c3.contains(r6.getValue()) == false) goto L8;
        r3.add(r6.getKey());
        goto L8
    L13:
        return A00().keySet().retainAll(r3);
    L15:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vd != com.google.common.collect.Maps$Values<K, V> */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return A00().size();
    }
}
