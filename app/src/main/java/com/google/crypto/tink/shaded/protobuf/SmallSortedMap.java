package com.google.crypto.tink.shaded.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f40665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f40667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile EntrySet f40669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f40670f;

    private class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f40671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f40672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f40673c;

        /* synthetic */ DescendingEntryIterator(SmallSortedMap r3, z r4) {
            this(r3);
        }

        private Iterator b() {
            if (this.f40672b != null) goto L6;
            this.f40672b = SmallSortedMap.d(this.f40673c).entrySet().iterator();
        L6:
            return this.f40672b;
        }

        public Map.Entry c() {
            if (b().hasNext() == true) goto L5;
            Object[] r3 = SmallSortedMap.a(this.f40673c);
            int r4 = this.f40671a - 1;
            this.f40671a = r4;
            return (Entry) r3[r4];
        L5:
            return (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r3 = this.f40671a;
            if (r3 <= 0) goto L7;
            if (r3 > SmallSortedMap.b(this.f40673c)) goto L7;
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

        private DescendingEntryIterator(SmallSortedMap r3) {
            this.f40673c = r3;
            this.f40671a = SmallSortedMap.b(r3);
        }
    }

    private class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f40674b;

        /* synthetic */ DescendingEntrySet(SmallSortedMap r3, z r4) {
            this(r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DescendingEntryIterator(this.f40674b, null);
        }

        private DescendingEntrySet(SmallSortedMap r3) {
            this.f40674b = r3;
            super(r3, null);
        }
    }

    private class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f40675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f40676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f40677c;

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
            return this.f40675a;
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
            if (b(this.f40675a, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (b(this.f40676b, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return d();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f40676b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable r3 = this.f40675a;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            Object r6 = this.f40676b;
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
            SmallSortedMap.e(this.f40677c);
            Object r4 = this.f40676b;
            this.f40676b = r3;
            return r4;
        }

        public String toString() {
            return String.valueOf(this.f40675a) + "=" + String.valueOf(this.f40676b);
        }

        Entry(SmallSortedMap r3, Comparable r4, Object r5) {
            this.f40677c = r3;
            this.f40675a = r4;
            this.f40676b = r5;
        }
    }

    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f40678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f40679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f40680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f40681d;

        /* synthetic */ EntryIterator(SmallSortedMap r3, z r4) {
            this(r3);
        }

        private Iterator b() {
            if (this.f40680c != null) goto L6;
            this.f40680c = SmallSortedMap.c(this.f40681d).entrySet().iterator();
        L6:
            return this.f40680c;
        }

        public Map.Entry c() {
            this.f40679b = true;
            int r3 = this.f40678a + 1;
            this.f40678a = r3;
            if (r3 >= SmallSortedMap.b(this.f40681d)) goto L7;
            return (Entry) SmallSortedMap.a(this.f40681d)[this.f40678a];
        L7:
            return (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if ((this.f40678a + 1) >= SmallSortedMap.b(this.f40681d)) goto L5;
        L11:
            return true;
        L5:
            if (SmallSortedMap.c(this.f40681d).isEmpty() == false) goto L7;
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
            if (this.f40679b == false) goto L11;
            this.f40679b = false;
            SmallSortedMap.e(this.f40681d);
            if (this.f40678a >= SmallSortedMap.b(this.f40681d)) goto L8;
            SmallSortedMap r3 = this.f40681d;
            int r4 = this.f40678a;
            this.f40678a = r4 - 1;
            SmallSortedMap.f(r3, r4);
            return;
        L8:
            b().remove();
            return;
        L11:
            throw new IllegalStateException("remove() was called before next()");
        }

        private EntryIterator(SmallSortedMap r3) {
            this.f40681d = r3;
            this.f40678a = -1;
        }
    }

    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmallSortedMap f40682a;

        /* synthetic */ EntrySet(SmallSortedMap r3, z r4) {
            this(r3);
        }

        public boolean a(Map.Entry r3) {
            if (contains(r3) == true) goto L6;
            this.f40682a.s((Comparable) r3.getKey(), r3.getValue());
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
            this.f40682a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r5 = this.f40682a.get(r4.getKey());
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
            return new EntryIterator(this.f40682a, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            if (contains(r4) == false) goto L6;
            this.f40682a.remove(r4.getKey());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f40682a.size();
        }

        private EntrySet(SmallSortedMap r3) {
            this.f40682a = r3;
        }
    }

    /* synthetic */ SmallSortedMap(z r3) {
        this();
    }

    static /* bridge */ /* synthetic */ Object[] a(SmallSortedMap r3) {
        return r3.f40665a;
    }

    static /* bridge */ /* synthetic */ int b(SmallSortedMap r3) {
        return r3.f40666b;
    }

    static /* bridge */ /* synthetic */ Map c(SmallSortedMap r3) {
        return r3.f40667c;
    }

    static /* bridge */ /* synthetic */ Map d(SmallSortedMap r3) {
        return r3.f40670f;
    }

    static /* bridge */ /* synthetic */ void e(SmallSortedMap r3) {
        r3.h();
    }

    static /* bridge */ /* synthetic */ Object f(SmallSortedMap r3, int r4) {
        return r3.t(r4);
    }

    private int g(Comparable r5) {
        int r3 = this.f40666b;
        int r4 = r3 - 1;
        if (r4 < 0) goto L11;
        int r6 = r5.compareTo(((Entry) this.f40665a[r4]).d());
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
        int r10 = r5.compareTo(((Entry) this.f40665a[r9]).d());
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

    private void h() {
        if (this.f40668d == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void j() {
        h();
        if (this.f40665a != null) goto L6;
        this.f40665a = new Object[16];
        return;
    }

    private SortedMap o() {
        h();
        if (this.f40667c.isEmpty() == false) goto L8;
        if ((this.f40667c instanceof TreeMap) == true) goto L8;
        TreeMap r3 = new TreeMap();
        this.f40667c = r3;
        this.f40670f = r3.descendingMap();
    L8:
        return (SortedMap) this.f40667c;
    }

    static SmallSortedMap r() {
        return new AnonymousClass1();
    }

    private Object t(int r6) {
        h();
        Object r3 = ((Entry) this.f40665a[r6]).getValue();
        Object[] r4 = this.f40665a;
        System.arraycopy(r4, r6 + 1, r4, r6, (this.f40666b - r6) - 1);
        this.f40666b--;
        if (this.f40667c.isEmpty() == true) goto L5;
        Iterator r7 = o().entrySet().iterator();
        this.f40665a[this.f40666b] = new Entry(this, (Map.Entry) r7.next());
        this.f40666b++;
        r7.remove();
    L5:
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (this.f40666b == 0) goto L6;
        this.f40665a = null;
        this.f40666b = 0;
    L6:
        if (this.f40667c.isEmpty() == true) goto L9;
        this.f40667c.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (g(r4) < 0) goto L5;
        return true;
    L5:
        if (this.f40667c.containsKey(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f40669e != null) goto L6;
        this.f40669e = new EntrySet(this, null);
    L6:
        return this.f40669e;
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
        int r4 = l();
        if (r4 != r9.l()) goto L15;
        int r5 = 0;
    L17:
        if (r5 >= r4) goto L22;
        if (k(r5).equals(r9.k(r5)) == false) goto L20;
        r5 = r5 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r4 != r3) goto L24;
        return true;
    L24:
        return this.f40667c.equals(r9.f40667c);
    L15:
        return entrySet().equals(r9.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = g(r4);
        if (r5 < 0) goto L7;
        return ((Entry) this.f40665a[r5]).getValue();
    L7:
        return this.f40667c.get(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int r3 = l();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = r5 + this.f40665a[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        if (m() > 0) goto L8;
        return r5;
    L8:
        return r5 + this.f40667c.hashCode();
    }

    Set i() {
        return new DescendingEntrySet(this, null);
    }

    public Map.Entry k(int r3) {
        if (r3 >= this.f40666b) goto L7;
        return (Entry) this.f40665a[r3];
    L7:
        throw new ArrayIndexOutOfBoundsException(r3);
    }

    public int l() {
        return this.f40666b;
    }

    public int m() {
        return this.f40667c.size();
    }

    public Iterable n() {
        if (this.f40667c.isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return this.f40667c.entrySet();
    }

    public boolean p() {
        return this.f40668d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return s((Comparable) r3, r4);
    }

    public void q() {
        if (this.f40668d == false) goto L5;
        return;
    L5:
        if (this.f40667c.isEmpty() == false) goto L7;
        Map r3 = Collections.EMPTY_MAP;
    L8:
        this.f40667c = r3;
        if (this.f40670f.isEmpty() == false) goto L11;
        Map r4 = Collections.EMPTY_MAP;
    L12:
        this.f40670f = r4;
        this.f40668d = true;
        return;
    L11:
        r4 = Collections.unmodifiableMap(this.f40670f);
        goto L12
    L7:
        r3 = Collections.unmodifiableMap(this.f40667c);
        goto L8
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        h();
        Comparable r4 = (Comparable) r3;
        int r5 = g(r4);
        if (r5 < 0) goto L7;
        return t(r5);
    L7:
        if (this.f40667c.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.f40667c.remove(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object s(Comparable r5, Object r6) {
        h();
        int r3 = g(r5);
        if (r3 >= 0) goto L5;
        j();
        int r4 = -(r3 + 1);
        if (r4 >= 16) goto L9;
        int r7 = this.f40666b;
        if (r7 != 16) goto L13;
        Entry r8 = (Entry) this.f40665a[15];
        this.f40666b = r7 - 1;
        o().put(r8.d(), r8.getValue());
    L13:
        Object[] r9 = this.f40665a;
        System.arraycopy(r9, r4, r9, r4 + 1, (r9.length - r4) - 1);
        this.f40665a[r4] = new Entry(this, r5, r6);
        this.f40666b++;
        return null;
    L9:
        return o().put(r5, r6);
    L5:
        return ((Entry) this.f40665a[r3]).setValue(r6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f40666b + this.f40667c.size();
    }

    private SmallSortedMap() {
        Map r3 = Collections.EMPTY_MAP;
        this.f40667c = r3;
        this.f40670f = r3;
    }
}
