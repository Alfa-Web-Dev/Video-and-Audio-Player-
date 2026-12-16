package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {
    private static final MapFieldLite<?, ?> EMPTY_MAP_FIELD = null;
    private boolean isMutable;

    static {
        MapFieldLite<?, ?> r3 = new MapFieldLite();
        EMPTY_MAP_FIELD = r3;
        r3.makeImmutable();
    }

    private MapFieldLite() {
        this.isMutable = true;
    }

    static <K, V> int calculateHashCodeForMap(Map<K, V> r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, V> r6 = r4.next();
        int r7 = calculateHashCodeForObject(r6.getKey());
        r5 = r5 + (calculateHashCodeForObject(r6.getValue()) ^ r7);
        goto L4
    L6:
        return r5;
    }

    private static int calculateHashCodeForObject(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return Internal.hashCode((byte[]) r3);
    L7:
        if ((r3 instanceof Internal.EnumLite) == true) goto L11;
        return r3.hashCode();
    L11:
        throw new UnsupportedOperationException();
    }

    private static void checkForNullKeysAndValues(Map<?, ?> r3) {
        Iterator<?> r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Object r5 = r4.next();
        Internal.checkNotNull(r5);
        Internal.checkNotNull(r3.get(r5));
        goto L4
    }

    private static Object copy(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L6;
        byte[] r4 = (byte[]) r3;
        return Arrays.copyOf(r4, r4.length);
    L6:
        return r3;
    }

    public static <K, V> MapFieldLite<K, V> emptyMapField() {
        return (MapFieldLite<K, V>) EMPTY_MAP_FIELD;
    }

    private void ensureMutable() {
        if (isMutable() == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private static boolean equals(Object r3, Object r4) {
        if ((r3 instanceof byte[]) == false) goto L9;
        if ((r4 instanceof byte[]) == false) goto L9;
        return Arrays.equals((byte[]) r3, (byte[]) r4);
    L9:
        return r3.equals(r4);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        ensureMutable();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return calculateHashCodeForMap(this);
    }

    public boolean isMutable() {
        return this.isMutable;
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    public void mergeFrom(MapFieldLite<K, V> r3) {
        ensureMutable();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }

    public MapFieldLite<K, V> mutableCopy() {
        if (isEmpty() == false) goto L7;
        return new MapFieldLite();
    L7:
        return new MapFieldLite(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K r3, V r4) {
        ensureMutable();
        Internal.checkNotNull(r3);
        Internal.checkNotNull(r4);
        return (V) super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        ensureMutable();
        checkForNullKeysAndValues(r3);
        super.putAll(r3);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object r3) {
        ensureMutable();
        return (V) super.remove(r3);
    }

    private MapFieldLite(Map<K, V> r3) {
        super(r3);
        this.isMutable = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> Map<K, V> copy(Map<K, V> r3) {
        LinkedHashMap r4 = new LinkedHashMap(((r3.size() * 4) / 3) + 1);
        Iterator<Map.Entry<K, V>> r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<K, V> r6 = r5.next();
        r4.put(r6.getKey(), copy(r6.getValue()));
        goto L4
    L6:
        return r4;
    }

    static <K, V> boolean equals(Map<K, V> r4, Map<K, V> r5) {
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
        if (equals(r3.getValue(), r5.get(r3.getKey())) == true) goto L10;
        return false;
    L13:
        return false;
    L17:
        return true;
    }

    public V put(Map.Entry<K, V> r3) {
        return put(r3.getKey(), r3.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r3) {
        if ((r3 instanceof Map) == true) goto L5;
        return false;
    L5:
        if (equals(this, (Map) r3) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
