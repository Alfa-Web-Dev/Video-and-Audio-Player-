package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.Node;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class SparseSnapshotTree {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Node f43312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f43313b;

    public interface SparseSnapshotChildVisitor {
        void a(ChildKey r3, SparseSnapshotTree r4);
    }

    public interface SparseSnapshotTreeVisitor {
        void a(Path r3, Node r4);
    }

    public SparseSnapshotTree() {
        this.f43312a = null;
        this.f43313b = null;
    }

    public void a(SparseSnapshotChildVisitor r4) {
        Map r3 = this.f43313b;
        if (r3 == null) goto L8;
        Iterator r5 = r3.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        Map.Entry r6 = (Map.Entry) r5.next();
        r4.a((ChildKey) r6.getKey(), (SparseSnapshotTree) r6.getValue());
        goto L6
    L10:
        return;
    }

    public void b(final Path r3, final SparseSnapshotTreeVisitor r4) {
        Node r5 = this.f43312a;
        if (r5 == null) goto L6;
        r4.a(r3, r5);
        return;
    L6:
        a(new AnonymousClass2(this, r3, r4));
    }

    public boolean c(final Path r6) {
        if (r6.isEmpty() == false) goto L6;
        this.f43312a = null;
        this.f43313b = null;
        return true;
    L6:
        Node r3 = this.f43312a;
        if (r3 == null) goto L14;
        if (r3.U() == false) goto L11;
        return false;
    L11:
        ChildrenNode r4 = (ChildrenNode) this.f43312a;
        this.f43312a = null;
        r4.e(new AnonymousClass1(this, r6));
        return c(r6);
    L14:
        if (this.f43313b == null) goto L25;
        ChildKey r5 = r6.s();
        Path r7 = r6.w();
        if (this.f43313b.containsKey(r5) == false) goto L21;
        if (((SparseSnapshotTree) this.f43313b.get(r5)).c(r7) == false) goto L21;
        this.f43313b.remove(r5);
    L21:
        if (this.f43313b.isEmpty() == false) goto L24;
        this.f43313b = null;
        return true;
    L24:
        return false;
    L25:
        return true;
    }

    public void d(Path r4, Node r5) {
        if (r4.isEmpty() == false) goto L6;
        this.f43312a = r5;
        this.f43313b = null;
        return;
    L6:
        Node r3 = this.f43312a;
        if (r3 == null) goto L11;
        this.f43312a = r3.j(r4, r5);
        return;
    L11:
        if (this.f43313b != null) goto L13;
        this.f43313b = new HashMap();
    L13:
        ChildKey r6 = r4.s();
        if (this.f43313b.containsKey(r6) == true) goto L16;
        this.f43313b.put(r6, new SparseSnapshotTree());
    L16:
        ((SparseSnapshotTree) this.f43313b.get(r6)).d(r4.w(), r5);
    }
}
