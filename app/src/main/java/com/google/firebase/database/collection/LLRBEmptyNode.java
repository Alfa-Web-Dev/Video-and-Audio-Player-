package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class LLRBEmptyNode<K, V> implements LLRBNode<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LLRBEmptyNode f42963a = null;

    static {
        f42963a = new LLRBEmptyNode();
    }

    private LLRBEmptyNode() {
    }

    public static LLRBEmptyNode i() {
        return f42963a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public void a(LLRBNode.NodeVisitor r3) {
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode b() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode c() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean d() {
        return false;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode e(Object r3, Object r4, Comparator r5) {
        return new LLRBRedValueNode(r3, r4);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode f(Object r3, Comparator r4) {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode g(Object r3, Object r4, LLRBNode.Color r5, LLRBNode r6, LLRBNode r7) {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getKey() {
        return null;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getMax() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getValue() {
        return null;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode h() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        return 0;
    }
}
