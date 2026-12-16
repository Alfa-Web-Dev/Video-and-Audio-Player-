package com.iab.omid.library.unity3d;

import android.content.Context;
import com.iab.omid.library.unity3d.internal.f;
import com.iab.omid.library.unity3d.internal.h;
import com.iab.omid.library.unity3d.utils.e;
import com.iab.omid.library.unity3d.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f45899a;

    public b() {
    }

    private void b(Context r3) {
        g.a(r3, "Application Context cannot be null");
    }

    String a() {
        return "1.4.9-Unity3d";
    }

    void c() {
        g.a();
        com.iab.omid.library.unity3d.internal.a.a().d();
    }

    void a(Context r3) {
        b(r3);
        if (b() == true) goto L6;
        a(true);
        h.c().a(r3);
        com.iab.omid.library.unity3d.internal.b.g().a(r3);
        com.iab.omid.library.unity3d.utils.a.a(r3);
        com.iab.omid.library.unity3d.utils.c.a(r3);
        e.a(r3);
        f.b().a(r3);
        com.iab.omid.library.unity3d.internal.a.a().a(r3);
        return;
    }

    boolean b() {
        return this.f45899a;
    }

    void a(boolean r3) {
        this.f45899a = r3;
    }
}
