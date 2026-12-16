package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Tree<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ChildKey f43507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Tree f43508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TreeNode f43509c;

    public interface TreeFilter<T> {
        boolean a(Tree r3);
    }

    public interface TreeVisitor<T> {
        void a(Tree r3);
    }

    public Tree(ChildKey r3, Tree r4, TreeNode r5) {
        this.f43507a = r3;
        this.f43508b = r4;
        this.f43509c = r5;
    }

    private void m(ChildKey r3, Tree r4) {
        boolean r5 = r4.i();
        boolean r6 = this.f43509c.f43513a.containsKey(r3);
        if (r5 == false) goto L7;
        if (r6 == false) goto L7;
        this.f43509c.f43513a.remove(r3);
        n();
        return;
    L7:
        if (r5 == true) goto L11;
        if (r6 == true) goto L12;
        this.f43509c.f43513a.put(r3, r4.f43509c);
        n();
        return;
    L12:
        return;
    }

    private void n() {
        Tree r3 = this.f43508b;
        if (r3 == null) goto L6;
        r3.m(this.f43507a, this);
        return;
    }

    public boolean a(TreeFilter r3) {
        return b(r3, false);
    }

    public boolean b(TreeFilter r3, boolean r4) {
        if (r4 == false) goto L4;
        Tree r5 = this;
    L5:
        if (r5 == null) goto L11;
        if (r3.a(r5) == true) goto L8;
        r5 = r5.f43508b;
        goto L5
    L8:
        return true;
    L11:
        return false;
    L4:
        r5 = this.f43508b;
        goto L5
    }

    public void c(TreeVisitor r6) {
        Object[] r3 = this.f43509c.f43513a.entrySet().toArray();
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L6;
        Map.Entry r5 = (Map.Entry) r3[r4];
        r6.a(new Tree((ChildKey) r5.getKey(), this, (TreeNode) r5.getValue()));
        r4 = r4 + 1;
        goto L4
    }

    public void d(TreeVisitor r3) {
        e(r3, false, false);
    }

    public void e(final TreeVisitor r3, boolean r4, final boolean r5) {
        if (r4 == false) goto L5;
        if (r5 == true) goto L5;
        r3.a(this);
    L5:
        c(new AnonymousClass1(this, r3, r5));
        if (r4 == false) goto L10;
        if (r5 == false) goto L11;
        r3.a(this);
        return;
    L11:
        return;
    }

    public Path f() {
        if (this.f43508b == null) goto L11;
        if (this.f43507a == null) goto L7;
        boolean r3 = true;
    L8:
        Utilities.f(r3);
        return this.f43508b.f().i(this.f43507a);
    L7:
        r3 = false;
        goto L8
    L11:
        if (this.f43507a == null) goto L15;
        return new Path(new ChildKey[]{this.f43507a});
    L15:
        return Path.p();
    }

    public Object g() {
        return this.f43509c.f43514b;
    }

    public boolean h() {
        return !this.f43509c.f43513a.isEmpty();
    }

    public boolean i() {
        TreeNode r3 = this.f43509c;
        if (r3.f43514b == null) goto L5;
        return false;
    L5:
        if (r3.f43513a.isEmpty() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void j(Object r3) {
        this.f43509c.f43514b = r3;
        n();
    }

    public Tree k(Path r5) {
        ChildKey r3 = r5.s();
        Tree<T> r4 = this;
    L3:
        if (r3 == null) goto L9;
        if (r4.f43509c.f43513a.containsKey(r3) == false) goto L7;
        TreeNode r6 = (TreeNode) r4.f43509c.f43513a.get(r3);
    L8:
        Tree<T> r7 = new Tree(r3, r4, r6);
        r5 = r5.w();
        r3 = r5.s();
        r4 = r7;
        goto L3
    L7:
        r6 = new TreeNode();
        goto L8
    L9:
        return r4;
    }

    String l(String r4) {
        ChildKey r3 = this.f43507a;
        if (r3 != null) goto L5;
        String r5 = "<anon>";
    L6:
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        r6.append(r5);
        r6.append("\n");
        r6.append(this.f43509c.a(r4 + "\t"));
        return r6.toString();
    L5:
        r5 = r3.d();
        goto L6
    }

    public String toString() {
        return l("");
    }

    public Tree() {
        this(null, null, new TreeNode());
    }
}
