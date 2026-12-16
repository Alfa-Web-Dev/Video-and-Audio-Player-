package com.google.firebase.database.collection;

/* JADX INFO: loaded from: classes4.dex */
public class LLRBBlackValueNode<K, V> extends LLRBValueNode<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42962e;

    LLRBBlackValueNode(Object r3, Object r4, LLRBNode r5, LLRBNode r6) {
        super(r3, r4, r5, r6);
        this.f42962e = -1;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean d() {
        return false;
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
        return new LLRBBlackValueNode(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    protected LLRBNode.Color m() {
        return LLRBNode.Color.f42965b;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        if (this.f42962e != (-1)) goto L6;
        this.f42962e = (c().size() + 1) + b().size();
    L6:
        return this.f42962e;
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    void t(LLRBNode r3) {
        if (this.f42962e != (-1)) goto L7;
        super.t(r3);
        return;
    L7:
        throw new IllegalStateException("Can't set left after using size");
    }
}
