package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.mmadbridge.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class i implements d.a, com.iab.omid.library.mmadbridge.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f45801f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f45802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.devicevolume.e f45803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.devicevolume.b f45804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.mmadbridge.devicevolume.d f45805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f45806e;

    public i(com.iab.omid.library.mmadbridge.devicevolume.e r3, com.iab.omid.library.mmadbridge.devicevolume.b r4) {
        this.f45802a = 0.0f;
        this.f45803b = r3;
        this.f45804c = r4;
    }

    private c a() {
        if (this.f45806e != null) goto L6;
        this.f45806e = c.c();
    L6:
        return this.f45806e;
    }

    public static i c() {
        if (f45801f != null) goto L6;
        com.iab.omid.library.mmadbridge.devicevolume.b r3 = new com.iab.omid.library.mmadbridge.devicevolume.b();
        f45801f = new i(new com.iab.omid.library.mmadbridge.devicevolume.e(), r3);
    L6:
        return f45801f;
    }

    public float b() {
        return this.f45802a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f45805d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f45805d.d();
    }

    @Override // com.iab.omid.library.mmadbridge.devicevolume.c
    public void a(float r3) {
        this.f45802a = r3;
        Iterator<com.iab.omid.library.mmadbridge.adsession.a> r4 = a().a().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().getAdSessionStatePublisher().a(r3);
        goto L4
    }

    public void a(Context r4) {
        com.iab.omid.library.mmadbridge.devicevolume.a r3 = this.f45804c.a();
        this.f45805d = this.f45803b.a(new Handler(), r4, r3, this);
    }

    @Override // com.iab.omid.library.mmadbridge.internal.d.a
    public void a(boolean r3) {
        if (r3 == false) goto L5;
        TreeWalker.getInstance().h();
        return;
    L5:
        TreeWalker.getInstance().g();
    }
}
