package com.iab.omid.library.unity3d.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f45919c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.unity3d.adsession.a> f45920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.unity3d.adsession.a> f45921b;

    static {
        f45919c = new c();
    }

    private c() {
        this.f45920a = new ArrayList();
        this.f45921b = new ArrayList();
    }

    public static c c() {
        return f45919c;
    }

    public Collection<com.iab.omid.library.unity3d.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f45921b);
    }

    public Collection<com.iab.omid.library.unity3d.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f45920a);
    }

    public boolean d() {
        if (this.f45921b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void a(com.iab.omid.library.unity3d.adsession.a r3) {
        this.f45920a.add(r3);
    }

    public void b(com.iab.omid.library.unity3d.adsession.a r3) {
        boolean r4 = d();
        this.f45920a.remove(r3);
        this.f45921b.remove(r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        h.c().e();
        return;
    }

    public void c(com.iab.omid.library.unity3d.adsession.a r3) {
        boolean r4 = d();
        this.f45921b.add(r3);
        if (r4 == true) goto L6;
        h.c().d();
        return;
    }
}
