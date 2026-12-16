package com.iab.omid.library.vungle;

import android.content.Context;
import android.webkit.WebSettings;
import com.iab.omid.library.vungle.internal.i;
import com.iab.omid.library.vungle.internal.k;
import com.iab.omid.library.vungle.utils.e;
import com.iab.omid.library.vungle.utils.g;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f46045a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f46046a;

        public a(b r3, Context r4) {
            this.f46046a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebSettings.getDefaultUserAgent(this.f46046a);     // Catch: Throwable -> L4
            return;
        L4:
            com.iab.omid.library.vungle.utils.d.a("Ignoring failure while retrieving default WebView user agent");
        }
    }

    public b() {
    }

    private void b(Context r3) {
        g.a(r3, "Application Context cannot be null");
    }

    public String a() {
        return "1.6.9-Vungle";
    }

    public void c() {
        g.a();
        com.iab.omid.library.vungle.internal.a.a().d();
    }

    private void c(Context r3) {
        Executors.newSingleThreadExecutor().execute(new a(this, r3));
    }

    public void a(Context r3) {
        b(r3);
        if (b() == true) goto L6;
        a(true);
        i.c().a(r3);
        com.iab.omid.library.vungle.internal.b.h().a(r3);
        com.iab.omid.library.vungle.utils.a.a(r3);
        com.iab.omid.library.vungle.utils.c.a(r3);
        e.a(r3);
        com.iab.omid.library.vungle.internal.g.b().a(r3);
        com.iab.omid.library.vungle.internal.a.a().a(r3);
        k.b().a(r3);
        c(r3);
        return;
    }

    public boolean b() {
        return this.f46045a;
    }

    public void a(boolean r3) {
        this.f46045a = r3;
    }
}
