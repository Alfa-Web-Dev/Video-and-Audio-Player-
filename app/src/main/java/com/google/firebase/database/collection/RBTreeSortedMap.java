package com.google.firebase.database.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RBTreeSortedMap<K, V> extends ImmutableSortedMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LLRBNode f42972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Comparator f42973b;

    /* JADX INFO: renamed from: com.google.firebase.database.collection.RBTreeSortedMap$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class Builder<A, B, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f42974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f42975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImmutableSortedMap.Builder.KeyTranslator f42976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private LLRBValueNode f42977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private LLRBValueNode f42978e;

        static class Base1_2 implements Iterable<BooleanChunk> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f42979a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f42980b;

            public Base1_2(int r7) {
                int r8 = r7 + 1;
                int r3 = (int) Math.floor(Math.log(r8) / Math.log(2.0d));
                this.f42980b = r3;
                this.f42979a = (((long) Math.pow(2.0d, r3)) - 1) & ((long) r8);
            }

            static /* synthetic */ int a(Base1_2 r3) {
                return r3.f42980b;
            }

            static /* synthetic */ long d(Base1_2 r3) {
                return r3.f42979a;
            }

            @Override // java.lang.Iterable
            public Iterator<BooleanChunk> iterator() {
                return new AnonymousClass1(this);
            }
        }

        static class BooleanChunk {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f42983a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f42984b;

            BooleanChunk() {
            }
        }

        private Builder(List r3, Map r4, ImmutableSortedMap.Builder.KeyTranslator r5) {
            this.f42974a = r3;
            this.f42975b = r4;
            this.f42976c = r5;
        }

        private LLRBNode a(int r4, int r5) {
            if (r5 != 0) goto L6;
            return LLRBEmptyNode.i();
        L6:
            if (r5 != 1) goto L9;
            Object r6 = this.f42974a.get(r4);
            return new LLRBBlackValueNode(r6, d(r6), null, null);
        L9:
            int r7 = r5 / 2;
            int r3 = r4 + r7;
            LLRBNode r8 = a(r4, r7);
            LLRBNode r9 = a(r3 + 1, r7);
            Object r10 = this.f42974a.get(r3);
            return new LLRBBlackValueNode(r10, d(r10), r8, r9);
        }

        public static RBTreeSortedMap b(List r3, Map r4, ImmutableSortedMap.Builder.KeyTranslator r5, Comparator r6) {
            Builder r7 = new Builder(r3, r4, r5);
            Collections.sort(r3, r6);
            Iterator<BooleanChunk> r8 = new Base1_2(r3.size()).iterator();
            int r9 = r3.size();
        L4:
            if (r8.hasNext() == false) goto L9;
            BooleanChunk r10 = r8.next();
            int r11 = r10.f42984b;
            r9 = r9 - r11;
            if (r10.f42983a == true) goto L7;
            r7.c(LLRBNode.Color.f42965b, r11, r9);
            int r12 = r10.f42984b;
            r9 = r9 - r12;
            r7.c(LLRBNode.Color.f42964a, r12, r9);
            goto L4
        L7:
            r7.c(LLRBNode.Color.f42965b, r11, r9);
            goto L4
        L9:
            LLRBNode r13 = r7.f42977d;
            if (r13 != null) goto L13;
            r13 = LLRBEmptyNode.i();
        L13:
            return new RBTreeSortedMap(r13, r6, null);
        }

        private void c(LLRBNode.Color r3, int r4, int r5) {
            LLRBNode r6 = a(r5 + 1, r4 - 1);
            Object r7 = this.f42974a.get(r5);
            if (r3 != LLRBNode.Color.f42964a) goto L5;
            LLRBValueNode r8 = new LLRBRedValueNode(r7, d(r7), null, r6);
        L7:
            if (this.f42977d != null) goto L10;
            this.f42977d = r8;
            this.f42978e = r8;
            return;
        L10:
            this.f42978e.t(r8);
            this.f42978e = r8;
            return;
        L5:
            r8 = new LLRBBlackValueNode(r7, d(r7), null, r6);
            goto L7
        }

        private Object d(Object r3) {
            return this.f42975b.get(this.f42976c.a(r3));
        }
    }

    /* synthetic */ RBTreeSortedMap(LLRBNode r3, Comparator r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    public static RBTreeSortedMap o(List r3, Map r4, ImmutableSortedMap.Builder.KeyTranslator r5, Comparator r6) {
        return Builder.b(r3, r4, r5, r6);
    }

    public static RBTreeSortedMap p(Map r3, Comparator r4) {
        return Builder.b(new ArrayList(r3.keySet()), r3, ImmutableSortedMap.Builder.e(), r4);
    }

    private LLRBNode s(Object r4) {
        LLRBNode r3 = this.f42972a;
    L4:
        if (r3.isEmpty() == true) goto L11;
        int r5 = this.f42973b.compare(r4, r3.getKey());
        if (r5 < 0) goto L7;
        if (r5 == 0) goto L9;
        r3 = r3.b();
        goto L4
    L9:
        return r3;
    L7:
        r3 = r3.c();
        goto L4
    L11:
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean a(Object r3) {
        if (s(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Iterator a0() {
        return new ImmutableSortedMapIterator(this.f42972a, null, this.f42973b, true);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object d(Object r3) {
        LLRBNode r4 = s(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.getValue();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Comparator e() {
        return this.f42973b;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object f() {
        return this.f42972a.getMax().getKey();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object g() {
        return this.f42972a.h().getKey();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object h(Object r7) {
        LLRBNode r3 = this.f42972a;
        LLRBNode r4 = null;
    L4:
        if (r3.isEmpty() == true) goto L23;
        int r5 = this.f42973b.compare(r7, r3.getKey());
        if (r5 == 0) goto L8;
        if (r5 < 0) goto L20;
        r4 = r3;
        r3 = r3.b();
        goto L4
    L20:
        r3 = r3.c();
        goto L4
    L8:
        if (r3.c().isEmpty() == true) goto L15;
        LLRBNode r8 = r3.c();
    L11:
        if (r8.b().isEmpty() == true) goto L14;
        r8 = r8.b();
        goto L11
    L14:
        return r8.getKey();
    L15:
        if (r4 != null) goto L17;
        return null;
    L17:
        return r4.getKey();
    L23:
        throw new IllegalArgumentException("Couldn't find predecessor key of non-present key: " + r7);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public void i(LLRBNode.NodeVisitor r3) {
        this.f42972a.a(r3);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean isEmpty() {
        return this.f42972a.isEmpty();
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap, java.lang.Iterable
    public Iterator iterator() {
        return new ImmutableSortedMapIterator(this.f42972a, null, this.f42973b, false);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public ImmutableSortedMap k(Object r9, Object r10) {
        return new RBTreeSortedMap(this.f42972a.e(r9, r10, this.f42973b).g(null, null, LLRBNode.Color.f42965b, null, null), this.f42973b);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public ImmutableSortedMap l(Object r9) {
        if (a(r9) == true) goto L6;
        return this;
    L6:
        return new RBTreeSortedMap(this.f42972a.f(r9, this.f42973b).g(null, null, LLRBNode.Color.f42965b, null, null), this.f42973b);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int size() {
        return this.f42972a.size();
    }

    private RBTreeSortedMap(LLRBNode r3, Comparator r4) {
        this.f42972a = r3;
        this.f42973b = r4;
    }
}
