package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class DataMap extends AbstractMap<String, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f35547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ClassInfo f35548b;

    final class Entry implements Map.Entry<String, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f35549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FieldInfo f35550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DataMap f35551c;

        Entry(DataMap r3, FieldInfo r4, Object r5) {
            this.f35551c = r3;
            this.f35550b = r4;
            this.f35549a = Preconditions.d(r5);
        }

        public String a() {
            String r3 = this.f35550b.e();
            if (this.f35551c.f35548b.d() == true) goto L5;
            return r3;
        L5:
            return r3.toLowerCase();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Map.Entry) == true) goto L8;
            return false;
        L8:
            Map.Entry r6 = (Map.Entry) r5;
            if (a().equals(r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (getValue().equals(r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ String getKey() {
            return a();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f35549a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return a().hashCode() ^ getValue().hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r4) {
            Object r3 = this.f35549a;
            this.f35549a = Preconditions.d(r4);
            this.f35550b.m(this.f35551c.f35547a, r4);
            return r3;
        }
    }

    final class EntryIterator implements Iterator<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f35552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private FieldInfo f35553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f35554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f35555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private FieldInfo f35557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ DataMap f35558g;

        EntryIterator(DataMap r3) {
            this.f35558g = r3;
            this.f35552a = -1;
        }

        public Map.Entry b() {
            if (hasNext() == false) goto L7;
            FieldInfo r3 = this.f35553b;
            this.f35557f = r3;
            Object r4 = this.f35554c;
            this.f35556e = false;
            this.f35555d = false;
            this.f35553b = null;
            this.f35554c = null;
            return new Entry(this.f35558g, r3, r4);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f35556e == true) goto L11;
            this.f35556e = true;
            this.f35554c = null;
        L6:
            if (this.f35554c != null) goto L11;
            int r3 = this.f35552a + 1;
            this.f35552a = r3;
            if (r3 >= this.f35558g.f35548b.f35532d.size()) goto L11;
            ClassInfo r4 = this.f35558g.f35548b;
            FieldInfo r5 = r4.b((String) r4.f35532d.get(this.f35552a));
            this.f35553b = r5;
            this.f35554c = r5.g(this.f35558g.f35547a);
        L11:
            if (this.f35554c == null) goto L13;
            return true;
        L13:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Map.Entry<String, Object> next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f35557f != null) goto L5;
        L7:
            boolean r3 = false;
        L8:
            Preconditions.g(r3);
            this.f35555d = true;
            this.f35557f.m(this.f35558g.f35547a, null);
            return;
        L5:
            if (this.f35555d == true) goto L7;
            r3 = true;
            goto L8
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DataMap f35559a;

        EntrySet(DataMap r3) {
            this.f35559a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterator r3 = this.f35559a.f35548b.f35532d.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            String r4 = (String) r3.next();
            this.f35559a.f35548b.b(r4).m(this.f35559a.f35547a, null);
            goto L4
        }

        public EntryIterator d() {
            return new EntryIterator(this.f35559a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            Iterator r3 = this.f35559a.f35548b.f35532d.iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            String r4 = (String) r3.next();
            if (this.f35559a.f35548b.b(r4).g(this.f35559a.f35547a) == null) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator r3 = this.f35559a.f35548b.f35532d.iterator();
            int r4 = 0;
        L4:
            if (r3.hasNext() == false) goto L8;
            String r5 = (String) r3.next();
            if (this.f35559a.f35548b.b(r5).g(this.f35559a.f35547a) == null) goto L4;
            r4 = r4 + 1;
            goto L4
        L8:
            return r4;
        }
    }

    DataMap(Object r3, boolean r4) {
        this.f35547a = r3;
        ClassInfo r5 = ClassInfo.g(r3.getClass(), r4);
        this.f35548b = r5;
        Preconditions.a(!r5.e());
    }

    public EntrySet a() {
        return new EntrySet(this);
    }

    public Object b(String r4, Object r5) {
        FieldInfo r3 = this.f35548b.b(r4);
        String r6 = String.valueOf(r4);
        if (r6.length() == 0) goto L5;
        String r7 = "no field of key ".concat(r6);
    L6:
        Preconditions.e(r3, r7);
        Object r8 = r3.g(this.f35547a);
        r3.m(this.f35547a, Preconditions.d(r5));
        return r8;
    L5:
        r7 = new String("no field of key ");
        goto L6
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        if (get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        if ((r3 instanceof String) == true) goto L5;
        return null;
    L5:
        FieldInfo r4 = this.f35548b.b((String) r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.g(this.f35547a);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return b((String) r3, r4);
    }
}
