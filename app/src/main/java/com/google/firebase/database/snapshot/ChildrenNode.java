package com.google.firebase.database.snapshot;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ChildrenNode implements Node {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Comparator f43629d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableSortedMap f43630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Node f43631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43632c;

    public static abstract class ChildVisitor extends LLRBNode.NodeVisitor<ChildKey, Node> {
        public ChildVisitor() {
        }

        @Override // com.google.firebase.database.collection.LLRBNode.NodeVisitor
        public /* bridge */ /* synthetic */ void a(Object r3, Object r4) {
            c((ChildKey) r3, (Node) r4);
        }

        public abstract void b(ChildKey r3, Node r4);

        public void c(ChildKey r3, Node r4) {
            b(r3, r4);
        }
    }

    private static class NamedNodeIterator implements Iterator<NamedNode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f43636a;

        public NamedNodeIterator(Iterator r3) {
            this.f43636a = r3;
        }

        public NamedNode b() {
            Map.Entry r3 = (Map.Entry) this.f43636a.next();
            return new NamedNode((ChildKey) r3.getKey(), (Node) r3.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f43636a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ NamedNode next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f43636a.remove();
        }
    }

    static {
        f43629d = new AnonymousClass1();
    }

    protected ChildrenNode() {
        this.f43632c = null;
        this.f43630a = ImmutableSortedMap.Builder.c(f43629d);
        this.f43631b = PriorityUtilities.a();
    }

    private static void a(StringBuilder r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3.append(" ");
        r5 = r5 + 1;
        goto L3
    }

    private void k(StringBuilder r6, int r7) {
        if (this.f43630a.isEmpty() == true) goto L5;
    L8:
        r6.append("{\n");
        Iterator r3 = this.f43630a.iterator();
    L10:
        if (r3.hasNext() == false) goto L17;
        Map.Entry r4 = (Map.Entry) r3.next();
        int r5 = r7 + 2;
        a(r6, r5);
        r6.append(((ChildKey) r4.getKey()).d());
        r6.append("=");
        if ((r4.getValue() instanceof ChildrenNode) == false) goto L14;
        ((ChildrenNode) r4.getValue()).k(r6, r5);
    L15:
        r6.append("\n");
        goto L10
    L14:
        r6.append(((Node) r4.getValue()).toString());
        goto L15
    L17:
        if (this.f43631b.isEmpty() == true) goto L19;
        a(r6, r7 + 2);
        r6.append(".priority=");
        r6.append(this.f43631b.toString());
        r6.append("\n");
    L19:
        a(r6, r7);
        r6.append("}");
        return;
    L5:
        if (this.f43631b.isEmpty() == false) goto L8;
        r6.append("{ }");
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String D() {
        if (this.f43632c != null) goto L10;
        String r3 = m(Node.HashVersion.f43670a);
        if (r3.isEmpty() == false) goto L7;
        String r4 = "";
    L8:
        this.f43632c = r4;
        goto L10
    L7:
        r4 = Utilities.i(r3);
    L10:
        return this.f43632c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public ChildKey M(ChildKey r3) {
        return (ChildKey) this.f43630a.h(r3);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean U() {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Iterator a0() {
        return new NamedNodeIterator(this.f43630a.a0());
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node c(Path r3) {
        ChildKey r4 = r3.s();
        if (r4 != null) goto L6;
        return this;
    L6:
        return n(r4).c(r3.w());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Node r3) {
        return d(r3);
    }

    public int d(Node r5) {
        if (isEmpty() == false) goto L9;
        if (r5.isEmpty() == false) goto L7;
        return 0;
    L7:
        return -1;
    L9:
        if (r5.U() == false) goto L12;
        return 1;
    L12:
        if (r5.isEmpty() == false) goto L15;
        return 1;
    L15:
        if (r5 != Node.np) goto L17;
        return -1;
    L17:
        return 0;
    }

    public void e(ChildVisitor r3) {
        f(r3, false);
    }

    public boolean equals(Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (r8 != this) goto L9;
        return true;
    L9:
        if ((r8 instanceof ChildrenNode) == true) goto L11;
        return false;
    L11:
        ChildrenNode r9 = (ChildrenNode) r8;
        if (getPriority().equals(r9.getPriority()) == true) goto L15;
        return false;
    L15:
        if (this.f43630a.size() == r9.f43630a.size()) goto L17;
        return false;
    L17:
        Iterator r3 = this.f43630a.iterator();
        Iterator r10 = r9.f43630a.iterator();
    L19:
        if (r3.hasNext() == false) goto L28;
        if (r10.hasNext() == false) goto L28;
        Map.Entry r4 = (Map.Entry) r3.next();
        Map.Entry r5 = (Map.Entry) r10.next();
        if (((ChildKey) r4.getKey()).equals(r5.getKey()) == false) goto L26;
        if (((Node) r4.getValue()).equals(r5.getValue()) == true) goto L19;
    L26:
        return false;
    L28:
        if (r3.hasNext() == true) goto L33;
        if (r10.hasNext() == true) goto L33;
        return true;
    L33:
        throw new IllegalStateException("Something went wrong internally.");
    }

    public void f(final ChildVisitor r3, boolean r4) {
        if (r4 == true) goto L4;
    L8:
        this.f43630a.i(r3);
        return;
    L4:
        if (getPriority().isEmpty() == true) goto L8;
        this.f43630a.i(new AnonymousClass2(this, r3));
    }

    @Override // com.google.firebase.database.snapshot.Node
    public int getChildCount() {
        return this.f43630a.size();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node getPriority() {
        return this.f43631b;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return r(false);
    }

    public ChildKey h() {
        return (ChildKey) this.f43630a.g();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node h0(Node r3) {
        if (this.f43630a.isEmpty() == false) goto L7;
        return EmptyNode.l();
    L7:
        return new ChildrenNode(this.f43630a, r3);
    }

    public int hashCode() {
        Iterator<NamedNode> r3 = iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        NamedNode r5 = r3.next();
        r4 = (((r4 * 31) + r5.c().hashCode()) * 17) + r5.d().hashCode();
        goto L4
    L6:
        return r4;
    }

    public ChildKey i() {
        return (ChildKey) this.f43630a.f();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return this.f43630a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return new NamedNodeIterator(this.f43630a.iterator());
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node j(Path r3, Node r4) {
        ChildKey r5 = r3.s();
        if (r5 != null) goto L6;
        return r4;
    L6:
        if (r5.s() == false) goto L10;
        Utilities.f(PriorityUtilities.b(r4));
        return h0(r4);
    L10:
        return q(r5, n(r5).j(r3.w(), r4));
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r7) {
        Node.HashVersion r3 = Node.HashVersion.f43670a;
        if (r7 != r3) goto L27;
        StringBuilder r8 = new StringBuilder();
        if (this.f43631b.isEmpty() == true) goto L7;
        r8.append("priority:");
        r8.append(this.f43631b.m(r3));
        r8.append(":");
    L7:
        ArrayList r4 = new ArrayList();
        Iterator<NamedNode> r5 = iterator();
    L8:
        boolean r6 = false;
    L10:
        if (r5.hasNext() == false) goto L16;
        NamedNode r9 = r5.next();
        r4.add(r9);
        if (r6 == true) goto L15;
        if (r9.d().getPriority().isEmpty() == true) goto L8;
    L15:
        r6 = true;
        goto L10
    L16:
        if (r6 == false) goto L18;
        Collections.sort(r4, PriorityIndex.j());
    L18:
        Iterator r10 = r4.iterator();
    L20:
        if (r10.hasNext() == false) goto L25;
        NamedNode r11 = (NamedNode) r10.next();
        String r12 = r11.d().D();
        if (r12.equals("") == true) goto L20;
        r8.append(":");
        r8.append(r11.c().d());
        r8.append(":");
        r8.append(r12);
        goto L20
    L25:
        return r8.toString();
    L27:
        throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node n(ChildKey r3) {
        if (r3.s() == false) goto L9;
        if (this.f43631b.isEmpty() == true) goto L9;
        return this.f43631b;
    L9:
        if (this.f43630a.a(r3) == false) goto L13;
        return (Node) this.f43630a.d(r3);
    L13:
        return EmptyNode.l();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node q(ChildKey r3, Node r4) {
        if (r3.s() == true) goto L5;
        ImmutableSortedMap r5 = this.f43630a;
        if (r5.a(r3) == false) goto L10;
        r5 = r5.l(r3);
    L10:
        if (r4.isEmpty() == true) goto L13;
        r5 = r5.k(r3, r4);
    L13:
        if (r5.isEmpty() == false) goto L17;
        return EmptyNode.l();
    L17:
        return new ChildrenNode(r5, this.f43631b);
    L5:
        return h0(r4);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object r(boolean r11) {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        HashMap r3 = new HashMap();
        Iterator r4 = this.f43630a.iterator();
        int r5 = 0;
        boolean r6 = true;
        int r7 = 0;
        int r8 = 0;
    L8:
        if (r4.hasNext() == false) goto L23;
        Map.Entry r9 = (Map.Entry) r4.next();
        String r10 = ((ChildKey) r9.getKey()).d();
        r3.put(r10, ((Node) r9.getValue()).r(r11));
        r7 = r7 + 1;
        if (r6 == false) goto L8;
        if (r10.length() > 1) goto L14;
    L16:
        Integer r12 = Utilities.k(r10);
        if (r12 == null) goto L15;
        if (r12.intValue() < 0) goto L15;
        if (r12.intValue() <= r8) goto L8;
        r8 = r12.intValue();
    L15:
        r6 = false;
        goto L8
    L14:
        if (r10.charAt(0) != '0') goto L16;
    L23:
        if (r11 == true) goto L31;
        if (r6 == false) goto L31;
        if (r8 >= (r7 * 2)) goto L31;
        ArrayList r13 = new ArrayList(r8 + 1);
    L28:
        if (r5 > r8) goto L30;
        r13.add(r3.get("" + r5));
        r5 = r5 + 1;
        goto L28
    L30:
        return r13;
    L31:
        if (r11 == true) goto L33;
    L35:
        return r3;
    L33:
        if (this.f43631b.isEmpty() == true) goto L35;
        r3.put(".priority", this.f43631b.getValue());
        goto L35
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        k(r3, 0);
        return r3.toString();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean w0(ChildKey r3) {
        return !n(r3).isEmpty();
    }

    protected ChildrenNode(ImmutableSortedMap r3, Node r4) {
        this.f43632c = null;
        if (r3.isEmpty() == true) goto L5;
    L9:
        this.f43631b = r4;
        this.f43630a = r3;
        return;
    L5:
        if (r4.isEmpty() == true) goto L9;
        throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
    }
}
