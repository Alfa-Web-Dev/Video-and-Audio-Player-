package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes4.dex */
public final class NamedNode {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NamedNode f43666c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final NamedNode f43667d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ChildKey f43668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Node f43669b;

    static {
        f43666c = new NamedNode(ChildKey.k(), EmptyNode.l());
        f43667d = new NamedNode(ChildKey.i(), Node.np);
    }

    public NamedNode(ChildKey r3, Node r4) {
        this.f43668a = r3;
        this.f43669b = r4;
    }

    public static NamedNode a() {
        return f43667d;
    }

    public static NamedNode b() {
        return f43666c;
    }

    public ChildKey c() {
        return this.f43668a;
    }

    public Node d() {
        return this.f43669b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (NamedNode.class != r5.getClass()) goto L17;
        NamedNode r6 = (NamedNode) r5;
        if (this.f43668a.equals(r6.f43668a) == true) goto L14;
        return false;
    L14:
        if (this.f43669b.equals(r6.f43669b) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public int hashCode() {
        return (this.f43668a.hashCode() * 31) + this.f43669b.hashCode();
    }

    public String toString() {
        return "NamedNode{name=" + this.f43668a + ", node=" + this.f43669b + '}';
    }
}
