package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MapFieldLite f40577b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f40578a;

    static {
        MapFieldLite r3 = new MapFieldLite();
        f40577b = r3;
        r3.o();
    }

    private MapFieldLite() {
        this.f40578a = true;
    }

    static int b(Map r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, V> r6 = r4.next();
        int r7 = c(r6.getKey());
        r5 = r5 + (c(r6.getValue()) ^ r7);
        goto L4
    L6:
        return r5;
    }

    private static int c(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return Internal.d((byte[]) r3);
    L7:
        if ((r3 instanceof Internal.EnumLite) == true) goto L11;
        return r3.hashCode();
    L11:
        throw new UnsupportedOperationException();
    }

    private static void f(Map r3) {
        Iterator<K> r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        K r5 = r4.next();
        Internal.a(r5);
        Internal.a(r3.get(r5));
        goto L4
    }

    public static MapFieldLite g() {
        return f40577b;
    }

    private void i() {
        if (n() == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private static boolean j(Object r3, Object r4) {
        if ((r3 instanceof byte[]) == false) goto L9;
        if ((r4 instanceof byte[]) == false) goto L9;
        return Arrays.equals((byte[]) r3, (byte[]) r4);
    L9:
        return r3.equals(r4);
    }

    static boolean m(Map r4, Map r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if (r4.size() == r5.size()) goto L8;
        return false;
    L8:
        Iterator<Map.Entry<K, V>> r6 = r4.entrySet().iterator();
    L10:
        if (r6.hasNext() == false) goto L17;
        Map.Entry<K, V> r3 = r6.next();
        if (r5.containsKey(r3.getKey()) == false) goto L13;
        if (j(r3.getValue(), r5.get(r3.getKey())) == true) goto L10;
        return false;
    L13:
        return false;
    L17:
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        i();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r3) {
        if ((r3 instanceof Map) == true) goto L5;
        return false;
    L5:
        if (m(this, (Map) r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return b(this);
    }

    public boolean n() {
        return this.f40578a;
    }

    public void o() {
        this.f40578a = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object r3, Object r4) {
        i();
        Internal.a(r3);
        Internal.a(r4);
        return super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map r3) {
        i();
        f(r3);
        super.putAll(r3);
    }

    public void q(MapFieldLite r3) {
        i();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }

    public MapFieldLite r() {
        if (isEmpty() == false) goto L7;
        return new MapFieldLite();
    L7:
        return new MapFieldLite(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        i();
        return super.remove(r3);
    }

    private MapFieldLite(Map r3) {
        super(r3);
        this.f40578a = true;
    }
}
