package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f23195i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator f23196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Node[] f23197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Node f23198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f23199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f23200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f23201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EntrySet f23202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private KeySet f23203h;

    static final class AvlBuilder<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Node f23204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f23207d;

        AvlBuilder() {
        }

        void a(Node r7) {
            r7.f23219c = null;
            r7.f23217a = null;
            r7.f23218b = null;
            r7.f23225i = 1;
            int r3 = this.f23205b;
            if (r3 <= 0) goto L7;
            int r4 = this.f23207d;
            if ((r4 & 1) != 0) goto L7;
            this.f23207d = r4 + 1;
            this.f23205b = r3 - 1;
            this.f23206c++;
        L7:
            r7.f23217a = this.f23204a;
            this.f23204a = r7;
            int r8 = this.f23207d;
            int r5 = r8 + 1;
            this.f23207d = r5;
            int r6 = this.f23205b;
            if (r6 > 0) goto L10;
        L12:
            int r9 = 4;
        L13:
            int r10 = r9 - 1;
            if ((this.f23207d & r10) != r10) goto L24;
            int r11 = this.f23206c;
            if (r11 != 0) goto L19;
            Node r12 = this.f23204a;
            Node r13 = r12.f23217a;
            Node r14 = r13.f23217a;
            r13.f23217a = r14.f23217a;
            this.f23204a = r13;
            r13.f23218b = r14;
            r13.f23219c = r12;
            r13.f23225i = r12.f23225i + 1;
            r14.f23217a = r13;
            r12.f23217a = r13;
        L23:
            r9 = r9 * 2;
            goto L13
        L19:
            if (r11 != 1) goto L21;
            Node r15 = this.f23204a;
            Node r16 = r15.f23217a;
            this.f23204a = r16;
            r16.f23219c = r15;
            r16.f23225i = r15.f23225i + 1;
            r15.f23217a = r16;
            this.f23206c = 0;
            goto L23
        L21:
            if (r11 != 2) goto L23;
            this.f23206c = 0;
            goto L23
        L24:
            return;
        L10:
            if ((r5 & 1) != 0) goto L12;
            this.f23207d = r8 + 2;
            this.f23205b = r6 - 1;
            this.f23206c++;
            goto L12
        }

        void b(int r3) {
            this.f23205b = ((Integer.highestOneBit(r3) * 2) - 1) - r3;
            this.f23207d = 0;
            this.f23206c = 0;
            this.f23204a = null;
        }

        Node c() {
            Node r3 = this.f23204a;
            if (r3.f23217a != null) goto L6;
            return r3;
        L6:
            throw new IllegalStateException();
        }
    }

    static class AvlIterator<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Node f23208a;

        AvlIterator() {
        }

        public Node a() {
            Node r3 = this.f23208a;
            if (r3 != null) goto L5;
            return null;
        L5:
            Node r4 = r3.f23217a;
            r3.f23217a = null;
            Node r5 = r3.f23219c;
        L6:
            Node r6 = r4;
            r4 = r5;
            if (r4 == null) goto L9;
            r4.f23217a = r6;
            r5 = r4.f23218b;
            goto L6
        L9:
            this.f23208a = r6;
            return r3;
        }

        void b(Node r3) {
            Node r4 = null;
        L3:
            if (r3 == null) goto L5;
            r3.f23217a = r4;
            r4 = r3;
            r3 = r3.f23218b;
            goto L3
        L5:
            this.f23208a = r4;
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinkedHashTreeMap f23209a;

        EntrySet(LinkedHashTreeMap r3) {
            this.f23209a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f23209a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            if (this.f23209a.i((Map.Entry) r3) == null) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Node r4 = this.f23209a.i((Map.Entry) r3);
            if (r4 != null) goto L8;
            return false;
        L8:
            this.f23209a.m(r4, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f23209a.f23199d;
        }
    }

    final class KeySet extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinkedHashTreeMap f23211a;

        KeySet(LinkedHashTreeMap r3) {
            this.f23211a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f23211a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return this.f23211a.containsKey(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if (this.f23211a.n(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f23211a.f23199d;
        }
    }

    abstract class LinkedTreeMapIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Node f23213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Node f23214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LinkedHashTreeMap f23216d;

        LinkedTreeMapIterator(LinkedHashTreeMap r3) {
            this.f23216d = r3;
            this.f23213a = r3.f23198c.f23220d;
            this.f23214b = null;
            this.f23215c = r3.f23200e;
        }

        final Node b() {
            Node r3 = this.f23213a;
            LinkedHashTreeMap r4 = this.f23216d;
            if (r3 == r4.f23198c) goto L11;
            if (r4.f23200e != this.f23215c) goto L9;
            this.f23213a = r3.f23220d;
            this.f23214b = r3;
            return r3;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f23213a == this.f23216d.f23198c) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node r3 = this.f23214b;
            if (r3 == null) goto L7;
            this.f23216d.m(r3, true);
            this.f23214b = null;
            this.f23215c = this.f23216d.f23200e;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static final class Node<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Node f23217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Node f23218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Node f23219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Node f23220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Node f23221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object f23222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f23223g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f23224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f23225i;

        Node(Node r3, Object r4, int r5, Node r6, Node r7) {
            this.f23217a = r3;
            this.f23222f = r4;
            this.f23223g = r5;
            this.f23225i = 1;
            this.f23220d = r6;
            this.f23221e = r7;
            r7.f23220d = this;
            r6.f23221e = this;
        }

        public Node a() {
            Node<K, V> r3 = this.f23218b;
            Node<K, V> r4 = this;
        L3:
            if (r3 == null) goto L5;
            r4 = r3;
            r3 = r3.f23218b;
            goto L3
        L5:
            return r4;
        }

        public Node b() {
            Node<K, V> r3 = this.f23219c;
            Node<K, V> r4 = this;
        L3:
            if (r3 == null) goto L5;
            r4 = r3;
            r3 = r3.f23219c;
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L20;
            Map.Entry r5 = (Map.Entry) r4;
            Object r3 = this.f23222f;
            if (r3 != null) goto L10;
            if (r5.getKey() != null) goto L20;
        L11:
            Object r6 = this.f23224h;
            if (r6 != null) goto L17;
            if (r5.getValue() != null) goto L20;
            return true;
        L17:
            if (r6.equals(r5.getValue()) == false) goto L20;
            return true;
        L10:
            if (r3.equals(r5.getKey()) == true) goto L11;
        L20:
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f23222f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f23224h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object r3 = this.f23222f;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            Object r6 = this.f23224h;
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
            Object r4 = this.f23224h;
            this.f23224h = r3;
            return r4;
        }

        public String toString() {
            return this.f23222f + "=" + this.f23224h;
        }
    }

    static {
        f23195i = new AnonymousClass1();
    }

    private void d() {
        Node[] r3 = f(this.f23197b);
        this.f23197b = r3;
        this.f23201f = (r3.length / 2) + (r3.length / 4);
    }

    static Node[] f(Node[] r11) {
        int r3 = r11.length;
        Node[] r4 = new Node[r3 * 2];
        AvlIterator r5 = new AvlIterator();
        AvlBuilder r6 = new AvlBuilder();
        AvlBuilder r7 = new AvlBuilder();
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L30;
        Node r9 = r11[r8];
        if (r9 == null) goto L29;
        r5.b(r9);
        int r10 = 0;
        int r12 = 0;
    L8:
        Node r13 = r5.a();
        if (r13 == null) goto L14;
        if ((r13.f23223g & r3) == 0) goto L12;
        r12 = r12 + 1;
        goto L8
    L12:
        r10 = r10 + 1;
        goto L8
    L14:
        r6.b(r10);
        r7.b(r12);
        r5.b(r9);
    L15:
        Node r14 = r5.a();
        if (r14 == null) goto L21;
        if ((r14.f23223g & r3) == 0) goto L19;
        r7.a(r14);
        goto L15
    L19:
        r6.a(r14);
        goto L15
    L21:
        Node r15 = null;
        if (r10 <= 0) goto L24;
        Node r16 = r6.c();
    L25:
        r4[r8] = r16;
        int r17 = r8 + r3;
        if (r12 <= 0) goto L28;
        r15 = r7.c();
    L28:
        r4[r17] = r15;
        goto L29
    L24:
        r16 = null;
    L29:
        r8 = r8 + 1;
        goto L3
    L30:
        return r4;
    }

    private boolean g(Object r3, Object r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    private void k(Node r8, boolean r9) {
    L2:
        if (r8 == null) goto L52;
        Node r3 = r8.f23218b;
        Node r4 = r8.f23219c;
        int r5 = 0;
        if (r3 == null) goto L6;
        int r6 = r3.f23225i;
    L7:
        if (r4 == null) goto L9;
        int r7 = r4.f23225i;
    L10:
        int r10 = r6 - r7;
        if (r10 != (-2)) goto L28;
        Node r11 = r4.f23218b;
        Node r12 = r4.f23219c;
        if (r12 == null) goto L15;
        int r13 = r12.f23225i;
    L16:
        if (r11 == null) goto L18;
        r5 = r11.f23225i;
    L18:
        int r14 = r5 - r13;
        if (r14 == (-1)) goto L24;
        if (r14 != 0) goto L23;
        if (r9 == false) goto L24;
    L23:
        q(r4);
        p(r8);
    L25:
        if (r9 == false) goto L51;
        return;
    L51:
        r8 = r8.f23217a;
    L24:
        p(r8);
        goto L25
    L15:
        r13 = 0;
        goto L16
    L28:
        if (r10 != 2) goto L44;
        Node r15 = r3.f23218b;
        Node r16 = r3.f23219c;
        if (r16 == null) goto L32;
        int r17 = r16.f23225i;
    L33:
        if (r15 == null) goto L35;
        r5 = r15.f23225i;
    L35:
        int r18 = r5 - r17;
        if (r18 == 1) goto L41;
        if (r18 != 0) goto L40;
        if (r9 == false) goto L41;
    L40:
        p(r3);
        q(r8);
    L42:
        if (r9 == false) goto L51;
        return;
    L41:
        q(r8);
        goto L42
    L32:
        r17 = 0;
        goto L33
    L44:
        if (r10 != 0) goto L48;
        r8.f23225i = r6 + 1;
        if (r9 == false) goto L51;
        return;
    L48:
        r8.f23225i = Math.max(r6, r7) + 1;
        if (r9 == true) goto L51;
        return;
    L9:
        r7 = 0;
        goto L10
    L6:
        r6 = 0;
        goto L7
    }

    private void o(Node r3, Node r4) {
        Node r5 = r3.f23217a;
        r3.f23217a = null;
        if (r4 == null) goto L5;
        r4.f23217a = r5;
    L5:
        if (r5 != null) goto L7;
        int r6 = r3.f23223g;
        Node[] r7 = this.f23197b;
        r7[r6 & (r7.length - 1)] = r4;
        return;
    L7:
        if (r5.f23218b != r3) goto L10;
        r5.f23218b = r4;
        return;
    L10:
        r5.f23219c = r4;
    }

    private void p(Node r6) {
        Node r3 = r6.f23218b;
        Node r4 = r6.f23219c;
        Node r5 = r4.f23218b;
        Node r7 = r4.f23219c;
        r6.f23219c = r5;
        if (r5 == null) goto L5;
        r5.f23217a = r6;
    L5:
        o(r6, r4);
        r4.f23218b = r6;
        r6.f23217a = r4;
        int r8 = 0;
        if (r3 == null) goto L8;
        int r9 = r3.f23225i;
    L9:
        if (r5 == null) goto L11;
        int r10 = r5.f23225i;
    L12:
        int r11 = Math.max(r9, r10) + 1;
        r6.f23225i = r11;
        if (r7 == null) goto L15;
        r8 = r7.f23225i;
    L15:
        r4.f23225i = Math.max(r11, r8) + 1;
        return;
    L11:
        r10 = 0;
        goto L12
    L8:
        r9 = 0;
        goto L9
    }

    private void q(Node r6) {
        Node r3 = r6.f23218b;
        Node r4 = r6.f23219c;
        Node r5 = r3.f23218b;
        Node r7 = r3.f23219c;
        r6.f23218b = r7;
        if (r7 == null) goto L5;
        r7.f23217a = r6;
    L5:
        o(r6, r3);
        r3.f23219c = r6;
        r6.f23217a = r3;
        int r8 = 0;
        if (r4 == null) goto L8;
        int r9 = r4.f23225i;
    L9:
        if (r7 == null) goto L11;
        int r10 = r7.f23225i;
    L12:
        int r11 = Math.max(r9, r10) + 1;
        r6.f23225i = r11;
        if (r5 == null) goto L15;
        r8 = r5.f23225i;
    L15:
        r3.f23225i = Math.max(r11, r8) + 1;
        return;
    L11:
        r10 = 0;
        goto L12
    L8:
        r9 = 0;
        goto L9
    }

    private static int r(int r3) {
        int r4 = r3 ^ ((r3 >>> 20) ^ (r3 >>> 12));
        int r5 = (r4 >>> 7) ^ r4;
        return (r4 >>> 4) ^ r5;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f23197b, null);
        this.f23199d = 0;
        this.f23200e++;
        Node r3 = this.f23198c;
        Node r4 = r3.f23220d;
    L3:
        if (r4 == r3) goto L5;
        Node r5 = r4.f23220d;
        r4.f23221e = null;
        r4.f23220d = null;
        r4 = r5;
        goto L3
    L5:
        r3.f23221e = r3;
        r3.f23220d = r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        if (j(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        EntrySet r3 = this.f23202g;
        if (r3 == null) goto L5;
        return r3;
    L5:
        EntrySet r4 = new EntrySet(this);
        this.f23202g = r4;
        return r4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        Node r4 = j(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.f23224h;
    }

    Node h(Object r12, boolean r13) {
        Comparator r3 = this.f23196a;
        Node[] r4 = this.f23197b;
        int r6 = r(r12.hashCode());
        int r5 = (r4.length - 1) & r6;
        Node r7 = r4[r5];
        if (r7 != null) goto L5;
        int r8 = 0;
    L17:
        int r10 = r8;
        if (r13 == true) goto L22;
        return null;
    L22:
        Node r9 = this.f23198c;
        if (r7 == null) goto L25;
        Node r11 = r7;
        Node r14 = new Node(r11, r12, r6, r9, r9.f23221e);
        if (r10 >= 0) goto L35;
        r11.f23218b = r14;
    L36:
        k(r11, true);
    L37:
        int r15 = this.f23199d;
        this.f23199d = r15 + 1;
        if (r15 <= this.f23201f) goto L40;
        d();
    L40:
        this.f23200e++;
        return r14;
    L35:
        r11.f23219c = r14;
        goto L36
    L25:
        if (r3 != f23195i) goto L31;
        if ((r12 instanceof Comparable) == true) goto L31;
        throw new ClassCastException(r12.getClass().getName() + " is not Comparable");
    L31:
        r14 = new Node(r7, r12, r6, r9, r9.f23221e);
        r4[r5] = r14;
        goto L37
    L5:
        if (r3 != f23195i) goto L7;
        Comparable r16 = (Comparable) r12;
    L8:
        if (r16 == null) goto L10;
        r8 = r16.compareTo(r7.f23222f);
    L11:
        if (r8 == 0) goto L12;
        if (r8 >= 0) goto L15;
        Node r17 = r7.f23218b;
    L16:
        if (r17 == null) goto L17;
        r7 = r17;
        goto L8
    L15:
        r17 = r7.f23219c;
        goto L16
    L12:
        return r7;
    L10:
        r8 = r3.compare(r12, r7.f23222f);
        goto L11
    L7:
        r16 = null;
        goto L8
    }

    Node i(Map.Entry r3) {
        Node r4 = j(r3.getKey());
        if (r4 != null) goto L5;
        return null;
    L5:
        if (g(r4.f23224h, r3.getValue()) == false) goto L9;
        return r4;
    L9:
        return null;
    }

    Node j(Object r3) {
        if (r3 != null) goto L9;
    L7:
        return null;
    L9:
        return h(r3, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        KeySet r3 = this.f23203h;
        if (r3 == null) goto L5;
        return r3;
    L5:
        KeySet r4 = new KeySet(this);
        this.f23203h = r4;
        return r4;
    }

    void m(Node r6, boolean r7) {
        if (r7 == false) goto L5;
        Node r8 = r6.f23221e;
        r8.f23220d = r6.f23220d;
        r6.f23220d.f23221e = r8;
        r6.f23221e = null;
        r6.f23220d = null;
    L5:
        Node r9 = r6.f23218b;
        Node r3 = r6.f23219c;
        Node r4 = r6.f23217a;
        int r5 = 0;
        if (r9 == null) goto L21;
        if (r3 == null) goto L21;
        if (r9.f23225i <= r3.f23225i) goto L11;
        Node r10 = r9.b();
    L12:
        m(r10, false);
        Node r11 = r6.f23218b;
        if (r11 == null) goto L15;
        int r12 = r11.f23225i;
        r10.f23218b = r11;
        r11.f23217a = r10;
        r6.f23218b = null;
    L16:
        Node r13 = r6.f23219c;
        if (r13 == null) goto L19;
        r5 = r13.f23225i;
        r10.f23219c = r13;
        r13.f23217a = r10;
        r6.f23219c = null;
    L19:
        r10.f23225i = Math.max(r12, r5) + 1;
        o(r6, r10);
        return;
    L15:
        r12 = 0;
        goto L16
    L11:
        r10 = r3.a();
    L21:
        if (r9 == null) goto L23;
        o(r6, r9);
        r6.f23218b = null;
    L26:
        k(r4, false);
        this.f23199d--;
        this.f23200e++;
        return;
    L23:
        if (r3 == null) goto L25;
        o(r6, r3);
        r6.f23219c = null;
        goto L26
    L25:
        o(r6, null);
        goto L26
    }

    Node n(Object r3) {
        Node r4 = j(r3);
        if (r4 == null) goto L5;
        m(r4, true);
    L5:
        return r4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object r3, Object r4) {
        if (r3 == null) goto L6;
        Node r5 = h(r3, true);
        Object r6 = r5.f23224h;
        r5.f23224h = r4;
        return r6;
    L6:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r3) {
        Node r4 = n(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.f23224h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f23199d;
    }
}
