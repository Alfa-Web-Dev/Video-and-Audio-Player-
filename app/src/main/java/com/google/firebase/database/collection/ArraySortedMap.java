package com.google.firebase.database.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ArraySortedMap<K, V> extends ImmutableSortedMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f42950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f42951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Comparator f42952c;

    public ArraySortedMap(Comparator r3) {
        this.f42950a = new Object[0];
        this.f42951b = new Object[0];
        this.f42952c = r3;
    }

    private static Object[] A(Object[] r3, int r4, Object r5) {
        int r6 = r3.length;
        Object[] r7 = new Object[r6];
        System.arraycopy(r3, 0, r7, 0, r6);
        r7[r4] = r5;
        return r7;
    }

    static /* synthetic */ Object[] o(ArraySortedMap r3) {
        return r3.f42950a;
    }

    static /* synthetic */ Object[] p(ArraySortedMap r3) {
        return r3.f42951b;
    }

    private static Object[] s(Object[] r3, int r4, Object r5) {
        int r6 = r3.length + 1;
        Object[] r7 = new Object[r6];
        System.arraycopy(r3, 0, r7, 0, r4);
        r7[r4] = r5;
        System.arraycopy(r3, r4, r7, r4 + 1, (r6 - r4) - 1);
        return r7;
    }

    public static ArraySortedMap u(List r4, Map r5, ImmutableSortedMap.Builder.KeyTranslator r6, Comparator r7) {
        Collections.sort(r4, r7);
        int r3 = r4.size();
        Object[] r8 = new Object[r3];
        Object[] r9 = new Object[r3];
        Iterator r10 = r4.iterator();
        int r11 = 0;
    L4:
        if (r10.hasNext() == false) goto L7;
        Object r12 = r10.next();
        r8[r11] = r12;
        r9[r11] = r5.get(r6.a(r12));
        r11 = r11 + 1;
        goto L4
    L7:
        return new ArraySortedMap(r7, r8, r9);
    }

    private int v(Object r7) {
        Object[] r3 = this.f42950a;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L8;
        if (this.f42952c.compare(r7, r3[r5]) == 0) goto L6;
        r6 = r6 + 1;
        r5 = r5 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return -1;
    }

    private int w(Object r4) {
        int r3 = 0;
    L3:
        Object[] r5 = this.f42950a;
        if (r3 >= r5.length) goto L8;
        if (this.f42952c.compare(r5[r3], r4) >= 0) goto L8;
        r3 = r3 + 1;
    L8:
        return r3;
    }

    public static ArraySortedMap x(Map r3, Comparator r4) {
        return u(new ArrayList(r3.keySet()), r3, ImmutableSortedMap.Builder.e(), r4);
    }

    private Iterator y(final int r3, final boolean r4) {
        return new AnonymousClass1(this, r3, r4);
    }

    private static Object[] z(Object[] r3, int r4) {
        int r5 = r3.length - 1;
        Object[] r6 = new Object[r5];
        System.arraycopy(r3, 0, r6, 0, r4);
        System.arraycopy(r3, r4 + 1, r6, r4, r5 - r4);
        return r6;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean a(Object r3) {
        if (v(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Iterator a0() {
        return y(this.f42950a.length - 1, true);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object d(Object r3) {
        int r4 = v(r3);
        if (r4 != (-1)) goto L5;
        return null;
    L5:
        return this.f42951b[r4];
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Comparator e() {
        return this.f42952c;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object f() {
        Object[] r3 = this.f42950a;
        if (r3.length > 0) goto L5;
        return null;
    L5:
        return r3[r3.length - 1];
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object g() {
        Object[] r3 = this.f42950a;
        if (r3.length > 0) goto L5;
        return null;
    L5:
        return r3[0];
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public Object h(Object r3) {
        int r4 = v(r3);
        if (r4 == (-1)) goto L10;
        if (r4 > 0) goto L6;
        return null;
    L6:
        return this.f42950a[r4 - 1];
    L10:
        throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public void i(LLRBNode.NodeVisitor r4) {
        int r3 = 0;
    L3:
        Object[] r5 = this.f42950a;
        if (r3 >= r5.length) goto L6;
        r4.a(r5[r3], this.f42951b[r3]);
        r3 = r3 + 1;
        goto L3
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean isEmpty() {
        if (this.f42950a.length != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap, java.lang.Iterable
    public Iterator iterator() {
        return y(0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public ImmutableSortedMap k(Object r5, Object r6) {
        int r3 = v(r5);
        if (r3 == (-1)) goto L12;
        Object[] r4 = this.f42950a;
        if (r4[r3] == r5) goto L7;
    L9:
        Object[] r7 = A(r4, r3, r5);
        Object[] r8 = A(this.f42951b, r3, r6);
        return new ArraySortedMap(this.f42952c, r7, r8);
    L7:
        if (this.f42951b[r3] != r6) goto L9;
        return this;
    L12:
        if (this.f42950a.length <= 25) goto L19;
        HashMap r9 = new HashMap(this.f42950a.length + 1);
        int r10 = 0;
    L14:
        Object[] r11 = this.f42950a;
        if (r10 >= r11.length) goto L17;
        r9.put(r11[r10], this.f42951b[r10]);
        r10 = r10 + 1;
        goto L14
    L17:
        r9.put(r5, r6);
        return RBTreeSortedMap.p(r9, this.f42952c);
    L19:
        int r12 = w(r5);
        Object[] r13 = s(this.f42950a, r12, r5);
        Object[] r14 = s(this.f42951b, r12, r6);
        return new ArraySortedMap(this.f42952c, r13, r14);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public ImmutableSortedMap l(Object r4) {
        int r5 = v(r4);
        if (r5 != (-1)) goto L5;
        return this;
    L5:
        Object[] r3 = z(this.f42950a, r5);
        Object[] r6 = z(this.f42951b, r5);
        return new ArraySortedMap(this.f42952c, r3, r6);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int size() {
        return this.f42950a.length;
    }

    private ArraySortedMap(Comparator r3, Object[] r4, Object[] r5) {
        this.f42950a = r4;
        this.f42951b = r5;
        this.f42952c = r3;
    }
}
