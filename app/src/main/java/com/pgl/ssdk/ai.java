package com.pgl.ssdk;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class ai {
    public static String a(String r4) {
        String[] r5 = b(r4);
        ArrayList r3 = new ArrayList();
        if (r5 == null) goto L12;
        if (r5.length <= 0) goto L12;
        int r6 = r5.length;
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L12;
        String r8 = r5[r7];
        Class.forName(r8);     // Catch: ClassNotFoundException -> L17
        r3.add(r8);     // Catch: ClassNotFoundException -> L17
    L10:
        r7 = r7 + 1;
    L12:
        if (r3.isEmpty() == false) goto L14;
        return null;
    L14:
        return r3.toString();
    }

    public static String[] b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        return r3.split("//");
    }
}
