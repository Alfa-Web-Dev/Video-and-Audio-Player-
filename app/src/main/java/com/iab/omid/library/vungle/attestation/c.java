package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, k> f46028d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f46029e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f46030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f46031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile List<b> f46032c;

    static {
        f46028d = new HashMap();
    }

    private c(Context r3) {
        this.f46030a = new d();
        if (r3 == null) goto L5;
        Context r4 = r3.getApplicationContext();
    L6:
        this.f46031b = r4;
        c();
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static c a(Context r3) {
        if (f46029e != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f46029e != null) goto L11;
        f46029e = new c(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f46029e;
    }

    private void c() {
        f46028d.put("FireTVFOSDAT", j.a(this.f46031b));
    }

    public boolean b() {
        if (a().size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public List<b> a() {
        if (this.f46032c != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f46032c == null) goto L32;
        List<b> r3 = this.f46032c;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L32:
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L12 Exception -> L22
        Iterator<Map.Entry<String, k>> r5 = f46028d.entrySet().iterator();     // Catch: Throwable -> L12 Exception -> L22
    L16:
        if (r5.hasNext() == false) goto L24;
        Map.Entry<String, k> r6 = r5.next();     // Catch: Throwable -> L12 Exception -> L22
        if (r6.getValue().a() == false) goto L16;
        b r7 = this.f46030a.a(r6.getKey(), this.f46031b);     // Catch: Throwable -> L12 Exception -> L22
        if (r7 == null) goto L16;
        r4.add(r7);     // Catch: Throwable -> L12 Exception -> L22
        goto L16
    L24:
        this.f46032c = r4;     // Catch: Throwable -> L12 Exception -> L22
        r3 = this.f46032c;     // Catch: Throwable -> L12 Exception -> L22
    L22:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error getting supported attestation mechanisms", e);     // Catch: Throwable -> L12
        this.f46032c = new ArrayList();     // Catch: Throwable -> L12
        return this.f46032c;
    L5:
        return this.f46032c;
    }

    public boolean a(String r3) {
        k r4 = f46028d.get(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.a();
    }
}
