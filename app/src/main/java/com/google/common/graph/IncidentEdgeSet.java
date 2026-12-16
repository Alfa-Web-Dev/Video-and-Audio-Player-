package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f37346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final BaseGraph f37347b;

    IncidentEdgeSet(BaseGraph r3, Object r4) {
        this.f37347b = r3;
        this.f37346a = r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r6) {
        if ((r6 instanceof EndpointPair) == true) goto L5;
        return false;
    L5:
        EndpointPair r7 = (EndpointPair) r6;
        if (this.f37347b.b() == false) goto L21;
        if (r7.d() == true) goto L10;
        return false;
    L10:
        Object r3 = r7.l();
        Object r8 = r7.o();
        if (this.f37346a.equals(r3) == false) goto L15;
        if (this.f37347b.a(this.f37346a).contains(r8) == false) goto L15;
    L18:
        return true;
    L15:
        if (this.f37346a.equals(r8) == true) goto L17;
    L19:
        return false;
    L17:
        if (this.f37347b.e(this.f37346a).contains(r3) == false) goto L19;
    L21:
        if (r7.d() == false) goto L23;
        return false;
    L23:
        Set r4 = this.f37347b.g(this.f37346a);
        Object r5 = r7.f();
        Object r9 = r7.g();
        if (this.f37346a.equals(r9) == false) goto L28;
        if (r4.contains(r5) == false) goto L28;
    L31:
        return true;
    L28:
        if (this.f37346a.equals(r5) == true) goto L30;
    L32:
        return false;
    L30:
        if (r4.contains(r9) == false) goto L32;
        goto L31
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        if (this.f37347b.b() == false) goto L7;
        return (this.f37347b.h(this.f37346a) + this.f37347b.i(this.f37346a)) - (this.f37347b.a(this.f37346a).contains(this.f37346a) ? 1 : 0);
    L7:
        return this.f37347b.g(this.f37346a).size();
    }
}
