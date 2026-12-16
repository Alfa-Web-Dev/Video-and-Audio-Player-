package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f51405a;

    static {
        f51405a = new HashMap();
    }

    public static void a(String r3, boolean r4) {
        f51405a.put(r3, Boolean.valueOf(r4));
    }

    public static void b(String r3) {
        f51405a.remove(r3);
    }

    public static boolean a(String r3) {
        if (f51405a.containsKey(r3) == true) goto L5;
        return false;
    L5:
        return f51405a.get(r3).booleanValue();
    }
}
