package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f36210j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f36211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f36212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f36213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f36214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f36215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f36216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set f36217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f36218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Collection f36219i;

    class EntrySetView extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompactHashMap f36223a;

        EntrySetView(CompactHashMap r3) {
            this.f36223a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36223a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            Map r3 = this.f36223a.z();
            if (r3 == null) goto L7;
            return r3.entrySet().contains(r4);
        L7:
            if ((r4 instanceof Map.Entry) == false) goto L14;
            Map.Entry r5 = (Map.Entry) r4;
            int r6 = CompactHashMap.j(this.f36223a, r5.getKey());
            if (r6 == (-1)) goto L14;
            if (Objects.a(CompactHashMap.k(this.f36223a, r6), r5.getValue()) == false) goto L14;
            return true;
        L14:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f36223a.B();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r10) {
            Map r3 = this.f36223a.z();
            if (r3 == null) goto L7;
            return r3.entrySet().remove(r10);
        L7:
            if ((r10 instanceof Map.Entry) == false) goto L16;
            Map.Entry r11 = (Map.Entry) r10;
            if (this.f36223a.N() == false) goto L11;
            return false;
        L11:
            int r4 = CompactHashMap.m(this.f36223a);
            int r12 = CompactHashing.f(r11.getKey(), r11.getValue(), r4, CompactHashMap.n(this.f36223a), CompactHashMap.o(this.f36223a), CompactHashMap.c(this.f36223a), CompactHashMap.d(this.f36223a));
            if (r12 != (-1)) goto L14;
            return false;
        L14:
            this.f36223a.M(r12, r4);
            CompactHashMap.f(this.f36223a);
            this.f36223a.F();
            return true;
        L16:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36223a.size();
        }
    }

    private abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CompactHashMap f36227d;

        private Itr(CompactHashMap r3) {
            this.f36227d = r3;
            this.f36224a = CompactHashMap.a(r3);
            this.f36225b = r3.C();
            this.f36226c = -1;
        }

        private void b() {
            if (CompactHashMap.a(this.f36227d) != this.f36224a) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        abstract Object c(int r3);

        void d() {
            this.f36224a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36225b < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (hasNext() == false) goto L7;
            int r3 = this.f36225b;
            this.f36226c = r3;
            Object r4 = c(r3);
            this.f36225b = this.f36227d.D(this.f36225b);
            return r4;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            if (this.f36226c < 0) goto L5;
            boolean r3 = true;
        L6:
            CollectPreconditions.e(r3);
            d();
            CompactHashMap r4 = this.f36227d;
            r4.remove(CompactHashMap.b(r4, this.f36226c));
            this.f36225b = this.f36227d.q(this.f36225b, this.f36226c);
            this.f36226c = -1;
            return;
        L5:
            r3 = false;
            goto L6
        }

        /* synthetic */ Itr(CompactHashMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    class KeySetView extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompactHashMap f36228a;

        KeySetView(CompactHashMap r3) {
            this.f36228a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36228a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return this.f36228a.containsKey(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f36228a.L();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Map r4 = this.f36228a.z();
            if (r4 == null) goto L7;
            return r4.keySet().remove(r3);
        L7:
            if (CompactHashMap.h(this.f36228a, r3) == CompactHashMap.i()) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36228a.size();
        }
    }

    final class MapEntry extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f36229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CompactHashMap f36231c;

        MapEntry(CompactHashMap r3, int r4) {
            this.f36231c = r3;
            this.f36229a = CompactHashMap.b(r3, r4);
            this.f36230b = r4;
        }

        private void i() {
            int r3 = this.f36230b;
            if (r3 != (-1)) goto L5;
        L10:
            this.f36230b = CompactHashMap.j(this.f36231c, this.f36229a);
            return;
        L5:
            if (r3 >= this.f36231c.size()) goto L10;
            if (Objects.a(this.f36229a, CompactHashMap.b(this.f36231c, this.f36230b)) == false) goto L10;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f36229a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            Map r3 = this.f36231c.z();
            if (r3 != null) goto L5;
            i();
            int r4 = this.f36230b;
            if (r4 != (-1)) goto L11;
            return NullnessCasts.b();
        L11:
            return CompactHashMap.k(this.f36231c, r4);
        L5:
            return NullnessCasts.a(r3.get(this.f36229a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object r4) {
            Map r3 = this.f36231c.z();
            if (r3 != 0) goto L5;
            i();
            int r5 = this.f36230b;
            if (r5 != (-1)) goto L10;
            this.f36231c.put(this.f36229a, r4);
            return NullnessCasts.b();
        L10:
            Object r6 = CompactHashMap.k(this.f36231c, r5);
            CompactHashMap.g(this.f36231c, this.f36230b, r4);
            return r6;
        L5:
            return NullnessCasts.a(r3.put(this.f36229a, r4));
        }
    }

    class ValuesView extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompactHashMap f36232a;

        ValuesView(CompactHashMap r3) {
            this.f36232a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f36232a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.f36232a.c0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f36232a.size();
        }
    }

    static {
        f36210j = new Object();
    }

    CompactHashMap() {
        H(3);
    }

    private int A(int r3) {
        return P()[r3];
    }

    private int E() {
        return (1 << (this.f36215e & 31)) - 1;
    }

    private int G(Object r7) {
        if (N() == false) goto L5;
        return -1;
    L5:
        int r3 = Hashing.d(r7);
        int r4 = E();
        int r5 = CompactHashing.h(R(), r3 & r4);
        if (r5 != 0) goto L8;
        return -1;
    L8:
        int r6 = CompactHashing.b(r3, r4);
    L9:
        int r8 = r5 - 1;
        int r9 = A(r8);
        if (CompactHashing.b(r9, r4) == r6) goto L12;
    L14:
        r5 = CompactHashing.c(r9, r4);
        if (r5 != 0) goto L9;
        return -1;
    L12:
        if (Objects.a(r7, K(r8)) == false) goto L14;
        return r8;
    }

    private Object K(int r3) {
        return Q()[r3];
    }

    private Object O(Object r8) {
        if (N() == true) goto L5;
        int r3 = E();
        int r9 = CompactHashing.f(r8, null, r3, R(), P(), Q(), null);
        if (r9 == (-1)) goto L9;
        Object r4 = b0(r9);
        M(r9, r3);
        this.f36216f--;
        F();
        return r4;
    L9:
        return f36210j;
    L5:
        return f36210j;
    }

    private int[] P() {
        int[] r3 = this.f36212b;
        java.util.Objects.requireNonNull(r3);
        return r3;
    }

    private Object[] Q() {
        Object[] r3 = this.f36213c;
        java.util.Objects.requireNonNull(r3);
        return r3;
    }

    private Object R() {
        Object r3 = this.f36211a;
        java.util.Objects.requireNonNull(r3);
        return r3;
    }

    private Object[] S() {
        Object[] r3 = this.f36214d;
        java.util.Objects.requireNonNull(r3);
        return r3;
    }

    private void U(int r3) {
        int r4 = P().length;
        if (r3 <= r4) goto L8;
        int r5 = Math.min(1073741823, (Math.max(1, r4 >>> 1) + r4) | 1);
        if (r5 == r4) goto L9;
        T(r5);
        return;
    L9:
        return;
    }

    private int V(int r9, int r10, int r11, int r12) {
        Object r3 = CompactHashing.a(r10);
        int r13 = r10 - 1;
        if (r12 == 0) goto L5;
        CompactHashing.i(r3, r11 & r13, r12 + 1);
    L5:
        Object r14 = R();
        int[] r15 = P();
        int r4 = 0;
    L6:
        if (r4 > r9) goto L11;
        int r5 = CompactHashing.h(r14, r4);
    L8:
        if (r5 == 0) goto L10;
        int r6 = r5 - 1;
        int r7 = r15[r6];
        int r8 = CompactHashing.b(r7, r9) | r4;
        int r16 = r8 & r13;
        int r17 = CompactHashing.h(r3, r16);
        CompactHashing.i(r3, r16, r5);
        r15[r6] = CompactHashing.d(r8, r17, r13);
        r5 = CompactHashing.c(r7, r9);
        goto L8
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        this.f36211a = r3;
        Y(r13);
        return r13;
    }

    private void W(int r3, int r4) {
        P()[r3] = r4;
    }

    private void Y(int r3) {
        int r4 = 32 - Integer.numberOfLeadingZeros(r3);
        this.f36215e = CompactHashing.d(this.f36215e, r4, 31);
    }

    private void Z(int r3, Object r4) {
        Q()[r3] = r4;
    }

    static /* synthetic */ int a(CompactHashMap r3) {
        return r3.f36215e;
    }

    private void a0(int r3, Object r4) {
        S()[r3] = r4;
    }

    static /* synthetic */ Object b(CompactHashMap r3, int r4) {
        return r3.K(r4);
    }

    private Object b0(int r3) {
        return S()[r3];
    }

    static /* synthetic */ Object[] c(CompactHashMap r3) {
        return r3.Q();
    }

    static /* synthetic */ Object[] d(CompactHashMap r3) {
        return r3.S();
    }

    static /* synthetic */ int f(CompactHashMap r3) {
        int r4 = r3.f36216f;
        r3.f36216f = r4 - 1;
        return r4;
    }

    static /* synthetic */ void g(CompactHashMap r3, int r4, Object r5) {
        r3.a0(r4, r5);
    }

    static /* synthetic */ Object h(CompactHashMap r3, Object r4) {
        return r3.O(r4);
    }

    static /* synthetic */ Object i() {
        return f36210j;
    }

    static /* synthetic */ int j(CompactHashMap r3, Object r4) {
        return r3.G(r4);
    }

    static /* synthetic */ Object k(CompactHashMap r3, int r4) {
        return r3.b0(r4);
    }

    static /* synthetic */ int m(CompactHashMap r3) {
        return r3.E();
    }

    static /* synthetic */ Object n(CompactHashMap r3) {
        return r3.R();
    }

    static /* synthetic */ int[] o(CompactHashMap r3) {
        return r3.P();
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r5) throws IOException, ClassNotFoundException {
        r5.defaultReadObject();
        int r3 = r5.readInt();
        if (r3 < 0) goto L9;
        H(r3);
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        put(r5.readObject(), r5.readObject());
        r4 = r4 + 1;
        goto L5
    L7:
        return;
    L9:
        throw new InvalidObjectException("Invalid size: " + r3);
    }

    public static CompactHashMap t() {
        return new CompactHashMap();
    }

    @J2ktIncompatible
    private void writeObject(ObjectOutputStream r4) throws IOException {
        r4.defaultWriteObject();
        r4.writeInt(size());
        Iterator r3 = B();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r3.next();
        r4.writeObject(r5.getKey());
        r4.writeObject(r5.getValue());
        goto L4
    }

    public static CompactHashMap y(int r3) {
        return new CompactHashMap(r3);
    }

    Iterator B() {
        Map r3 = z();
        if (r3 == null) goto L7;
        return r3.entrySet().iterator();
    L7:
        return new AnonymousClass2(this);
    }

    int C() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    int D(int r3) {
        int r4 = r3 + 1;
        if (r4 >= this.f36216f) goto L5;
        return r4;
    L5:
        return -1;
    }

    void F() {
        this.f36215e += 32;
    }

    void H(int r4) {
        if (r4 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "Expected size must be >= 0");
        this.f36215e = Ints.g(r4, 1, 1073741823);
        return;
    L5:
        r3 = false;
        goto L6
    }

    void I(int r3, Object r4, Object r5, int r6, int r7) {
        W(r3, CompactHashing.d(r6, 0, r7));
        Z(r3, r4);
        a0(r3, r5);
    }

    Iterator L() {
        Map r3 = z();
        if (r3 == null) goto L7;
        return r3.keySet().iterator();
    L7:
        return new AnonymousClass1(this);
    }

    void M(int r11, int r12) {
        Object r3 = R();
        int[] r4 = P();
        Object[] r5 = Q();
        Object[] r6 = S();
        int r7 = size();
        int r8 = r7 - 1;
        if (r11 >= r8) goto L13;
        Object r9 = r5[r8];
        r5[r11] = r9;
        r6[r11] = r6[r8];
        r5[r8] = null;
        r6[r8] = null;
        r4[r11] = r4[r8];
        r4[r8] = 0;
        int r10 = Hashing.d(r9) & r12;
        int r13 = CompactHashing.h(r3, r10);
        if (r13 != r7) goto L8;
        CompactHashing.i(r3, r10, r11 + 1);
        return;
    L8:
        int r14 = r13 - 1;
        int r15 = r4[r14];
        int r16 = CompactHashing.c(r15, r12);
        if (r16 == r7) goto L10;
        r13 = r16;
        goto L8
    L10:
        r4[r14] = CompactHashing.d(r15, r11 + 1, r12);
        return;
    L13:
        r5[r11] = null;
        r6[r11] = null;
        r4[r11] = 0;
    }

    boolean N() {
        if (this.f36211a != null) goto L6;
        return true;
    L6:
        return false;
    }

    void T(int r3) {
        this.f36212b = Arrays.copyOf(P(), r3);
        this.f36213c = Arrays.copyOf(Q(), r3);
        this.f36214d = Arrays.copyOf(S(), r3);
    }

    Iterator c0() {
        Map r3 = z();
        if (r3 == null) goto L7;
        return r3.values().iterator();
    L7:
        return new AnonymousClass3(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (N() == false) goto L5;
        return;
    L5:
        F();
        Map r3 = z();
        if (r3 == null) goto L9;
        this.f36215e = Ints.g(size(), 3, 1073741823);
        r3.clear();
        this.f36211a = null;
        this.f36216f = 0;
        return;
    L9:
        Arrays.fill(Q(), 0, this.f36216f, null);
        Arrays.fill(S(), 0, this.f36216f, null);
        CompactHashing.g(R());
        Arrays.fill(P(), 0, this.f36216f, 0);
        this.f36216f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        Map r4 = z();
        if (r4 == null) goto L7;
        return r4.containsKey(r3);
    L7:
        if (G(r3) == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object r4) {
        Map r3 = z();
        if (r3 != null) goto L5;
        int r5 = 0;
    L8:
        if (r5 >= this.f36216f) goto L14;
        if (Objects.a(r4, b0(r5)) == true) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    L5:
        return r3.containsValue(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set r3 = this.f36218h;
        if (r3 != null) goto L6;
        Set r4 = u();
        this.f36218h = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        Map r4 = z();
        if (r4 != null) goto L5;
        int r5 = G(r3);
        if (r5 != (-1)) goto L10;
        return null;
    L10:
        p(r5);
        return b0(r5);
    L5:
        return r4.get(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set r3 = this.f36217g;
        if (r3 != null) goto L6;
        Set r4 = w();
        this.f36217g = r4;
        return r4;
    L6:
        return r3;
    }

    void p(int r3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object r13, Object r14) {
        if (N() == false) goto L5;
        r();
    L5:
        Map r3 = z();
        if (r3 != null) goto L8;
        int[] r4 = P();
        Object[] r5 = Q();
        Object[] r6 = S();
        int r7 = this.f36216f;
        int r9 = r7 + 1;
        int r8 = Hashing.d(r13);
        int r10 = E();
        int r11 = r8 & r10;
        int r12 = CompactHashing.h(R(), r11);
        if (r12 != 0) goto L15;
        if (r9 <= r10) goto L14;
        r10 = V(r10, CompactHashing.e(r10), r8, r7);
    L13:
        int r15 = r10;
        U(r9);
        I(r7, r13, r14, r8, r15);
        this.f36216f = r9;
        F();
        return null;
    L14:
        CompactHashing.i(R(), r11, r9);
        goto L13
    L15:
        int r16 = CompactHashing.b(r8, r10);
        int r17 = 0;
    L16:
        int r18 = r12 - 1;
        int r19 = r4[r18];
        if (CompactHashing.b(r19, r10) == r16) goto L19;
    L22:
        int r110 = CompactHashing.c(r19, r10);
        r17 = r17 + 1;
        if (r110 == 0) goto L25;
        r13 = r13;
        r14 = r14;
        r12 = r110;
        goto L16
    L25:
        if (r17 >= 9) goto L27;
        if (r9 <= r10) goto L30;
        r10 = V(r10, CompactHashing.e(r10), r8, r7);
        goto L13
    L30:
        r4[r18] = CompactHashing.d(r19, r9, r10);
        goto L13
    L27:
        return s().put(r13, r14);
    L19:
        if (Objects.a(r13, r5[r18]) == false) goto L22;
        Object r111 = r6[r18];
        r6[r18] = r14;
        p(r18);
        return r111;
    L8:
        return r3.put(r13, r14);
    }

    int q(int r3, int r4) {
        return r3 - 1;
    }

    int r() {
        Preconditions.A(N(), "Arrays already allocated");
        int r3 = this.f36215e;
        int r4 = CompactHashing.j(r3);
        this.f36211a = CompactHashing.a(r4);
        Y(r4 - 1);
        this.f36212b = new int[r3];
        this.f36213c = new Object[r3];
        this.f36214d = new Object[r3];
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        Map r4 = z();
        if (r4 != null) goto L5;
        Object r5 = O(r3);
        if (r5 != f36210j) goto L10;
        return null;
    L10:
        return r5;
    L5:
        return r4.remove(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    Map s() {
        Map r3 = v(E() + 1);
        int r4 = C();
    L3:
        if (r4 < 0) goto L5;
        r3.put(K(r4), b0(r4));
        r4 = D(r4);
        goto L3
    L5:
        this.f36211a = r3;
        this.f36212b = null;
        this.f36213c = null;
        this.f36214d = null;
        F();
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map r3 = z();
        if (r3 == null) goto L7;
        return r3.size();
    L7:
        return this.f36216f;
    }

    Set u() {
        return new EntrySetView(this);
    }

    Map v(int r3) {
        return new LinkedHashMap(r3, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection r3 = this.f36219i;
        if (r3 != null) goto L6;
        Collection r4 = x();
        this.f36219i = r4;
        return r4;
    L6:
        return r3;
    }

    Set w() {
        return new KeySetView(this);
    }

    Collection x() {
        return new ValuesView(this);
    }

    Map z() {
        Object r3 = this.f36211a;
        if ((r3 instanceof Map) == true) goto L5;
        return null;
    L5:
        return (Map) r3;
    }

    CompactHashMap(int r3) {
        H(r3);
    }
}
