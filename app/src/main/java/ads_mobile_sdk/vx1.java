package ads_mobile_sdk;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class vx1<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final vx1<?, ?> f17139b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17140a;

    static {
        vx1<?, ?> r3 = new vx1();
        f17139b = r3;
        r3.e();
    }

    private vx1() {
        this.f17140a = true;
    }

    public static <K, V> int a(Map<K, V> r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, V> r6 = r4.next();
        int r7 = a(r6.getKey());
        r5 = r5 + (a(r6.getValue()) ^ r7);
        goto L4
    L6:
        return r5;
    }

    private static void b(Map<?, ?> r3) {
        Iterator<?> r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Object r5 = r4.next();
        rk1.a(r5);
        rk1.a(r3.get(r5));
        goto L4
    }

    private void c() {
        if (d() == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        c();
        super.clear();
    }

    public boolean d() {
        return this.f17140a;
    }

    public void e() {
        this.f17140a = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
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
        if (a(this, (Map) r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public vx1<K, V> f() {
        if (isEmpty() == false) goto L7;
        return new vx1();
    L7:
        return new vx1(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return a(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K r3, V r4) {
        c();
        rk1.a(r3);
        rk1.a(r4);
        return (V) super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        c();
        b(r3);
        super.putAll(r3);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object r3) {
        c();
        return (V) super.remove(r3);
    }

    private vx1(Map<K, V> r3) {
        super(r3);
        this.f17140a = true;
    }

    private static int a(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return rk1.a((byte[]) r3);
    L7:
        if ((r3 instanceof rk1.a) == true) goto L11;
        return r3.hashCode();
    L11:
        throw new UnsupportedOperationException();
    }

    public static <K, V> vx1<K, V> b() {
        return (vx1<K, V>) f17139b;
    }

    private static boolean a(Object r3, Object r4) {
        if ((r3 instanceof byte[]) == false) goto L9;
        if ((r4 instanceof byte[]) == false) goto L9;
        return Arrays.equals((byte[]) r3, (byte[]) r4);
    L9:
        return r3.equals(r4);
    }

    public static <K, V> boolean a(Map<K, V> r4, Map<K, V> r5) {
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
        if (a(r3.getValue(), r5.get(r3.getKey())) == true) goto L10;
        return false;
    L13:
        return false;
    L17:
        return true;
    }

    public void a(vx1<K, V> r3) {
        c();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }
}
