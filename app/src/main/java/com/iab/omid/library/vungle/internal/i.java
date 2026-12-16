package com.iab.omid.library.vungle.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.vungle.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class i implements d.a, com.iab.omid.library.vungle.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f46090f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f46091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.e f46092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.b f46093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.vungle.devicevolume.d f46094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f46095e;

    public i(com.iab.omid.library.vungle.devicevolume.e r3, com.iab.omid.library.vungle.devicevolume.b r4) {
        this.f46091a = 0.0f;
        this.f46092b = r3;
        this.f46093c = r4;
    }

    private c a() {
        if (this.f46095e != null) goto L6;
        this.f46095e = c.c();
    L6:
        return this.f46095e;
    }

    public static i c() {
        if (f46090f != null) goto L6;
        com.iab.omid.library.vungle.devicevolume.b r3 = new com.iab.omid.library.vungle.devicevolume.b();
        f46090f = new i(new com.iab.omid.library.vungle.devicevolume.e(), r3);
    L6:
        return f46090f;
    }

    public float b() {
        return this.f46091a;
    }

    public void d() {
        b.h().e();
    }

    public void e() {
        b.h().a(this);
        b.h().f();
        TreeWalker.getInstance().h();
        this.f46094d.b();
    }

    public void f() {
        TreeWalker.getInstance().j();
        b.h().g();
        this.f46094d.c();
    }

    @Override // com.iab.omid.library.vungle.devicevolume.c
    public void a(float r3) {
        this.f46091a = r3;
        Iterator<com.iab.omid.library.vungle.adsession.a> r4 = a().a().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().d().a(r3);
        goto L4
    }

    public void a(Context r4) {
        com.iab.omid.library.vungle.devicevolume.a r3 = this.f46093c.a();
        this.f46094d = this.f46092b.a(new Handler(), r4, r3, this);
    }

    @Override // com.iab.omid.library.vungle.internal.d.a
    public void a(boolean r3) {
        if (r3 == false) goto L5;
        TreeWalker.getInstance().h();
        return;
    L5:
        TreeWalker.getInstance().g();
    }
}
