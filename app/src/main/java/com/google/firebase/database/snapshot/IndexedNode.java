package com.google.firebase.database.snapshot;

import com.google.android.gms.common.internal.Objects;
import com.google.firebase.database.collection.ImmutableSortedSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class IndexedNode implements Iterable<NamedNode> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableSortedSet f43652d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Node f43653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImmutableSortedSet f43654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Index f43655c;

    static {
        f43652d = new ImmutableSortedSet(Collections.EMPTY_LIST, null);
    }

    private IndexedNode(Node r3, Index r4) {
        this.f43655c = r4;
        this.f43653a = r3;
        this.f43654b = null;
    }

    private void d() {
        if (this.f43654b == null) goto L5;
        return;
    L5:
        if (this.f43655c.equals(KeyIndex.j()) == false) goto L8;
        this.f43654b = f43652d;
        return;
    L8:
        ArrayList r3 = new ArrayList();
        Iterator<NamedNode> r4 = this.f43653a.iterator();
        boolean r5 = false;
    L10:
        if (r4.hasNext() == false) goto L19;
        NamedNode r6 = r4.next();
        if (r5 == false) goto L14;
    L17:
        r5 = true;
    L18:
        r3.add(new NamedNode(r6.c(), r6.d()));
        goto L10
    L14:
        if (this.f43655c.e(r6.d()) == true) goto L17;
        r5 = false;
        goto L18
    L19:
        if (r5 == false) goto L22;
        this.f43654b = new ImmutableSortedSet(r3, this.f43655c);
        return;
    L22:
        this.f43654b = f43652d;
    }

    public static IndexedNode e(Node r3) {
        return new IndexedNode(r3, PriorityIndex.j());
    }

    public static IndexedNode f(Node r3, Index r4) {
        return new IndexedNode(r3, r4);
    }

    public Iterator a0() {
        d();
        if (Objects.equal(this.f43654b, f43652d) == false) goto L7;
        return this.f43653a.a0();
    L7:
        return this.f43654b.a0();
    }

    public NamedNode g() {
        if ((this.f43653a instanceof ChildrenNode) == true) goto L6;
        return null;
    L6:
        d();
        if (Objects.equal(this.f43654b, f43652d) == false) goto L11;
        ChildKey r3 = ((ChildrenNode) this.f43653a).h();
        return new NamedNode(r3, this.f43653a.n(r3));
    L11:
        return (NamedNode) this.f43654b.e();
    }

    public NamedNode h() {
        if ((this.f43653a instanceof ChildrenNode) == true) goto L6;
        return null;
    L6:
        d();
        if (Objects.equal(this.f43654b, f43652d) == false) goto L11;
        ChildKey r3 = ((ChildrenNode) this.f43653a).i();
        return new NamedNode(r3, this.f43653a.n(r3));
    L11:
        return (NamedNode) this.f43654b.d();
    }

    public Node i() {
        return this.f43653a;
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        d();
        if (Objects.equal(this.f43654b, f43652d) == false) goto L7;
        return this.f43653a.iterator();
    L7:
        return this.f43654b.iterator();
    }

    public ChildKey k(ChildKey r3, Node r4, Index r5) {
        if (this.f43655c.equals(KeyIndex.j()) == false) goto L5;
    L9:
        d();
        if (Objects.equal(this.f43654b, f43652d) == true) goto L12;
        NamedNode r6 = (NamedNode) this.f43654b.f(new NamedNode(r3, r4));
        if (r6 != null) goto L16;
        return null;
    L16:
        return r6.c();
    L12:
        return this.f43653a.M(r3);
    L5:
        if (this.f43655c.equals(r5) == true) goto L9;
        throw new IllegalArgumentException("Index not available in IndexedNode!");
    }

    public boolean l(Index r3) {
        if (this.f43655c != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public IndexedNode o(ChildKey r5, Node r6) {
        Node r3 = this.f43653a.q(r5, r6);
        ImmutableSortedSet r4 = this.f43654b;
        ImmutableSortedSet r7 = f43652d;
        if (Objects.equal(r4, r7) == true) goto L5;
    L8:
        ImmutableSortedSet r8 = this.f43654b;
        if (r8 == null) goto L19;
        if (Objects.equal(r8, r7) == true) goto L19;
        Node r9 = this.f43653a.n(r5);
        ImmutableSortedSet r10 = this.f43654b.h(new NamedNode(r5, r9));
        if (r6.isEmpty() == true) goto L17;
        r10 = r10.g(new NamedNode(r5, r6));
    L17:
        return new IndexedNode(r3, this.f43655c, r10);
    L19:
        return new IndexedNode(r3, this.f43655c, null);
    L5:
        if (this.f43655c.e(r6) == true) goto L8;
        return new IndexedNode(r3, this.f43655c, r7);
    }

    public IndexedNode p(Node r4) {
        return new IndexedNode(this.f43653a.h0(r4), this.f43655c, this.f43654b);
    }

    private IndexedNode(Node r3, Index r4, ImmutableSortedSet r5) {
        this.f43655c = r4;
        this.f43653a = r3;
        this.f43654b = r5;
    }
}
