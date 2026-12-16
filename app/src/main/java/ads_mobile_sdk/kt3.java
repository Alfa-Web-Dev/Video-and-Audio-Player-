package ads_mobile_sdk;

import ads_mobile_sdk.pt0.b;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class kt3<K extends pt0.b<K>> extends AbstractMap<K, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f8890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile kt3<K>.c f8893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f8894e;

    public class a implements Map.Entry<K, Object>, Comparable<kt3<K>.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f8895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kt3 f8896b;

        public a(kt3 r3, K r4, Object r5) {
            this.f8896b = r3;
            this.f8895a = r5;
        }

        public int a(kt3<K>.a r3) {
            d();
            r3.d();
            throw null;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return a((a) r3);
        }

        public K d() {
            return null;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Map.Entry) == true) goto L8;
            return false;
        L8:
            Map.Entry r6 = (Map.Entry) r5;
            if (a(null, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (a(this.f8895a, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            d();
            return null;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f8895a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object r3 = this.f8895a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            kt3.c(this.f8896b);
            Object r4 = this.f8895a;
            this.f8895a = r3;
            return r4;
        }

        public String toString() {
            return "null=" + String.valueOf(this.f8895a);
        }

        private boolean a(Object r3, Object r4) {
            if (r3 != null) goto L9;
            if (r4 != null) goto L6;
            return true;
        L6:
            return false;
        L9:
            return r3.equals(r4);
        }
    }

    public class b implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kt3 f8898b;

        /* synthetic */ b(kt3 r3, dj4 r4) {
            this(r3);
        }

        public Map.Entry<K, Object> b() {
            kt3.d(this.f8898b);
            int r3 = this.f8897a + 1;
            kt3 r4 = this.f8898b;
            if (r3 >= kt3.b(r4)) goto L7;
            this.f8897a = r3;
            return (a) kt3.a(r4)[r3];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            kt3.d(this.f8898b);
            if ((this.f8897a + 1) >= kt3.b(this.f8898b)) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        private b(kt3 r3) {
            this.f8898b = r3;
            this.f8897a = -1;
        }
    }

    public class c extends AbstractSet<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kt3 f8899a;

        /* synthetic */ c(kt3 r3, dj4 r4) {
            this(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r5 = this.f8899a.get(r4.getKey());
            Object r6 = r4.getValue();
            if (r5 == r6) goto L10;
            if (r5 != null) goto L6;
            return false;
        L6:
            if (r5.equals(r6) == true) goto L13;
            return false;
        L13:
            return true;
        L10:
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Object>> iterator() {
            return new b(this.f8899a, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8899a.size();
        }

        private c(kt3 r3) {
            this.f8899a = r3;
        }
    }

    public kt3() {
        this.f8892c = false;
        this.f8890a = null;
        this.f8891b = 0;
        this.f8894e = true;
    }

    static /* bridge */ /* synthetic */ Object[] a(kt3 r3) {
        return r3.f8890a;
    }

    static /* bridge */ /* synthetic */ int b(kt3 r3) {
        return r3.f8891b;
    }

    static /* bridge */ /* synthetic */ void c(kt3 r3) {
        r3.a();
    }

    static /* bridge */ /* synthetic */ void d(kt3 r3) {
        r3.c();
    }

    private synchronized void e() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.f8894e == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        int r3 = this.f8891b;     // Catch: Throwable -> L15
        if (r3 > 1) goto L12;
        monitor-exit(this);
        return;
    L12:
        Arrays.sort(this.f8890a, 0, r3);     // Catch: Throwable -> L15
        b();     // Catch: Throwable -> L15
        this.f8894e = true;     // Catch: Throwable -> L15
        monitor-exit(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        a();
        if (this.f8891b == 0) goto L6;
        this.f8890a = null;
        this.f8891b = 0;
        this.f8894e = true;
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        at0.a(r3);
        c();
        if (a(null) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, Object>> entrySet() {
        c();
        kt3<K>.c r3 = this.f8893d;
        if (r3 != null) goto L6;
        kt3<K>.c r4 = new c(this, null);
        this.f8893d = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof kt3) == false) goto L8;
        kt3 r9 = (kt3) r8;
        int r3 = size();
        if (r3 == r9.size()) goto L12;
        return false;
    L12:
        Object[] r4 = this.f8890a;
        Object[] r10 = r9.f8890a;
        int r5 = 0;
    L13:
        if (r5 >= r3) goto L18;
        if (r4[r5].equals(r10[r5]) == false) goto L16;
        r5 = r5 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        at0.a(r3);
        c();
        int r4 = a(null);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return ((a) this.f8890a[r4]).getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int r3 = size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + this.f8890a[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (this.f8891b != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public Object put(K r6, Object r7) {
        a();
        Objects.requireNonNull(r6);
        boolean r3 = this.f8894e;
        int r4 = this.f8891b;
        if (r4 <= 0) goto L10;
        ((a) this.f8890a[r4 - 1]).d();
        int r5 = r6.compareTo(null);
        if (r5 >= 0) goto L7;
        r3 = false;
        goto L10
    L7:
        if (r5 != 0) goto L10;
        ((a) this.f8890a[this.f8891b - 1]).setValue(r7);
        return null;
    L10:
        a(this.f8891b + 1);
        Object[] r8 = this.f8890a;
        int r9 = this.f8891b;
        this.f8891b = r9 + 1;
        r8[r9] = new a(this, r6, r7);
        this.f8894e = r3;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ?> r7) {
        a();
        if ((r7 instanceof kt3) == false) goto L7;
        kt3 r8 = (kt3) r7;
        a(this.f8891b + r8.f8891b);
        int r3 = this.f8891b;
        int r4 = r8.f8891b + r3;
        int r5 = r3;
    L5:
        if (r5 >= r4) goto L11;
        a r6 = (a) r8.f8890a[r5 - r3];
        r6.d();
        put(null, r6.getValue());
        r5 = r5 + 1;
        goto L5
    L11:
        return;
    L7:
        int r9 = this.f8891b;
        a(r7.size() + r9);
        Iterator<Map.Entry<? extends K, ?>> r10 = r7.entrySet().iterator();
    L9:
        if (r10.hasNext() == false) goto L14;
        Map.Entry<? extends K, ?> r11 = r10.next();
        at0.a(r11.getKey());
        put(null, r11.getValue());
        goto L9
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r6) {
        a();
        c();
        at0.a(r6);
        int r3 = a(null);
        if (r3 >= 0) goto L5;
        return null;
    L5:
        Object r4 = ((a) this.f8890a[r3]).getValue();
        Object[] r5 = this.f8890a;
        System.arraycopy(r5, r3 + 1, r5, r3, (this.f8891b - r3) - 1);
        Object[] r7 = this.f8890a;
        int r8 = this.f8891b - 1;
        this.f8891b = r8;
        r7[r8] = null;
        return r4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        c();
        return this.f8891b;
    }

    private int a(K r3) {
        int r4 = this.f8891b - 1;
        if (r4 >= 0) goto L6;
        return -1;
    L6:
        int r5 = r4 >>> 1;
        ((a) this.f8890a[r5]).getClass();
        if (r3 != null) goto L10;
        return r5;
    L10:
        throw null;
    }

    private void b() {
        Object[] r3 = this.f8890a;
        int r4 = this.f8891b;
        ((a) r3[0]).getClass();
        if (1 < r4) goto L9;
        int r5 = 1;
    L5:
        if (r5 >= r4) goto L7;
        r3[r5] = null;
        r5 = r5 + 1;
        goto L5
    L7:
        this.f8891b = 1;
        return;
    L9:
        ((a) r3[1]).getClass();
        throw null;
    }

    private void c() {
        if (this.f8892c == false) goto L5;
        return;
    L5:
        if (this.f8894e == true) goto L9;
        e();
        return;
    }

    public void d() {
        if (this.f8892c == false) goto L5;
        return;
    L5:
        c();
        Object[] r3 = this.f8890a;
        if (r3 != null) goto L8;
    L12:
        this.f8892c = true;
        return;
    L8:
        if (this.f8891b <= 0) goto L12;
        ((a) r3[0]).d();
        throw null;
    }

    private void a() {
        if (this.f8892c == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void a(int r4) {
        Object[] r3 = this.f8890a;
        if (r3 != null) goto L5;
    L23:
        this.f8890a = new Object[Math.max(16, r4)];
        return;
    L5:
        if (r3.length == 0) goto L23;
        if (r4 > r3.length) goto L10;
        return;
    L10:
        if (this.f8894e == true) goto L14;
        c();
        if (r4 > this.f8890a.length) goto L14;
        return;
    L14:
        Object[] r5 = this.f8890a;
        int r6 = r5.length;
        int r7 = r6 + (r6 >> 1);
        if ((r7 - r4) < 0) goto L19;
        r4 = r7;
    L19:
        if ((r4 - 2147483639) <= 0) goto L21;
        r4 = 2147483639;
    L21:
        this.f8890a = Arrays.copyOf(r5, r4);
    }

    public Map.Entry<K, Object> b(int r3) {
        c();
        if (r3 >= this.f8891b) goto L7;
        return (a) this.f8890a[r3];
    L7:
        throw new ArrayIndexOutOfBoundsException(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        at0.a(r3);
        return put(null, r4);
    }
}
