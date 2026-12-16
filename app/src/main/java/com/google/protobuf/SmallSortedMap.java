package com.google.protobuf;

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

/* JADX INFO: loaded from: classes5.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f45390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f45391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile EntrySet f45393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f45394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile DescendingEntrySet f45395g;

    private class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f45397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f45398c;

        private DescendingEntryIterator(SmallSortedMap r3) {
            this.f45398c = r3;
            this.f45396a = SmallSortedMap.b(r3).size();
        }

        private Iterator b() {
            if (this.f45397b != null) goto L6;
            this.f45397b = SmallSortedMap.e(this.f45398c).entrySet().iterator();
        L6:
            return this.f45397b;
        }

        public Map.Entry c() {
            if (b().hasNext() == true) goto L5;
            List r3 = SmallSortedMap.b(this.f45398c);
            int r4 = this.f45396a - 1;
            this.f45396a = r4;
            return (Map.Entry) r3.get(r4);
        L5:
            return (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r3 = this.f45396a;
            if (r3 <= 0) goto L7;
            if (r3 > SmallSortedMap.b(this.f45398c).size()) goto L7;
            return true;
        L7:
            if (b().hasNext() == true) goto L12;
            return false;
        L12:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ DescendingEntryIterator(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f45399b;

        private DescendingEntrySet(SmallSortedMap r3) {
            this.f45399b = r3;
            super(r3, null);
        }

        @Override // com.google.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DescendingEntryIterator(this.f45399b, null);
        }

        /* synthetic */ DescendingEntrySet(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private static class EmptySet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f45400a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f45401b = null;

        static {
            f45400a = new AnonymousClass1();
            f45401b = new AnonymousClass2();
        }

        static /* synthetic */ Iterator a() {
            return f45400a;
        }

        static Iterable b() {
            return f45401b;
        }
    }

    private class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f45402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f45403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f45404c;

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
            return this.f45402a;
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
            if (b(this.f45402a, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (b(this.f45403b, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return d();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f45403b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable r3 = this.f45402a;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            Object r6 = this.f45403b;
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
            SmallSortedMap.a(this.f45404c);
            Object r4 = this.f45403b;
            this.f45403b = r3;
            return r4;
        }

        public String toString() {
            return this.f45402a + "=" + this.f45403b;
        }

        Entry(SmallSortedMap r3, Comparable r4, Object r5) {
            this.f45404c = r3;
            this.f45402a = r4;
            this.f45403b = r5;
        }
    }

    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f45407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f45408d;

        private EntryIterator(SmallSortedMap r3) {
            this.f45408d = r3;
            this.f45405a = -1;
        }

        private Iterator b() {
            if (this.f45407c != null) goto L6;
            this.f45407c = SmallSortedMap.c(this.f45408d).entrySet().iterator();
        L6:
            return this.f45407c;
        }

        public Map.Entry c() {
            this.f45406b = true;
            int r3 = this.f45405a + 1;
            this.f45405a = r3;
            if (r3 >= SmallSortedMap.b(this.f45408d).size()) goto L7;
            return (Map.Entry) SmallSortedMap.b(this.f45408d).get(this.f45405a);
        L7:
            return (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if ((this.f45405a + 1) >= SmallSortedMap.b(this.f45408d).size()) goto L5;
        L11:
            return true;
        L5:
            if (SmallSortedMap.c(this.f45408d).isEmpty() == false) goto L7;
            return false;
        L7:
            if (b().hasNext() == true) goto L11;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f45406b == false) goto L11;
            this.f45406b = false;
            SmallSortedMap.a(this.f45408d);
            if (this.f45405a >= SmallSortedMap.b(this.f45408d).size()) goto L8;
            SmallSortedMap r3 = this.f45408d;
            int r4 = this.f45405a;
            this.f45405a = r4 - 1;
            SmallSortedMap.d(r3, r4);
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
        final /* synthetic */ SmallSortedMap f45409a;

        private EntrySet(SmallSortedMap r3) {
            this.f45409a = r3;
        }

        public boolean a(Map.Entry r3) {
            if (contains(r3) == true) goto L6;
            this.f45409a.r((Comparable) r3.getKey(), r3.getValue());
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
            this.f45409a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r5 = this.f45409a.get(r4.getKey());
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
            return new EntryIterator(this.f45409a, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            if (contains(r4) == false) goto L6;
            this.f45409a.remove(r4.getKey());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f45409a.size();
        }

        /* synthetic */ EntrySet(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    /* synthetic */ SmallSortedMap(int r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ void a(SmallSortedMap r3) {
        r3.g();
    }

    static /* synthetic */ List b(SmallSortedMap r3) {
        return r3.f45390b;
    }

    static /* synthetic */ Map c(SmallSortedMap r3) {
        return r3.f45391c;
    }

    static /* synthetic */ Object d(SmallSortedMap r3, int r4) {
        return r3.s(r4);
    }

    static /* synthetic */ Map e(SmallSortedMap r3) {
        return r3.f45394f;
    }

    private int f(Comparable r5) {
        int r3 = this.f45390b.size();
        int r4 = r3 - 1;
        if (r4 < 0) goto L11;
        int r6 = r5.compareTo(((Entry) this.f45390b.get(r4)).d());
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
        int r10 = r5.compareTo(((Entry) this.f45390b.get(r9)).d());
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

    private void g() {
        if (this.f45392d == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void i() {
        g();
        if (this.f45390b.isEmpty() == true) goto L5;
        return;
    L5:
        if ((this.f45390b instanceof ArrayList) == true) goto L9;
        this.f45390b = new ArrayList(this.f45389a);
        return;
    }

    private SortedMap n() {
        g();
        if (this.f45391c.isEmpty() == false) goto L8;
        if ((this.f45391c instanceof TreeMap) == true) goto L8;
        TreeMap r3 = new TreeMap();
        this.f45391c = r3;
        this.f45394f = r3.descendingMap();
    L8:
        return (SortedMap) this.f45391c;
    }

    static SmallSortedMap q(final int r3) {
        return new AnonymousClass1(r3);
    }

    private Object s(int r5) {
        g();
        Object r6 = ((Entry) this.f45390b.remove(r5)).getValue();
        if (this.f45391c.isEmpty() == true) goto L5;
        Iterator r3 = n().entrySet().iterator();
        this.f45390b.add(new Entry(this, (Map.Entry) r3.next()));
        r3.remove();
    L5:
        return r6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (this.f45390b.isEmpty() == true) goto L6;
        this.f45390b.clear();
    L6:
        if (this.f45391c.isEmpty() == true) goto L9;
        this.f45391c.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (f(r4) < 0) goto L5;
        return true;
    L5:
        if (this.f45391c.containsKey(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f45393e != null) goto L6;
        this.f45393e = new EntrySet(this, null);
    L6:
        return this.f45393e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SmallSortedMap) == false) goto L8;
        SmallSortedMap r9 = (SmallSortedMap) r8;
        int r3 = size();
        if (r3 == r9.size()) goto L12;
        return false;
    L12:
        int r4 = k();
        if (r4 != r9.k()) goto L15;
        int r5 = 0;
    L17:
        if (r5 >= r4) goto L22;
        if (j(r5).equals(r9.j(r5)) == false) goto L20;
        r5 = r5 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r4 != r3) goto L24;
        return true;
    L24:
        return this.f45391c.equals(r9.f45391c);
    L15:
        return entrySet().equals(r9.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = f(r4);
        if (r5 < 0) goto L7;
        return ((Entry) this.f45390b.get(r5)).getValue();
    L7:
        return this.f45391c.get(r4);
    }

    Set h() {
        if (this.f45395g != null) goto L6;
        this.f45395g = new DescendingEntrySet(this, null);
    L6:
        return this.f45395g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int r3 = k();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = r5 + ((Entry) this.f45390b.get(r4)).hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        if (l() > 0) goto L8;
        return r5;
    L8:
        return r5 + this.f45391c.hashCode();
    }

    public Map.Entry j(int r3) {
        return (Map.Entry) this.f45390b.get(r3);
    }

    public int k() {
        return this.f45390b.size();
    }

    public int l() {
        return this.f45391c.size();
    }

    public Iterable m() {
        if (this.f45391c.isEmpty() == false) goto L7;
        return EmptySet.b();
    L7:
        return this.f45391c.entrySet();
    }

    public boolean o() {
        return this.f45392d;
    }

    public void p() {
        if (this.f45392d == false) goto L5;
        return;
    L5:
        if (this.f45391c.isEmpty() == false) goto L7;
        Map r3 = Collections.EMPTY_MAP;
    L8:
        this.f45391c = r3;
        if (this.f45394f.isEmpty() == false) goto L11;
        Map r4 = Collections.EMPTY_MAP;
    L12:
        this.f45394f = r4;
        this.f45392d = true;
        return;
    L11:
        r4 = Collections.unmodifiableMap(this.f45394f);
        goto L12
    L7:
        r3 = Collections.unmodifiableMap(this.f45391c);
        goto L8
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return r((Comparable) r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object r(Comparable r5, Object r6) {
        g();
        int r3 = f(r5);
        if (r3 >= 0) goto L5;
        i();
        int r4 = -(r3 + 1);
        if (r4 >= this.f45389a) goto L9;
        int r7 = this.f45390b.size();
        int r8 = this.f45389a;
        if (r7 != r8) goto L13;
        Entry r9 = (Entry) this.f45390b.remove(r8 - 1);
        n().put(r9.d(), r9.getValue());
    L13:
        this.f45390b.add(r4, new Entry(this, r5, r6));
        return null;
    L9:
        return n().put(r5, r6);
    L5:
        return ((Entry) this.f45390b.get(r3)).setValue(r6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        g();
        Comparable r4 = (Comparable) r3;
        int r5 = f(r4);
        if (r5 < 0) goto L7;
        return s(r5);
    L7:
        if (this.f45391c.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.f45391c.remove(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f45390b.size() + this.f45391c.size();
    }

    private SmallSortedMap(int r3) {
        this.f45389a = r3;
        this.f45390b = Collections.EMPTY_LIST;
        Map r4 = Collections.EMPTY_MAP;
        this.f45391c = r4;
        this.f45394f = r4;
    }
}
