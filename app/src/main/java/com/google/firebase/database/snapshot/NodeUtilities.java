package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.collection.ImmutableSortedMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NodeUtilities {
    public static Node a(Object r3) {
        return b(r3, PriorityUtilities.a());
    }

    public static Node b(Object r5, Node r6) {
    L68:
        e = move-exception;
        throw new DatabaseException("Failed to parse node", e);
    L4:
        if ((r5 instanceof Map) == false) goto L11;
        Map r3 = (Map) r5;     // Catch: ClassCastException -> L68
        if (r3.containsKey(".priority") == false) goto L9;
        r6 = PriorityUtilities.d(r3.get(".priority"));     // Catch: ClassCastException -> L68
    L9:
        if (r3.containsKey(".value") == false) goto L11;
        r5 = r3.get(".value");     // Catch: ClassCastException -> L68
    L11:
        if (r5 != null) goto L15;
        return EmptyNode.l();
    L15:
        if ((r5 instanceof String) == false) goto L19;
        return new StringNode((String) r5, r6);
    L19:
        if ((r5 instanceof Long) == false) goto L23;
        return new LongNode((Long) r5, r6);
    L23:
        if ((r5 instanceof Integer) == false) goto L27;
        return new LongNode(Long.valueOf(((Integer) r5).intValue()), r6);
    L27:
        if ((r5 instanceof Double) == false) goto L31;
        return new DoubleNode((Double) r5, r6);
    L31:
        if ((r5 instanceof Boolean) == false) goto L35;
        return new BooleanNode((Boolean) r5, r6);
    L35:
        if ((r5 instanceof Map) == true) goto L42;
        if ((r5 instanceof List) == true) goto L42;
        throw new DatabaseException("Failed to parse node with class " + r5.getClass().toString());     // Catch: ClassCastException -> L68
    L42:
        if ((r5 instanceof Map) == false) goto L55;
        Map r7 = (Map) r5;     // Catch: ClassCastException -> L68
        if (r7.containsKey(".sv") == true) goto L46;
        HashMap r4 = new HashMap(r7.size());     // Catch: ClassCastException -> L68
        Iterator r8 = r7.keySet().iterator();     // Catch: ClassCastException -> L68
    L49:
        if (r8.hasNext() == false) goto L63;
        String r9 = (String) r8.next();     // Catch: ClassCastException -> L68
        if (r9.startsWith(".") == true) goto L49;
        Node r10 = a(r7.get(r9));     // Catch: ClassCastException -> L68
        if (r10.isEmpty() == true) goto L49;
        r4.put(ChildKey.f(r9), r10);     // Catch: ClassCastException -> L68
    L63:
        if (r4.isEmpty() == false) goto L67;
        return EmptyNode.l();
    L67:
        return new ChildrenNode(ImmutableSortedMap.Builder.d(r4, ChildrenNode.f43629d), r6);
    L46:
        return new DeferredValueNode(r7, r6);
    L55:
        List r11 = (List) r5;     // Catch: ClassCastException -> L68
        r4 = new HashMap(r11.size());     // Catch: ClassCastException -> L68
        int r12 = 0;
    L57:
        if (r12 >= r11.size()) goto L63;
        String r13 = "" + r12;     // Catch: ClassCastException -> L68
        Node r14 = a(r11.get(r12));     // Catch: ClassCastException -> L68
        if (r14.isEmpty() == true) goto L61;
        r4.put(ChildKey.f(r13), r14);     // Catch: ClassCastException -> L68
    L61:
        r12 = r12 + 1;     // Catch: ClassCastException -> L68
        goto L57
    }

    public static int c(ChildKey r3, Node r4, ChildKey r5, Node r6) {
        int r7 = r4.compareTo(r6);
        if (r7 == 0) goto L6;
        return r7;
    L6:
        return r3.e(r5);
    }
}
