package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f53803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f53805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f53806d;

    public a() {
    }

    public void a(c r3, String r4) {
        a r5 = new a();
        r5.a(r3);
        r5.a(r4);
        a(r5);
    }

    public String b() {
        return this.f53804b;
    }

    public a c() {
        return this.f53805c;
    }

    public c d() {
        return this.f53806d;
    }

    public void b(a r3) {
        this.f53805c = r3;
    }

    public void a(a r3) {
        if (this.f53803a != null) goto L5;
        this.f53803a = new ArrayList();
    L5:
        r3.b(this);
        this.f53803a.add(r3);
    }

    public void a(List<a> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() == 0) goto L12;
        Iterator<a> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L13;
        a(r4.next());
        goto L8
    L13:
        return;
    }

    public List<a> a() {
        return this.f53803a;
    }

    public void a(String r3) {
        this.f53804b = r3;
    }

    public void a(c r3) {
        this.f53806d = r3;
    }
}
