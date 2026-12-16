package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f53807a;

    public b(String r3) {
        a r4 = new a();
        r4.a(r3);
        r4.a(c.f53808a);
        List<a> r5 = b();
        if (r5 != null) goto L5;
    L7:
        this.f53807a = r4;
        return;
    L5:
        if (r5.size() <= 0) goto L7;
        r4.a(r5);
        goto L7
    }

    protected a a(ArrayList<a> r3, c r4, String r5) {
        a r6 = new a();
        r6.a(r4);
        r6.a(r5);
        r3.add(r6);
        return r6;
    }

    protected abstract List<a> b();

    public a a() {
        return this.f53807a;
    }
}
