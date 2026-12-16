package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanNode extends LeafNode<BooleanNode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43622c;

    public BooleanNode(Boolean r3, Node r4) {
        super(r4);
        this.f43622c = r3.booleanValue();
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected /* bridge */ /* synthetic */ int a(LeafNode r3) {
        return k((BooleanNode) r3);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof BooleanNode) == true) goto L5;
        return false;
    L5:
        BooleanNode r5 = (BooleanNode) r4;
        if (this.f43622c == r5.f43622c) goto L8;
    L11:
        return false;
    L8:
        if (this.f43657a.equals(r5.f43657a) == false) goto L11;
        return true;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected LeafNode.LeafType f() {
        return LeafNode.LeafType.f43661b;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return Boolean.valueOf(this.f43622c);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return l(r3);
    }

    public int hashCode() {
        boolean r3 = this.f43622c;
        int r4 = this.f43657a.hashCode();
        return (r3 ? 1 : 0) + r4;
    }

    protected int k(BooleanNode r3) {
        boolean r4 = this.f43622c;
        if (r4 != r3.f43622c) goto L6;
        return 0;
    L6:
        if (r4 == false) goto L9;
        return 1;
    L9:
        return -1;
    }

    public BooleanNode l(Node r3) {
        return new BooleanNode(Boolean.valueOf(this.f43622c), r3);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r3) {
        return h(r3) + "boolean:" + this.f43622c;
    }
}
