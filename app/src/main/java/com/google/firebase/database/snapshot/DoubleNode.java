package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes4.dex */
public class DoubleNode extends LeafNode<DoubleNode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Double f43650c;

    public DoubleNode(Double r3, Node r4) {
        super(r4);
        this.f43650c = r3;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected /* bridge */ /* synthetic */ int a(LeafNode r3) {
        return k((DoubleNode) r3);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof DoubleNode) == true) goto L5;
        return false;
    L5:
        DoubleNode r5 = (DoubleNode) r4;
        if (this.f43650c.equals(r5.f43650c) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f43657a.equals(r5.f43657a) == false) goto L11;
        return true;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected LeafNode.LeafType f() {
        return LeafNode.LeafType.f43662c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f43650c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return l(r3);
    }

    public int hashCode() {
        return this.f43650c.hashCode() + this.f43657a.hashCode();
    }

    protected int k(DoubleNode r3) {
        return this.f43650c.compareTo(r3.f43650c);
    }

    public DoubleNode l(Node r3) {
        Utilities.f(PriorityUtilities.b(r3));
        return new DoubleNode(this.f43650c, r3);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r4) {
        return (h(r4) + "number:") + Utilities.c(this.f43650c.doubleValue());
    }
}
