package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Index implements Comparator<NamedNode> {
    public Index() {
    }

    public static Index b(String r3) {
        if (r3.equals(".value") == false) goto L7;
        return ValueIndex.j();
    L7:
        if (r3.equals(".key") == false) goto L11;
        return KeyIndex.j();
    L11:
        if (r3.equals(".priority") == true) goto L15;
        return new PathIndex(new Path(r3));
    L15:
        throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
    }

    public int a(NamedNode r3, NamedNode r4, boolean r5) {
        if (r5 == false) goto L6;
        return compare(r4, r3);
    L6:
        return compare(r3, r4);
    }

    public abstract String c();

    public boolean d(Node r3, Node r4) {
        if (compare(new NamedNode(ChildKey.k(), r3), new NamedNode(ChildKey.k(), r4)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract boolean e(Node r3);

    public abstract NamedNode f(ChildKey r3, Node r4);

    public abstract NamedNode g();

    public NamedNode h() {
        return NamedNode.b();
    }
}
