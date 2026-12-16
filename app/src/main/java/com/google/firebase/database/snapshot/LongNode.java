package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes4.dex */
public class LongNode extends LeafNode<LongNode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f43665c;

    public LongNode(Long r3, Node r4) {
        super(r4);
        this.f43665c = r3.longValue();
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected /* bridge */ /* synthetic */ int a(LeafNode r3) {
        return k((LongNode) r3);
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof LongNode) == true) goto L5;
        return false;
    L5:
        LongNode r8 = (LongNode) r7;
        if (this.f43665c == r8.f43665c) goto L8;
    L11:
        return false;
    L8:
        if (this.f43657a.equals(r8.f43657a) == false) goto L11;
        return true;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected LeafNode.LeafType f() {
        return LeafNode.LeafType.f43662c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return Long.valueOf(this.f43665c);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return l(r3);
    }

    public int hashCode() {
        long r3 = this.f43665c;
        return ((int) (r3 ^ (r3 >>> 32))) + this.f43657a.hashCode();
    }

    protected int k(LongNode r5) {
        return Utilities.b(this.f43665c, r5.f43665c);
    }

    public LongNode l(Node r4) {
        return new LongNode(Long.valueOf(this.f43665c), r4);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r4) {
        return (h(r4) + "number:") + Utilities.c(this.f43665c);
    }
}
