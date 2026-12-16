package com.iab.omid.library.mmadbridge.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f45783c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.mmadbridge.adsession.a> f45784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.mmadbridge.adsession.a> f45785b;

    static {
        f45783c = new c();
    }

    private c() {
        this.f45784a = new ArrayList();
        this.f45785b = new ArrayList();
    }

    public static c c() {
        return f45783c;
    }

    public Collection<com.iab.omid.library.mmadbridge.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f45785b);
    }

    public Collection<com.iab.omid.library.mmadbridge.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f45784a);
    }

    public boolean d() {
        if (this.f45785b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void a(com.iab.omid.library.mmadbridge.adsession.a r3) {
        this.f45784a.add(r3);
    }

    public void b(com.iab.omid.library.mmadbridge.adsession.a r3) {
        boolean r4 = d();
        this.f45784a.remove(r3);
        this.f45785b.remove(r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        i.c().e();
        return;
    }

    public void c(com.iab.omid.library.mmadbridge.adsession.a r3) {
        boolean r4 = d();
        this.f45785b.add(r3);
        if (r4 == true) goto L6;
        i.c().d();
        return;
    }
}
