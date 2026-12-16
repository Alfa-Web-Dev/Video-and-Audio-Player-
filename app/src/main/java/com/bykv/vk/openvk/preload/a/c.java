package com.bykv.vk.openvk.preload.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    static <IN> b<IN> a(List<h> r3, e r4, d r5) {
        if (r3 == null) goto L8;
        if (r4 != null) goto L6;
        r4 = new e.a();
    L6:
        return new i(Collections.unmodifiableList(new ArrayList(r3)), 0, r4, r5);
    L8:
        throw new IllegalArgumentException("interceptors == null !");
    }

    public static <IN> b<IN> a(List<h> r3, e r4) {
        return a(r3, r4, null);
    }
}
