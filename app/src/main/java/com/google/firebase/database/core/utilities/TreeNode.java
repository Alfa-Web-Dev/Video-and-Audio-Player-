package com.google.firebase.database.core.utilities;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TreeNode<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f43513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f43514b;

    public TreeNode() {
        this.f43513a = new HashMap();
    }

    String a(String r7) {
        String r3 = r7 + "<value>: " + this.f43514b + "\n";
        if (this.f43513a.isEmpty() == true) goto L5;
        Iterator r4 = this.f43513a.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4.next();
        StringBuilder r6 = new StringBuilder();
        r6.append(r3);
        r6.append(r7);
        r6.append(r5.getKey());
        r6.append(":\n");
        r6.append(((TreeNode) r5.getValue()).a(r7 + "\t"));
        r6.append("\n");
        r3 = r6.toString();
        goto L8
    L10:
        return r3;
    L5:
        return r3 + r7 + "<empty>";
    }
}
