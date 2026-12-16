package com.google.firebase.database.connection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectionUtils {
    public static void a(boolean r3) {
        b(r3, "", new Object[0]);
    }

    public static void b(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new AssertionError("hardAssert failed: " + String.format(r4, r5));
    }

    public static Long c(Object r3) {
        if ((r3 instanceof Integer) == false) goto L7;
        return Long.valueOf(((Integer) r3).intValue());
    L7:
        if ((r3 instanceof Long) == true) goto L9;
        return null;
    L9:
        return (Long) r3;
    }

    public static String d(List r4) {
        if (r4.isEmpty() == false) goto L5;
        return "/";
    L5:
        StringBuilder r3 = new StringBuilder();
        Iterator r5 = r4.iterator();
        boolean r6 = true;
    L7:
        if (r5.hasNext() == false) goto L13;
        String r7 = (String) r5.next();
        if (r6 == true) goto L11;
        r3.append("/");
    L11:
        r3.append(r7);
        r6 = false;
        goto L7
    L13:
        return r3.toString();
    }

    public static List e(String r3) {
        ArrayList r4 = new ArrayList();
        String[] r5 = r3.split("/", -1);
        int r6 = 0;
    L4:
        if (r6 >= r5.length) goto L9;
        if (r5[r6].isEmpty() == true) goto L8;
        r4.add(r5[r6]);
    L8:
        r6 = r6 + 1;
        goto L4
    L9:
        return r4;
    }
}
