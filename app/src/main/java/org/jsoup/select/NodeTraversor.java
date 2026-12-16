package org.jsoup.select;

import org.jsoup.nodes.Node;

/* JADX INFO: loaded from: classes6.dex */
public class NodeTraversor {
    public static void a(NodeVisitor r4, Node r5) {
        Node r3 = r5;
        int r6 = 0;
    L3:
        if (r3 == null) goto L15;
        r4.b(r3, r6);
        if (r3.i() > 0) goto L6;
    L8:
        if (r3.v() != null) goto L11;
        if (r6 <= 0) goto L11;
        r4.a(r3, r6);
        r3 = r3.E();
        r6 = r6 - 1;
    L11:
        r4.a(r3, r6);
        if (r3 == r5) goto L25;
        r3 = r3.v();
        goto L3
    L25:
        return;
    L6:
        r3 = r3.g(0);
        r6 = r6 + 1;
        goto L3
    }
}
