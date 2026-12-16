package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes4.dex */
public class StringNode extends LeafNode<StringNode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43678c;

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.StringNode$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43679a = null;

        static {
            int[] r3 = new int[Node.HashVersion.values().length];
            f43679a = r3;
            r3[Node.HashVersion.f43670a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f43679a[Node.HashVersion.f43671b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public StringNode(String r3, Node r4) {
        super(r4);
        this.f43678c = r3;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected /* bridge */ /* synthetic */ int a(LeafNode r3) {
        return k((StringNode) r3);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof StringNode) == true) goto L5;
        return false;
    L5:
        StringNode r5 = (StringNode) r4;
        if (this.f43678c.equals(r5.f43678c) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f43657a.equals(r5.f43657a) == false) goto L11;
        return true;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected LeafNode.LeafType f() {
        return LeafNode.LeafType.f43663d;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f43678c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return l(r3);
    }

    public int hashCode() {
        return this.f43678c.hashCode() + this.f43657a.hashCode();
    }

    protected int k(StringNode r3) {
        return this.f43678c.compareTo(r3.f43678c);
    }

    public StringNode l(Node r3) {
        return new StringNode(this.f43678c, r3);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r4) {
        int r3 = AnonymousClass1.f43679a[r4.ordinal()];
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L9;
        return h(r4) + "string:" + Utilities.j(this.f43678c);
    L9:
        throw new IllegalArgumentException("Invalid hash version for string node: " + r4);
    L11:
        return h(r4) + "string:" + this.f43678c;
    }
}
