package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int[] f36246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int[] f36247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f36248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f36249i;

    CompactLinkedHashSet(int r3) {
        super(r3);
    }

    public static CompactLinkedHashSet R(int r3) {
        return new CompactLinkedHashSet(r3);
    }

    private int S(int r3) {
        return T()[r3] - 1;
    }

    private int[] T() {
        int[] r3 = this.f36246f;
        Objects.requireNonNull(r3);
        return r3;
    }

    private int[] W() {
        int[] r3 = this.f36247g;
        Objects.requireNonNull(r3);
        return r3;
    }

    private void X(int r3, int r4) {
        T()[r3] = r4 + 1;
    }

    private void Y(int r3, int r4) {
        if (r3 != (-2)) goto L5;
        this.f36248h = r4;
    L6:
        if (r4 != (-2)) goto L9;
        this.f36249i = r3;
        return;
    L9:
        X(r4, r3);
        return;
    L5:
        Z(r3, r4);
        goto L6
    }

    private void Z(int r3, int r4) {
        W()[r3] = r4 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    void A(int r3, Object r4, int r5, int r6) {
        super.A(r3, r4, r5, r6);
        Y(this.f36249i, r3);
        Y(r3, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    void C(int r3, int r4) {
        int r5 = size() - 1;
        super.C(r3, r4);
        Y(S(r3), w(r3));
        if (r3 >= r5) goto L5;
        Y(S(r5), r3);
        Y(r3, w(r5));
    L5:
        T()[r5] = 0;
        W()[r5] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    void I(int r3) {
        super.I(r3);
        this.f36246f = Arrays.copyOf(T(), r3);
        this.f36247g = Arrays.copyOf(W(), r3);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (E() == false) goto L5;
        return;
    L5:
        this.f36248h = -2;
        this.f36249i = -2;
        int[] r3 = this.f36246f;
        if (r3 != null) goto L8;
    L10:
        super.clear();
        return;
    L8:
        if (this.f36247g == null) goto L10;
        Arrays.fill(r3, 0, size(), 0);
        Arrays.fill(this.f36247g, 0, size(), 0);
        goto L10
    }

    @Override // com.google.common.collect.CompactHashSet
    int f(int r3, int r4) {
        if (r3 < size()) goto L5;
        return r4;
    L5:
        return r3;
    }

    @Override // com.google.common.collect.CompactHashSet
    int g() {
        int r3 = super.g();
        this.f36246f = new int[r3];
        this.f36247g = new int[r3];
        return r3;
    }

    @Override // com.google.common.collect.CompactHashSet
    Set h() {
        Set r3 = super.h();
        this.f36246f = null;
        this.f36247g = null;
        return r3;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.h(this);
    }

    @Override // com.google.common.collect.CompactHashSet
    int v() {
        return this.f36248h;
    }

    @Override // com.google.common.collect.CompactHashSet
    int w(int r3) {
        return W()[r3] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    void z(int r3) {
        super.z(r3);
        this.f36248h = -2;
        this.f36249i = -2;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] r3) {
        return ObjectArrays.i(this, r3);
    }
}
