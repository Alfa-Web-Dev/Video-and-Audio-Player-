package com.mbridge.msdk.foundation.same.net.toolbox;

import com.mbridge.msdk.tracker.network.g;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f53877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<g> f53878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f53879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53880d;

    public a(int r3, byte[] r4, List<g> r5) {
        this(r3, r4, a(r5), r5);
    }

    private static Map<String, String> a(List<g> r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isEmpty() == true) goto L8;
        TreeMap r4 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<g> r5 = r3.iterator();
    L11:
        if (r5.hasNext() == false) goto L13;
        g r6 = r5.next();
        r4.put(r6.a(), r6.b());
        goto L11
    L13:
        return r4;
    L8:
        return Collections.EMPTY_MAP;
    }

    private a(int r3, byte[] r4, Map<String, String> r5, List<g> r6) {
        this.f53880d = r3;
        this.f53877a = r4;
        this.f53879c = r5;
        if (r6 != null) goto L6;
        this.f53878b = null;
        return;
    L6:
        this.f53878b = Collections.unmodifiableList(r6);
    }
}
