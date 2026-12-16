package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ArrayMap<K, V> extends AbstractMap<K, V> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f35506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f35507b;

    final class Entry implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f35508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayMap f35509b;

        Entry(ArrayMap r3, int r4) {
            this.f35509b = r3;
            this.f35508a = r4;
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
            if (Objects.a(getKey(), r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (Objects.a(getValue(), r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f35509b.h(this.f35508a);
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f35509b.i(this.f35508a);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode() ^ getValue().hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            return this.f35509b.m(this.f35508a, r3);
        }
    }

    final class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f35510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f35511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayMap f35512c;

        EntryIterator(ArrayMap r3) {
            this.f35512c = r3;
        }

        public Map.Entry b() {
            int r3 = this.f35511b;
            ArrayMap r4 = this.f35512c;
            if (r3 == r4.f35506a) goto L7;
            this.f35511b = r3 + 1;
            return new Entry(r4, r3);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f35511b >= this.f35512c.f35506a) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            int r3 = this.f35511b - 1;
            if (this.f35510a == true) goto L8;
            if (r3 < 0) goto L8;
            this.f35512c.j(r3);
            this.f35510a = true;
            return;
        L8:
            throw new IllegalArgumentException();
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayMap f35513a;

        EntrySet(ArrayMap r3) {
            this.f35513a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(this.f35513a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f35513a.f35506a;
        }
    }

    public ArrayMap() {
    }

    public static ArrayMap c() {
        return new ArrayMap();
    }

    private int f(Object r5) {
        int r3 = this.f35506a << 1;
        Object[] r4 = this.f35507b;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L12;
        Object r7 = r4[r6];
        if (r5 != null) goto L9;
        if (r7 != null) goto L11;
    L10:
        return r6;
    L11:
        r6 = r6 + 2;
        goto L3
    L9:
        if (r5.equals(r7) == false) goto L11;
    L12:
        return -2;
    }

    private Object l(int r7) {
        int r3 = this.f35506a << 1;
        if (r7 < 0) goto L11;
        if (r7 >= r3) goto L11;
        Object r4 = r(r7 + 1);
        Object[] r5 = this.f35507b;
        int r6 = (r3 - r7) - 2;
        if (r6 == 0) goto L9;
        System.arraycopy(r5, r7 + 2, r5, r7, r6);
    L9:
        this.f35506a--;
        o(r3 - 2, null, null);
        return r4;
    L11:
        return null;
    }

    private void o(int r3, Object r4, Object r5) {
        Object[] r6 = this.f35507b;
        r6[r3] = r4;
        r6[r3 + 1] = r5;
    }

    private void q(int r4) {
        if (r4 != 0) goto L5;
        this.f35507b = null;
        return;
    L5:
        int r3 = this.f35506a;
        Object[] r5 = this.f35507b;
        if (r3 != 0) goto L8;
    L9:
        Object[] r6 = new Object[r4];
        this.f35507b = r6;
        if (r3 == 0) goto L14;
        System.arraycopy(r5, 0, r6, 0, r3 << 1);
        return;
    L14:
        return;
    L8:
        if (r4 != r5.length) goto L9;
    }

    private Object r(int r3) {
        if (r3 >= 0) goto L6;
        return null;
    L6:
        return this.f35507b[r3];
    }

    public ArrayMap b() {
        ArrayMap r3 = (ArrayMap) super.clone();     // Catch: CloneNotSupportedException -> L6
        Object[] r4 = this.f35507b;     // Catch: CloneNotSupportedException -> L6
        if (r4 == null) goto L5;
        int r5 = r4.length;     // Catch: CloneNotSupportedException -> L6
        Object[] r6 = new Object[r5];     // Catch: CloneNotSupportedException -> L6
        r3.f35507b = r6;     // Catch: CloneNotSupportedException -> L6
        System.arraycopy(r4, 0, r6, 0, r5);     // Catch: CloneNotSupportedException -> L6
    L5:
        return r3;
    L6:
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f35506a = 0;
        this.f35507b = null;
    }

    @Override // java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r3) {
        if ((-2) == f(r3)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object r6) {
        int r3 = this.f35506a << 1;
        Object[] r4 = this.f35507b;
        int r5 = 1;
    L3:
        if (r5 >= r3) goto L12;
        Object r7 = r4[r5];
        if (r6 != null) goto L9;
        if (r7 != null) goto L11;
    L10:
        return true;
    L11:
        r5 = r5 + 2;
        goto L3
    L9:
        if (r6.equals(r7) == false) goto L11;
    L12:
        return false;
    }

    public final void e(int r4) {
        if (r4 < 0) goto L17;
        Object[] r3 = this.f35507b;
        int r5 = r4 << 1;
        if (r3 != null) goto L6;
        int r6 = 0;
    L7:
        if (r5 <= r6) goto L18;
        int r7 = (r6 / 2) * 3;
        int r8 = r7 + 1;
        if ((r8 % 2) == 0) goto L11;
        r8 = r7 + 2;
    L11:
        if (r8 < r5) goto L14;
        r5 = r8;
    L14:
        q(r5);
        return;
    L18:
        return;
    L6:
        r6 = r3.length;
        goto L7
    L17:
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new EntrySet(this);
    }

    public final int g(Object r3) {
        return f(r3) >> 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r3) {
        return r(f(r3) + 1);
    }

    public final Object h(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.f35506a) goto L7;
        return null;
    L7:
        return this.f35507b[r3 << 1];
    }

    public final Object i(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.f35506a) goto L7;
        return null;
    L7:
        return r((r3 << 1) + 1);
    }

    public final Object j(int r3) {
        return l(r3 << 1);
    }

    public final Object m(int r3, Object r4) {
        int r5 = this.f35506a;
        if (r3 < 0) goto L8;
        if (r3 >= r5) goto L8;
        int r6 = (r3 << 1) + 1;
        Object r7 = r(r6);
        this.f35507b[r6] = r4;
        return r7;
    L8:
        throw new IndexOutOfBoundsException();
    }

    public final Object n(int r3, Object r4, Object r5) {
        if (r3 < 0) goto L8;
        int r6 = r3 + 1;
        e(r6);
        int r7 = r3 << 1;
        Object r8 = r(r7 + 1);
        o(r7, r4, r5);
        if (r6 <= this.f35506a) goto L6;
        this.f35506a = r6;
    L6:
        return r8;
    L8:
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object r3, Object r4) {
        int r5 = g(r3);
        if (r5 != (-1)) goto L6;
        r5 = this.f35506a;
    L6:
        return n(r5, r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        return l(f(r3));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f35506a;
    }
}
