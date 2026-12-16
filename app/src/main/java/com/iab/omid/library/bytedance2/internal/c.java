package com.iab.omid.library.bytedance2.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f45512c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.bytedance2.adsession.a> f45513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.bytedance2.adsession.a> f45514b;

    static {
        f45512c = new c();
    }

    private c() {
        this.f45513a = new ArrayList();
        this.f45514b = new ArrayList();
    }

    public static c c() {
        return f45512c;
    }

    public Collection<com.iab.omid.library.bytedance2.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f45514b);
    }

    public Collection<com.iab.omid.library.bytedance2.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f45513a);
    }

    public boolean d() {
        if (this.f45514b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void a(com.iab.omid.library.bytedance2.adsession.a r3) {
        this.f45513a.add(r3);
    }

    public void b(com.iab.omid.library.bytedance2.adsession.a r3) {
        boolean r4 = d();
        this.f45513a.remove(r3);
        this.f45514b.remove(r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        i.c().e();
        return;
    }

    public void c(com.iab.omid.library.bytedance2.adsession.a r3) {
        boolean r4 = d();
        this.f45514b.add(r3);
        if (r4 == true) goto L6;
        i.c().d();
        return;
    }
}
