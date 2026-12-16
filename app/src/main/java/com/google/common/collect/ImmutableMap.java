package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Map.Entry[] f36417d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient ImmutableSet f36418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableSet f36419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableCollection f36420c;

    @DoNotMock
    public static class Builder<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator f36422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f36423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f36425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        DuplicateKey f36426e;

        static final class DuplicateKey {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f36427a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f36428b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f36429c;

            DuplicateKey(Object r3, Object r4, Object r5) {
                this.f36427a = r3;
                this.f36428b = r4;
                this.f36429c = r5;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f36427a + "=" + this.f36428b + " and " + this.f36427a + "=" + this.f36429c);
            }
        }

        public Builder() {
            this(4);
        }

        private ImmutableMap b(boolean r6) {
            if (r6 == false) goto L8;
            DuplicateKey r3 = this.f36426e;
            if (r3 == null) goto L8;
            throw r3.a();
        L8:
            int r4 = this.f36424c;
            if (this.f36422a != null) goto L12;
            Object[] r5 = this.f36423b;
        L20:
            this.f36425d = true;
            RegularImmutableMap r7 = RegularImmutableMap.C(r4, r5, this);
            if (r6 == false) goto L27;
            DuplicateKey r8 = this.f36426e;
            if (r8 == null) goto L27;
            throw r8.a();
        L27:
            return r7;
        L12:
            if (this.f36425d == false) goto L14;
            this.f36423b = Arrays.copyOf(this.f36423b, r4 * 2);
        L14:
            r5 = this.f36423b;
            if (r6 == true) goto L19;
            r5 = f(r5, this.f36424c);
            if (r5.length >= this.f36423b.length) goto L19;
            r4 = r5.length >>> 1;
        L19:
            k(r5, r4, this.f36422a);
            goto L20
        }

        private void e(int r3) {
            int r4 = r3 * 2;
            Object[] r5 = this.f36423b;
            if (r4 <= r5.length) goto L6;
            this.f36423b = Arrays.copyOf(r5, ImmutableCollection.Builder.d(r5.length, r4));
            this.f36425d = false;
            return;
        }

        private Object[] f(Object[] r8, int r9) {
            HashSet r3 = new HashSet();
            BitSet r4 = new BitSet();
            int r5 = r9 - 1;
        L3:
            if (r5 < 0) goto L9;
            Object r6 = r8[r5 * 2];
            Objects.requireNonNull(r6);
            if (r3.add(r6) == true) goto L7;
            r4.set(r5);
        L7:
            r5 = r5 - 1;
            goto L3
        L9:
            if (r4.isEmpty() == false) goto L11;
            return r8;
        L11:
            Object[] r7 = new Object[(r9 - r4.cardinality()) * 2];
            int r10 = 0;
            int r11 = 0;
        L13:
            if (r10 >= (r9 * 2)) goto L18;
            if (r4.get(r10 >>> 1) == true) goto L16;
            int r12 = r11 + 1;
            int r13 = r10 + 1;
            Object r14 = r8[r10];
            Objects.requireNonNull(r14);
            r7[r11] = r14;
            r11 = r11 + 2;
            r10 = r10 + 2;
            Object r15 = r8[r13];
            Objects.requireNonNull(r15);
            r7[r12] = r15;
            goto L13
        L16:
            r10 = r10 + 2;
            goto L13
        L18:
            return r7;
        }

        static void k(Object[] r6, int r7, Comparator r8) {
            Map.Entry[] r3 = new Map.Entry[r7];
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r5 >= r7) goto L5;
            int r9 = r5 * 2;
            Object r10 = r6[r9];
            Objects.requireNonNull(r10);
            Object r11 = r6[r9 + 1];
            Objects.requireNonNull(r11);
            r3[r5] = new AbstractMap.SimpleImmutableEntry(r10, r11);
            r5 = r5 + 1;
            goto L3
        L5:
            Arrays.sort(r3, 0, r7, Ordering.b(r8).k(Maps.b0()));
        L6:
            if (r4 >= r7) goto L8;
            int r12 = r4 * 2;
            r6[r12] = r3[r4].getKey();
            r6[r12 + 1] = r3[r4].getValue();
            r4 = r4 + 1;
            goto L6
        }

        public ImmutableMap a() {
            return d();
        }

        public ImmutableMap c() {
            return b(false);
        }

        public ImmutableMap d() {
            return b(true);
        }

        public Builder g(Object r4, Object r5) {
            e(this.f36424c + 1);
            CollectPreconditions.a(r4, r5);
            Object[] r3 = this.f36423b;
            int r6 = this.f36424c;
            r3[r6 * 2] = r4;
            r3[(r6 * 2) + 1] = r5;
            this.f36424c = r6 + 1;
            return this;
        }

        public Builder h(Map.Entry r3) {
            return g(r3.getKey(), r3.getValue());
        }

        public Builder i(Iterable r3) {
            if ((r3 instanceof Collection) == false) goto L5;
            e(this.f36424c + ((Collection) r3).size());
        L5:
            Iterator r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            h((Map.Entry) r4.next());
            goto L7
        L9:
            return this;
        }

        public Builder j(Map r3) {
            return i(r3.entrySet());
        }

        Builder(int r3) {
            this.f36423b = new Object[r3 * 2];
            this.f36424c = 0;
            this.f36425d = false;
        }
    }

    static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        IteratorBasedImmutableMap() {
        }

        abstract UnmodifiableIterator B();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.o();
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet k() {
            return new C1EntrySetImpl(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.s();
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet m() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableCollection n() {
            return new ImmutableMapValues(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.BiMap
        public /* bridge */ /* synthetic */ Collection values() {
            return super.A();
        }
    }

    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImmutableMap f36431e;

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        UnmodifiableIterator B() {
            final UnmodifiableIterator r3 = this.f36431e.o().o();
            return new AnonymousClass1(this, r3);
        }

        public ImmutableSet C(Object r3) {
            Object r4 = this.f36431e.get(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return ImmutableSet.G(r4);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object r3) {
            return this.f36431e.containsKey(r3);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object r3) {
            return C(r3);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return this.f36431e.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        ImmutableSet m() {
            return this.f36431e.s();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean p() {
            return this.f36431e.p();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean q() {
            return this.f36431e.q();
        }

        @Override // java.util.Map
        public int size() {
            return this.f36431e.size();
        }
    }

    @J2ktIncompatible
    static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f36434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f36435b;

        SerializedForm(ImmutableMap r6) {
            Object[] r3 = new Object[r6.size()];
            Object[] r4 = new Object[r6.size()];
            UnmodifiableIterator r7 = r6.o().o();
            int r5 = 0;
        L4:
            if (r7.hasNext() == false) goto L6;
            Map.Entry r8 = (Map.Entry) r7.next();
            r3[r5] = r8.getKey();
            r4[r5] = r8.getValue();
            r5 = r5 + 1;
            goto L4
        L6:
            this.f36434a = r3;
            this.f36435b = r4;
        }

        final Object d() {
            Object[] r3 = (Object[]) this.f36434a;
            Object[] r4 = (Object[]) this.f36435b;
            Builder r5 = f(r3.length);
            int r6 = 0;
        L4:
            if (r6 >= r3.length) goto L7;
            r5.g(r3[r6], r4[r6]);
            r6 = r6 + 1;
            goto L4
        L7:
            return r5.d();
        }

        Builder f(int r3) {
            return new Builder(r3);
        }

        final Object readResolve() {
            Object r3 = this.f36434a;
            if ((r3 instanceof ImmutableSet) == false) goto L5;
            ImmutableSet r4 = (ImmutableSet) r3;
            ImmutableCollection r5 = (ImmutableCollection) this.f36435b;
            Builder r6 = f(r4.size());
            UnmodifiableIterator r7 = r4.o();
            UnmodifiableIterator r8 = r5.o();
        L8:
            if (r7.hasNext() == false) goto L11;
            r6.g(r7.next(), r8.next());
            goto L8
        L11:
            return r6.d();
        L5:
            return d();
        }
    }

    static {
        f36417d = new Map.Entry[0];
    }

    ImmutableMap() {
    }

    public static Builder d() {
        return new Builder();
    }

    public static Builder f(int r3) {
        CollectPreconditions.b(r3, "expectedSize");
        return new Builder(r3);
    }

    static void g(boolean r3, String r4, Object r5, Object r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw h(r4, r5, r6);
    }

    static IllegalArgumentException h(String r3, Object r4, Object r5) {
        return new IllegalArgumentException("Multiple entries with same " + r3 + ": " + r4 + " and " + r5);
    }

    public static ImmutableMap i(Iterable r3) {
        if ((r3 instanceof Collection) == false) goto L5;
        int r4 = ((Collection) r3).size();
    L6:
        Builder r5 = new Builder(r4);
        r5.i(r3);
        return r5.a();
    L5:
        r4 = 4;
        goto L6
    }

    public static ImmutableMap j(Map r3) {
        if ((r3 instanceof ImmutableMap) == false) goto L10;
        if ((r3 instanceof SortedMap) == true) goto L10;
        ImmutableMap r4 = (ImmutableMap) r3;
        if (r4.q() == true) goto L10;
        return r4;
    L10:
        return i(r3.entrySet());
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableMap t() {
        return RegularImmutableMap.f36959h;
    }

    public static ImmutableMap u(Object r3, Object r4) {
        CollectPreconditions.a(r3, r4);
        return RegularImmutableMap.B(1, new Object[]{r3, r4});
    }

    public static ImmutableMap v(Object r3, Object r4, Object r5, Object r6) {
        CollectPreconditions.a(r3, r4);
        CollectPreconditions.a(r5, r6);
        return RegularImmutableMap.B(2, new Object[]{r3, r4, r5, r6});
    }

    public static ImmutableMap w(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8) {
        CollectPreconditions.a(r3, r4);
        CollectPreconditions.a(r5, r6);
        CollectPreconditions.a(r7, r8);
        return RegularImmutableMap.B(3, new Object[]{r3, r4, r5, r6, r7, r8});
    }

    public static ImmutableMap x(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10) {
        CollectPreconditions.a(r3, r4);
        CollectPreconditions.a(r5, r6);
        CollectPreconditions.a(r7, r8);
        CollectPreconditions.a(r9, r10);
        return RegularImmutableMap.B(4, new Object[]{r3, r4, r5, r6, r7, r8, r9, r10});
    }

    public static ImmutableMap y(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12) {
        CollectPreconditions.a(r3, r4);
        CollectPreconditions.a(r5, r6);
        CollectPreconditions.a(r7, r8);
        CollectPreconditions.a(r9, r10);
        CollectPreconditions.a(r11, r12);
        return RegularImmutableMap.B(5, new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12});
    }

    public static ImmutableMap z(Map.Entry... r3) {
        return i(Arrays.asList(r3));
    }

    public ImmutableCollection A() {
        ImmutableCollection r3 = this.f36420c;
        if (r3 != null) goto L6;
        ImmutableCollection r4 = n();
        this.f36420c = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object r3) {
        if (get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object r3) {
        return A().contains(r3);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return o();
    }

    @Override // java.util.Map
    public boolean equals(Object r3) {
        return Maps.q(this, r3);
    }

    @Override // java.util.Map
    public abstract Object get(Object r3);

    @Override // java.util.Map
    public final Object getOrDefault(Object r3, Object r4) {
        Object r5 = get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.f(o());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    abstract ImmutableSet k();

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return s();
    }

    abstract ImmutableSet m();

    abstract ImmutableCollection n();

    public ImmutableSet o() {
        ImmutableSet r3 = this.f36418a;
        if (r3 != null) goto L6;
        ImmutableSet r4 = k();
        this.f36418a = r4;
        return r4;
    L6:
        return r3;
    }

    boolean p() {
        return false;
    }

    @Override // java.util.Map
    public final Object put(Object r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map r3) {
        throw new UnsupportedOperationException();
    }

    abstract boolean q();

    UnmodifiableIterator r() {
        final UnmodifiableIterator r3 = o().o();
        return new AnonymousClass1(this, r3);
    }

    @Override // java.util.Map
    public final Object remove(Object r3) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSet s() {
        ImmutableSet r3 = this.f36419b;
        if (r3 != null) goto L6;
        ImmutableSet r4 = m();
        this.f36419b = r4;
        return r4;
    L6:
        return r3;
    }

    public String toString() {
        return Maps.P(this);
    }

    @Override // java.util.Map, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ Collection values() {
        return A();
    }

    @J2ktIncompatible
    Object writeReplace() {
        return new SerializedForm(this);
    }
}
