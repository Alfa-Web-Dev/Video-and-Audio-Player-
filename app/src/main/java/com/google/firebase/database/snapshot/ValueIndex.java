package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes4.dex */
public class ValueIndex extends Index {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ValueIndex f43680a = null;

    static {
        f43680a = new ValueIndex();
    }

    private ValueIndex() {
    }

    public static ValueIndex j() {
        return f43680a;
    }

    @Override // com.google.firebase.database.snapshot.Index
    public String c() {
        return ".value";
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(NamedNode r3, NamedNode r4) {
        return i(r3, r4);
    }

    @Override // com.google.firebase.database.snapshot.Index
    public boolean e(Node r3) {
        return true;
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        return r3 instanceof ValueIndex;
    }

    @Override // com.google.firebase.database.snapshot.Index
    public NamedNode f(ChildKey r3, Node r4) {
        return new NamedNode(r3, r4);
    }

    @Override // com.google.firebase.database.snapshot.Index
    public NamedNode g() {
        return new NamedNode(ChildKey.i(), Node.np);
    }

    public int hashCode() {
        return 4;
    }

    public int i(NamedNode r3, NamedNode r4) {
        int r5 = r3.d().compareTo(r4.d());
        if (r5 == 0) goto L5;
        return r5;
    L5:
        return r3.c().e(r4.c());
    }

    public String toString() {
        return "ValueIndex";
    }
}
