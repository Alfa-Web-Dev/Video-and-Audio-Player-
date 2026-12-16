package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<Integer, b<String, List<Campaign>>> f54670a;

    static {
        f54670a = new HashMap();
    }

    public static b<String, List<Campaign>> a(int r3) {
        if (f54670a.containsKey(Integer.valueOf(r3)) == true) goto L5;
        a r4 = new a(r3);
        f54670a.put(Integer.valueOf(r3), r4);
        return r4;
    L5:
        return f54670a.get(Integer.valueOf(r3));
    }
}
