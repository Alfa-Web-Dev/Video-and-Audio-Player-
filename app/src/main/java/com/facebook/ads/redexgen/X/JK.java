package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JK<K, V> extends C1855h9<K, V> implements Map<K, V> {
    public AbstractC1852h6<K, V> A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> r4) {
        A0E(this.A00 + r4.size());
        Iterator<Map.Entry<? extends K, ? extends V>> r3 = r4.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r5 = r3.next();
        put(r5.getKey(), r5.getValue());
        goto L4
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JK != com.facebook.ads.internal.androidx.support.v4.util.ArrayMap<K, V> */
    public JK() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JK != com.facebook.ads.internal.androidx.support.v4.util.ArrayMap<K, V> */
    private AbstractC1852h6<K, V> A00() {
        if (this.A00 != null) goto L6;
        this.A00 = new JL(this);
    L6:
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JK != com.facebook.ads.internal.androidx.support.v4.util.ArrayMap<K, V> */
    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return A00().A08();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JK != com.facebook.ads.internal.androidx.support.v4.util.ArrayMap<K, V> */
    @Override // java.util.Map
    public final Set<K> keySet() {
        return A00().A09();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.JK != com.facebook.ads.internal.androidx.support.v4.util.ArrayMap<K, V> */
    @Override // java.util.Map
    public final Collection<V> values() {
        return A00().A0A();
    }
}
