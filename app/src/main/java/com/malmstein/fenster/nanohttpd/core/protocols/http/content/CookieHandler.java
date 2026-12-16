package com.malmstein.fenster.nanohttpd.core.protocols.http.content;

import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Response;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class CookieHandler implements Iterable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f50671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f50672b;

    public CookieHandler(Map r8) {
        this.f50671a = new HashMap();
        this.f50672b = new ArrayList();
        String r9 = (String) r8.get("cookie");
        if (r9 == null) goto L10;
        String[] r10 = r9.split(";");
        int r3 = r10.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L14;
        String[] r5 = r10[r4].trim().split("=");
        if (r5.length != 2) goto L9;
        this.f50671a.put(r5[0], r5[1]);
    L9:
        r4 = r4 + 1;
        goto L5
    L14:
        return;
    }

    public void a(Response r3) {
        Iterator r4 = this.f50672b.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.b(((Cookie) r4.next()).a());
        goto L4
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.f50671a.keySet().iterator();
    }
}
