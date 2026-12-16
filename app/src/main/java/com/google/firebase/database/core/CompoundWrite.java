package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class CompoundWrite implements Iterable<Map.Entry<Path, Node>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CompoundWrite f43148b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableTree f43149a;

    static {
        f43148b = new CompoundWrite(new ImmutableTree(null));
    }

    private CompoundWrite(ImmutableTree r3) {
        this.f43149a = r3;
    }

    private Node g(Path r5, ImmutableTree r6, Node r7) {
        if (r6.getValue() != null) goto L5;
        Iterator r8 = r6.o().iterator();
        Node r3 = null;
    L8:
        if (r8.hasNext() == false) goto L18;
        Map.Entry r4 = (Map.Entry) r8.next();
        ImmutableTree r9 = (ImmutableTree) r4.getValue();
        ChildKey r10 = (ChildKey) r4.getKey();
        if (r10.s() == true) goto L12;
        r7 = g(r5.i(r10), r9, r7);
        goto L8
    L12:
        if (r9.getValue() == null) goto L14;
        boolean r11 = true;
    L15:
        Utilities.g(r11, "Priority writes must always be leaf nodes");
        r3 = (Node) r9.getValue();
        goto L8
    L14:
        r11 = false;
        goto L15
    L18:
        if (r7.c(r5).isEmpty() == true) goto L22;
        if (r3 == null) goto L22;
        return r7.j(r5.i(ChildKey.l()), r3);
    L22:
        return r7;
    L5:
        return r7.j(r5, (Node) r6.getValue());
    }

    public static CompoundWrite k() {
        return f43148b;
    }

    public static CompoundWrite l(Map r4) {
        ImmutableTree r3 = ImmutableTree.d();
        Iterator r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        Map.Entry r6 = (Map.Entry) r5.next();
        ImmutableTree r7 = new ImmutableTree((Node) r6.getValue());
        r3 = r3.x((Path) r6.getKey(), r7);
        goto L4
    L7:
        return new CompoundWrite(r3);
    }

    public static CompoundWrite o(Map r4) {
        ImmutableTree r3 = ImmutableTree.d();
        Iterator r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        Map.Entry r6 = (Map.Entry) r5.next();
        ImmutableTree r7 = new ImmutableTree(NodeUtilities.a(r6.getValue()));
        r3 = r3.x(new Path((String) r6.getKey()), r7);
        goto L4
    L7:
        return new CompoundWrite(r3);
    }

    public CompoundWrite a(Path r4, Node r5) {
        if (r4.isEmpty() == true) goto L5;
        Path r3 = this.f43149a.f(r4);
        if (r3 == null) goto L17;
        Path r6 = Path.v(r3, r4);
        Node r7 = (Node) this.f43149a.k(r3);
        ChildKey r8 = r6.o();
        if (r8 != null) goto L11;
    L15:
        Node r9 = r7.j(r6, r5);
        return new CompoundWrite(this.f43149a.w(r3, r9));
    L11:
        if (r8.s() == false) goto L15;
        if (r7.c(r6.u()).isEmpty() == false) goto L15;
        return this;
    L17:
        ImmutableTree r10 = new ImmutableTree(r5);
        return new CompoundWrite(this.f43149a.x(r4, r10));
    L5:
        return new CompoundWrite(new ImmutableTree(r5));
    }

    public CompoundWrite d(ChildKey r3, Node r4) {
        return a(new Path(new ChildKey[]{r3}), r4);
    }

    public CompoundWrite e(final Path r3, CompoundWrite r4) {
        return (CompoundWrite) r4.f43149a.h(this, new AnonymousClass1(this, r3));
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.getClass() == CompoundWrite.class) goto L10;
        return false;
    L10:
        return ((CompoundWrite) r4).u(true).equals(u(true));
    }

    public Node f(Node r3) {
        return g(Path.p(), this.f43149a, r3);
    }

    public CompoundWrite h(Path r3) {
        if (r3.isEmpty() == false) goto L5;
        return this;
    L5:
        Node r4 = s(r3);
        if (r4 == null) goto L10;
        return new CompoundWrite(new ImmutableTree(r4));
    L10:
        return new CompoundWrite(this.f43149a.y(r3));
    }

    public int hashCode() {
        return u(true).hashCode();
    }

    public Map i() {
        HashMap r3 = new HashMap();
        Iterator r4 = this.f43149a.o().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r4.next();
        r3.put((ChildKey) r5.getKey(), new CompoundWrite((ImmutableTree) r5.getValue()));
        goto L4
    L6:
        return r3;
    }

    public boolean isEmpty() {
        return this.f43149a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<Path, Node>> iterator() {
        return this.f43149a.iterator();
    }

    public List p() {
        ArrayList r3 = new ArrayList();
        if (this.f43149a.getValue() == null) goto L8;
        Iterator<NamedNode> r4 = ((Node) this.f43149a.getValue()).iterator();
    L6:
        if (r4.hasNext() == false) goto L14;
        NamedNode r5 = r4.next();
        r3.add(new NamedNode(r5.c(), r5.d()));
    L14:
        return r3;
    L8:
        Iterator r6 = this.f43149a.o().iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        Map.Entry r7 = (Map.Entry) r6.next();
        ImmutableTree r8 = (ImmutableTree) r7.getValue();
        if (r8.getValue() == null) goto L10;
        r3.add(new NamedNode((ChildKey) r7.getKey(), (Node) r8.getValue()));
        goto L10
    }

    public Node s(Path r3) {
        Path r4 = this.f43149a.f(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return ((Node) this.f43149a.k(r4)).c(Path.v(r4, r3));
    }

    public String toString() {
        return "CompoundWrite{" + u(true).toString() + "}";
    }

    public Map u(final boolean r4) {
        final HashMap r3 = new HashMap();
        this.f43149a.i(new AnonymousClass2(this, r3, r4));
        return r3;
    }

    public boolean v(Path r3) {
        if (s(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public CompoundWrite w(Path r3) {
        if (r3.isEmpty() == false) goto L7;
        return f43148b;
    L7:
        return new CompoundWrite(this.f43149a.x(r3, ImmutableTree.d()));
    }

    public Node x() {
        return (Node) this.f43149a.getValue();
    }
}
