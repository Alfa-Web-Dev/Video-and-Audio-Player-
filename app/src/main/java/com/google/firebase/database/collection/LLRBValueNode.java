package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LLRBValueNode<K, V> implements LLRBNode<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f42967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f42968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LLRBNode f42969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LLRBNode f42970d;

    LLRBValueNode(Object r3, Object r4, LLRBNode r5, LLRBNode r6) {
        this.f42967a = r3;
        this.f42968b = r4;
        if (r5 != null) goto L5;
        r5 = LLRBEmptyNode.i();
    L5:
        this.f42969c = r5;
        if (r6 != null) goto L8;
        r6 = LLRBEmptyNode.i();
    L8:
        this.f42970d = r6;
    }

    private LLRBValueNode i() {
        LLRBNode r3 = this.f42969c;
        LLRBNode r10 = r3.g(null, null, p(r3), null, null);
        LLRBNode r4 = this.f42970d;
        LLRBNode r11 = r4.g(null, null, p(r4), null, null);
        return j(null, null, p(this), r10, r11);
    }

    private LLRBValueNode l() {
        if (this.f42970d.d() == true) goto L5;
    L7:
        LLRBValueNode<K, V> r3 = this;
    L9:
        if (r3.f42969c.d() == false) goto L14;
        if (((LLRBValueNode) r3.f42969c).f42969c.d() == false) goto L14;
        r3 = r3.s();
    L14:
        if (r3.f42969c.d() == true) goto L16;
        return r3;
    L16:
        if (r3.f42970d.d() == true) goto L18;
        return r3;
    L18:
        return r3.i();
    L5:
        if (this.f42969c.d() == true) goto L7;
        r3 = r();
        goto L9
    }

    private LLRBValueNode n() {
        LLRBValueNode r3 = i();
        if (r3.b().c().d() == true) goto L5;
        return r3;
    L5:
        return r3.k(null, null, null, ((LLRBValueNode) r3.b()).s()).r().i();
    }

    private LLRBValueNode o() {
        LLRBValueNode r3 = i();
        if (r3.c().c().d() == true) goto L5;
        return r3;
    L5:
        return r3.s().i();
    }

    private static LLRBNode.Color p(LLRBNode r3) {
        if (r3.d() == false) goto L7;
        return LLRBNode.Color.f42965b;
    L7:
        return LLRBNode.Color.f42964a;
    }

    private LLRBNode q() {
        if (this.f42969c.isEmpty() == false) goto L7;
        return LLRBEmptyNode.i();
    L7:
        if (c().d() == false) goto L9;
    L11:
        LLRBValueNode<K, V> r3 = this;
    L13:
        return r3.k(null, null, ((LLRBValueNode) r3.f42969c).q(), null).l();
    L9:
        if (c().c().d() == true) goto L11;
        r3 = n();
        goto L13
    }

    private LLRBValueNode r() {
        LLRBValueNode r10 = j(null, null, LLRBNode.Color.f42964a, null, ((LLRBValueNode) this.f42970d).f42969c);
        return (LLRBValueNode) this.f42970d.g(null, null, m(), r10, null);
    }

    private LLRBValueNode s() {
        LLRBValueNode r11 = j(null, null, LLRBNode.Color.f42964a, ((LLRBValueNode) this.f42969c).f42970d, null);
        return (LLRBValueNode) this.f42969c.g(null, null, m(), null, r11);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public void a(LLRBNode.NodeVisitor r3) {
        this.f42969c.a(r3);
        r3.a(this.f42967a, this.f42968b);
        this.f42970d.a(r3);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode b() {
        return this.f42970d;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode c() {
        return this.f42969c;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode e(Object r3, Object r4, Comparator r5) {
        int r6 = r5.compare(r3, this.f42967a);
        if (r6 >= 0) goto L5;
        LLRBValueNode r7 = k(null, null, this.f42969c.e(r3, r4, r5), null);
    L9:
        return r7.l();
    L5:
        if (r6 != 0) goto L7;
        r7 = k(r3, r4, null, null);
        goto L9
    L7:
        r7 = k(null, null, null, this.f42970d.e(r3, r4, r5));
        goto L9
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode f(Object r6, Comparator r7) {
        if (r7.compare(r6, this.f42967a) >= 0) goto L14;
        if (this.f42969c.isEmpty() == false) goto L7;
    L11:
        LLRBValueNode<K, V> r3 = this;
    L12:
        LLRBValueNode r8 = r3.k(null, null, r3.f42969c.f(r6, r7), null);
    L33:
        return r8.l();
    L7:
        if (this.f42969c.d() == true) goto L11;
        if (((LLRBValueNode) this.f42969c).f42969c.d() == true) goto L11;
        r3 = n();
        goto L12
    L14:
        if (this.f42969c.d() == false) goto L16;
        LLRBValueNode<K, V> r4 = s();
    L18:
        if (r4.f42970d.isEmpty() == true) goto L25;
        if (r4.f42970d.d() == true) goto L25;
        if (((LLRBValueNode) r4.f42970d).f42969c.d() == true) goto L25;
        r4 = r4.o();
    L25:
        if (r7.compare(r6, r4.f42967a) == 0) goto L27;
    L31:
        r8 = r4.k(null, null, null, r4.f42970d.f(r6, r7));
        goto L33
    L27:
        if (r4.f42970d.isEmpty() == true) goto L29;
        LLRBNode r5 = r4.f42970d.h();
        r4 = r4.k(r5.getKey(), r5.getValue(), null, ((LLRBValueNode) r4.f42970d).q());
        goto L31
    L29:
        return LLRBEmptyNode.i();
    L16:
        r4 = this;
        goto L18
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public /* bridge */ /* synthetic */ LLRBNode g(Object r3, Object r4, LLRBNode.Color r5, LLRBNode r6, LLRBNode r7) {
        return j(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getKey() {
        return this.f42967a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getMax() {
        if (this.f42970d.isEmpty() == false) goto L6;
        return this;
    L6:
        return this.f42970d.getMax();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getValue() {
        return this.f42968b;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode h() {
        if (this.f42969c.isEmpty() == false) goto L6;
        return this;
    L6:
        return this.f42969c.h();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
        return false;
    }

    public LLRBValueNode j(Object r3, Object r4, LLRBNode.Color r5, LLRBNode r6, LLRBNode r7) {
        if (r3 != null) goto L4;
        r3 = this.f42967a;
    L4:
        if (r4 != null) goto L6;
        r4 = this.f42968b;
    L6:
        if (r6 != null) goto L8;
        r6 = this.f42969c;
    L8:
        if (r7 != null) goto L11;
        r7 = this.f42970d;
    L11:
        if (r5 != LLRBNode.Color.f42964a) goto L15;
        return new LLRBRedValueNode(r3, r4, r6, r7);
    L15:
        return new LLRBBlackValueNode(r3, r4, r6, r7);
    }

    protected abstract LLRBValueNode k(Object r3, Object r4, LLRBNode r5, LLRBNode r6);

    protected abstract LLRBNode.Color m();

    void t(LLRBNode r3) {
        this.f42969c = r3;
    }
}
