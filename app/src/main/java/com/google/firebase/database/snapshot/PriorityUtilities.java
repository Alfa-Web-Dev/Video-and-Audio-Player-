package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes4.dex */
public class PriorityUtilities {
    public static Node a() {
        return EmptyNode.l();
    }

    public static boolean b(Node r3) {
        if (r3.getPriority().isEmpty() == true) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return true;
    L7:
        if ((r3 instanceof DoubleNode) == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof StringNode) == false) goto L11;
        return true;
    L11:
        if ((r3 instanceof DeferredValueNode) == false) goto L19;
        return true;
    L19:
        return false;
    }

    public static Node c(Path r3, Object r4) {
        Node r5 = NodeUtilities.a(r4);
        if ((r5 instanceof LongNode) == false) goto L6;
        r5 = new DoubleNode(Double.valueOf(((Long) r5.getValue()).longValue()), a());
    L6:
        if (b(r5) == true) goto L13;
        StringBuilder r6 = new StringBuilder();
        if (r3 == null) goto L10;
        String r7 = "Path '" + r3 + "'";
    L11:
        r6.append(r7);
        r6.append(" contains invalid priority: Must be a string, double, ServerValue, or null");
        throw new DatabaseException(r6.toString());
    L10:
        r7 = "Node";
        goto L11
    L13:
        return r5;
    }

    public static Node d(Object r3) {
        return c(null, r3);
    }
}
