package com.iab.omid.library.vungle.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f46072c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f46073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f46074b;

    static {
        f46072c = new c();
    }

    private c() {
        this.f46073a = new ArrayList();
        this.f46074b = new ArrayList();
    }

    public static c c() {
        return f46072c;
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f46074b);
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f46073a);
    }

    public boolean d() {
        if (this.f46074b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void a(com.iab.omid.library.vungle.adsession.a r3) {
        this.f46073a.add(r3);
    }

    public void b(com.iab.omid.library.vungle.adsession.a r3) {
        boolean r4 = d();
        this.f46073a.remove(r3);
        this.f46074b.remove(r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        i.c().f();
        return;
    }

    public void c(com.iab.omid.library.vungle.adsession.a r3) {
        boolean r4 = d();
        this.f46074b.add(r3);
        if (r4 == true) goto L6;
        i.c().e();
        return;
    }
}
