package com.iab.omid.library.mmadbridge;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.i;
import com.iab.omid.library.mmadbridge.internal.j;
import com.iab.omid.library.mmadbridge.utils.e;
import com.iab.omid.library.mmadbridge.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f45763a;

    public b() {
    }

    private void b(Context r3) {
        g.a(r3, "Application Context cannot be null");
    }

    String a() {
        return "1.4.13-Mmadbridge";
    }

    void c() {
        g.a();
        com.iab.omid.library.mmadbridge.internal.a.a().d();
    }

    void a(Context r3) {
        b(r3);
        if (b() == true) goto L6;
        a(true);
        i.c().a(r3);
        com.iab.omid.library.mmadbridge.internal.b.g().a(r3);
        com.iab.omid.library.mmadbridge.utils.a.a(r3);
        com.iab.omid.library.mmadbridge.utils.c.a(r3);
        e.a(r3);
        com.iab.omid.library.mmadbridge.internal.g.b().a(r3);
        com.iab.omid.library.mmadbridge.internal.a.a().a(r3);
        j.b().a(r3);
        return;
    }

    boolean b() {
        return this.f45763a;
    }

    void a(boolean r3) {
        this.f45763a = r3;
    }
}
