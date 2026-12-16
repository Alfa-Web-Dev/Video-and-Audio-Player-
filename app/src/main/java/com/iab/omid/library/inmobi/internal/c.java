package com.iab.omid.library.inmobi.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f45648c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.inmobi.adsession.a> f45649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.inmobi.adsession.a> f45650b;

    static {
        f45648c = new c();
    }

    private c() {
        this.f45649a = new ArrayList();
        this.f45650b = new ArrayList();
    }

    public static c c() {
        return f45648c;
    }

    public Collection<com.iab.omid.library.inmobi.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f45650b);
    }

    public Collection<com.iab.omid.library.inmobi.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f45649a);
    }

    public boolean d() {
        if (this.f45650b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void a(com.iab.omid.library.inmobi.adsession.a r3) {
        this.f45649a.add(r3);
    }

    public void b(com.iab.omid.library.inmobi.adsession.a r3) {
        boolean r4 = d();
        this.f45649a.remove(r3);
        this.f45650b.remove(r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        i.c().e();
        return;
    }

    public void c(com.iab.omid.library.inmobi.adsession.a r3) {
        boolean r4 = d();
        this.f45650b.add(r3);
        if (r4 == true) goto L6;
        i.c().d();
        return;
    }
}
