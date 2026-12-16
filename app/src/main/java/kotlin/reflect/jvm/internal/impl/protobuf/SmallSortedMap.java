package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f89491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f89492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile EntrySet f89494e;

    private static class EmptySet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f89495a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f89496b = null;

        static {
            f89495a = new AnonymousClass1();
            f89496b = new AnonymousClass2();
        }

        static /* synthetic */ Iterator a() {
            return f89495a;
        }

        static Iterable b() {
            return f89496b;
        }
    }

    private class Entry implements Comparable<SmallSortedMap<K, V>.Entry>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f89497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f89498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f89499c;

        Entry(SmallSortedMap r3, Map.Entry r4) {
            this(r3, (Comparable) r4.getKey(), r4.getValue());
        }

        private boolean b(Object r3, Object r4) {
            if (r3 != null) goto L9;
            if (r4 != null) goto L6;
            return true;
        L6:
            return false;
        L9:
            return r3.equals(r4);
        }

        public int a(Entry r3) {
            return d().compareTo(r3.d());
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return a((Entry) r3);
        }

        public Comparable d() {
            return this.f89497a;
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
            if (b(this.f89497a, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (b(this.f89498b, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return d();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f89498b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable r3 = this.f89497a;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            Object r6 = this.f89498b;
            if (r6 == null) goto L11;
            r4 = r6.hashCode();
        L11:
            return r5 ^ r4;
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            SmallSortedMap.a(this.f89499c);
            Object r4 = this.f89498b;
            this.f89498b = r3;
            return r4;
        }

        public String toString() {
            String r3 = String.valueOf(this.f89497a);
            String r4 = String.valueOf(this.f89498b);
            StringBuilder r5 = new StringBuilder((r3.length() + 1) + r4.length());
            r5.append(r3);
            r5.append("=");
            r5.append(r4);
            return r5.toString();
        }

        Entry(SmallSortedMap r3, Comparable r4, Object r5) {
            this.f89499c = r3;
            this.f89497a = r4;
            this.f89498b = r5;
        }
    }

    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f89500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f89501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f89502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f89503d;

        private EntryIterator(SmallSortedMap r3) {
            this.f89503d = r3;
            this.f89500a = -1;
        }

        private Iterator b() {
            if (this.f89502c != null) goto L6;
            this.f89502c = SmallSortedMap.d(this.f89503d).entrySet().iterator();
        L6:
            return this.f89502c;
        }

        public Map.Entry c() {
            this.f89501b = true;
            int r3 = this.f89500a + 1;
            this.f89500a = r3;
            if (r3 >= SmallSortedMap.b(this.f89503d).size()) goto L7;
            return (Map.Entry) SmallSortedMap.b(this.f89503d).get(this.f89500a);
        L7:
            return (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if ((this.f89500a + 1) >= SmallSortedMap.b(this.f89503d).size()) goto L5;
        L9:
            return true;
        L5:
            if (b().hasNext() == true) goto L9;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f89501b == false) goto L11;
            this.f89501b = false;
            SmallSortedMap.a(this.f89503d);
            if (this.f89500a >= SmallSortedMap.b(this.f89503d).size()) goto L8;
            SmallSortedMap r3 = this.f89503d;
            int r4 = this.f89500a;
            this.f89500a = r4 - 1;
            SmallSortedMap.c(r3, r4);
            return;
        L8:
            b().remove();
            return;
        L11:
            throw new IllegalStateException("remove() was called before next()");
        }

        /* synthetic */ EntryIterator(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f89504a;

        private EntrySet(SmallSortedMap r3) {
            this.f89504a = r3;
        }

        public boolean a(Map.Entry r3) {
            if (contains(r3) == true) goto L6;
            this.f89504a.o((Comparable) r3.getKey(), r3.getValue());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public /* bridge */ /* synthetic */ boolean add(Object r3) {
            return a((Map.Entry) r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f89504a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r5 = this.f89504a.get(r4.getKey());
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
        public Iterator iterator() {
            return new EntryIterator(this.f89504a, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            if (contains(r4) == false) goto L6;
            this.f89504a.remove(r4.getKey());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f89504a.size();
        }

        /* synthetic */ EntrySet(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    /* synthetic */ SmallSortedMap(int r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ void a(SmallSortedMap r3) {
        r3.f();
    }

    static /* synthetic */ List b(SmallSortedMap r3) {
        return r3.f89491b;
    }

    static /* synthetic */ Object c(SmallSortedMap r3, int r4) {
        return r3.p(r4);
    }

    static /* synthetic */ Map d(SmallSortedMap r3) {
        return r3.f89492c;
    }

    private int e(Comparable r5) {
        int r3 = this.f89491b.size();
        int r4 = r3 - 1;
        if (r4 < 0) goto L11;
        int r6 = r5.compareTo(((Entry) this.f89491b.get(r4)).d());
        if (r6 <= 0) goto L9;
        int r7 = r3 + 1;
    L8:
        return -r7;
    L9:
        if (r6 != 0) goto L11;
        return r4;
    L11:
        int r8 = 0;
    L12:
        if (r8 > r4) goto L19;
        int r9 = (r8 + r4) / 2;
        int r10 = r5.compareTo(((Entry) this.f89491b.get(r9)).d());
        if (r10 < 0) goto L15;
        if (r10 <= 0) goto L18;
        r8 = r9 + 1;
        goto L12
    L18:
        return r9;
    L15:
        r4 = r9 - 1;
        goto L12
    L19:
        r7 = r8 + 1;
        goto L8
    }

    private void f() {
        if (this.f89493d == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void g() {
        f();
        if (this.f89491b.isEmpty() == true) goto L5;
        return;
    L5:
        if ((this.f89491b instanceof ArrayList) == true) goto L9;
        this.f89491b = new ArrayList(this.f89490a);
        return;
    }

    private SortedMap k() {
        f();
        if (this.f89492c.isEmpty() == false) goto L8;
        if ((this.f89492c instanceof TreeMap) == true) goto L8;
        this.f89492c = new TreeMap();
    L8:
        return (SortedMap) this.f89492c;
    }

    static SmallSortedMap n(final int r3) {
        return new AnonymousClass1(r3);
    }

    private Object p(int r5) {
        f();
        Object r6 = ((Entry) this.f89491b.remove(r5)).getValue();
        if (this.f89492c.isEmpty() == true) goto L5;
        Iterator r3 = k().entrySet().iterator();
        this.f89491b.add(new Entry(this, (Map.Entry) r3.next()));
        r3.remove();
    L5:
        return r6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (this.f89491b.isEmpty() == true) goto L6;
        this.f89491b.clear();
    L6:
        if (this.f89492c.isEmpty() == true) goto L9;
        this.f89492c.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (e(r4) < 0) goto L5;
        return true;
    L5:
        if (this.f89492c.containsKey(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f89494e != null) goto L6;
        this.f89494e = new EntrySet(this, null);
    L6:
        return this.f89494e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = e(r4);
        if (r5 < 0) goto L7;
        return ((Entry) this.f89491b.get(r5)).getValue();
    L7:
        return this.f89492c.get(r4);
    }

    public Map.Entry h(int r3) {
        return (Map.Entry) this.f89491b.get(r3);
    }

    public int i() {
        return this.f89491b.size();
    }

    public Iterable j() {
        if (this.f89492c.isEmpty() == false) goto L7;
        return EmptySet.b();
    L7:
        return this.f89492c.entrySet();
    }

    public boolean l() {
        return this.f89493d;
    }

    public void m() {
        if (this.f89493d == false) goto L5;
        return;
    L5:
        if (this.f89492c.isEmpty() == false) goto L7;
        Map r3 = Collections.EMPTY_MAP;
    L8:
        this.f89492c = r3;
        this.f89493d = true;
        return;
    L7:
        r3 = Collections.unmodifiableMap(this.f89492c);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object o(Comparable r5, Object r6) {
        f();
        int r3 = e(r5);
        if (r3 >= 0) goto L5;
        g();
        int r4 = -(r3 + 1);
        if (r4 >= this.f89490a) goto L9;
        int r7 = this.f89491b.size();
        int r8 = this.f89490a;
        if (r7 != r8) goto L13;
        Entry r9 = (Entry) this.f89491b.remove(r8 - 1);
        k().put(r9.d(), r9.getValue());
    L13:
        this.f89491b.add(r4, new Entry(this, r5, r6));
        return null;
    L9:
        return k().put(r5, r6);
    L5:
        return ((Entry) this.f89491b.get(r3)).setValue(r6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return o((Comparable) r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        f();
        Comparable r4 = (Comparable) r3;
        int r5 = e(r4);
        if (r5 < 0) goto L7;
        return p(r5);
    L7:
        if (this.f89492c.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.f89492c.remove(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f89491b.size() + this.f89492c.size();
    }

    private SmallSortedMap(int r3) {
        this.f89490a = r3;
        this.f89491b = Collections.EMPTY_LIST;
        this.f89492c = Collections.EMPTY_MAP;
    }
}
