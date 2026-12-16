package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes4.dex */
public class PruneForest {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Predicate f43461b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Predicate f43462c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableTree f43463d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableTree f43464e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableTree f43465a;

    static {
        f43461b = new AnonymousClass1();
        f43462c = new AnonymousClass2();
        f43463d = new ImmutableTree(Boolean.TRUE);
        f43464e = new ImmutableTree(Boolean.FALSE);
    }

    public PruneForest() {
        this.f43465a = ImmutableTree.d();
    }

    public PruneForest a(ChildKey r3) {
        ImmutableTree r4 = this.f43465a.l(r3);
        if (r4 != null) goto L6;
        r4 = new ImmutableTree((Boolean) this.f43465a.getValue());
    L11:
        return new PruneForest(r4);
    L6:
        if (r4.getValue() != null) goto L11;
        if (this.f43465a.getValue() == null) goto L11;
        r4 = r4.w(Path.p(), (Boolean) this.f43465a.getValue());
        goto L11
    }

    public Object b(Object r3, final ImmutableTree.TreeVisitor r4) {
        return this.f43465a.h(r3, new AnonymousClass3(this, r4));
    }

    public PruneForest c(Path r3) {
        if (this.f43465a.v(r3, f43461b) == null) goto L6;
        return this;
    L6:
        return new PruneForest(this.f43465a.x(r3, f43464e));
    }

    public PruneForest d(Path r3) {
        if (this.f43465a.v(r3, f43461b) != null) goto L10;
        if (this.f43465a.v(r3, f43462c) == null) goto L8;
        return this;
    L8:
        return new PruneForest(this.f43465a.x(r3, f43463d));
    L10:
        throw new IllegalArgumentException("Can't prune path that was kept previously!");
    }

    public boolean e() {
        return this.f43465a.a(f43462c);
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof PruneForest) == true) goto L9;
        return false;
    L9:
        if (this.f43465a.equals(((PruneForest) r4).f43465a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean f(Path r3) {
        Boolean r4 = (Boolean) this.f43465a.p(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.booleanValue() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean g(Path r3) {
        Boolean r4 = (Boolean) this.f43465a.p(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f43465a.hashCode();
    }

    public String toString() {
        return "{PruneForest:" + this.f43465a.toString() + "}";
    }

    private PruneForest(ImmutableTree r3) {
        this.f43465a = r3;
    }
}
