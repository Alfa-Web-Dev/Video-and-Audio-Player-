package org.chromium.net.internal.com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbn<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final zzbn f98426b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f98427a;

    static {
        zzbn r3 = new zzbn();
        f98426b = r3;
        r3.f98427a = false;
    }

    private zzbn() {
        this.f98427a = true;
    }

    public static zzbn g() {
        return f98426b;
    }

    private static int o(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L9;
        byte[] r4 = (byte[]) r3;
        int r5 = r4.length;
        int r6 = zzay.b(r5, r4, 0, r5);
        if (r6 != 0) goto L14;
        return 1;
    L14:
        return r6;
    L9:
        if ((r3 instanceof zzav) == true) goto L13;
        return r3.hashCode();
    L13:
        throw new UnsupportedOperationException();
    }

    private final void q() {
        if (this.f98427a == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        q();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r5) {
        if ((r5 instanceof Map) == false) goto L25;
        Map r6 = (Map) r5;
        if (this != r6) goto L8;
        return true;
    L8:
        if (size() != r6.size()) goto L34;
        Iterator<Map.Entry<K, V>> r3 = entrySet().iterator();
    L12:
        if (r3.hasNext() == false) goto L33;
        Map.Entry<K, V> r4 = r3.next();
        if (r6.containsKey(r4.getKey()) == false) goto L36;
        V r7 = r4.getValue();
        Object r8 = r6.get(r4.getKey());
        if ((r7 instanceof byte[]) == true) goto L18;
    L20:
        boolean r9 = r7.equals(r8);
    L21:
        if (r9 == true) goto L12;
        return false;
    L18:
        if ((r8 instanceof byte[]) == false) goto L20;
        r9 = Arrays.equals((byte[]) r7, (byte[]) r8);
        goto L21
    L36:
        return false;
    L33:
        return true;
    L34:
        return false;
    L25:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator<Map.Entry<K, V>> r3 = entrySet().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<K, V> r5 = r3.next();
        int r6 = o(r5.getKey());
        r4 = r4 + (o(r5.getValue()) ^ r6);
        goto L4
    L6:
        return r4;
    }

    public final zzbn i() {
        if (isEmpty() == false) goto L7;
        return new zzbn();
    L7:
        return new zzbn(this);
    }

    public final void j() {
        this.f98427a = false;
    }

    public final void m(zzbn r3) {
        q();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }

    public final boolean n() {
        return this.f98427a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r3, Object r4) {
        q();
        byte[] r5 = zzay.f98393a;
        r3.getClass();
        r4.getClass();
        return super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r4) {
        q();
        Iterator<K> r3 = r4.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        K r5 = r3.next();
        byte[] r6 = zzay.f98393a;
        r5.getClass();
        r4.get(r5).getClass();
        goto L4
    L6:
        super.putAll(r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        q();
        return super.remove(r3);
    }

    private zzbn(Map r3) {
        super(r3);
        this.f98427a = true;
    }
}
