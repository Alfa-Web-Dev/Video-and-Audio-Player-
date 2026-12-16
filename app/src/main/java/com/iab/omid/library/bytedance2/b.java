package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.i;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f45492a;

    public b() {
    }

    private void b(Context r3) {
        g.a(r3, "Application Context cannot be null");
    }

    String a() {
        return "1.4.12-Bytedance2";
    }

    void c() {
        g.a();
        com.iab.omid.library.bytedance2.internal.a.a().d();
    }

    void a(Context r3) {
        b(r3);
        if (b() == true) goto L6;
        a(true);
        i.c().a(r3);
        com.iab.omid.library.bytedance2.internal.b.g().a(r3);
        com.iab.omid.library.bytedance2.utils.a.a(r3);
        com.iab.omid.library.bytedance2.utils.c.a(r3);
        e.a(r3);
        com.iab.omid.library.bytedance2.internal.g.b().a(r3);
        com.iab.omid.library.bytedance2.internal.a.a().a(r3);
        return;
    }

    boolean b() {
        return this.f45492a;
    }

    void a(boolean r3) {
        this.f45492a = r3;
    }
}
