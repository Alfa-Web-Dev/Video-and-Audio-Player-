package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DeferredValueNode extends LeafNode<DeferredValueNode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f43649c;

    public DeferredValueNode(Map r3, Node r4) {
        super(r4);
        this.f43649c = r3;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected /* bridge */ /* synthetic */ int a(LeafNode r3) {
        return k((DeferredValueNode) r3);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof DeferredValueNode) == true) goto L5;
        return false;
    L5:
        DeferredValueNode r5 = (DeferredValueNode) r4;
        if (this.f43649c.equals(r5.f43649c) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f43657a.equals(r5.f43657a) == false) goto L11;
        return true;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    protected LeafNode.LeafType f() {
        return LeafNode.LeafType.f43660a;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f43649c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public /* bridge */ /* synthetic */ Node h0(Node r3) {
        return l(r3);
    }

    public int hashCode() {
        return this.f43649c.hashCode() + this.f43657a.hashCode();
    }

    protected int k(DeferredValueNode r3) {
        return 0;
    }

    public DeferredValueNode l(Node r3) {
        Utilities.f(PriorityUtilities.b(r3));
        return new DeferredValueNode(this.f43649c, r3);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String m(Node.HashVersion r3) {
        return h(r3) + "deferredValue:" + this.f43649c;
    }
}
