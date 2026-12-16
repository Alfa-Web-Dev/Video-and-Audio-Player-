package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap.InternalEntry;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
class MapMakerInternalMap<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final WeakValueReference f36686j = null;
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f36687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f36688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Segment[] f36689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f36690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Equivalence f36691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient InternalEntryHelper f36692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Set f36693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Collection f36694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient Set f36695i;

    static abstract class AbstractSerializationProxy<K, V> extends ForwardingConcurrentMap<K, V> implements Serializable {
        private static final long serialVersionUID = 3;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Strength f36696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Strength f36697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Equivalence f36698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Equivalence f36699f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f36700g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        transient ConcurrentMap f36701h;

        AbstractSerializationProxy(Strength r3, Strength r4, Equivalence r5, Equivalence r6, int r7, ConcurrentMap r8) {
            this.f36696c = r3;
            this.f36697d = r4;
            this.f36698e = r5;
            this.f36699f = r6;
            this.f36700g = r7;
            this.f36701h = r8;
        }

        @Override // com.google.common.collect.ForwardingConcurrentMap
        protected ConcurrentMap Y0() {
            return this.f36701h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        void Z0(ObjectInputStream r4) {
        L2:
            Object r3 = r4.readObject();
            if (r3 == null) goto L4;
            Object r5 = r4.readObject();
            this.f36701h.put(r3, r5);
            goto L2
        }

        MapMaker a1(ObjectInputStream r3) {
            int r4 = r3.readInt();
            return new MapMaker().g(r4).j(this.f36696c).k(this.f36697d).h(this.f36698e).a(this.f36700g);
        }

        void b1(ObjectOutputStream r4) {
            r4.writeInt(this.f36701h.size());
            Iterator<Map.Entry<K, V>> r3 = this.f36701h.entrySet().iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            Map.Entry<K, V> r5 = r3.next();
            r4.writeObject(r5.getKey());
            r4.writeObject(r5.getValue());
            goto L4
        L6:
            r4.writeObject(null);
        }

        @Override // com.google.common.collect.ForwardingConcurrentMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingConcurrentMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Map delegate() {
            return Y0();
        }
    }

    static abstract class AbstractStrongKeyEntry<K, V, E extends InternalEntry<K, V, E>> implements InternalEntry<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f36703b;

        AbstractStrongKeyEntry(Object r3, int r4) {
            this.f36702a = r3;
            this.f36703b = r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final int D() {
            return this.f36703b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public InternalEntry F() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getKey() {
            return this.f36702a;
        }
    }

    static abstract class AbstractWeakKeyEntry<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<K> implements InternalEntry<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f36704a;

        AbstractWeakKeyEntry(ReferenceQueue r3, Object r4, int r5) {
            super(r4, r3);
            this.f36704a = r5;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final int D() {
            return this.f36704a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public InternalEntry F() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getKey() {
            return get();
        }
    }

    static final class CleanupMapTask implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f36705a;

        @Override // java.lang.Runnable
        public void run() {
            MapMakerInternalMap r3 = (MapMakerInternalMap) this.f36705a.get();
            if (r3 == null) goto L9;
            Segment[] r4 = r3.f36689c;
            int r5 = r4.length;
            int r6 = 0;
        L5:
            if (r6 >= r5) goto L7;
            r4[r6].G();
            r6 = r6 + 1;
            goto L5
        L7:
            return;
        L9:
            throw new CancellationException();
        }
    }

    static final class DummyInternalEntry implements InternalEntry<Object, Object, DummyInternalEntry> {
        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int D() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public /* bridge */ /* synthetic */ InternalEntry F() {
            return a();
        }

        public DummyInternalEntry a() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            throw new AssertionError();
        }
    }

    final class EntryIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<Map.Entry<K, V>> {
        EntryIterator(MapMakerInternalMap r3) {
            super(r3);
        }

        public Map.Entry g() {
            return d();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return g();
        }
    }

    final class EntrySet extends SafeToArraySet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MapMakerInternalMap f36706a;

        EntrySet(MapMakerInternalMap r3) {
            this.f36706a = r3;
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36706a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            Object r3 = r5.getKey();
            if (r3 != null) goto L8;
            return false;
        L8:
            Object r6 = this.f36706a.get(r3);
            if (r6 != null) goto L11;
        L14:
            return false;
        L11:
            if (this.f36706a.p().f(r5.getValue(), r6) == false) goto L14;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f36706a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(this.f36706a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            Object r3 = r5.getKey();
            if (r3 != null) goto L8;
        L11:
            return false;
        L8:
            if (this.f36706a.remove(r3, r5.getValue()) == false) goto L11;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36706a.size();
        }
    }

    abstract class HashIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Segment f36709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AtomicReferenceArray f36710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        InternalEntry f36711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WriteThroughEntry f36712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        WriteThroughEntry f36713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ MapMakerInternalMap f36714h;

        HashIterator(MapMakerInternalMap r3) {
            this.f36714h = r3;
            this.f36707a = r3.f36689c.length - 1;
            this.f36708b = -1;
            b();
        }

        final void b() {
            this.f36712f = null;
            if (e() == false) goto L6;
            return;
        L6:
            if (f() == true) goto L21;
        L8:
            int r3 = this.f36707a;
            if (r3 < 0) goto L22;
            Segment[] r4 = this.f36714h.f36689c;
            this.f36707a = r3 - 1;
            Segment r5 = r4[r3];
            this.f36709c = r5;
            if (r5.f36717b == 0) goto L8;
            AtomicReferenceArray r6 = this.f36709c.f36720e;
            this.f36710d = r6;
            this.f36708b = r6.length() - 1;
            if (f() == false) goto L8;
            return;
        L22:
            return;
        }

        boolean c(InternalEntry r4) {
            Object r3 = r4.getKey();     // Catch: Throwable -> L7
            Object r5 = this.f36714h.f(r4);     // Catch: Throwable -> L7
            if (r5 == null) goto L9;
            this.f36712f = new WriteThroughEntry(this.f36714h, r3, r5);     // Catch: Throwable -> L7
            this.f36709c.w();
            return true;
        L9:
            this.f36709c.w();
            return false;
        L7:
            th = move-exception;
            this.f36709c.w();
            throw th;
        }

        WriteThroughEntry d() {
            WriteThroughEntry r3 = this.f36712f;
            if (r3 == null) goto L7;
            this.f36713g = r3;
            b();
            return this.f36713g;
        L7:
            throw new NoSuchElementException();
        }

        boolean e() {
            InternalEntry r3 = this.f36711e;
            if (r3 == null) goto L11;
        L4:
            this.f36711e = r3.F();
            InternalEntry r4 = this.f36711e;
            if (r4 == null) goto L15;
            if (c(r4) == true) goto L8;
            r3 = this.f36711e;
            goto L4
        L8:
            return true;
        L15:
            return false;
        L11:
            return false;
        }

        boolean f() {
        L2:
            int r3 = this.f36708b;
            if (r3 < 0) goto L12;
            AtomicReferenceArray r4 = this.f36710d;
            this.f36708b = r3 - 1;
            InternalEntry r5 = (InternalEntry) r4.get(r3);
            this.f36711e = r5;
            if (r5 == null) goto L2;
            if (c(r5) == true) goto L10;
            if (e() == false) goto L2;
            return true;
        L10:
            return true;
        L12:
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36712f == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f36713g == null) goto L5;
            boolean r3 = true;
        L6:
            CollectPreconditions.e(r3);
            this.f36714h.remove(this.f36713g.getKey());
            this.f36713g = null;
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    interface InternalEntry<K, V, E extends InternalEntry<K, V, E>> {
        int D();

        InternalEntry F();

        Object getKey();

        Object getValue();
    }

    interface InternalEntryHelper<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> {
        Segment a(MapMakerInternalMap r3, int r4);

        void b(Segment r3, InternalEntry r4, Object r5);

        Strength c();

        InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5);

        Strength e();

        InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6);
    }

    final class KeyIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<K> {
        KeyIterator(MapMakerInternalMap r3) {
            super(r3);
        }

        @Override // java.util.Iterator
        public Object next() {
            return d().getKey();
        }
    }

    final class KeySet extends SafeToArraySet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MapMakerInternalMap f36715a;

        KeySet(MapMakerInternalMap r3) {
            this.f36715a = r3;
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36715a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return this.f36715a.containsKey(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f36715a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new KeyIterator(this.f36715a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if (this.f36715a.remove(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36715a.size();
        }
    }

    private static abstract class SafeToArraySet<E> extends AbstractSet<E> {
        private SafeToArraySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.a(this).toArray();
        }

        /* synthetic */ SafeToArraySet(AnonymousClass1 r3) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] r3) {
            return MapMakerInternalMap.a(this).toArray(r3);
        }
    }

    static abstract class Segment<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MapMakerInternalMap f36716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f36717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36719d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile AtomicReferenceArray f36720e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f36721f;

        Segment(MapMakerInternalMap r3, int r4) {
            this.f36721f = new AtomicInteger();
            this.f36716a = r3;
            r(v(r4));
        }

        static boolean s(InternalEntry r3) {
            if (r3.getValue() != null) goto L6;
            return true;
        L6:
            return false;
        }

        boolean A(Object r9, int r10, WeakValueReference r11) {
            lock();
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L16
            int r4 = (r3.length() - 1) & r10;     // Catch: Throwable -> L16
            InternalEntry r5 = (InternalEntry) r3.get(r4);     // Catch: Throwable -> L16
            InternalEntry r6 = r5;
        L5:
            if (r6 == null) goto L22;
            Object r7 = r6.getKey();     // Catch: Throwable -> L16
            if (r6.D() != r10) goto L20;
            if (r7 == null) goto L20;
            if (this.f36716a.f36691e.f(r9, r7) == false) goto L20;
            if (((WeakValueEntry) r6).E() != r11) goto L18;
            this.f36718c++;     // Catch: Throwable -> L16
            InternalEntry r12 = D(r5, r6);     // Catch: Throwable -> L16
            int r13 = this.f36717b - 1;     // Catch: Throwable -> L16
            r3.set(r4, r12);     // Catch: Throwable -> L16
            this.f36717b = r13;     // Catch: Throwable -> L16
            unlock();
            return true;
        L18:
            unlock();
            return false;
        L20:
            r6 = r6.F();     // Catch: Throwable -> L16
            goto L5
        L22:
            unlock();
            return false;
        L16:
            th = move-exception;
            unlock();
            throw th;
        }

        Object B(Object r8, int r9) {
            lock();
            x();     // Catch: Throwable -> L19
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L19
            int r4 = (r3.length() - 1) & r9;     // Catch: Throwable -> L19
            InternalEntry r5 = (InternalEntry) r3.get(r4);     // Catch: Throwable -> L19
            InternalEntry r6 = r5;
        L5:
            if (r6 == null) goto L25;
            Object r7 = r6.getKey();     // Catch: Throwable -> L19
            if (r6.D() != r9) goto L23;
            if (r7 == null) goto L23;
            if (this.f36716a.f36691e.f(r8, r7) == false) goto L23;
            Object r10 = r6.getValue();     // Catch: Throwable -> L19
            if (r10 == null) goto L15;
        L16:
            this.f36718c++;     // Catch: Throwable -> L19
            InternalEntry r11 = D(r5, r6);     // Catch: Throwable -> L19
            int r12 = this.f36717b - 1;     // Catch: Throwable -> L19
            r3.set(r4, r11);     // Catch: Throwable -> L19
            this.f36717b = r12;     // Catch: Throwable -> L19
            unlock();
            return r10;
        L15:
            if (s(r6) == true) goto L16;
            unlock();
            return null;
        L23:
            r6 = r6.F();     // Catch: Throwable -> L19
            goto L5
        L25:
            unlock();
            return null;
        L19:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean C(Object r9, int r10, Object r11) {
            lock();
            x();     // Catch: Throwable -> L19
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L19
            int r4 = (r3.length() - 1) & r10;     // Catch: Throwable -> L19
            InternalEntry r5 = (InternalEntry) r3.get(r4);     // Catch: Throwable -> L19
            InternalEntry r6 = r5;
        L4:
            boolean r7 = false;
            if (r6 == null) goto L25;
            Object r8 = r6.getKey();     // Catch: Throwable -> L19
            if (r6.D() != r10) goto L23;
            if (r8 == null) goto L23;
            if (this.f36716a.f36691e.f(r9, r8) == false) goto L23;
            if (this.f36716a.p().f(r11, r6.getValue()) == false) goto L15;
            r7 = true;
        L16:
            this.f36718c++;     // Catch: Throwable -> L19
            InternalEntry r12 = D(r5, r6);     // Catch: Throwable -> L19
            int r13 = this.f36717b - 1;     // Catch: Throwable -> L19
            r3.set(r4, r12);     // Catch: Throwable -> L19
            this.f36717b = r13;     // Catch: Throwable -> L19
            unlock();
            return r7;
        L15:
            if (s(r6) == true) goto L16;
            unlock();
            return false;
        L23:
            r6 = r6.F();     // Catch: Throwable -> L19
            goto L4
        L25:
            unlock();
            return false;
        L19:
            th = move-exception;
            unlock();
            throw th;
        }

        InternalEntry D(InternalEntry r4, InternalEntry r5) {
            int r3 = this.f36717b;
            InternalEntry r6 = r5.F();
        L3:
            if (r4 == r5) goto L9;
            InternalEntry r7 = h(r4, r6);
            if (r7 == null) goto L7;
            r6 = r7;
        L8:
            r4 = r4.F();
            goto L3
        L7:
            r3 = r3 - 1;
            goto L8
        L9:
            this.f36717b = r3;
            return r6;
        }

        Object E(Object r8, int r9, Object r10) {
            lock();
            x();     // Catch: Throwable -> L17
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L17
            int r4 = (r3.length() - 1) & r9;     // Catch: Throwable -> L17
            InternalEntry r5 = (InternalEntry) r3.get(r4);     // Catch: Throwable -> L17
            InternalEntry r6 = r5;
        L5:
            if (r6 == null) goto L26;
            Object r7 = r6.getKey();     // Catch: Throwable -> L17
            if (r6.D() != r9) goto L24;
            if (r7 == null) goto L24;
            if (this.f36716a.f36691e.f(r8, r7) == false) goto L24;
            Object r11 = r6.getValue();     // Catch: Throwable -> L17
            if (r11 == null) goto L14;
            this.f36718c++;     // Catch: Throwable -> L17
            J(r6, r10);     // Catch: Throwable -> L17
            unlock();
            return r11;
        L14:
            if (s(r6) == false) goto L19;
            this.f36718c++;     // Catch: Throwable -> L17
            InternalEntry r12 = D(r5, r6);     // Catch: Throwable -> L17
            int r13 = this.f36717b - 1;     // Catch: Throwable -> L17
            r3.set(r4, r12);     // Catch: Throwable -> L17
            this.f36717b = r13;     // Catch: Throwable -> L17
        L19:
            unlock();
            return null;
        L24:
            r6 = r6.F();     // Catch: Throwable -> L17
            goto L5
        L26:
            unlock();
            return null;
        L17:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean F(Object r9, int r10, Object r11, Object r12) {
            lock();
            x();     // Catch: Throwable -> L17
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L17
            int r4 = (r3.length() - 1) & r10;     // Catch: Throwable -> L17
            InternalEntry r5 = (InternalEntry) r3.get(r4);     // Catch: Throwable -> L17
            InternalEntry r6 = r5;
        L5:
            if (r6 == null) goto L30;
            Object r7 = r6.getKey();     // Catch: Throwable -> L17
            if (r6.D() != r10) goto L28;
            if (r7 == null) goto L28;
            if (this.f36716a.f36691e.f(r9, r7) == false) goto L28;
            Object r13 = r6.getValue();     // Catch: Throwable -> L17
            if (r13 != null) goto L22;
            if (s(r6) == false) goto L19;
            this.f36718c++;     // Catch: Throwable -> L17
            InternalEntry r14 = D(r5, r6);     // Catch: Throwable -> L17
            int r15 = this.f36717b - 1;     // Catch: Throwable -> L17
            r3.set(r4, r14);     // Catch: Throwable -> L17
            this.f36717b = r15;     // Catch: Throwable -> L17
        L19:
            unlock();
            return false;
        L22:
            if (this.f36716a.p().f(r11, r13) == false) goto L26;
            this.f36718c++;     // Catch: Throwable -> L17
            J(r6, r12);     // Catch: Throwable -> L17
            unlock();
            return true;
        L26:
            unlock();
            return false;
        L28:
            r6 = r6.F();     // Catch: Throwable -> L17
            goto L5
        L30:
            unlock();
            return false;
        L17:
            th = move-exception;
            unlock();
            throw th;
        }

        void G() {
            H();
        }

        void H() {
            if (tryLock() == true) goto L11;
            return;
        L11:
            u();     // Catch: Throwable -> L7
            this.f36721f.set(0);     // Catch: Throwable -> L7
            unlock();
            return;
        L7:
            th = move-exception;
            unlock();
            throw th;
        }

        abstract Segment I();

        void J(InternalEntry r3, Object r4) {
            this.f36716a.f36692f.b(I(), r3, r4);
        }

        void K() {
            if (tryLock() == true) goto L11;
            return;
        L11:
            u();     // Catch: Throwable -> L7
            unlock();
            return;
        L7:
            th = move-exception;
            unlock();
            throw th;
        }

        void d() {
            if (this.f36717b == 0) goto L16;
            lock();
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L9
            int r4 = 0;
        L7:
            if (r4 >= r3.length()) goto L11;
            r3.set(r4, null);     // Catch: Throwable -> L9
            r4 = r4 + 1;     // Catch: Throwable -> L9
            goto L7
        L11:
            t();     // Catch: Throwable -> L9
            this.f36721f.set(0);     // Catch: Throwable -> L9
            this.f36718c++;     // Catch: Throwable -> L9
            this.f36717b = 0;     // Catch: Throwable -> L9
            unlock();
            return;
        L9:
            th = move-exception;
            unlock();
            throw th;
        }

        void f(ReferenceQueue r3) {
        L3:
            if (r3.poll() != null) goto L3;
        }

        boolean g(Object r3, int r4) {
            boolean r5 = false;
            if (this.f36717b == 0) goto L13;
            InternalEntry r6 = p(r3, r4);     // Catch: Throwable -> L9
            if (r6 == null) goto L11;
            if (r6.getValue() == null) goto L11;
            r5 = true;
        L11:
            w();
            return r5;
        L13:
            w();
            return false;
        L9:
            th = move-exception;
            w();
            throw th;
        }

        InternalEntry h(InternalEntry r3, InternalEntry r4) {
            return this.f36716a.f36692f.d(I(), r3, r4);
        }

        void i(ReferenceQueue r4) {
            int r3 = 0;
        L3:
            Object r5 = r4.poll();
            if (r5 == null) goto L7;
            MapMakerInternalMap r6 = this.f36716a;
            r6.i((InternalEntry) r5);
            r3 = r3 + 1;
            if (r3 != 16) goto L3;
            return;
        }

        void j(ReferenceQueue r4) {
            int r3 = 0;
        L3:
            Object r5 = r4.poll();
            if (r5 == null) goto L7;
            MapMakerInternalMap r6 = this.f36716a;
            r6.j((WeakValueReference) r5);
            r3 = r3 + 1;
            if (r3 != 16) goto L3;
            return;
        }

        void k() {
            AtomicReferenceArray r3 = this.f36720e;
            int r4 = r3.length();
            if (r4 < 1073741824) goto L5;
            return;
        L5:
            int r5 = this.f36717b;
            AtomicReferenceArray r6 = v(r4 << 1);
            this.f36719d = (r6.length() * 3) / 4;
            int r7 = r6.length() - 1;
            int r8 = 0;
        L6:
            if (r8 >= r4) goto L26;
            InternalEntry r9 = (InternalEntry) r3.get(r8);
            if (r9 == null) goto L25;
            InternalEntry r10 = r9.F();
            int r11 = r9.D() & r7;
            if (r10 != null) goto L12;
            r6.set(r11, r9);
            goto L25
        L12:
            InternalEntry r12 = r9;
        L13:
            if (r10 == null) goto L18;
            int r13 = r10.D() & r7;
            if (r13 == r11) goto L17;
            r12 = r10;
            r11 = r13;
        L17:
            r10 = r10.F();
            goto L13
        L18:
            r6.set(r11, r12);
        L19:
            if (r9 == r12) goto L25;
            int r14 = r9.D() & r7;
            InternalEntry r15 = h(r9, (InternalEntry) r6.get(r14));
            if (r15 == null) goto L23;
            r6.set(r14, r15);
        L24:
            r9 = r9.F();
            goto L19
        L23:
            r5 = r5 - 1;
        L25:
            r8 = r8 + 1;
            goto L6
        L26:
            this.f36720e = r6;
            this.f36717b = r5;
        }

        Object m(Object r3, int r4) {
            InternalEntry r5 = p(r3, r4);     // Catch: Throwable -> L10
            if (r5 != null) goto L6;
            w();
            return null;
        L6:
            Object r6 = r5.getValue();     // Catch: Throwable -> L10
            if (r6 != null) goto L12;
            K();     // Catch: Throwable -> L10
        L12:
            w();
            return r6;
        L10:
            th = move-exception;
            w();
            throw th;
        }

        InternalEntry n(Object r4, int r5) {
            if (this.f36717b == 0) goto L16;
            InternalEntry r3 = o(r5);
        L5:
            if (r3 == null) goto L23;
            if (r3.D() != r5) goto L15;
            Object r6 = r3.getKey();
            if (r6 != null) goto L13;
            K();
            goto L15
        L13:
            if (this.f36716a.f36691e.f(r4, r6) == false) goto L15;
            return r3;
        L15:
            r3 = r3.F();
            goto L5
        L23:
            return null;
        L16:
            return null;
        }

        InternalEntry o(int r3) {
            AtomicReferenceArray r4 = this.f36720e;
            return (InternalEntry) r4.get(r3 & (r4.length() - 1));
        }

        InternalEntry p(Object r3, int r4) {
            return n(r3, r4);
        }

        Object q(InternalEntry r3) {
            if (r3.getKey() != null) goto L6;
            K();
            return null;
        L6:
            Object r4 = r3.getValue();
            if (r4 != null) goto L10;
            K();
            return null;
        L10:
            return r4;
        }

        void r(AtomicReferenceArray r3) {
            this.f36719d = (r3.length() * 3) / 4;
            this.f36720e = r3;
        }

        void t() {
        }

        void u() {
        }

        AtomicReferenceArray v(int r3) {
            return new AtomicReferenceArray(r3);
        }

        void w() {
            if ((this.f36721f.incrementAndGet() & 63) != 0) goto L6;
            G();
            return;
        }

        void x() {
            H();
        }

        Object y(Object r9, int r10, Object r11, boolean r12) {
            lock();
            x();     // Catch: Throwable -> L6
            int r3 = this.f36717b + 1;     // Catch: Throwable -> L6
            if (r3 <= this.f36719d) goto L8;
            k();     // Catch: Throwable -> L6
            r3 = this.f36717b + 1;     // Catch: Throwable -> L6
        L8:
            AtomicReferenceArray r4 = this.f36720e;     // Catch: Throwable -> L6
            int r5 = (r4.length() - 1) & r10;     // Catch: Throwable -> L6
            InternalEntry r6 = (InternalEntry) r4.get(r5);     // Catch: Throwable -> L6
            InternalEntry r7 = r6;
        L10:
            if (r7 == null) goto L28;
            Object r8 = r7.getKey();     // Catch: Throwable -> L6
            if (r7.D() != r10) goto L27;
            if (r8 == null) goto L27;
            if (this.f36716a.f36691e.f(r9, r8) == false) goto L27;
            Object r13 = r7.getValue();     // Catch: Throwable -> L6
            if (r13 != null) goto L21;
            this.f36718c++;     // Catch: Throwable -> L6
            J(r7, r11);     // Catch: Throwable -> L6
            this.f36717b = this.f36717b;     // Catch: Throwable -> L6
            unlock();
            return null;
        L21:
            if (r12 == false) goto L24;
            unlock();
            return r13;
        L24:
            this.f36718c++;     // Catch: Throwable -> L6
            J(r7, r11);     // Catch: Throwable -> L6
            unlock();
            return r13;
        L27:
            r7 = r7.F();     // Catch: Throwable -> L6
            goto L10
        L28:
            this.f36718c++;     // Catch: Throwable -> L6
            InternalEntry r14 = this.f36716a.f36692f.f(I(), r9, r10, r6);     // Catch: Throwable -> L6
            J(r14, r11);     // Catch: Throwable -> L6
            r4.set(r5, r14);     // Catch: Throwable -> L6
            this.f36717b = r3;     // Catch: Throwable -> L6
            unlock();
            return null;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean z(InternalEntry r5, int r6) {
            lock();
            AtomicReferenceArray r3 = this.f36720e;     // Catch: Throwable -> L9
            int r7 = r6 & (r3.length() - 1);     // Catch: Throwable -> L9
            InternalEntry r4 = (InternalEntry) r3.get(r7);     // Catch: Throwable -> L9
            InternalEntry r8 = r4;
        L4:
            if (r8 == null) goto L13;
            if (r8 == r5) goto L6;
            r8 = r8.F();     // Catch: Throwable -> L9
            goto L4
        L6:
            this.f36718c++;     // Catch: Throwable -> L9
            InternalEntry r9 = D(r4, r8);     // Catch: Throwable -> L9
            int r10 = this.f36717b - 1;     // Catch: Throwable -> L9
            r3.set(r7, r9);     // Catch: Throwable -> L9
            this.f36717b = r10;     // Catch: Throwable -> L9
            unlock();
            return true;
        L13:
            unlock();
            return false;
        L9:
            th = move-exception;
            unlock();
            throw th;
        }
    }

    private static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        SerializationProxy(Strength r3, Strength r4, Equivalence r5, Equivalence r6, int r7, ConcurrentMap r8) {
            super(r3, r4, r5, r6, r7, r8);
        }

        @J2ktIncompatible
        private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
            r3.defaultReadObject();
            this.f36701h = a1(r3).i();
            Z0(r3);
        }

        private Object readResolve() {
            return this.f36701h;
        }

        private void writeObject(ObjectOutputStream r3) throws IOException {
            r3.defaultWriteObject();
            b1(r3);
        }
    }

    static abstract enum Strength extends Enum<Strength> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Strength f36722a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Strength f36723b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Strength[] f36724c = null;

        static {
            final String r3 = "STRONG";
            final int r4 = 0;
            f36722a = new AnonymousClass1(r3, r4);
            final String r5 = "WEAK";
            final int r6 = 1;
            f36723b = new AnonymousClass2(r5, r6);
            f36724c = d();
        }

        private Strength(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Strength[] d() {
            return new Strength[]{f36722a, f36723b};
        }

        public static Strength valueOf(String r3) {
            return (Strength) Enum.valueOf(Strength.class, r3);
        }

        public static Strength[] values() {
            return (Strength[]) f36724c.clone();
        }

        abstract Equivalence h();

        /* synthetic */ Strength(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    static class StrongKeyDummyValueEntry<K> extends AbstractStrongKeyEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> {

        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36725a = null;

            static {
                f36725a = new Helper();
            }

            Helper() {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return i(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                j((StrongKeyDummyValueSegment) r3, (StrongKeyDummyValueEntry) r4, (MapMaker.Dummy) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((StrongKeyDummyValueSegment) r3, (StrongKeyDummyValueEntry) r4, (StrongKeyDummyValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return h((StrongKeyDummyValueSegment) r3, r4, r5, (StrongKeyDummyValueEntry) r6);
            }

            public StrongKeyDummyValueEntry g(StrongKeyDummyValueSegment r3, StrongKeyDummyValueEntry r4, StrongKeyDummyValueEntry r5) {
                return h(r3, r4.f36702a, r4.f36703b, r5);
            }

            public StrongKeyDummyValueEntry h(StrongKeyDummyValueSegment r3, Object r4, int r5, StrongKeyDummyValueEntry r6) {
                if (r6 != null) goto L6;
                return new StrongKeyDummyValueEntry(r4, r5, null);
            L6:
                return new LinkedStrongKeyDummyValueEntry(r4, r5, r6);
            }

            public StrongKeyDummyValueSegment i(MapMakerInternalMap r3, int r4) {
                return new StrongKeyDummyValueSegment(r3, r4);
            }

            public void j(StrongKeyDummyValueSegment r3, StrongKeyDummyValueEntry r4, MapMaker.Dummy r5) {
            }
        }

        private static final class LinkedStrongKeyDummyValueEntry<K> extends StrongKeyDummyValueEntry<K> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final StrongKeyDummyValueEntry f36726c;

            LinkedStrongKeyDummyValueEntry(Object r3, int r4, StrongKeyDummyValueEntry r5) {
                super(r3, r4, null);
                this.f36726c = r5;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return b();
            }

            public StrongKeyDummyValueEntry b() {
                return this.f36726c;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.a();
            }
        }

        /* synthetic */ StrongKeyDummyValueEntry(Object r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public final MapMaker.Dummy a() {
            return MapMaker.Dummy.f36684a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public /* bridge */ /* synthetic */ Object getValue() {
            return a();
        }

        private StrongKeyDummyValueEntry(Object r3, int r4) {
            super(r3, r4);
        }
    }

    static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {
        StrongKeyDummyValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return L();
        }

        StrongKeyDummyValueSegment L() {
            return this;
        }
    }

    static class StrongKeyStrongValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, StrongKeyStrongValueEntry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Object f36727c;

        static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36728a = null;

            static {
                f36728a = new Helper();
            }

            Helper() {
            }

            static Helper h() {
                return f36728a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return j(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                k((StrongKeyStrongValueSegment) r3, (StrongKeyStrongValueEntry) r4, r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((StrongKeyStrongValueSegment) r3, (StrongKeyStrongValueEntry) r4, (StrongKeyStrongValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return i((StrongKeyStrongValueSegment) r3, r4, r5, (StrongKeyStrongValueEntry) r6);
            }

            public StrongKeyStrongValueEntry g(StrongKeyStrongValueSegment r3, StrongKeyStrongValueEntry r4, StrongKeyStrongValueEntry r5) {
                StrongKeyStrongValueEntry r6 = i(r3, r4.f36702a, r4.f36703b, r5);
                StrongKeyStrongValueEntry.b(r6, StrongKeyStrongValueEntry.a(r4));
                return r6;
            }

            public StrongKeyStrongValueEntry i(StrongKeyStrongValueSegment r3, Object r4, int r5, StrongKeyStrongValueEntry r6) {
                if (r6 != null) goto L6;
                return new StrongKeyStrongValueEntry(r4, r5, null);
            L6:
                return new LinkedStrongKeyStrongValueEntry(r4, r5, r6);
            }

            public StrongKeyStrongValueSegment j(MapMakerInternalMap r3, int r4) {
                return new StrongKeyStrongValueSegment(r3, r4);
            }

            public void k(StrongKeyStrongValueSegment r3, StrongKeyStrongValueEntry r4, Object r5) {
                StrongKeyStrongValueEntry.b(r4, r5);
            }
        }

        private static final class LinkedStrongKeyStrongValueEntry<K, V> extends StrongKeyStrongValueEntry<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final StrongKeyStrongValueEntry f36729d;

            LinkedStrongKeyStrongValueEntry(Object r3, int r4, StrongKeyStrongValueEntry r5) {
                super(r3, r4, null);
                this.f36729d = r5;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return c();
            }

            public StrongKeyStrongValueEntry c() {
                return this.f36729d;
            }
        }

        /* synthetic */ StrongKeyStrongValueEntry(Object r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ Object a(StrongKeyStrongValueEntry r3) {
            return r3.f36727c;
        }

        static /* synthetic */ Object b(StrongKeyStrongValueEntry r3, Object r4) {
            r3.f36727c = r4;
            return r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getValue() {
            return this.f36727c;
        }

        private StrongKeyStrongValueEntry(Object r3, int r4) {
            super(r3, r4);
            this.f36727c = null;
        }
    }

    static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {
        StrongKeyStrongValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return L();
        }

        StrongKeyStrongValueSegment L() {
            return this;
        }
    }

    static class StrongKeyWeakValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, StrongKeyWeakValueEntry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile WeakValueReference f36730c;

        static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36731a = null;

            static {
                f36731a = new Helper();
            }

            Helper() {
            }

            static Helper h() {
                return f36731a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return j(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                k((StrongKeyWeakValueSegment) r3, (StrongKeyWeakValueEntry) r4, r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((StrongKeyWeakValueSegment) r3, (StrongKeyWeakValueEntry) r4, (StrongKeyWeakValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36723b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return i((StrongKeyWeakValueSegment) r3, r4, r5, (StrongKeyWeakValueEntry) r6);
            }

            public StrongKeyWeakValueEntry g(StrongKeyWeakValueSegment r3, StrongKeyWeakValueEntry r4, StrongKeyWeakValueEntry r5) {
                if (Segment.s(r4) == false) goto L6;
                return null;
            L6:
                StrongKeyWeakValueEntry r6 = i(r3, r4.f36702a, r4.f36703b, r5);
                StrongKeyWeakValueEntry.b(r6, StrongKeyWeakValueEntry.a(r4).b(StrongKeyWeakValueSegment.L(r3), r6));
                return r6;
            }

            public StrongKeyWeakValueEntry i(StrongKeyWeakValueSegment r3, Object r4, int r5, StrongKeyWeakValueEntry r6) {
                if (r6 != null) goto L6;
                return new StrongKeyWeakValueEntry(r4, r5, null);
            L6:
                return new LinkedStrongKeyWeakValueEntry(r4, r5, r6);
            }

            public StrongKeyWeakValueSegment j(MapMakerInternalMap r3, int r4) {
                return new StrongKeyWeakValueSegment(r3, r4);
            }

            public void k(StrongKeyWeakValueSegment r3, StrongKeyWeakValueEntry r4, Object r5) {
                WeakValueReference r6 = StrongKeyWeakValueEntry.a(r4);
                StrongKeyWeakValueEntry.b(r4, new WeakValueReferenceImpl(StrongKeyWeakValueSegment.L(r3), r5, r4));
                r6.clear();
            }
        }

        private static final class LinkedStrongKeyWeakValueEntry<K, V> extends StrongKeyWeakValueEntry<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final StrongKeyWeakValueEntry f36732d;

            LinkedStrongKeyWeakValueEntry(Object r3, int r4, StrongKeyWeakValueEntry r5) {
                super(r3, r4, null);
                this.f36732d = r5;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return c();
            }

            public StrongKeyWeakValueEntry c() {
                return this.f36732d;
            }
        }

        /* synthetic */ StrongKeyWeakValueEntry(Object r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ WeakValueReference a(StrongKeyWeakValueEntry r3) {
            return r3.f36730c;
        }

        static /* synthetic */ WeakValueReference b(StrongKeyWeakValueEntry r3, WeakValueReference r4) {
            r3.f36730c = r4;
            return r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public final WeakValueReference E() {
            return this.f36730c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getValue() {
            return this.f36730c.get();
        }

        private StrongKeyWeakValueEntry(Object r3, int r4) {
            super(r3, r4);
            this.f36730c = MapMakerInternalMap.o();
        }
    }

    static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue f36733g;

        StrongKeyWeakValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
            this.f36733g = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue L(StrongKeyWeakValueSegment r3) {
            return r3.f36733g;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return M();
        }

        StrongKeyWeakValueSegment M() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void t() {
            f(this.f36733g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void u() {
            j(this.f36733g);
        }
    }

    interface StrongValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
    }

    final class ValueIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<V> {
        ValueIterator(MapMakerInternalMap r3) {
            super(r3);
        }

        @Override // java.util.Iterator
        public Object next() {
            return d().getValue();
        }
    }

    final class Values extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MapMakerInternalMap f36734a;

        Values(MapMakerInternalMap r3) {
            this.f36734a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f36734a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r3) {
            return this.f36734a.containsValue(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f36734a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(this.f36734a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f36734a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] r3) {
            return MapMakerInternalMap.a(this).toArray(r3);
        }
    }

    static class WeakKeyDummyValueEntry<K> extends AbstractWeakKeyEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> {

        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36735a = null;

            static {
                f36735a = new Helper();
            }

            Helper() {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return i(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                j((WeakKeyDummyValueSegment) r3, (WeakKeyDummyValueEntry) r4, (MapMaker.Dummy) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36723b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((WeakKeyDummyValueSegment) r3, (WeakKeyDummyValueEntry) r4, (WeakKeyDummyValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return h((WeakKeyDummyValueSegment) r3, r4, r5, (WeakKeyDummyValueEntry) r6);
            }

            public WeakKeyDummyValueEntry g(WeakKeyDummyValueSegment r3, WeakKeyDummyValueEntry r4, WeakKeyDummyValueEntry r5) {
                Object r6 = r4.getKey();
                if (r6 != null) goto L7;
                return null;
            L7:
                return h(r3, r6, r4.f36704a, r5);
            }

            public WeakKeyDummyValueEntry h(WeakKeyDummyValueSegment r8, Object r9, int r10, WeakKeyDummyValueEntry r11) {
                if (r11 != null) goto L6;
                return new WeakKeyDummyValueEntry(WeakKeyDummyValueSegment.L(r8), r9, r10, null);
            L6:
                return new LinkedWeakKeyDummyValueEntry(WeakKeyDummyValueSegment.L(r8), r9, r10, r11, null);
            }

            public WeakKeyDummyValueSegment i(MapMakerInternalMap r3, int r4) {
                return new WeakKeyDummyValueSegment(r3, r4);
            }

            public void j(WeakKeyDummyValueSegment r3, WeakKeyDummyValueEntry r4, MapMaker.Dummy r5) {
            }
        }

        private static final class LinkedWeakKeyDummyValueEntry<K> extends WeakKeyDummyValueEntry<K> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final WeakKeyDummyValueEntry f36736b;

            /* synthetic */ LinkedWeakKeyDummyValueEntry(ReferenceQueue r3, Object r4, int r5, WeakKeyDummyValueEntry r6, AnonymousClass1 r7) {
                this(r3, r4, r5, r6);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return b();
            }

            public WeakKeyDummyValueEntry b() {
                return this.f36736b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.a();
            }

            private LinkedWeakKeyDummyValueEntry(ReferenceQueue r3, Object r4, int r5, WeakKeyDummyValueEntry r6) {
                super(r3, r4, r5, null);
                this.f36736b = r6;
            }
        }

        /* synthetic */ WeakKeyDummyValueEntry(ReferenceQueue r3, Object r4, int r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        public final MapMaker.Dummy a() {
            return MapMaker.Dummy.f36684a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public /* bridge */ /* synthetic */ Object getValue() {
            return a();
        }

        private WeakKeyDummyValueEntry(ReferenceQueue r3, Object r4, int r5) {
            super(r3, r4, r5);
        }
    }

    static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue f36737g;

        WeakKeyDummyValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
            this.f36737g = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue L(WeakKeyDummyValueSegment r3) {
            return r3.f36737g;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return M();
        }

        WeakKeyDummyValueSegment M() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void t() {
            f(this.f36737g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void u() {
            i(this.f36737g);
        }
    }

    static class WeakKeyStrongValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, WeakKeyStrongValueEntry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile Object f36738b;

        static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36739a = null;

            static {
                f36739a = new Helper();
            }

            Helper() {
            }

            static Helper h() {
                return f36739a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return j(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                k((WeakKeyStrongValueSegment) r3, (WeakKeyStrongValueEntry) r4, r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36723b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((WeakKeyStrongValueSegment) r3, (WeakKeyStrongValueEntry) r4, (WeakKeyStrongValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36722a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return i((WeakKeyStrongValueSegment) r3, r4, r5, (WeakKeyStrongValueEntry) r6);
            }

            public WeakKeyStrongValueEntry g(WeakKeyStrongValueSegment r3, WeakKeyStrongValueEntry r4, WeakKeyStrongValueEntry r5) {
                Object r6 = r4.getKey();
                if (r6 != null) goto L6;
                return null;
            L6:
                WeakKeyStrongValueEntry r7 = i(r3, r6, r4.f36704a, r5);
                WeakKeyStrongValueEntry.b(r7, WeakKeyStrongValueEntry.a(r4));
                return r7;
            }

            public WeakKeyStrongValueEntry i(WeakKeyStrongValueSegment r8, Object r9, int r10, WeakKeyStrongValueEntry r11) {
                if (r11 != null) goto L6;
                return new WeakKeyStrongValueEntry(WeakKeyStrongValueSegment.L(r8), r9, r10, null);
            L6:
                return new LinkedWeakKeyStrongValueEntry(WeakKeyStrongValueSegment.L(r8), r9, r10, r11, null);
            }

            public WeakKeyStrongValueSegment j(MapMakerInternalMap r3, int r4) {
                return new WeakKeyStrongValueSegment(r3, r4);
            }

            public void k(WeakKeyStrongValueSegment r3, WeakKeyStrongValueEntry r4, Object r5) {
                WeakKeyStrongValueEntry.b(r4, r5);
            }
        }

        private static final class LinkedWeakKeyStrongValueEntry<K, V> extends WeakKeyStrongValueEntry<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final WeakKeyStrongValueEntry f36740c;

            /* synthetic */ LinkedWeakKeyStrongValueEntry(ReferenceQueue r3, Object r4, int r5, WeakKeyStrongValueEntry r6, AnonymousClass1 r7) {
                this(r3, r4, r5, r6);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return c();
            }

            public WeakKeyStrongValueEntry c() {
                return this.f36740c;
            }

            private LinkedWeakKeyStrongValueEntry(ReferenceQueue r3, Object r4, int r5, WeakKeyStrongValueEntry r6) {
                super(r3, r4, r5, null);
                this.f36740c = r6;
            }
        }

        /* synthetic */ WeakKeyStrongValueEntry(ReferenceQueue r3, Object r4, int r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        static /* synthetic */ Object a(WeakKeyStrongValueEntry r3) {
            return r3.f36738b;
        }

        static /* synthetic */ Object b(WeakKeyStrongValueEntry r3, Object r4) {
            r3.f36738b = r4;
            return r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getValue() {
            return this.f36738b;
        }

        private WeakKeyStrongValueEntry(ReferenceQueue r3, Object r4, int r5) {
            super(r3, r4, r5);
            this.f36738b = null;
        }
    }

    static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue f36741g;

        WeakKeyStrongValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
            this.f36741g = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue L(WeakKeyStrongValueSegment r3) {
            return r3.f36741g;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return M();
        }

        WeakKeyStrongValueSegment M() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void t() {
            f(this.f36741g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void u() {
            i(this.f36741g);
        }
    }

    static class WeakKeyWeakValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, WeakKeyWeakValueEntry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile WeakValueReference f36742b;

        static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Helper f36743a = null;

            static {
                f36743a = new Helper();
            }

            Helper() {
            }

            static Helper h() {
                return f36743a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ Segment a(MapMakerInternalMap r3, int r4) {
                return j(r3, r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void b(Segment r3, InternalEntry r4, Object r5) {
                k((WeakKeyWeakValueSegment) r3, (WeakKeyWeakValueEntry) r4, r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength c() {
                return Strength.f36723b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry d(Segment r3, InternalEntry r4, InternalEntry r5) {
                return g((WeakKeyWeakValueSegment) r3, (WeakKeyWeakValueEntry) r4, (WeakKeyWeakValueEntry) r5);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public Strength e() {
                return Strength.f36723b;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ InternalEntry f(Segment r3, Object r4, int r5, InternalEntry r6) {
                return i((WeakKeyWeakValueSegment) r3, r4, r5, (WeakKeyWeakValueEntry) r6);
            }

            public WeakKeyWeakValueEntry g(WeakKeyWeakValueSegment r4, WeakKeyWeakValueEntry r5, WeakKeyWeakValueEntry r6) {
                Object r3 = r5.getKey();
                if (r3 != null) goto L6;
                return null;
            L6:
                if (Segment.s(r5) == false) goto L8;
                return null;
            L8:
                WeakKeyWeakValueEntry r7 = i(r4, r3, r5.f36704a, r6);
                WeakKeyWeakValueEntry.b(r7, WeakKeyWeakValueEntry.a(r5).b(WeakKeyWeakValueSegment.L(r4), r7));
                return r7;
            }

            public WeakKeyWeakValueEntry i(WeakKeyWeakValueSegment r3, Object r4, int r5, WeakKeyWeakValueEntry r6) {
                if (r6 != null) goto L6;
                return new WeakKeyWeakValueEntry(WeakKeyWeakValueSegment.M(r3), r4, r5);
            L6:
                return new LinkedWeakKeyWeakValueEntry(WeakKeyWeakValueSegment.M(r3), r4, r5, r6);
            }

            public WeakKeyWeakValueSegment j(MapMakerInternalMap r3, int r4) {
                return new WeakKeyWeakValueSegment(r3, r4);
            }

            public void k(WeakKeyWeakValueSegment r3, WeakKeyWeakValueEntry r4, Object r5) {
                WeakValueReference r6 = WeakKeyWeakValueEntry.a(r4);
                WeakKeyWeakValueEntry.b(r4, new WeakValueReferenceImpl(WeakKeyWeakValueSegment.L(r3), r5, r4));
                r6.clear();
            }
        }

        private static final class LinkedWeakKeyWeakValueEntry<K, V> extends WeakKeyWeakValueEntry<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final WeakKeyWeakValueEntry f36744c;

            LinkedWeakKeyWeakValueEntry(ReferenceQueue r3, Object r4, int r5, WeakKeyWeakValueEntry r6) {
                super(r3, r4, r5);
                this.f36744c = r6;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry
            public /* bridge */ /* synthetic */ InternalEntry F() {
                return c();
            }

            public WeakKeyWeakValueEntry c() {
                return this.f36744c;
            }
        }

        WeakKeyWeakValueEntry(ReferenceQueue r3, Object r4, int r5) {
            super(r3, r4, r5);
            this.f36742b = MapMakerInternalMap.o();
        }

        static /* synthetic */ WeakValueReference a(WeakKeyWeakValueEntry r3) {
            return r3.f36742b;
        }

        static /* synthetic */ WeakValueReference b(WeakKeyWeakValueEntry r3, WeakValueReference r4) {
            r3.f36742b = r4;
            return r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public final WeakValueReference E() {
            return this.f36742b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public final Object getValue() {
            return this.f36742b.get();
        }
    }

    static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue f36745g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReferenceQueue f36746h;

        WeakKeyWeakValueSegment(MapMakerInternalMap r3, int r4) {
            super(r3, r4);
            this.f36745g = new ReferenceQueue();
            this.f36746h = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue L(WeakKeyWeakValueSegment r3) {
            return r3.f36746h;
        }

        static /* synthetic */ ReferenceQueue M(WeakKeyWeakValueSegment r3) {
            return r3.f36745g;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment I() {
            return N();
        }

        WeakKeyWeakValueSegment N() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void t() {
            f(this.f36745g);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void u() {
            i(this.f36745g);
            j(this.f36746h);
        }
    }

    interface WeakValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
        WeakValueReference E();
    }

    interface WeakValueReference<K, V, E extends InternalEntry<K, V, E>> {
        InternalEntry a();

        WeakValueReference b(ReferenceQueue r3, InternalEntry r4);

        void clear();

        Object get();
    }

    static final class WeakValueReferenceImpl<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<V> implements WeakValueReference<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InternalEntry f36747a;

        WeakValueReferenceImpl(ReferenceQueue r3, Object r4, InternalEntry r5) {
            super(r4, r3);
            this.f36747a = r5;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public InternalEntry a() {
            return this.f36747a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public WeakValueReference b(ReferenceQueue r3, InternalEntry r4) {
            return new WeakValueReferenceImpl(r3, get(), r4);
        }
    }

    final class WriteThroughEntry extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MapMakerInternalMap f36750c;

        WriteThroughEntry(MapMakerInternalMap r3, Object r4, Object r5) {
            this.f36750c = r3;
            this.f36748a = r4;
            this.f36749b = r5;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            if (this.f36748a.equals(r5.getKey()) == false) goto L10;
            if (this.f36749b.equals(r5.getValue()) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f36748a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            return this.f36749b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public int hashCode() {
            return this.f36748a.hashCode() ^ this.f36749b.hashCode();
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object r3) {
            Object r4 = this.f36750c.put(this.f36748a, r3);
            this.f36749b = r3;
            return r4;
        }
    }

    static {
        f36686j = new AnonymousClass1();
    }

    private MapMakerInternalMap(MapMaker r5, InternalEntryHelper r6) {
        this.f36690d = Math.min(r5.b(), 65536);
        this.f36691e = r5.d();
        this.f36692f = r6;
        int r7 = Math.min(r5.c(), 1073741824);
        int r8 = 0;
        int r3 = 1;
        int r4 = 0;
        int r9 = 1;
    L4:
        if (r9 >= this.f36690d) goto L6;
        r4 = r4 + 1;
        r9 = r9 << 1;
        goto L4
    L6:
        this.f36688b = 32 - r4;
        this.f36687a = r9 - 1;
        this.f36689c = h(r9);
        int r10 = r7 / r9;
        if ((r9 * r10) >= r7) goto L9;
        r10 = r10 + 1;
    L9:
        if (r3 >= r10) goto L11;
        r3 = r3 << 1;
    L11:
        Segment[] r11 = this.f36689c;
        if (r8 >= r11.length) goto L14;
        r11[r8] = c(r3);
        r8 = r8 + 1;
        goto L11
    }

    static /* synthetic */ ArrayList a(Collection r3) {
        return n(r3);
    }

    static MapMakerInternalMap b(MapMaker r3) {
        Strength r4 = r3.e();
        Strength r5 = Strength.f36722a;
        if (r4 != r5) goto L9;
        if (r3.f() != r5) goto L9;
        return new MapMakerInternalMap(r3, StrongKeyStrongValueEntry.Helper.h());
    L9:
        if (r3.e() == r5) goto L11;
    L14:
        Strength r6 = r3.e();
        Strength r7 = Strength.f36723b;
        if (r6 != r7) goto L21;
        if (r3.f() != r5) goto L21;
        return new MapMakerInternalMap(r3, WeakKeyStrongValueEntry.Helper.h());
    L21:
        if (r3.e() != r7) goto L27;
        if (r3.f() != r7) goto L27;
        return new MapMakerInternalMap(r3, WeakKeyWeakValueEntry.Helper.h());
    L27:
        throw new AssertionError();
    L11:
        if (r3.f() != Strength.f36723b) goto L14;
        return new MapMakerInternalMap(r3, StrongKeyWeakValueEntry.Helper.h());
    }

    static int k(int r3) {
        int r4 = r3 + ((r3 << 15) ^ (-12931));
        int r5 = r4 ^ (r4 >>> 10);
        int r6 = r5 + (r5 << 3);
        int r7 = r6 ^ (r6 >>> 6);
        int r8 = r7 + ((r7 << 2) + (r7 << 14));
        return r8 ^ (r8 >>> 16);
    }

    private static ArrayList n(Collection r3) {
        ArrayList r4 = new ArrayList(r3.size());
        Iterators.a(r4, r3.iterator());
        return r4;
    }

    static WeakValueReference o() {
        return f36686j;
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    Segment c(int r3) {
        return this.f36692f.a(this, r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Segment[] r3 = this.f36689c;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3[r5].d();
        r5 = r5 + 1;
        goto L3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r4 = g(r3);
        return m(r4).g(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object r18) {
        boolean r3 = false;
        if (r18 != null) goto L5;
        return false;
    L5:
        Segment[] r4 = this.f36689c;
        long r5 = -1;
        int r6 = 0;
    L7:
        if (r6 >= 3) goto L29;
        int r7 = r4.length;
        long r8 = 0;
        ?? r10 = r3;
    L9:
        if (r10 >= r7) goto L24;
        Segment r11 = r4[r10];
        int r12 = r11.f36717b;
        ?? r13 = r11.f36720e;
        ?? r14 = r3;
    L12:
        if (r14 >= r13.length()) goto L23;
        InternalEntry r15 = (InternalEntry) r13.get(r14);
    L14:
        if (r15 == null) goto L22;
        Object r16 = r11.q(r15);
        boolean r17 = r3;
        if (r16 == null) goto L21;
        if (p().f(r18, r16) == false) goto L21;
        return true;
    L21:
        r15 = r15.F();
        r3 = r17;
        goto L14
    L22:
        r14 = r14 + 1;
        goto L12
    L23:
        r8 = r8 + ((long) r11.f36718c);
        r3 = r3;
        r10 = r10 + 1;
        goto L9
    L24:
        boolean r19 = r3;
        if (r8 == r5) goto L38;
        r6 = r6 + 1;
        r5 = r8;
        r3 = r19;
        goto L7
    L38:
        return r19;
    L29:
        return r3;
    }

    InternalEntry d(Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = g(r3);
        return m(r4).n(r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set r3 = this.f36695i;
        if (r3 == null) goto L5;
        return r3;
    L5:
        EntrySet r4 = new EntrySet(this);
        this.f36695i = r4;
        return r4;
    }

    Object f(InternalEntry r3) {
        if (r3.getKey() != null) goto L7;
        return null;
    L7:
        return r3.getValue();
    }

    int g(Object r3) {
        return k(this.f36691e.g(r3));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = g(r3);
        return m(r4).m(r3, r4);
    }

    final Segment[] h(int r3) {
        return new Segment[r3];
    }

    void i(InternalEntry r3) {
        int r4 = r3.D();
        m(r4).z(r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] r3 = this.f36689c;
        long r5 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L10;
        if (r3[r4].f36717b != 0) goto L7;
        r5 = r5 + ((long) r3[r4].f36718c);
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L10:
        if (r5 == 0) goto L22;
        int r6 = 0;
    L13:
        if (r6 >= r3.length) goto L19;
        if (r3[r6].f36717b != 0) goto L16;
        r5 = r5 - ((long) r3[r6].f36718c);
        r6 = r6 + 1;
        goto L13
    L16:
        return false;
    L19:
        if (r5 != 0) goto L21;
        return true;
    L21:
        return false;
    L22:
        return true;
    }

    void j(WeakValueReference r4) {
        InternalEntry r3 = r4.a();
        int r5 = r3.D();
        m(r5).A(r3.getKey(), r5, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set r3 = this.f36693g;
        if (r3 == null) goto L5;
        return r3;
    L5:
        KeySet r4 = new KeySet(this);
        this.f36693g = r4;
        return r4;
    }

    Segment m(int r3) {
        return this.f36689c[(r3 >>> this.f36688b) & this.f36687a];
    }

    Equivalence p() {
        return this.f36692f.e().h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object r4, Object r5) {
        Preconditions.t(r4);
        Preconditions.t(r5);
        int r3 = g(r4);
        return m(r3).y(r4, r3, r5, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, V> r5 = r4.next();
        put(r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object r4, Object r5) {
        Preconditions.t(r4);
        Preconditions.t(r5);
        int r3 = g(r4);
        return m(r3).y(r4, r3, r5, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = g(r3);
        return m(r4).B(r3, r4);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object r3, Object r4, Object r5) {
        Preconditions.t(r3);
        Preconditions.t(r5);
        if (r4 != null) goto L6;
        return false;
    L6:
        int r6 = g(r3);
        return m(r6).F(r3, r6, r4, r5);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Segment[] r3 = this.f36689c;
        long r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L7;
        r4 = r4 + ((long) r3[r5].f36717b);
        r5 = r5 + 1;
        goto L4
    L7:
        return Ints.o(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection r3 = this.f36694h;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Values r4 = new Values(this);
        this.f36694h = r4;
        return r4;
    }

    Object writeReplace() {
        return new SerializationProxy(this.f36692f.c(), this.f36692f.e(), this.f36691e, this.f36692f.e().h(), this.f36690d, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object r3, Object r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L9;
        int r5 = g(r3);
        return m(r5).C(r3, r5, r4);
    L9:
        return false;
    L7:
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object r3, Object r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        int r5 = g(r3);
        return m(r5).E(r3, r5, r4);
    }
}
