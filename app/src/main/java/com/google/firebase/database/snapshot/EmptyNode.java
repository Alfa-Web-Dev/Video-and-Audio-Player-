package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class EmptyNode extends ChildrenNode implements Node {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final EmptyNode f43651e = null;

    static {
        f43651e = new EmptyNode();
    }

    private EmptyNode() {
    }

    public static EmptyNode l() {
        return f43651e;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public String D() {
        return "";
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public ChildKey M(ChildKey r3) {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public boolean U() {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Iterator a0() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Node c(Path r3) {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Node r3) {
        return d(r3);
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public int d(Node r3) {
        if (r3.isEmpty() == false) goto L6;
        return 0;
    L6:
        return -1;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public boolean equals(Object r3) {
        if ((r3 instanceof EmptyNode) == false) goto L6;
        return true;
    L6:
        if ((r3 instanceof Node) == false) goto L12;
        Node r4 = (Node) r3;
        if (r4.isEmpty() == true) goto L10;
        return false;
    L10:
        if (getPriority().equals(r4.getPriority()) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public int getChildCount() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Node getPriority() {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return o(r3);
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public int hashCode() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Node j(Path r3, Node r4) {
        if (r3.isEmpty() == false) goto L5;
        return r4;
    L5:
        ChildKey r5 = r3.s();
        return q(r5, n(r5).j(r3.w(), r4));
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r3) {
        return "";
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Node n(ChildKey r3) {
        return this;
    }

    public EmptyNode o(Node r3) {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Node q(ChildKey r3, Node r4) {
        if (r4.isEmpty() == false) goto L6;
    L7:
        return this;
    L6:
        if (r3.s() == true) goto L7;
        return new ChildrenNode().q(r3, r4);
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Object r(boolean r3) {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public String toString() {
        return "<Empty Node>";
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public boolean w0(ChildKey r3) {
        return false;
    }
}
