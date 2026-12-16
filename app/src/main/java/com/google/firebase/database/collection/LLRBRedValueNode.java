package com.google.firebase.database.collection;

/* JADX INFO: loaded from: classes4.dex */
public class LLRBRedValueNode<K, V> extends LLRBValueNode<K, V> {
    LLRBRedValueNode(Object r3, Object r4) {
        super(r3, r4, LLRBEmptyNode.i(), LLRBEmptyNode.i());
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean d() {
        return true;
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    protected LLRBValueNode k(Object r3, Object r4, LLRBNode r5, LLRBNode r6) {
        if (r3 != null) goto L4;
        r3 = getKey();
    L4:
        if (r4 != null) goto L6;
        r4 = getValue();
    L6:
        if (r5 != null) goto L8;
        r5 = c();
    L8:
        if (r6 != null) goto L11;
        r6 = b();
    L11:
        return new LLRBRedValueNode(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    protected LLRBNode.Color m() {
        return LLRBNode.Color.f42964a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        return (c().size() + 1) + b().size();
    }

    LLRBRedValueNode(Object r3, Object r4, LLRBNode r5, LLRBNode r6) {
        super(r3, r4, r5, r6);
    }
}
