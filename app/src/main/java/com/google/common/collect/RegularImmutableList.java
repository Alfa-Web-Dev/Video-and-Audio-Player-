package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ImmutableList f36956e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f36957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f36958d;

    static {
        f36956e = new RegularImmutableList(new Object[0], 0);
    }

    RegularImmutableList(Object[] r3, int r4) {
        this.f36957c = r3;
        this.f36958d = r4;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    int f(Object[] r4, int r5) {
        System.arraycopy(this.f36957c, 0, r4, r5, this.f36958d);
        return r5 + this.f36958d;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] g() {
        return this.f36957c;
    }

    @Override // java.util.List
    public Object get(int r3) {
        Preconditions.r(r3, this.f36958d);
        Object r4 = this.f36957c[r3];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return this.f36958d;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int i() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36958d;
    }
}
